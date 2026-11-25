package tosp.plugin.celulose.kernel.passagemnivel.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDEstado;

public class TremAutorizacaoAcessoServiceActivity
		extends CoMaintainServiceActivity<ManutenirTremAutorizacaoAcessoTaskActivity> {

	public TremAutorizacaoAcessoServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirTremAutorizacaoAcessoTaskActivity.class);
	}

	public String DoTratarAcessoTrem(CoQueryObject lCoQueryObject, KDEstado prEstado) {
		TratarAcessoTremTaskActivity lTask = new TratarAcessoTremTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(lCoQueryObject, prEstado);
		return lTask.getResult();
	}

	public String DoTremPassagemNivel(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		ManutenirTremPassagemNivelTaskActivity lTask = new ManutenirTremPassagemNivelTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(lCoQueryObjectDynamic);
		return lTask.getResult();
	}

	public String DoTremPassagemNivel(CoQueryObject lCoQueryObject, KDPersistence prKDPersistence) {
		ManutenirTremPassagemNivelTaskActivity lTask = new ManutenirTremPassagemNivelTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(lCoQueryObject, prKDPersistence);
		return lTask.getResult();
	}

}
