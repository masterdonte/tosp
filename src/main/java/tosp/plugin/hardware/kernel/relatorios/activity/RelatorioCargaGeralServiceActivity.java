package tosp.plugin.hardware.kernel.relatorios.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class RelatorioCargaGeralServiceActivity extends CoServiceActivity {
	
	public RelatorioCargaGeralServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
	
    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
    	RelatorioCargaGeralTaskActivity lTask = new RelatorioCargaGeralTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    } 
}
