package tosp.plugin.comun.generic.vistoriaemap.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class VistoriaEmapServiceActivity extends CoMaintainServiceActivity<VistoriaEmapTaskActivity> {

    public VistoriaEmapServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, VistoriaEmapTaskActivity.class);
    }

    public String DoItensVistoria(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        VistoriaItemTaskActivity lTask = new VistoriaItemTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    }

	public String DoAtivarDesativarItem(CoQueryObject prCoQueryObject, KDPersistence prKDPersistence) {
		VistoriaItemTaskActivity lTask = new VistoriaItemTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObject, prKDPersistence);
        return lTask.getResult();
	}

	public String DoAtivarInativarTodosItens(CoQueryObject prCoQueryObject) {
		InAtivarItensDaVistoriaTaskActivity lTask = new InAtivarItensDaVistoriaTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObject);
        return lTask.getResult();
	}

}
