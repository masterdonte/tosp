package tosp.plugin.programacaonavio.generic.suporte.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;

public class SuporteNotaServiceActivity  extends CoServiceActivity {

    public SuporteNotaServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }
    
    public String doExecutarAcaoNota(CoQueryObject prCoQueryObject, KDAcaoSuporte prAcao) {
		AlterarNotaCobrancaTaskActivity lTaskActivity = new AlterarNotaCobrancaTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(prCoQueryObject, prAcao);
    	return lTaskActivity.getResult();
	}

}
