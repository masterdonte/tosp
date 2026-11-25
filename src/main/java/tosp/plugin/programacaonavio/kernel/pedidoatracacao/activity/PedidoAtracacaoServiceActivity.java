package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDAcaoArquivo;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.PedidoAtracacaoQueryActivity.KDQuery;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.TratarProntidaoItemTaskActivity.KDProntidao;

public class PedidoAtracacaoServiceActivity extends CoMaintainServiceActivity<ManutenirPedidoAtracacaoTaskActivity> {

    public PedidoAtracacaoServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirPedidoAtracacaoTaskActivity.class);
    }

    public String DoCancelarPedidoAtracacao(CoQueryObject lCoQueryObject) {
        CancelarPedidoAtracacaoTaskActivity lTask = new CancelarPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObject);
        return lTask.getResultWithEntity();
    }

    public String DoItemPedidoAtracacao(CoQueryObject lCoQueryObject, KDPersistence prKDPersistence) {
        ManutenirItemPedidoAtracacaoTaskActivity lTaskActivity = new ManutenirItemPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTaskActivity.Do(lCoQueryObject, prKDPersistence);
        return lTaskActivity.getResult();
    }

    public String DoItemPedidoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        ManutenirItemPedidoAtracacaoTaskActivity lTaskActivity = new ManutenirItemPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTaskActivity.Do(lCoQueryObjectDynamic);
        return lTaskActivity.getResult();
    }
    
    public String DoFindClientesMatrizes(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        PedidoAtracacaoQueryActivity lQueryActivity = new PedidoAtracacaoQueryActivity(aCoContextExecution, aTransactionName);
        lQueryActivity.Do(prCoQueryObjectDynamic, KDQuery.findClientesMatrizes);
        return lQueryActivity.getResult();
    }
    
    public String DoInformarProntidao(CoQueryObjectDynamic prCoQueryObjectDynamic, KDProntidao prKdProntidao) {
    	TratarProntidaoItemTaskActivity lTaskActivity = new TratarProntidaoItemTaskActivity(aCoContextExecution, aTransactionName);
    	lTaskActivity.Do(prCoQueryObjectDynamic, prKdProntidao);
        return lTaskActivity.getResult();
    }
    
    public String DoTarifario(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        ManutenirTarifaPedidoAtracacaoTaskActivity lTask = new ManutenirTarifaPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    }

    public String DoTarifario(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence) {
        ManutenirTarifaPedidoAtracacaoTaskActivity lTask = new ManutenirTarifaPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObject, prKdPersistence);
        return lTask.getResult();
    }

    public String DoGerarTarifario(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        GerarValidarTarifarioTaskActivity lTask = new GerarValidarTarifarioTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prCoQueryObjectDynamic);
        return lTask.getResult();
    }
    // endregion
    
    // region Bloqueio
    public String DoBloqueioPedidoAtracacao(CoQueryObject lCoQueryObject, KDPersistence prKDPersistence) {
        ManutenirBloqueioPedidoAtracacaoTaskActivity lTask = new ManutenirBloqueioPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObject, prKDPersistence);
        return lTask.getResult();
    }

    public String DoBloqueioPedidoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        ManutenirBloqueioPedidoAtracacaoTaskActivity lTask = new ManutenirBloqueioPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObjectDynamic);
        return lTask.getResult();
    }
    // endregion

    // region ClientesDoPedido

    public String DoFindClientePedido(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        PedidoAtracacaoQueryActivity lQueryActivity = new PedidoAtracacaoQueryActivity(aCoContextExecution, aTransactionName);
        lQueryActivity.Do(lCoQueryObjectDynamic, KDQuery.findClienteAndOperadorFromPedido);
        return lQueryActivity.getResult();
    }

    public String DoFindOOFromPedidoByTarifa(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        PedidoAtracacaoQueryActivity lQueryActivity = new PedidoAtracacaoQueryActivity(aCoContextExecution, aTransactionName);
        lQueryActivity.Do(lCoQueryObjectDynamic, KDQuery.findOOFromPedidoByTarifa);
        return lQueryActivity.getResult();
    }

    public String DoFindMarcasNCMPedidoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        PedidoAtracacaoQueryActivity lQueryActivity = new PedidoAtracacaoQueryActivity(aCoContextExecution, aTransactionName);
        lQueryActivity.Do(lCoQueryObjectDynamic, KDQuery.findMarcasNCMsDoGranel);
        return lQueryActivity.getResult();
    }
    // endregion

    // region ArquivoPedidoAtracacao
    public String DoArquivoPedidoAtracacao(CoQueryObject lCoQueryObject, KDPersistence prKDPersistence) {
        ManutenirArquivoPedidoAtracacaoTaskActivity lTaskActivity = new ManutenirArquivoPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTaskActivity.Do(lCoQueryObject, prKDPersistence);
        return lTaskActivity.getResult();
    }

    public String DoArquivoPedidoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        ManutenirArquivoPedidoAtracacaoTaskActivity lTaskActivity = new ManutenirArquivoPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTaskActivity.Do(lCoQueryObjectDynamic);
        return lTaskActivity.getResult();
    }

    public String processarArquivo(MultipartFile arquivo, KDAcaoArquivo prAcao, CoQueryObject ICoQueryObject) {
        GravarArquivoPedidoTaskActivity lTask = new GravarArquivoPedidoTaskActivity(aCoContextExecution, CoConstant.COTRANSACTIONMANAGER);
        lTask.aCoMessageList.clear();
        lTask.Do(arquivo, prAcao, ICoQueryObject);
        this.aCoMessageList.addAll(lTask.aCoMessageList);
        return lTask.getResult();
    }
    // endregion

	public String DoHistoricoPedidoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		ManutenirHistoricoPedidoAtracacaoTaskActivity lTaskActivity = new ManutenirHistoricoPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTaskActivity.Do(lCoQueryObjectDynamic);
        return lTaskActivity.getResult();
	}
}