package tosp.plugin.programacaonavio.generic.suporte.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;

public class SuporteBilheteServiceActivity extends CoServiceActivity {

    public SuporteBilheteServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }
    
    public String doConsultaBilhete(CoQueryObjectDynamic prCoQueryObjectDynamic, KDAcaoSuporte prAcao) {
		AlterarBilhetePesagemTaskActivity lTaskActivity = new AlterarBilhetePesagemTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(prCoQueryObjectDynamic, prAcao);
    	return lTaskActivity.getResult();
	}

	public String doExecutarAcaoBilhete(CoQueryObject prCoQueryObject, KDAcaoSuporte prAcao) {
		AlterarBilhetePesagemTaskActivity lTaskActivity = new AlterarBilhetePesagemTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(prCoQueryObject, prAcao);
    	return lTaskActivity.getResult();
	}
	
	public String doExecutarAcaoSuporte(CoQueryObjectDynamic prCoQueryObjectDynamic, KDAcaoSuporte prAcao) {
		GenericSuporteQueriesTaskActivity lTaskActivity = new GenericSuporteQueriesTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(prCoQueryObjectDynamic, prAcao);
    	return lTaskActivity.getResult();
	}

}
