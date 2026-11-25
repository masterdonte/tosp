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
@RequestMapping(value = "/ManutenirIPMGSSequenciamento", produces = CoConstant.PRODUCES)
public class ManutenirIPMGSSequenciamentoController extends CoMaintainController<PlanoMovimentacaoServiceActivity> {

    public ManutenirIPMGSSequenciamentoController() {
        super(PlanoMovimentacaoServiceActivity.class);
    }

    public ManutenirIPMGSSequenciamentoController(Class<PlanoMovimentacaoServiceActivity> prMaintainServiceActivityClass) {
        super(prMaintainServiceActivityClass);

    }

    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.DoIPMGSSequenciamento(lCoQueryObject, KDPersistence.kdInsert);
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public String deletar(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.DoIPMGSSequenciamento(lCoQueryObject, KDPersistence.kdDelete);
    }

    @RequestMapping(value = "/alterar", method = RequestMethod.POST)
    public String alterar(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.DoIPMGSSequenciamento(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.DoIPMGSSequenciamento(lCoQueryObjectDynamic);
    }

}
