package tosp.plugin.programacaonavio.kernel.reatracacaonavio.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class ReatracacaoNavioServiceActivity extends CoMaintainServiceActivity<ReatracacaoNavioTaskActivity> {

    public ReatracacaoNavioServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ReatracacaoNavioTaskActivity.class);
    }
    
    public String DoReaberturaJanela(CoQueryObjectDynamic lCoQueryObjectDynamic) {
    	ReaberturaJanelaTaskActivity lTask = new ReaberturaJanelaTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObjectDynamic);
        return lTask.getResult();
    }

    public String DoReaberturaJanela(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence) {
    	ReaberturaJanelaTaskActivity lTask = new ReaberturaJanelaTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObject, prKdPersistence);
        return lTask.getResult();
    }
    
}