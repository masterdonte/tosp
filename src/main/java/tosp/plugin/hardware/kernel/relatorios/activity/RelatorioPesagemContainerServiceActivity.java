package tosp.plugin.hardware.kernel.relatorios.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class RelatorioPesagemContainerServiceActivity extends CoServiceActivity {
	
	public RelatorioPesagemContainerServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
    	RelatorioPesagemContainerTaskActivity lTask = new RelatorioPesagemContainerTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    } 
}
