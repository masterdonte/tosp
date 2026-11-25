package tosp.plugin.hardware.kernel.relatorios.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class PesagemRelatorioServiceActivity extends CoServiceActivity {

    public PesagemRelatorioServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }

    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
    	RelatorioPesagemTaskActivity lTask = new RelatorioPesagemTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    }    
}
