package tosp.plugin.programacaonavio.generic.suporte.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;

public class SuporteCoplaServiceActivity extends CoServiceActivity {

	public SuporteCoplaServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
	
	public String doEfetuarAcao(CoQueryObject prCoQueryObject, KDAcaoSuporte prKdAcaoGetin) {
		SuporteCoplaTaskActivity lCoplaTaskActivity = new SuporteCoplaTaskActivity(aCoContextExecution, aTransactionName);
		lCoplaTaskActivity.Do(prCoQueryObject, prKdAcaoGetin);
		return lCoplaTaskActivity.getResult();
	}
	
}
