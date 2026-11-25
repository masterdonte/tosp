package tosp.plugin.comun.generic.piclub.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;


public class PIClubServiceActivity extends CoMaintainServiceActivity<PIClubTaskActivity> {

	public PIClubServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, PIClubTaskActivity.class);

	}   
}
