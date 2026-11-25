package tosp.plugin.hardware.kernel.fluxos.activity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainel;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelResourceDTO;
import tosp.plugin.hardware.kernel.fluxos.model.ResumoAtivacao;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.operating.iot.abstraction.conector.model.Biometria;

public class ListarResumoAtivacoesTaskActivity extends CoTaskActivity {

	private ConsultaPainelSpecification aSpecification = null;
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private List<?> aResultList = null;
	private Long aDispositivoId = null;

	public ListarResumoAtivacoesTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
	}

	public void Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCoQueryObjectDynamic = prCoQueryObjectDynamic;
		action(aTransactionName);
	}

	public String getResult() {	    	
		if (!this.aCoMessageList.withError())
			return CoJSON.toJSON(this.aResultList);
		else
			return super.getResult();
	}

	@Override
	protected boolean prepareTask() {
		aDispositivoId = aCoQueryObjectDynamic.getAsLong(FluxoPainelDTO.class.getSimpleName(), "dispositivoId");
		if(aDispositivoId == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrDispositivoInvalido", KDType.kdError));
		}
		return !withError();
	}

	@Override
	protected boolean semantic() {
		ArrayList<FluxoPainelDTO> lColecao = new ArrayList<>();
		List<FluxoPainel> lColFluxos = aSpecification.findFluxoPainelByDispositivo(aDispositivoId);
		FluxoPainelResourceDTO lCoResourceDTO = new FluxoPainelResourceDTO(new FluxoPainelDTO(), aCoContextExecution, aTransactionName);
		
		for(FluxoPainel fp: lColFluxos) {
			FluxoPainelDTO lTemp = (FluxoPainelDTO) lCoResourceDTO.getDTO(fp);
			lTemp.setOccurrence(fp.getCreated());
			lColecao.add(lTemp);
		}

		List<ResumoAtivacao> lAtivacoes = aSpecification.findResumoAtivacoes(aDispositivoId);		
		for(ResumoAtivacao lResumo : lAtivacoes){			
			FluxoPainelDTO lFluxo = getResumoProcessado(lResumo);
			lColecao.add(lFluxo);			
		}

		Collections.sort(lColecao, new Comparador());
		
		if(lColecao.size() > 10)
			aResultList = lColecao.subList(0, 10);
		else
			aResultList = lColecao;
		
		return !withError();
	}

	private FluxoPainelDTO getResumoProcessado(ResumoAtivacao lResumo) {
		FluxoPainelDTO lFluxo = new FluxoPainelDTO();
		lFluxo.setId(lResumo.getId());			
		lFluxo.setStatus(lResumo.getEstado());
		lFluxo.setOcorrencia(lResumo.getOcorrencia());	
		lFluxo.setOccurrence(lResumo.getOccurrence());
		if(lResumo.getJsonPlaca() != null){
			FluxoPainelUtils.processarMensagemPlaca(lFluxo, lResumo.getJsonPlaca(), null);
		}
		if(lResumo.getJsonCpf() != null){
			processarMensagemCPF(lFluxo, lResumo.getJsonCpf());
		}
		if(lResumo.getJsonPeso() != null){
			FluxoPainelUtils.processarMensagemPeso(lFluxo, lResumo.getJsonPeso(), null);
		}
		String lMsgError = FluxoPainelUtils.processaMensagemErro(lResumo.getErro(), lResumo.getEstado(), lResumo.getUserIdCre());
		lFluxo.preparaMensagemDV(lMsgError, lResumo.getEstado());
		return lFluxo;
	}

	public void processarMensagemCPF(FluxoPainelDTO prPainel, String mensagem) {
		Biometria lBio = FluxoPainelUtils.getInstanceBio(mensagem);
		if (lBio != null) {
			prPainel.setCpf(lBio.getUniqueId());
			OrganizacaoOperacional lMotorista = aSpecification.findByOOIdPerfilOO(lBio.getUniqueId(), null);
			prPainel.setMsgCpf(lMotorista != null ? lMotorista.getNome() : "");
		}
	}

	private class Comparador implements Comparator<FluxoPainelDTO>{
		@Override
		public int compare(FluxoPainelDTO o1, FluxoPainelDTO o2) {			
			return o2.getOccurrence().compareTo(o1.getOccurrence());
		}
	}

}
