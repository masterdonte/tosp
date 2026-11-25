package tosp.plugin.hardware.kernel.fluxos.activity;

import org.apache.commons.lang3.StringUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;
import tosp.plugin.hardware.kernel.fluxos.utils.TemplateTos;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;
import tosp.product.alm.nucleus.generic.colaboradores.visitante.activity.DesAutorizarVisitanteTaskActivity;
import tosp.product.alm.nucleus.generic.colaboradores.visitante.activity.TratarFluxoVisitanteTaskActivity;
import tosp.product.alm.nucleus.generic.colaboradores.visitante.model.VisitanteMovimento;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte.KDClasse;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.Veiculo;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.base.activity.TratarFluxoTransporteTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.base.activity.TratarFluxoRodoviarioProcessActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.carga.activity.TratarFluxoRodoviarioCargaProcessActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.carga.activity.TratarFluxoRodoviarioCargaTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.carga.model.ExFluxoRodoviarioCargaDTO;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.container.activity.TratarFluxoRodoviarioContainerProcessActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.container.activity.TratarFluxoRodoviarioContainerTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.container.model.ExFluxoRodoviarioContainerDTO;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.granel.activity.TratarFluxoRodoviarioGranelTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxorodoviario.granel.model.ExFluxoRodoviarioGranelDTO;

public class FluxoPanTaskActivity extends CoTaskActivity {

	private ManutenirFluxoPainelTaskActivity aManutenirFluxoPainelTaskActivity;
	private ConsultaPainelSpecification aSpecification;
	private CoSettingSpecification aCosettingSpec;
	private FluxoPainelDTO aFluxoPainelDTO;
	private CoSetting aCosetting;
	private Veiculo aVeiculo;

