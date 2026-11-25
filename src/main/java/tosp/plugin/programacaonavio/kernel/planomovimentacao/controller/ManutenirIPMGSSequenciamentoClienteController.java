package tosp.plugin.programacaonavio.kernel.planomovimentacao.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.activity.PlanoMovimentacaoServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirIPMGSSequenciamentoCliente", produces = CoConstant.PRODUCES)
public class ManutenirIPMGSSequenciamentoClienteController extends CoMaintainController<PlanoMovimentacaoServiceActivity> {

    public ManutenirIPMGSSequenciamentoClienteController() {
        super(PlanoMovimentacaoServiceActivity.class);
    }

    public ManutenirIPMGSSequenciamentoClienteController(Class<PlanoMovimentacaoServiceActivity> prMaintainServiceActivityClass) {
        super(prMaintainServiceActivityClass);
    }

    // =====================INCLUIR IPMGS SEQUENCIAMENTO CLIENTE==================================================

    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPGMSSequenciamentoCliente(lCoQueryObject, KDPersistence.kdInsert);
    }

    // =====================DELETAR IPMGS SEQUENCIAMENTO CLIENTE==================================================

    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public String delete(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPGMSSequenciamentoCliente(lCoQueryObject, KDPersistence.kdDelete);
    }

    // =====================ALTERAR IPMGS SEQUENCIAMENTO CLIENTE==================================================

    @RequestMapping(value = "/alterar", method = RequestMethod.POST)
    public String alterar(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPGMSSequenciamentoCliente(lCoQueryObject, KDPersistence.kdUpdate);
    }

    // =====================FILTRAR IPMGS SEQUENCIAMENTO CLIENTE==================================================

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPGMSSequenciamentoCliente(lCoQueryObjectDynamic);
    }

}
