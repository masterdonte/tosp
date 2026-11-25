package tosp.plugin.comun.generic.fluxo.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;


public class FluxoManutencaoServiceActivity extends CoMaintainServiceActivity<FluxoManutencaoTaskActivity> {

	public FluxoManutencaoServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, FluxoManutencaoTaskActivity.class);
	}   
}
