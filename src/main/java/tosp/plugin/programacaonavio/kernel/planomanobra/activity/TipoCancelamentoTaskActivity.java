package tosp.plugin.programacaonavio.kernel.planomanobra.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraSpecification;

public class TipoCancelamentoTaskActivity extends CoTaskActivity{
	
	private MarcacaoManobraSpecification aMarcacaoManobraSpecification = null;
	private List<?> aResultList;

	public TipoCancelamentoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aMarcacaoManobraSpecification = new MarcacaoManobraSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean semantic() {
		aResultList = aMarcacaoManobraSpecification.findTipoCancelamento(null);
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
