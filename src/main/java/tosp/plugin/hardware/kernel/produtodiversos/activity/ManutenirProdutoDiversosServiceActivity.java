package tosp.plugin.hardware.kernel.produtodiversos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;

public class ManutenirProdutoDiversosServiceActivity extends CoMaintainServiceActivity<ManutenirProdutoDiversosTaskActivity> {
	
	public ManutenirProdutoDiversosServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirProdutoDiversosTaskActivity.class);
	}
  
}
