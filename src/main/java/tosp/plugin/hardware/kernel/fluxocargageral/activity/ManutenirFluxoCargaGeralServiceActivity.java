package tosp.plugin.hardware.kernel.fluxocargageral.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class ManutenirFluxoCargaGeralServiceActivity extends CoMaintainServiceActivity<ManutenirFluxoCargaGeralTaskActivity> {

	public ManutenirFluxoCargaGeralServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirFluxoCargaGeralTaskActivity.class);
	}

	public String DoProcessarNotas(CoQueryObject prCoQueryObject) {
		ProcessarNotasFluxoCargaTaskActivity lTask = new ProcessarNotasFluxoCargaTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObject);
		return lTask.getResult();
	}

	public String DoNotaFluxoCargaGeral(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		ManutenirNotaFluxoCargaGeralTaskActivity lTask = new ManutenirNotaFluxoCargaGeralTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObjectDynamic);
		return lTask.getResult();
	}
	
	public String DoNotasNaoProcessadas(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		NotasNaoProcessadasTaskActivity lTask = new NotasNaoProcessadasTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObjectDynamic);
		return lTask.getResult();
	}
	
}
