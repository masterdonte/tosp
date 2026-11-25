package tosp.plugin.celulose.kernel.etiquetaviagem.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.celulose.kernel.etiquetaviagem.activity.EtiquetaViagemServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirEtiquetaViagem", produces = CoConstant.PRODUCES)
public class ManutenirEtiquetaViagemController extends CoMaintainController<EtiquetaViagemServiceActivity> {

    public ManutenirEtiquetaViagemController() {
        super(EtiquetaViagemServiceActivity.class);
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

    @RequestMapping(value = "/processar", method = RequestMethod.POST)
    public String processar(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        EtiquetaViagemServiceActivity lServiceActivity = new EtiquetaViagemServiceActivity(getCoContextExecution());
        return lServiceActivity.DoProcessar(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }

    @RequestMapping(value = "/filtrarEtiquetaViagemEntrada", method = RequestMethod.POST)
    public String filtrarEtiquetaViagemEntrada(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        EtiquetaViagemServiceActivity lServiceActivity = new EtiquetaViagemServiceActivity(getCoContextExecution());
        return lServiceActivity.DoFiltrarEtiquetaViagemEntrada(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/processarEtiquetaViagemEntrada", method = RequestMethod.POST)
    public String processarEtiquetaViagemEntrada(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        EtiquetaViagemServiceActivity lServiceActivity = new EtiquetaViagemServiceActivity(getCoContextExecution());
        return lServiceActivity.DoProcessarEtiquetaViagemEntrada(lCoQueryObject, KDPersistence.kdInsert);
    }

    @RequestMapping(value = "/filtrarNotasFiscais", method = RequestMethod.POST)
    public String filtrarNotasFiscais(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        EtiquetaViagemServiceActivity lServiceActivity = new EtiquetaViagemServiceActivity(getCoContextExecution());
        return lServiceActivity.DoFiltrarNotasFiscais(lCoQueryObjectDynamic);
    }
}
