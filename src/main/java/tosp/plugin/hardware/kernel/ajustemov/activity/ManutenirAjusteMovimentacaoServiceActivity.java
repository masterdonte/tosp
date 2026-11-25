package tosp.plugin.hardware.kernel.ajustemov.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.ajustemov.activity.ExecutarAjusteMovimentacaoTaskActivity.KDAcao;
import tosp.plugin.hardware.kernel.ajustemov.model.MotivoAjusteMovDTO;

public class ManutenirAjusteMovimentacaoServiceActivity extends CoMaintainServiceActivity<ManutenirAjusteMovimentacaoTaskActivity> {

    public ManutenirAjusteMovimentacaoServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirAjusteMovimentacaoTaskActivity.class);
    }

    public String DoExecutar(CoQueryObject prCoQueryObject, KDAcao prAcao) {
        ExecutarAjusteMovimentacaoTaskActivity lTask = new ExecutarAjusteMovimentacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObject, prAcao);
        return lTask.getResult();
    }
    
    public List<MotivoAjusteMovDTO> DoFindMotivos() {
		FluxoMercadoriaAjusteMovQueryActivity lQueryActivity = new FluxoMercadoriaAjusteMovQueryActivity(aCoContextExecution, aTransactionName);
		return lQueryActivity.DoMotivos();
	}
    
    public String DoFindFluxoMercadoria(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		FluxoMercadoriaAjusteMovQueryActivity lQueryActivity = new FluxoMercadoriaAjusteMovQueryActivity(aCoContextExecution, aTransactionName);
		lQueryActivity.Do(lCoQueryObjectDynamic);
		return lQueryActivity.getResult();
	}	
}
