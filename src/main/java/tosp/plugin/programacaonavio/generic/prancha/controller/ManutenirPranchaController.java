package tosp.plugin.programacaonavio.generic.prancha.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.generic.prancha.activity.PranchaServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirPrancha", produces = CoConstant.PRODUCES)
public class ManutenirPranchaController extends CoMaintainController<PranchaServiceActivity> {

    public ManutenirPranchaController() {
        super(PranchaServiceActivity.class);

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

    @RequestMapping(value = "/incluirPranchaFluxoGrupo", method = RequestMethod.POST)
    public String incluirPranchaFluxoGrupo(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PranchaServiceActivity lPranchaServiceActivity = new PranchaServiceActivity(getCoContextExecution());
        return lPranchaServiceActivity.doPranchaFluxoGrupo(lCoQueryObject, KDPersistence.kdInsert);

    }

    @RequestMapping(value = "/deletarPranchaFluxoGrupo", method = RequestMethod.POST)
    public String deletarPranchaFluxoGrupo(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PranchaServiceActivity lPranchaServiceActivity = new PranchaServiceActivity(getCoContextExecution());
        return lPranchaServiceActivity.doPranchaFluxoGrupo(lCoQueryObject, KDPersistence.kdDelete);

    }

    @RequestMapping(value = "/filtrarPranchaFluxoGrupo", method = RequestMethod.POST)
    public String filtrarPranchaGrupoFluxo(@RequestBody String prJSON) {

        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);

        PranchaServiceActivity lPranchaServiceActivity = new PranchaServiceActivity(getCoContextExecution());
        String stringRetorno = lPranchaServiceActivity.doPranchaFluxoGrupo(lCoQueryObjectDynamic);

        return stringRetorno;

    }

}
