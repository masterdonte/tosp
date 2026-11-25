package tosp.plugin.celulose.kernel.etiquetaviagem.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.celulose.kernel.etiquetaviagem.activity.ManutenirEtiquetaViagemTaskActivity.KDAcao;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemDTO;

public class EtiquetaViagemServiceActivity extends CoMaintainServiceActivity<ManutenirEtiquetaViagemTaskActivity> {

    public EtiquetaViagemServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirEtiquetaViagemTaskActivity.class);
    }

    public String DoProcessar(CoQueryObject prCoQueryObject, KDPersistence kdPersistence) {
        ManutenirEtiquetaViagemTaskActivity lTask = new ManutenirEtiquetaViagemTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObject.fromType(EtiquetaViagemDTO.class).get(0), KDAcao.kdProcessar);
        return lTask.getResult();
    }

    public String DoProcessarEtiquetaViagemEntrada(CoQueryObject prCoQueryObject, KDPersistence kdPersistence) {
        ProcessarEtiquetaViagemEntradaTaskActivity lTask = new ProcessarEtiquetaViagemEntradaTaskActivity(aCoContextExecution,
                aTransactionName);
        lTask.Do(prCoQueryObject, kdPersistence);
        return lTask.getResult();
    }

    public String DoFiltrarEtiquetaViagemEntrada(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        ManutenirEtiquetaViagemEntradaTaskActivity lManutenirItemPedidoAtracacaoTaskActivity = new ManutenirEtiquetaViagemEntradaTaskActivity(
                aCoContextExecution, aTransactionName);
        lManutenirItemPedidoAtracacaoTaskActivity.Do(prCoQueryObjectDynamic);
        return lManutenirItemPedidoAtracacaoTaskActivity.getResult();
    }

    public String DoFiltrarNotasFiscais(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        ExNotaFiscalQueryActivity lQueryActivity = new ExNotaFiscalQueryActivity(aCoContextExecution, aTransactionName);
        lQueryActivity.Do(prCoQueryObjectDynamic);
        return lQueryActivity.getResult();
    }

}