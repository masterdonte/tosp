package tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import tosp.common.abm.kernel.mensagem.activity.TratadorEventoTaskActivity;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity.GerarAptFaturamentoDiversosTaskActivity;

public class TEBillFaturamentoDiversosTaskActivity extends TratadorEventoTaskActivity{

	private GerarAptFaturamentoDiversosTaskActivity aFaturarDiversosTaskActivity;
	private Logger aLoggerFatDiversos;

	public TEBillFaturamentoDiversosTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aFaturarDiversosTaskActivity = new GerarAptFaturamentoDiversosTaskActivity(prCoContextExecution, prTransactionName);
		aLoggerFatDiversos =  LogManager.getLogger("FaturamentoDiversosTask");
	}
	
	@Override
	protected boolean prepareTask() {
		aLoggerFatDiversos.info("Rodando o faturamento de diversos!");
		return super.prepareTask();
	}

	@Override
	protected boolean semantic() {
		aFaturarDiversosTaskActivity.Do(aMensagem);
		aCoMessageList.addAll(aFaturarDiversosTaskActivity.aCoMessageList);
		if(aCoMessageList.withError() || aCoMessageList.withWarning()) {
			aLoggerFatDiversos.info(aCoMessageList.getstMessage(";"));
		}
		return !aCoMessageList.withError();
	}
}