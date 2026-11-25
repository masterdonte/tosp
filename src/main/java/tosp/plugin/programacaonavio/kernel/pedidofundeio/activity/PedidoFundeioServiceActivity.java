package tosp.plugin.programacaonavio.kernel.pedidofundeio.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class PedidoFundeioServiceActivity extends CoMaintainServiceActivity<ManutenirPedidoFundeioTaskActivity> {

    public PedidoFundeioServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirPedidoFundeioTaskActivity.class);
    }

    // region ServicoFundeio

    public String DoServicoFundeio(CoQueryObject lCoQueryObject, KDPersistence prKDPersistence) {
        ManutenirServicoFundeioTaskActivity lManutenirServicoFundeioTaskActivity = new ManutenirServicoFundeioTaskActivity(
                aCoContextExecution, aTransactionName);
        lManutenirServicoFundeioTaskActivity.Do(lCoQueryObject, prKDPersistence);
        return lManutenirServicoFundeioTaskActivity.getResult();
    }

    public String DoServicoFundeio(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        ManutenirServicoFundeioTaskActivity lManutenirServicoFundeioTaskActivity = new ManutenirServicoFundeioTaskActivity(
                aCoContextExecution, aTransactionName);
        lManutenirServicoFundeioTaskActivity.Do(lCoQueryObjectDynamic);
        return lManutenirServicoFundeioTaskActivity.getResult();
    }

    // endregion
}