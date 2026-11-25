package tosp.plugin.hardware.kernel.relatorios.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoDAServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.activity.GerarRelatorioTaskActivity;

public class DASEmapRelatorioServiceActivity extends CoDAServiceActivity {

	//private String aResult;
	
	public DASEmapRelatorioServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
	
    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
     	GerarRelatorioTaskActivity lTask = new GerarRelatorioTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObjectDynamic);
		return lTask.getResult();
    }

}
