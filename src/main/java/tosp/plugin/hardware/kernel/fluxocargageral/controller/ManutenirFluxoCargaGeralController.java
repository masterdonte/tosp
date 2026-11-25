package tosp.plugin.hardware.kernel.fluxocargageral.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.fluxocargageral.activity.ManutenirFluxoCargaGeralServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirFluxoCargaGeral", produces = CoConstant.PRODUCES)
public class ManutenirFluxoCargaGeralController extends CoMaintainController<ManutenirFluxoCargaGeralServiceActivity> {
    
    public ManutenirFluxoCargaGeralController() {
        super(ManutenirFluxoCargaGeralServiceActivity.class);
    }
    
    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }
    
    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        return super.insert(prJSON);
    }
        
    @RequestMapping(value = "/processar", method = RequestMethod.POST)
    public String processar(@RequestBody String prJSON) {
    	ManutenirFluxoCargaGeralServiceActivity lService = new ManutenirFluxoCargaGeralServiceActivity(getCoContextExecution());
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        return lService.DoProcessarNotas(lCoQueryObject);
    }
    
    @RequestMapping(value = "/filtrarNotasProcessadas", method = RequestMethod.POST)
    public String filtrarNotas(@RequestBody String prJSON) {
    	ManutenirFluxoCargaGeralServiceActivity lService = new ManutenirFluxoCargaGeralServiceActivity(getCoContextExecution());
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        return lService.DoNotaFluxoCargaGeral(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/filtrarNotasNaoProcessadas", method = RequestMethod.POST)
    public String filtrarNotasNaoProcessadas(@RequestBody String prJSON) {
    	ManutenirFluxoCargaGeralServiceActivity lService = new ManutenirFluxoCargaGeralServiceActivity(getCoContextExecution());
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        return lService.DoNotasNaoProcessadas(lCoQueryObjectDynamic);
    }
   
}

