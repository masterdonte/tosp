package tosp.plugin.celulose.kernel.passagemnivel.activity;

import org.apache.commons.lang.StringUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoSpecification;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivel;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivelDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivelResourceDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivelSpecification;
import tosp.plugin.comun.segregated.asm.activity.EnviarEmailTaskActivity;

public class ManutenirTremPassagemNivelTaskActivity extends
		CoMaintainTaskActivity<TremPassagemNivel, TremPassagemNivelDTO, TremPassagemNivelSpecification, CoResource, TremPassagemNivelResourceDTO> {

	private TremAutorizacaoAcessoSpecification aTremAutorizacaoAcessoSpecification = null;

	public ManutenirTremPassagemNivelTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, TremPassagemNivel.class, TremPassagemNivelDTO.class,
				TremPassagemNivelSpecification.class, CoResource.class, TremPassagemNivelResourceDTO.class);
		aTremAutorizacaoAcessoSpecification = new TremAutorizacaoAcessoSpecification(prCoContextExecution,
				prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		if (!isPersistence(KDPersistence.kdSelect)) {
			validaOperacao();
		}
		return !withError();
	}
	
	@Override
	protected void afterTask() {
		if(isPersistence(KDPersistence.kdInsert) && aEntity.isIntervaloMaiorQue15Minutos())
			enviarNotificacao("TAAINT");
	}

	private void validaOperacao() {
		TremAutorizacaoAcesso lObject = aTremAutorizacaoAcessoSpecification
				.findById(aEntity.getTremAutorizacaoAcessoId());
		if (!lObject.isEmExecucao()) {
			if (!(lObject.isConcluido() && isPersistence(KDPersistence.kdUpdate))) { // validar
				error("msgGenericDetail", "O estado da solicitação não permite esta operação.");
			}
		}
		
		if (!withError() && !aEntity.getDataInicio().before(aEntity.getDataFim()))
			error("msgGenericDetail", "Data início deve ser menor que data fim.");

		if (!withError() && StringUtils.isBlank(aEntity.getObservacao()) && aEntity.isIntervaloMaiorQue15Minutos())
			error("msgGenericDetail", "Campo Observação é obrigatório para intervalos maiores que 15 minutos");

	}
	
	private void enviarNotificacao(String prCodigoEvento) {
		EnviarEmailTaskActivity lMailTask = new EnviarEmailTaskActivity(aCoContextExecution, aTransactionName);
		
		lMailTask.addParameterTemplate("numeroPassagem", aEntity.getId().toString());
		lMailTask.addParameterTemplate("numeroAutorizacao", aEntity.getTremAutorizacaoAcessoId().toString());
		lMailTask.addParameterTemplate("dataInicio", CoDateUtils.toDateTimeString(aEntity.getDataInicio(), getLocale()));
		lMailTask.addParameterTemplate("dataFim", CoDateUtils.toDateTimeString(aEntity.getDataFim(), getLocale()));
		lMailTask.addParameterTemplate("qtdVagoes", aEntity.getQtdVagoes().toString());
		lMailTask.addParameterTemplate("impacto", aCoLocalization.getMessage(aEntity.getImpacto().name()).astMessage);
		lMailTask.addParameterTemplate("qtdVeiculos", aEntity.getQtdVeiculos().toString());
		lMailTask.addParameterTemplate("condicaoLocomotiva", aEntity.getCondicaoLocomotiva().toString());
		lMailTask.addParameterTemplate("observacao", (aEntity.getObservacao() != null && !aEntity.getObservacao().isEmpty()) ? aEntity.getObservacao(): "-");

		lMailTask.Do(prCodigoEvento);	
	}

}
