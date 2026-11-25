package tosp.plugin.migracaojanela.kernel.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.migracaojanela.kernel.activity.MigracaoJanelaQueryActivity.KDQuery;
import tosp.plugin.migracaojanela.kernel.activity.MigracaoJanelaServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirMigracaoJanela", produces = CoConstant.PRODUCES)
public class ManutenirMigracaoJanelaController extends CoMaintainController<MigracaoJanelaServiceActivity> {

    public ManutenirMigracaoJanelaController() {
        super(MigracaoJanelaServiceActivity.class);
    }

    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        return super.insert(prJSON);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }
    
    @RequestMapping(value = "/listarVeiculosOJO", method = RequestMethod.POST)
    public String listarVeiculosOJO(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
    	lCQOD.fromJSON(prJSON);
        MigracaoJanelaServiceActivity lService = new MigracaoJanelaServiceActivity(getCoContextExecution());
        return lService.DoFindTransporteOperacaoJanela(lCQOD, KDQuery.findVeiculosJanela);
    }
    
    @RequestMapping(value = "/listarVeiculosOJD", method = RequestMethod.POST)
    public String listarVeiculosOperacaoJanelaDestino(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        MigracaoJanelaServiceActivity lService = new MigracaoJanelaServiceActivity(getCoContextExecution());
       return lService.DoMigracaoTransporte(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/incluirVeiculoOJD", method = RequestMethod.POST)
    public String incluirVeiculoOperacaoJanelaDestino(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MigracaoJanelaServiceActivity lService = new MigracaoJanelaServiceActivity(getCoContextExecution());
        return lService.DoMigracaoTransporte(lCoQueryObject, KDPersistence.kdInsert);
    }
    
}
