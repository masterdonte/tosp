package tosp.plugin.hardware.kernel.pesagemdiversos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class ManutenirPesagemDiversosServiceActivity extends CoMaintainServiceActivity<ManutenirPesagemDiversosTaskActivity> {

	public ManutenirPesagemDiversosServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirPesagemDiversosTaskActivity.class);
	}

	public String DoUltimaPesagem(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		UltimaPesagemTaskActivity lTask = new UltimaPesagemTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
	}
	
	public String DoCancelarPesagem(CoQueryObject prCoQueryObject) {
		CancelarPesagemDiversosTaskActivity lTask = new CancelarPesagemDiversosTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObject);
        return lTask.getResult();
	}
	
	public String DoResetarPesagem(CoQueryObject prCoQueryObject) {
		ResetPesagemCheiaDiversosTaskActivity lTask = new ResetPesagemCheiaDiversosTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObject);
        return lTask.getResult();
	}

}
