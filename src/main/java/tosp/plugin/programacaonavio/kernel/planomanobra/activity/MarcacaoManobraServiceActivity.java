package tosp.plugin.programacaonavio.kernel.planomanobra.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.ManutenirPedidoAtracacaoTaskActivity;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.KDAcaoManobra;

public class MarcacaoManobraServiceActivity extends CoMaintainServiceActivity<ManutenirMarcacaoManobraTaskActivity> {

    public MarcacaoManobraServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirMarcacaoManobraTaskActivity.class);
    }

    public String doRebocadorManobra(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence) {
        ManutenirRebocadorManobraTaskActivity lRebocadorManobraTaskActivity = new ManutenirRebocadorManobraTaskActivity(aCoContextExecution,
                aTransactionName);
        lRebocadorManobraTaskActivity.Do(prCoQueryObject, prKdPersistence);
        return lRebocadorManobraTaskActivity.getResult();
    }

    public String doRebocadorManobra(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        ManutenirRebocadorManobraTaskActivity lRebocadorManobraTaskActivity = new ManutenirRebocadorManobraTaskActivity(aCoContextExecution,
                aTransactionName);
        lRebocadorManobraTaskActivity.Do(prCoQueryObjectDynamic);
        return lRebocadorManobraTaskActivity.getResult();
    }

    public String DoFindPedidoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        ManutenirPedidoAtracacaoTaskActivity lTask = new ManutenirPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObjectDynamic);
        return lTask.getResult();
    }

    public String DoTratarMarcacaoManobra(CoQueryObject lCoQueryObject, KDAcaoManobra prKDAcaoManobra) {
        TratarMarcacaoManobraTaskActivity lTask = new TratarMarcacaoManobraTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObject, prKDAcaoManobra);
        return lTask.getResult();
    }
    
    public String DoFindCabecos(CoQueryObjectDynamic lCoQueryObjectDynamic) {
    	ManutenirCabecosTaskActivity lTask = new ManutenirCabecosTaskActivity(aCoContextExecution, aTransactionName);
    	lTask.Do(lCoQueryObjectDynamic);
        return lTask.getResult();
    }
    
    public String DoGetTiposCancelamento() {
		TipoCancelamentoTaskActivity lTask = new TipoCancelamentoTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do();
		return lTask.getResult();
	}

}
