package tosp.plugin.hardware.kernel.relatorios.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.relatorios.model.RelatorioCargaGeralSpecification;

public class RelatorioCargaGeralTaskActivity extends CoTaskActivity {

	private RelatorioCargaGeralSpecification aRelatorioCargaGeralSpecification = null;
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private List<?> aResultList; 

	public RelatorioCargaGeralTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aRelatorioCargaGeralSpecification = new RelatorioCargaGeralSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean semantic() {
  		aResultList = aRelatorioCargaGeralSpecification.findByFilter(aCoQueryObjectDynamic);		
		return !withError();
	}
	
	public void Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCoQueryObjectDynamic = prCoQueryObjectDynamic;		   
		action(aTransactionName);
	}
	
	@Override
	public String getResult() {	    	
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = CoJSON.toJSON(this.aResultList);
		}
		return lResult;			
	}
}
