package tosp.plugin.comun.generic.parametrizacao.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.activity.ClienteUsuarioEmapTaskActivity.KDAcao;

public class ConfigEmapServiceActivity extends CoServiceActivity {

	private String aResult = null;
	
    public ConfigEmapServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }

    public String DoPerfisDoUsuarioLogado() {
        PerfilUsuarioTaskActivity lTask = new PerfilUsuarioTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do();
        aResult = lTask.getResult();
        return aResult;
    }

    public String doRelatorio(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		GerarRelatorioTaskActivity lTask = new GerarRelatorioTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(lCoQueryObjectDynamic);
		aResult = lTask.getResult();
		return aResult;
	}

	public String doClienteUsuario(CoQueryObjectDynamic prCoQueryObjectDynamic, KDAcao prAcao) {
		ClienteUsuarioEmapTaskActivity lTaskActivity = new ClienteUsuarioEmapTaskActivity(aCoContextExecution, aTransactionName);
		lTaskActivity.Do(prCoQueryObjectDynamic, prAcao);
		aResult = lTaskActivity.getResult();
    	return aResult;
	}
    
    @Override
    public String getResult() {
        return aResult;
    }
}
