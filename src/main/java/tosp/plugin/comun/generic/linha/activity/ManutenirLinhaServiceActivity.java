package tosp.plugin.comun.generic.linha.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;

public class ManutenirLinhaServiceActivity extends CoMaintainServiceActivity<ManutenirLinhaTaskActivity> {

	public ManutenirLinhaServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirLinhaTaskActivity.class);		
	}

}
