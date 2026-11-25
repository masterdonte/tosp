package tosp.plugin.comun.generic.autorizacaoemap.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class AutorizacaoEmapServiceActivity extends CoServiceActivity {

    public AutorizacaoEmapServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }

    public String Do(CoQueryObject prCoQueryObject) {
        AutorizacaoEmapTaskActivity lTask = new AutorizacaoEmapTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObject);
        return lTask.getResult();
    }


    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        ManutenirAutorizacaoEmapTaskActivity lTask = new ManutenirAutorizacaoEmapTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    }

}
