package tosp.plugin.hardware.kernel.fluxos.activity;

import java.util.Arrays;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;
import tosp.plugin.hardware.kernel.fluxos.utils.TemplateTos;
import tosp.product.alm.management.age.kernel.transportebuffer.activity.EntradaSaidaTransporteBufferTaskActivity;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBufferDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;

public class FluxoPrcTaskActivity extends CoTaskActivity {

	private EntradaSaidaTransporteBufferTaskActivity aEntradaSaidaTransporteBufferTaskActivity;
	private ManutenirFluxoPainelTaskActivity aManutenirFluxoPainelTaskActivity;
	private OrganizacaoOperacionalSpecification aOOSpecification;
	private CoSettingSpecification aCosettingSpec;
	private FluxoPainelDTO aFluxoPainelDTO;
	private CoSetting aCosetting;

	public FluxoPrcTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aEntradaSaidaTransporteBufferTaskActivity = new EntradaSaidaTransporteBufferTaskActivity(prCoContextExecution, CoConstant.TRANSACTION_INTERNAL);
		aManutenirFluxoPainelTaskActivity = new ManutenirFluxoPainelTaskActivity(prCoContextExecution, ConstantEmap.TRANSACTION);
		aOOSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
		aCosettingSpec = new CoSettingSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if(aFluxoPainelDTO == null)
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		return !withError();
	}
	
	protected void validarDados() {
		if(!FluxoPainelUtils.isPlacaValida(aFluxoPainelDTO.getPlaca()))
			this.aCoMessageList.add(aCoLocalization.getMessage("erroPlacaIndefinida", KDType.kdError));
		if(!FluxoPainelUtils.isCpfValido(aFluxoPainelDTO.getCpf()))
			this.aCoMessageList.add(aCoLocalization.getMessage("erroCPFInvalido", KDType.kdError));
		if(!withError()) {
			OrganizacaoOperacional lMotorista = aOOSpecification.findByOOIdPerfilOO(aFluxoPainelDTO.getCpf(), kdPerfilOO.MOTORISTA);
			if(lMotorista == null)
				this.aCoMessageList.add(aCoLocalization.getMessage("msgMotoristaNaoEncontrado", KDType.kdError));
			else {
				aFluxoPainelDTO.setMsgCpf(lMotorista.getNome());
				aFluxoPainelDTO.setCondutorId(lMotorista.getId());
			}
		}
	}
	
	@Override
	protected boolean semantic() {
		validarDados();
		
		if(!withError())
			tratarFluxoBuffer();
		else {
			aFluxoPainelDTO.setMensagem(this.aCoMessageList.getstMessage("\n"), 2);
			this.aCoMessageList.clear();
		}
		
		salvarFluxoPainel();
		return super.semantic();
	}

	private void tratarFluxoBuffer() {
		CoQueryObject lCoQueryObject = new CoQueryObject();// Da pra utilizar o add tambem
		TransporteBufferDTO lTransBuffer = new TransporteBufferDTO();
		lTransBuffer.setCondutorId(aFluxoPainelDTO.getCondutorId());
		lTransBuffer.setPlaca(aFluxoPainelDTO.getPlaca());
		lTransBuffer.setTipoES(KDTipoES.values()[aFluxoPainelDTO.getTipoES()]);
	    lCoQueryObject.fromJSON(lTransBuffer.toJSON());
	  
		aFluxoPainelDTO.setMensagem(ConstantEmap.MSG_SUCCESS_MAN, 1);
		if (!aEntradaSaidaTransporteBufferTaskActivity.doTratarFluxo(lCoQueryObject)){
			aFluxoPainelDTO.setMensagem(aEntradaSaidaTransporteBufferTaskActivity.aCoMessageList.getstMessage("\n"), 2);
		}
	}
	
	private void salvarFluxoPainel() {
		if (!aManutenirFluxoPainelTaskActivity.Do(aFluxoPainelDTO, KDPersistence.kdInsert)) {
			this.aCoMessageList.addList(aManutenirFluxoPainelTaskActivity.aCoMessageList);			
		}
	}

	public void Do(FluxoPainelDTO prFluxoPainelDTO) {
		this.aFluxoPainelDTO = prFluxoPainelDTO;
		action(aTransactionName);
	}
	
	public void DoAcionarCancela(FluxoPainelDTO prFluxoPainelDTO) {
		aFluxoPainelDTO = prFluxoPainelDTO;
		aFluxoPainelDTO.setPlaca("");
		aFluxoPainelDTO.setStatus(1);
		doMessagesHardwares();
	}
	
	@Override
	public String getResult(){
		if (this.aCoMessageList.withError() ) {
			aFluxoPainelDTO.setMensagem(this.aCoMessageList.getstMessage("\n"), 2);
        }
		return CoJSON.toJSON(Arrays.asList(aFluxoPainelDTO));
	}

	@Override
	protected void afterTask() {		
		doMessagesHardwares();
	}
	
	private void doMessagesHardwares() {
		String lUrlPlaca = aCosettingSpec.findByModuleKey("PROGNAV", ConstantEmap.URL_DEFAULT_PLATE).getValue();
		
		if (!aFluxoPainelDTO.getCodigoPmv().isEmpty()) {
			TemplateTos lTemplatePmv = new TemplateTos(aFluxoPainelDTO.getCodigoPmv(), aFluxoPainelDTO.getPlaca(), aFluxoPainelDTO.getPlaca(), aFluxoPainelDTO.getStatus(), lUrlPlaca);
			aCosetting = aCosettingSpec.findByModuleKey("PROGNAV", ConstantEmap.URL_MENSAGEM_PMV);
			FluxoPainelUtils.notificarPost(aCosetting.getValue(), lTemplatePmv.toJson());	
		}
		
		if(aFluxoPainelDTO.getStatus() == 1 && !aFluxoPainelDTO.getCodigoCan().isEmpty()) {
			TemplateTos lTemplateCanc = new TemplateTos(aFluxoPainelDTO.getCodigoCan(), aFluxoPainelDTO.getPlaca(), aFluxoPainelDTO.getMensagem(), aFluxoPainelDTO.getStatus(), lUrlPlaca);
			aCosetting = aCosettingSpec.findByModuleKey("PROGNAV", ConstantEmap.URL_MENSAGEM_CANC);
			FluxoPainelUtils.notificarPost(aCosetting.getValue(), lTemplateCanc.toJson());
		}
	}

}
