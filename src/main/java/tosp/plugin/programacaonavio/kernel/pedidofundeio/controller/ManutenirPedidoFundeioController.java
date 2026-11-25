package tosp.plugin.programacaonavio.kernel.pedidofundeio.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.activity.PedidoFundeioServiceActivity;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeio.KDAreaFundeio;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeio.KDTipo;

@RestController
@RequestMapping(value = "/ManutenirPedidoFundeio", produces = CoConstant.PRODUCES)
public class ManutenirPedidoFundeioController extends CoMaintainController<PedidoFundeioServiceActivity> {

    // region padrao
    public ManutenirPedidoFundeioController() {
        super(PedidoFundeioServiceActivity.class);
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

    // endregion

    // region Servico Fundeio

    @RequestMapping(value = "/incluirServicoFundeio", method = RequestMethod.POST)
    public String incluirServicoFundeio(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PedidoFundeioServiceActivity lManutenirPedidoFundeioServiceActivity = new PedidoFundeioServiceActivity(getCoContextExecution());
        String resultado = lManutenirPedidoFundeioServiceActivity.DoServicoFundeio(lCoQueryObject, KDPersistence.kdInsert);
        return resultado;
    }

    @RequestMapping(value = "/alterarServicoFundeio", method = RequestMethod.POST)
    public String alterarServicoFundeio(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);

        PedidoFundeioServiceActivity lManutenirPedidoFundeioServiceActivity = new PedidoFundeioServiceActivity(getCoContextExecution());
        return lManutenirPedidoFundeioServiceActivity.DoServicoFundeio(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/deletarServicoFundeio", method = RequestMethod.POST)
    public String deletarServicoFundeio(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);

        PedidoFundeioServiceActivity lManutenirPedidoFundeioServiceActivity = new PedidoFundeioServiceActivity(getCoContextExecution());
        return lManutenirPedidoFundeioServiceActivity.DoServicoFundeio(lCoQueryObject, KDPersistence.kdDelete);
    }

    @RequestMapping(value = "/filtrarServicoFundeio", method = RequestMethod.POST)
    public String filtrarServicoFundeio(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);

        PedidoFundeioServiceActivity lManutenirPedidoFundeioServiceActivity = new PedidoFundeioServiceActivity(getCoContextExecution());
        return lManutenirPedidoFundeioServiceActivity.DoServicoFundeio(lCoQueryObjectDynamic);
    }

    // endregion

    @RequestMapping(value = "/buscarAreasFundeio", method = RequestMethod.GET)
    public String buscarAreasFundeio() {
        return CoEnumUtil.toJSON(KDAreaFundeio.class, getCulture());
    }

    @RequestMapping(value = "/buscarTiposServicoFundeio", method = RequestMethod.GET)
    public String buscarTiposServicoFundeio() {
        return CoEnumUtil.toJSON(KDTipo.class, getCulture());
    }

}
