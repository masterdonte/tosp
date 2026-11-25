package tosp.plugin.migracaojanela.kernel.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.migracaojanela.kernel.activity.MigracaoJanelaQueryActivity.KDQuery;

public class MigracaoJanelaServiceActivity extends CoMaintainServiceActivity<ManutenirMigracaoJanelaTaskActivity> {

    public MigracaoJanelaServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirMigracaoJanelaTaskActivity.class);
    }

    public String DoFindTransporteOperacaoJanela(CoQueryObjectDynamic lCoQueryObjectDynamic, KDQuery prQuery ) {
    	MigracaoJanelaQueryActivity lQuery = new MigracaoJanelaQueryActivity(aCoContextExecution, aTransactionName);
    	lQuery.Do(lCoQueryObjectDynamic, prQuery);
        return lQuery.getResult();
    }

	public String DoMigracaoTransporte(CoQueryObject prCoQueryObject, KDPersistence kdPersistence) {
		ManutenirMigracaoJanelaTransporteTaskActivity lTask = new ManutenirMigracaoJanelaTransporteTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObject, kdPersistence);
		return lTask.getResult();
	}

	public String DoMigracaoTransporte(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		ManutenirMigracaoJanelaTransporteTaskActivity lTask = new ManutenirMigracaoJanelaTransporteTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObjectDynamic);
		return lTask.getResult();
	}
}
