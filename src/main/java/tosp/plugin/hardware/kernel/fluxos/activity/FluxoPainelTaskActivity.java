package tosp.plugin.hardware.kernel.fluxos.activity;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;

import tosp.common.aam.kernel.ativacao.model.AtivacaoDV;
import tosp.common.aam.kernel.ativacao.model.AtivacaoDVDF;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.BilhetePesagem;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisFis;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisVir;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.Veiculo;
import tosp.product.alm.operating.iot.abstraction.conector.model.Biometria;

public class FluxoPainelTaskActivity extends CoTaskActivity {
	
	private ConsultaPainelSpecification aSpecification;
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private List<?> aResultList = new ArrayList<>();
	private FluxoPainelDTO painel;

	public FluxoPainelTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);       				
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
	}

	@Override
	protected boolean prepareTask() {
		painel = new FluxoPainelDTO(aCoQueryObjectDynamic);
		if(StringUtils.isEmpty(painel.getUrlPlaca())) {
			String lUrlPlaca = aSpecification.findCosettingByModuleKey("PROGNAV", ConstantEmap.URL_DEFAULT_PLATE).getValue();
			painel.setUrlPlaca(lUrlPlaca);
		}
		if(painel.getDispositivoId() == null)				
			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrDispositivoInvalido", KDType.kdError));		
		return !withError();
	}

	@Override
	protected boolean semantic() {
		AtivacaoDisVir lastActivationSV = getAtivacaoDispositivoVirtual(painel.getDispositivoId());
		if(lastActivationSV == null){
			painel.preparaMensagemDV("Nenhum registro do sistema nos últimos " + ConstantEmap.ATIVACAO_SEC_AGO + " segundos", 10);
		}else{			
			carregarDadosDosDispositivos(lastActivationSV);								
		}
		aResultList = Arrays.asList(painel);
		return !withError();
	}

	private void carregarDadosDosDispositivos(AtivacaoDisVir lastActivationSV) {
		List<AtivacaoDVDF> lColAtivacoesDF = aSpecification.findAtivacaoDVDFByField("ativacaoDVId", lastActivationSV.getId());
		if(lColAtivacoesDF.isEmpty()) return;
		for(int i = 0 ; i < lColAtivacoesDF.size() ; i ++){
			AtivacaoDVDF lAtivacaoDVDF = lColAtivacoesDF.get(i);				
			AtivacaoDisFis lAtivacaoDF = aSpecification.findAtivacaoDFById(lAtivacaoDVDF.getAtivacaoDFId());
			String lTratador = aSpecification.getTratadorDispositivo(lAtivacaoDF.getDispositivoId());
			carregarInformacoesDispositivosFisicos(lTratador, lAtivacaoDF);
		}		
		if(lastActivationSV.getEstado() == AtivacaoDV.KDEstado.kdProcessamentoOk.ordinal()){
			String lMessage = FluxoPainelUtils.isProcAuto(lastActivationSV.getUserIdCre()) ? ConstantEmap.MSG_SUCCESS_AUT: ConstantEmap.MSG_SUCCESS_MAN;
			lastActivationSV.setErro(lMessage);
			if(painel.isBalancaPan()){
				BilhetePesagem lBilhete = aSpecification.findUltimaPesagemVeiculo(painel.getPlaca(), FluxoPainelUtils.getDataReferencia());
				if(lBilhete != null){
					painel.setCliente(lBilhete.getCliente());
					painel.setProduto(lBilhete.getProduto());
				}
			}			
		}		
		painel.preparaMensagemDV(lastActivationSV.getErro(), lastActivationSV.getEstado());					
	}

	private void carregarInformacoesDispositivosFisicos(String tratador, AtivacaoDisFis lAtivacaoDF) {			
		if(tratador.equals("HOC")){
			FluxoPainelUtils.processarMensagemPlaca(painel, lAtivacaoDF.getMensagem(), lAtivacaoDF);
			carregarImagemTemp();
		}
		if(tratador.equals("HBI")){			
			processarMensagemCPF(painel, lAtivacaoDF.getMensagem(), lAtivacaoDF);
		}
		if(tratador.equals("HBR")){			
			FluxoPainelUtils.processarMensagemPeso(painel, lAtivacaoDF.getMensagem(), lAtivacaoDF);
		}	
	}	

	/*private AtivacaoDisVir getAtivacaoDispositivoVirtualOld(Long prDVId){
		AtivacaoDisVir lAtivacaoDispositivo = processarMensagemSecundaria(prDVId);					
		return lAtivacaoDispositivo;
	}*/		

	private AtivacaoDisVir getAtivacaoDispositivoVirtual(Long prDVId){
		Date lDateAgoRef = FluxoPainelUtils.getDataReferencia();
		AtivacaoDisVir prDevice = aSpecification.findUltimaAtivacaoDisVirtual(prDVId, lDateAgoRef);
		Date lDataAtivacaoSV = (prDevice == null) ? lDateAgoRef : prDevice.getOcorrencia();		
		
		String lCodigoDF = painel.isBalanca() ? painel.getCodigoBal() : painel.getCodigoBio();
		String lCodigoOCR = painel.getCodigoOcr();

		Long lDispositivoDF1Id = aSpecification.getDispositivoIdByCodigo(lCodigoDF);
		Long lDispositivoDF2Id = aSpecification.getDispositivoIdByCodigo(lCodigoOCR);
		
		AtivacaoDisFis lAtivacaoDF1 = aSpecification.findUltimaAtivacaoDisFis(lDispositivoDF1Id, lDateAgoRef);
		AtivacaoDisFis lAtivacaoDF2 = aSpecification.findUltimaAtivacaoDisFis(lDispositivoDF2Id, lDateAgoRef);
		
		if(lAtivacaoDF1 != null &&  lAtivacaoDF1.getOcorrencia().after(lDataAtivacaoSV)){	
			if(painel.isBalanca())
				FluxoPainelUtils.processarMensagemPeso(painel, lAtivacaoDF1.getMensagem(), lAtivacaoDF1);
			else {
				processarMensagemCPF(painel, lAtivacaoDF1.getMensagem(), lAtivacaoDF1);
			}
			prDevice = null;
		}
		
		if(lAtivacaoDF2 != null && lAtivacaoDF2.getOcorrencia().after(lDataAtivacaoSV)) {
			FluxoPainelUtils.processarMensagemPlaca(painel, lAtivacaoDF2.getMensagem(), lAtivacaoDF2);
			carregarImagemTemp();
			
			prDevice = null;
		}
		
		return prDevice;
	}
	
	//FIXME ponto para refactory e talvez melhora no processamento
	private void processarMensagemCPF(FluxoPainelDTO prPainel, String mensagem, AtivacaoDisFis lAtivacaoDF) {
        Biometria lBio = FluxoPainelUtils.getInstanceBio(mensagem);
        if (lBio != null) {
            prPainel.setCpf(lBio.getUniqueId());
            OrganizacaoOperacional lMotorista = aSpecification.findByOOIdPerfilOO(lBio.getUniqueId(), null);
            prPainel.setMsgCpf(lMotorista != null ? lMotorista.getNome() : "");
        }
        if (lAtivacaoDF != null) {
            String message = lBio.getUniqueId() + " ";
            if (StringUtils.isNotBlank(lAtivacaoDF.getErro())) {
                message += lAtivacaoDF.getErro();
                prPainel.adicionaErro(lAtivacaoDF.getErro());
            } else {
                message += prPainel.getMsgCpf();
            }
            prPainel.preparaMensagemDFBiometria(message, lAtivacaoDF.getEstado());
        }
    }

	@Override
	public String getResult() {	    	
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = CoJSON.toJSON(this.aResultList);
		}
		return lResult;			
	}

	public void Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCoQueryObjectDynamic = prCoQueryObjectDynamic;		
		action(aTransactionName);
	}
	
	public void carregarImagemTemp() {
		painel.setMarcaVeiculo("--");
		painel.setModeloVeiculo("--");
		painel.setCorVeiculo("--");
		
		Veiculo veiculo = aSpecification.findByPlaca(painel.getPlaca());
		
		if(veiculo != null) {
			painel.setMarcaVeiculo(veiculo.getMarca());
			painel.setModeloVeiculo(veiculo.getModelo());
			painel.setCorVeiculo(veiculo.getCor());
		}
		
		try {
			byte[] imageBytes = IOUtils.toByteArray(new URL(painel.getUrlPlaca()));
			String encodedfile = new String(Base64.encodeBase64(imageBytes), "UTF-8");
			painel.setEncodedImage(encodedfile);
		} catch (IOException e) {
			painel.setEncodedImage("");
		}
	}

}