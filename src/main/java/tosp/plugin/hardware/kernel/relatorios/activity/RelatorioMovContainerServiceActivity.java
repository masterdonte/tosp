package tosp.plugin.hardware.kernel.relatorios.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class RelatorioMovContainerServiceActivity extends CoServiceActivity {
	
	public RelatorioMovContainerServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
    	RelatorioMovContainerTaskActivity lTask = new RelatorioMovContainerTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    } 
}