	public FluxoPanTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aManutenirFluxoPainelTaskActivity = new ManutenirFluxoPainelTaskActivity(prCoContextExecution, prTransactionName);
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
		aCosettingSpec = new CoSettingSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if(aFluxoPainelDTO == null)
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		return !withError(); 
	}

	private void validarDados() {
		if(!FluxoPainelUtils.isPlacaValida(aFluxoPainelDTO.getPlaca()))
			this.aCoMessageList.add(aCoLocalization.getMessage("erroPlacaIndefinida", KDType.kdError));

		if(!FluxoPainelUtils.isCpfValido(aFluxoPainelDTO.getCpf()))
			this.aCoMessageList.add(aCoLocalization.getMessage("erroCPFInvalido", KDType.kdError));

		if(withError()) return;

		aVeiculo = aSpecification.findVeiculoByPlaca(aFluxoPainelDTO.getPlaca());
		if(aVeiculo == null){
			this.aCoMessageList.add(aCoLocalization.getMessage("ErroTransporteNaoEncontrado", KDType.kdError));
		}else {
			kdPerfilOO lPerfil = aVeiculo.getClasse().equals(KDClasse.kdCarga)? kdPerfilOO.MOTORISTA : kdPerfilOO.VISITANTE;
			OrganizacaoOperacional lMotorista = aSpecification.findByOOIdPerfilOO(aFluxoPainelDTO.getCpf(), lPerfil);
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
			tratarFluxoPan();
		else {
			aFluxoPainelDTO.setMensagem(this.aCoMessageList.getstMessage("\n"), 2);
			this.aCoMessageList.clear();
		}

		salvarFluxoPainel();
		return super.semantic();
	}

	private void tratarFluxoPan(){
		aFluxoPainelDTO.setMensagem(ConstantEmap.MSG_SUCCESS_MAN, 1);
		if(!aVeiculo.getClasse().equals(KDClasse.kdCarga))
			tratarFluxoVisitante();
		else {
			if(aVeiculo.getClasseCarga().equals(KDClasseCarga.kdGranel)){
				tratarFluxoGranel();
			}else if(aVeiculo.getClasseCarga().equals(KDClasseCarga.kdCarga)){
				tratarFluxoCarga();	
			}else{
				tratarFluxoContainer();
			}
		}
	}

	private void salvarFluxoPainel(){
		if (!aManutenirFluxoPainelTaskActivity.Do(aFluxoPainelDTO, KDPersistence.kdInsert)) {
			this.aCoMessageList.addList(aManutenirFluxoPainelTaskActivity.aCoMessageList);			
		}
	}

	private void tratarFluxoGranel(){
		TratarFluxoTransporteTaskActivity lTask = new TratarFluxoRodoviarioGranelTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.add(getFluxoGranelDTO());
		if (!lTask.Do(lCoQueryObject)){
			aFluxoPainelDTO.setMensagem(getTempMessage(lTask.aCoMessageList), 2);
		}
	}

	private void tratarFluxoCarga(){
		TratarFluxoTransporteTaskActivity lTaskActivity = new TratarFluxoRodoviarioCargaTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);
		
		TratarFluxoRodoviarioProcessActivity lProcessActivity = new TratarFluxoRodoviarioCargaProcessActivity(aCoContextExecution, aTransactionName);;
		
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.add(getFluxoCargaDTO());

		if (!lProcessActivity.Do(lCoQueryObject, lTaskActivity)){
			aFluxoPainelDTO.setMensagem(getTempMessage(lProcessActivity.aCoMessageList), 2);
		}
	}

	private void tratarFluxoContainer() {		
		TratarFluxoTransporteTaskActivity lTaskActivity = new TratarFluxoRodoviarioContainerTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);			
		TratarFluxoRodoviarioProcessActivity lProcessActivity = new TratarFluxoRodoviarioContainerProcessActivity(aCoContextExecution, aTransactionName);;
		
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.add(getFluxoContainerDTO(1, aFluxoPainelDTO.getContainer1()));
		
		if(StringUtils.isNotBlank(aFluxoPainelDTO.getContainer2()))
			lCoQueryObject.add(getFluxoContainerDTO(2, aFluxoPainelDTO.getContainer2()));
			
		if (!lProcessActivity.Do(lCoQueryObject, lTaskActivity))
			aFluxoPainelDTO.setMensagem(lProcessActivity.aCoMessageList.getstMessage("\n"), 2);
	}

	private void tratarFluxoVisitante() {
		VisitanteMovimento lVisitanteMovimento = new VisitanteMovimento();
		lVisitanteMovimento.setMotivo("Entrada via Gate.");
		lVisitanteMovimento.setPlaca(aFluxoPainelDTO.getPlaca());
		lVisitanteMovimento.setVisitanteId(aFluxoPainelDTO.getCondutorId());
		DesAutorizarVisitanteTaskActivity lDesAutorizarVisitanteTaskActivity = new DesAutorizarVisitanteTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_INTERNAL);
		if (!lDesAutorizarVisitanteTaskActivity.Do(lVisitanteMovimento)) {
			aFluxoPainelDTO.setMensagem(lDesAutorizarVisitanteTaskActivity.aCoMessageList.getstMessage("\n"), 2);
		}else {
			TratarFluxoVisitanteTaskActivity lTask = new TratarFluxoVisitanteTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);
			if (!lTask.Do(aFluxoPainelDTO.recuperarFluxoVisitante())){
				aFluxoPainelDTO.setMensagem(lTask.aCoMessageList.getstMessage("\n"), 2);
			}
		}
	}

	public void Do(FluxoPainelDTO prFluxoPainelDTO) {
		this.aFluxoPainelDTO = prFluxoPainelDTO;
		action(aTransactionName);
	}

	@Override
	public String getResult(){
		if (this.aCoMessageList.withError() )
			aFluxoPainelDTO.setMensagem(this.aCoMessageList.getstMessage("\n"), 2);
		return CoJSON.toJSON(aFluxoPainelDTO);
	}

	private ExFluxoRodoviarioGranelDTO getFluxoGranelDTO(){
		ExFluxoRodoviarioGranelDTO lFluxoGranel = new ExFluxoRodoviarioGranelDTO();
		lFluxoGranel.setClasseCarga(aVeiculo.getClasseCarga());
		lFluxoGranel.setDocumento(aFluxoPainelDTO.getCpf());
		lFluxoGranel.setFluxoId(aFluxoPainelDTO.getFluxoId());
		lFluxoGranel.setIdentificador(aFluxoPainelDTO.getPlaca());
		lFluxoGranel.setModal(aVeiculo.getModal());
		lFluxoGranel.setNome(aFluxoPainelDTO.getMsgCpf());
		lFluxoGranel.setNumber(1);
		lFluxoGranel.setOrigemCarga(0);
		lFluxoGranel.setTipoES(aFluxoPainelDTO.getTipoES());
		return lFluxoGranel;
	}

	private ExFluxoRodoviarioCargaDTO getFluxoCargaDTO(){
		ExFluxoRodoviarioCargaDTO lFluxoCarga = new ExFluxoRodoviarioCargaDTO();
		lFluxoCarga.setClasseCarga(aVeiculo.getClasseCarga());
		lFluxoCarga.setDocumento(aFluxoPainelDTO.getCpf());
		lFluxoCarga.setFluxoId(aFluxoPainelDTO.getFluxoId());
		lFluxoCarga.setIdentificador(aFluxoPainelDTO.getPlaca());
		lFluxoCarga.setModal(aVeiculo.getModal());
		lFluxoCarga.setNome(aFluxoPainelDTO.getMsgCpf());
		lFluxoCarga.setNumber(1);
		lFluxoCarga.setOrigemCarga(0);
		lFluxoCarga.setTipoES(aFluxoPainelDTO.getTipoES());
		return lFluxoCarga;
	}

	private ExFluxoRodoviarioContainerDTO getFluxoContainerDTO(int prNumber, String prNroContainer){
		ExFluxoRodoviarioContainerDTO lFluxoContainer = new ExFluxoRodoviarioContainerDTO();
		lFluxoContainer.setClasseCarga(aVeiculo.getClasseCarga());
		lFluxoContainer.setDocumento(aFluxoPainelDTO.getCpf());
		lFluxoContainer.setFluxoId(aFluxoPainelDTO.getFluxoId());
		lFluxoContainer.setIdentificador(aFluxoPainelDTO.getPlaca());
		lFluxoContainer.setModal(aVeiculo.getModal());
		lFluxoContainer.setNome(aFluxoPainelDTO.getMsgCpf());
		lFluxoContainer.setNroContainer(prNroContainer);
		lFluxoContainer.setNumber(prNumber);
		lFluxoContainer.setOrigemCarga(0);
		lFluxoContainer.setTipoES(aFluxoPainelDTO.getTipoES());
		return lFluxoContainer;
	}

	private String getTempMessage(CoMessageList prCoMessageList) {
		String lResult = "";
		String lSeparador = "";
		for(int i = 0 ; i < prCoMessageList.size() ; i++) {
			Object lObject = prCoMessageList.get(i);
			if(lObject instanceof CoMessage) {
				CoMessage lCoMessage = (CoMessage) lObject;
				if (StringUtils.isNotBlank(lCoMessage.astMessage))
					lResult += lSeparador + lCoMessage.astMessage;
				else
					lResult += lSeparador + lCoMessage.astOriginalMessage;

				lSeparador = "\n";
			}
		}
		return lResult;	
	}
	
	@Override
	protected void afterTask() {
		if(aFluxoPainelDTO.getCodigoOcr() != null && aFluxoPainelDTO.getCodigoOcr().equals("HOC0825")) return;// Não executar para saida copi
		
		String lUrlPlaca = aCosettingSpec.findByModuleKey("PROGNAV", ConstantEmap.URL_DEFAULT_PLATE).getValue();
		
		if (!aFluxoPainelDTO.getCodigoPmv().isEmpty()) {
			TemplateTos lTemplatePmv = new TemplateTos(aFluxoPainelDTO.getCodigoPmv(), aFluxoPainelDTO.getPlaca(), aFluxoPainelDTO.getPlaca(), aFluxoPainelDTO.getStatus(), lUrlPlaca);
			aCosetting = aCosettingSpec.findByModuleKey("PROGNAV", ConstantEmap.URL_MENSAGEM_PMV);
			FluxoPainelUtils.notificarPost(aCosetting.getValue(), lTemplatePmv.toJson());	
		}
		
		if(aFluxoPainelDTO.getStatus() == 1 && !aFluxoPainelDTO.getCodigoCan().isEmpty()) {
			TemplateTos lTemplateCan = new TemplateTos(aFluxoPainelDTO.getCodigoCan(), aFluxoPainelDTO.getPlaca(), aFluxoPainelDTO.getMensagem(), aFluxoPainelDTO.getStatus(), lUrlPlaca);
			aCosetting = aCosettingSpec.findByModuleKey("PROGNAV", ConstantEmap.URL_MENSAGEM_CANC);
			FluxoPainelUtils.notificarPost(aCosetting.getValue(), lTemplateCan.toJson());
		}
	}

}
