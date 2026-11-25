package tosp.plugin.hardware.kernel.flowmeter.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.flowmeter.activity.FlowMeterQueryActivity.KDQuery;

public class ManutenirFlowMeterServiceActivity extends CoMaintainServiceActivity<ManutenirFlowMeterTaskActivity> {

	public ManutenirFlowMeterServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirFlowMeterTaskActivity.class);
	}

	public String DoFindDevices(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		FlowMeterQueryActivity lQueryActivity = new FlowMeterQueryActivity(aCoContextExecution, aTransactionName);
		lQueryActivity.Do(lCoQueryObjectDynamic, KDQuery.findDevicesByFLuxo);
		return lQueryActivity.getResult();
	}
	
	public String DoTotalMecanoviario(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		FlowMeterQueryActivity lQueryActivity = new FlowMeterQueryActivity(aCoContextExecution, aTransactionName);
		lQueryActivity.Do(lCoQueryObjectDynamic, KDQuery.totalMecanoviario);
		return lQueryActivity.getResult();
	}

	public String DoExcluirDadosFlowMeter(CoQueryObject prCoQueryObject) {
		ExclusaoFlowMeterTaskActivity lTaskActivity = new ExclusaoFlowMeterTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(prCoQueryObject);
		return lTaskActivity.getResult();
	}	

}
