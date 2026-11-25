package tosp.plugin.celulose.kernel.fluxoferrovia.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class FluxoFerroviaServiceActivity extends CoServiceActivity {

    public FluxoFerroviaServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }

    public String Do(CoQueryObject prCoQueryObject) {
    	FluxoFerroviaTaskActivity lTask = new FluxoFerroviaTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObject);
        return lTask.getResult();
    }
    
    public String DoComposicaoTransporte(CoQueryObjectDynamic prCoQueryObjectDynamic) {
    	ExFluxoFerroviaTaskActivity lTask = new ExFluxoFerroviaTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    }

}
