package tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity;

import tosp.common.abm.kernel.mensagem.activity.TratadorEventoTaskActivity;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity.GerarAptFaturamentoContainerTaskActivity;

public class TEBillFaturamentoContainerTaskActivity extends TratadorEventoTaskActivity{

	private GerarAptFaturamentoContainerTaskActivity aFaturarContainerTaskActivity;

	public TEBillFaturamentoContainerTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aFaturarContainerTaskActivity = new GerarAptFaturamentoContainerTaskActivity(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean semantic() {
		aFaturarContainerTaskActivity.Do(aMensagem);
		aCoMessageList.addAll(aFaturarContainerTaskActivity.aCoMessageList);
		return !aCoMessageList.withError();
	}

}