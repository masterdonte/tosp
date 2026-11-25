package tosp.plugin.programacaonavio.generic.prancha.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class PranchaServiceActivity extends CoMaintainServiceActivity<ManutenirPranchaTaskActivity> {

    public PranchaServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirPranchaTaskActivity.class);
    }

    public String doPranchaFluxoGrupo(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence) {
        ManutenirPranchaFluxoGrupoTaskActivity lTaskActivity = new ManutenirPranchaFluxoGrupoTaskActivity(aCoContextExecution,
                aTransactionName);
        lTaskActivity.Do(prCoQueryObject, prKdPersistence);
        return lTaskActivity.getResult();
    }

    public String doPranchaFluxoGrupo(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        ManutenirPranchaFluxoGrupoTaskActivity lTaskActivity = new ManutenirPranchaFluxoGrupoTaskActivity(aCoContextExecution,
                aTransactionName);
        lTaskActivity.Do(prCoQueryObjectDynamic);
        return lTaskActivity.getResult();
    }

}
