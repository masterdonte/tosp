package tosp.plugin.celulose.kernel.passagemnivel.activity;

import java.util.Date;

import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDEstado;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoResourceDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoSpecification;
import tosp.plugin.comun.segregated.asm.activity.EnviarEmailTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoSpecification;

public class ManutenirTremAutorizacaoAcessoTaskActivity extends
		CoMaintainTaskActivity<TremAutorizacaoAcesso, TremAutorizacaoAcessoDTO, TremAutorizacaoAcessoSpecification, CoResource, TremAutorizacaoAcessoResourceDTO> {

	private TremAutorizacaoAcesso aTremAcessoOld = null;
	private UsuarioSpecification aUsuarioSpecification = null;
	
	public ManutenirTremAutorizacaoAcessoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, TremAutorizacaoAcesso.class, TremAutorizacaoAcessoDTO.class,
				TremAutorizacaoAcessoSpecification.class, CoResource.class, TremAutorizacaoAcessoResourceDTO.class);
		aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			aEntity.setEstado(KDEstado.kdProposto);
			aEntity.setSolicitacao(new Date());
		}
		
		if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
			aTremAcessoOld = aSpecification.findById(aEntity.getId());
		}
		
		return super.prepareTask();
	}

	@Override
	protected boolean preConditional() {
		if(!super.preConditional()) return false;// Aqui o estado é válidado
		
//      Esse codigo impede que seja feito cadastro para datas retroativas.
//		if (isPersistence(KDPersistence.kdInsert)){
//			if (aEntity.getPrevisao().before(new Date())){
//				error("msgGenericDetail", "O campos previsão deve ser maior ou igual a data atual.");
//			}
//		}
		
		if (isPersistence(KDPersistence.kdUpdate) && aTremAcessoOld.isNotAllowedUpdate()){
			aCoMessageList.add(this.aCoLocalization.getMessage("InvalidStateEntity", KDType.kdError, ""));
		}

		return !withError();
	}

	@Override
	protected void afterTask() {
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			enviarNotificacao("TAAINS");
		}
		
		if (isPersistence(KDPersistence.kdUpdate) && aEntity.getEstado().equals(KDEstado.kdCancelado)) {
			enviarNotificacao("TAACAN");
		}
		
		if (isPersistence(KDPersistence.kdUpdate) && aTremAcessoOld.getEstado().equals(KDEstado.kdProposto)){
			if (aEntity.getEstado().equals(KDEstado.kdAprovado)) {
				enviarNotificacao("TAAAPR");
			}
			if (aEntity.getEstado().equals(KDEstado.kdReprovado)) {
				enviarNotificacao("TAAREP");
			}
		}
	}

	private void enviarNotificacao(String prCodigoEvento) {
		EnviarEmailTaskActivity lMailTask = new EnviarEmailTaskActivity(aCoContextExecution, aTransactionName);

		TremMovimentoSpecification aTremMovimentoSpecification = new TremMovimentoSpecification(aCoContextExecution, aTransactionName);
		TremMovimento lTremMovimento = aTremMovimentoSpecification.findById(aEntity.getTremMovimentoId());
		
		if(prCodigoEvento.equals("TAAREP") || prCodigoEvento.equals("TAACAN"))
			lMailTask.addParameterTemplate("motivo", aEntity.getMotivoEstado());
		
		lMailTask.addParameterTemplate("numeroSolicitacao", aEntity.getId().toString());
		lMailTask.addParameterTemplate("trem", lTremMovimento.getNomeTransporte());
		lMailTask.addParameterTemplate("solicitacao", CoDateUtils.toDateTimeString(aEntity.getSolicitacao(), getLocale()));
		lMailTask.addParameterTemplate("previsao", CoDateUtils.toDateTimeString(aEntity.getPrevisao(), getLocale()));
		lMailTask.addParameterTemplate("tipo", aCoLocalization.getMessage(aEntity.getTipo().name()).astMessage);
		lMailTask.addParameterTemplate("duracao", aEntity.getDuracao().toString());
		lMailTask.addParameterTemplate("estimativa", aEntity.getInterdicoes().toString());
		lMailTask.addParameterTemplate("situacao", aCoLocalization.getMessage(aEntity.getSituacaoVagao().name()).astMessage);
		lMailTask.addParameterTemplate("peso", aEntity.getPeso().toString());
		lMailTask.addParameterTemplate("observacao", (aEntity.getObservacao() != null && !aEntity.getObservacao().isEmpty()) ? aEntity.getObservacao(): "-");
		String lRecipients = getRecipients();
		if(lRecipients != null)
			lMailTask.addParameterTemplate("peEmails", lRecipients);
		lMailTask.Do(prCodigoEvento);	
	}
	
	private String getRecipients() {
		// os outros como vao em todos os email, foram adicionados nos proprios templates
		String lListlVli = "operacao.qpm.vli@vli-logistica.com.br,l-ccpcg@vale.com,ppc.cn@vli-logistica.com.br";
		String lListLsa = "ccpftl@ftlsa.com.br,estacaosaoluiz@tlsa.com.br";
		try {
			String lCliente = aUsuarioSpecification.findClienteById(aEntity.getCouseridcre());
			if(lCliente != null && lCliente.startsWith("VLI")) 
				return lListlVli;
			if(lCliente != null && lCliente.startsWith("FERROVIA TRANSNORDESTINA")) 
				return  lListLsa;
		}catch(Exception e) {
			aCoTrace.trace(e);
		}
		return null;
	}
	
}