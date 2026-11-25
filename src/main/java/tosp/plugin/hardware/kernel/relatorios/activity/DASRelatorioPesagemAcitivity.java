package tosp.plugin.hardware.kernel.relatorios.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.coactivity.CoDAServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class DASRelatorioPesagemAcitivity extends CoDAServiceActivity{
	
	private String aResult;
	
	public DASRelatorioPesagemAcitivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
	
    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        RelatorioPesagemReportActivity lTask = new RelatorioPesagemReportActivity(aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);
        lTask.Do(prCoQueryObjectDynamic);
        this.aCoMessageList.addList(lTask.aCoMessageList);
        aResult = lTask.getResult();
        return aResult;
    }


}
