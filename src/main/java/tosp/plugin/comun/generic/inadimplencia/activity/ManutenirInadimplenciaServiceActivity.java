package tosp.plugin.comun.generic.inadimplencia.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;

public class ManutenirInadimplenciaServiceActivity extends CoMaintainServiceActivity<ManutenirInadimplenciaTaskActivity>{

	public ManutenirInadimplenciaServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirInadimplenciaTaskActivity.class);
	}

}
