package tosp.plugin.programacaonavio.kernel.pedidoatracacao.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDAcaoArquivo;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.PedidoAtracacaoServiceActivity;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.TratarProntidaoItemTaskActivity.KDProntidao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado;

@RestController
@RequestMapping(value = "/ManutenirPedidoAtracacao", produces = CoConstant.PRODUCES)
public class ManutenirPedidoAtracacaoController extends CoMaintainController<PedidoAtracacaoServiceActivity> {

    // region padrao
    public ManutenirPedidoAtracacaoController() {
        super(PedidoAtracacaoServiceActivity.class);
    }

    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        return super.insert(prJSON);
    }

    @RequestMapping(value = "/alterar", method = RequestMethod.POST)
    public String alterar(@RequestBody String prJSON) {
        return super.update(prJSON);
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public String delete(@RequestBody String prJSON) {
        return super.delete(prJSON);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }

    @RequestMapping(value = "/buscarEstados", method = RequestMethod.GET)
    public String listarEstadosPedidoAtracacao() {
        return CoEnumUtil.toJSON(KDEstado.class, getCulture());
    }

    @RequestMapping(value = "/buscarSituacao", method = RequestMethod.GET)
    public String listarSituacaoPedidoAtracacao() {
        return CoEnumUtil.toJSON(PedidoAtracacao.KDSituacao.class, getCulture());
    }
    // endregion

    // region Cancelar Pedido Atracacao
    @RequestMapping(value = "/cancelarPedido", method = RequestMethod.POST)
    public String cancelarPedido(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoCancelarPedidoAtracacao(lCoQueryObject);
    }
    // endregion

    // region Item Pedido Atracacao
    @RequestMapping(value = "/incluirItemPedido", method = RequestMethod.POST)
    public String incluirItemPedido(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        String resultado = lPedidoServiceActivity.DoItemPedidoAtracacao(lCoQueryObject, KDPersistence.kdInsert);
        return resultado;
    }

    @RequestMapping(value = "/alterarItemPedido", method = RequestMethod.POST)
    public String alterarItemPedido(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoServiceActivity.DoItemPedidoAtracacao(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/deletarItemPedido", method = RequestMethod.POST)
    public String deletarItemPedido(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoServiceActivity.DoItemPedidoAtracacao(lCoQueryObject, KDPersistence.kdDelete);
    }

    @RequestMapping(value = "/filtrarItemPedido", method = RequestMethod.POST)
    public String filtrarItemPedido(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoServiceActivity.DoItemPedidoAtracacao(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/filtrarClientesMatrizes", method = RequestMethod.POST)
    public String filtrarClientesMatrizes(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoServiceActivity.DoFindClientesMatrizes(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/informarProntidaoDoc", method = RequestMethod.POST)
    public String informarProntidaoDocumental(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lObject = new CoQueryObjectDynamic();
    	lObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoServiceActivity.DoInformarProntidao(lObject, KDProntidao.kdDocumental);
    }
    
    @RequestMapping(value = "/informarProntidaoOper", method = RequestMethod.POST)
    public String informarProntidaoOperacional(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lObject = new CoQueryObjectDynamic();
    	lObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoServiceActivity.DoInformarProntidao(lObject, KDProntidao.kdOperacional);
    }

    // endregion

    // region Tarifario do Pedido de Atracacao

    @RequestMapping(value = "/filtrarTarifario", method = RequestMethod.POST)
    public String filtrarTarifario(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lService = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lService.DoTarifario(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/alterarTarifario", method = RequestMethod.POST)
    public String alterarTarifario(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTarifario(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/gerarTarifario", method = RequestMethod.POST)
    public String gerarTarifario(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoGerarTarifario(lCoQueryObjectDynamic);
    }

    // endregion

    // region Bloqueio Pedido Atracacao
    @RequestMapping(value = "/bloquearPedidoAtracacao", method = RequestMethod.POST)
    public String bloquearPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoBloqueioPedidoAtracacao(lCoQueryObject, KDPersistence.kdInsert);
    }

    @RequestMapping(value = "/desbloquearPedidoAtracacao", method = RequestMethod.POST)
    public String desbloquearPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoBloqueioPedidoAtracacao(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/filtrarBloqueioPedidoAtracacao", method = RequestMethod.POST)
    public String filtrarBloqueioPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoBloqueioPedidoAtracacao(lCoQueryObjectDynamic);
    }

    // endregion

    @RequestMapping(value = "/filtrarClientesDoPedido", method = RequestMethod.POST)
    public String filtrarClientesDoPedido(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoService = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoService.DoFindClientePedido(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/filtrarOOFromPedidoByTarifa", method = RequestMethod.POST)
    public String filtrarOODoPedido(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoService = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoService.DoFindOOFromPedidoByTarifa(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/filtrarMarcasNCMGranel", method = RequestMethod.POST)
    public String filtrarMarcasNCMGranel(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lPedidoService = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lPedidoService.DoFindMarcasNCMPedidoAtracacao(lCoQueryObjectDynamic);
    }

    // region Arquivo Pedido Atracação

    @RequestMapping(value = "/uploadArquivoPedidoAtracacao", method = RequestMethod.POST)
    public String cadastroArquivoPedidoAtracacao(@RequestParam("file") MultipartFile prArquivo, @RequestParam("prJSON") String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lTaksActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        String resultado = lTaksActivity.processarArquivo(prArquivo, KDAcaoArquivo.KdUpload, lCoQueryObject);
        return resultado;
    }

    @RequestMapping(value = "/downloadArquivoPedidoAtracacao", method = RequestMethod.POST)
    public void downloadArquivoPedidoAtracacao(@RequestBody String prJSON) {

        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lTaskServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        lTaskServiceActivity.processarArquivo(null, KDAcaoArquivo.KdDownload, lCoQueryObject);
    }

    @RequestMapping(value = "/deletarArquivoPedidoAtracacao", method = RequestMethod.POST)
    public String deletarArquivoPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lTaskServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lTaskServiceActivity.DoArquivoPedidoAtracacao(lCoQueryObject, KDPersistence.kdDelete);
    }
    
    @RequestMapping(value = "/alterarArquivoPedidoAtracacao", method = RequestMethod.POST)
    public String alterarArquivoPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lTaskServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lTaskServiceActivity.DoArquivoPedidoAtracacao(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/filtrarArquivoPedidoAtracacao", method = RequestMethod.POST)
    public String filtrarArquivoPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lTaskServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lTaskServiceActivity.DoArquivoPedidoAtracacao(lCoQueryObjectDynamic);
    }
    // endregion

    // region Historico Pedido Atracacao

    @RequestMapping(value = "/filtrarHistoricoPedidoAtracacao", method = RequestMethod.POST)
    public String filtrarHistoricoPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PedidoAtracacaoServiceActivity lManutenirPedidoAtracacaoServiceActivity = new PedidoAtracacaoServiceActivity(getCoContextExecution());
        return lManutenirPedidoAtracacaoServiceActivity.DoHistoricoPedidoAtracacao(lCoQueryObjectDynamic);
    }

    // endregion
   
}
