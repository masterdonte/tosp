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
@RequestMapping(value = "/ManutenirIPMGranelSolido", produces = CoConstant.PRODUCES)
public class ManutenirIPMGranelSolidoController extends CoMaintainController<PlanoMovimentacaoServiceActivity> {

    public ManutenirIPMGranelSolidoController() {
        super(PlanoMovimentacaoServiceActivity.class);
    }

    // =====================INCLUIR IPM GRANEL SOLIDO SÓLIDO==================================================
    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPMGranelSolido(lCoQueryObject, KDPersistence.kdInsert);
    }

    // =====================DELETAR IPM GRANEL SOLIDO SÓLIDO==================================================
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public String deletar(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPMGranelSolido(lCoQueryObject, KDPersistence.kdDelete);
    }

    // =====================ALTERAR IPM GRANEL SOLIDO SÓLIDO==================================================
    @RequestMapping(value = "/alterar", method = RequestMethod.POST)
    public String alterar(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPMGranelSolido(lCoQueryObject, KDPersistence.kdUpdate);
    }

    // =====================ALTERAR IPM GRANEL SOLIDO SÓLIDO==================================================

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lManutenirPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(
                getCoContextExecution());

        return lManutenirPlanoMovimentacaoServiceActivity.doIPMGranelSolido(lCoQueryObjectDynamic);
    }

}
