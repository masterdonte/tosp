package tosp.plugin.comun.generic.checklistvistoria.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class ChecklistVistoriaServiceActivity extends CoMaintainServiceActivity<ChecklistVistoriaTaskActivity> {

	public ChecklistVistoriaServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ChecklistVistoriaTaskActivity.class);
	}

	public String DoItemChecklist(CoQueryObject prCoQueryObject, KDPersistence prKDPersistence) {
		ItemChecklistVistoriaTaskActivity lTaskActivity = new ItemChecklistVistoriaTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(prCoQueryObject, prKDPersistence);
		return lTaskActivity.getResult();
	}

	public String DoItemChecklist(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		ItemChecklistVistoriaTaskActivity lTaskActivity = new ItemChecklistVistoriaTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(lCoQueryObjectDynamic);
		return lTaskActivity.getResult();
	}

}
