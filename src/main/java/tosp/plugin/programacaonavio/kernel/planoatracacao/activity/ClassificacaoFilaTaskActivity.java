package tosp.plugin.programacaonavio.kernel.planoatracacao.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoSpecification;

public class ClassificacaoFilaTaskActivity extends CoTaskActivity{

	private PlanoAtracacaoSpecification aPlanoAtracacaoSpecification = null;
	private List<?> aResultList; 

	public ClassificacaoFilaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aPlanoAtracacaoSpecification = new PlanoAtracacaoSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean semantic() {
  		aResultList = aPlanoAtracacaoSpecification.findFilas(null);		
		return !withError();
	}
	
	public void Do() {		   
		action(aTransactionName);
	}
	
	@Override
	public String getResult() {	    			
		return (withError()) ? super.getResult() : CoJSON.toJSONFast(this.aResultList);			
	}
		
}