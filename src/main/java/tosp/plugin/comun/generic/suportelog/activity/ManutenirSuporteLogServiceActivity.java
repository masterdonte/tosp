package tosp.plugin.comun.generic.suportelog.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;

public class ManutenirSuporteLogServiceActivity extends CoMaintainServiceActivity<ManutenirSuporteLogTaskActivity> {

	public ManutenirSuporteLogServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirSuporteLogTaskActivity.class);
	}

}
