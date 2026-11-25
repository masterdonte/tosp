package tosp.plugin.programacaonavio.generic.suporte.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.programacaonavio.generic.suporte.activity.SuporteNotaServiceActivity;

@RestController
@RequestMapping(value = "/SuporteNota", produces = CoConstant.PRODUCES)
public class SuporteNotaController extends CoController {
	
	@RequestMapping(value = "/gerarApontamento", method = RequestMethod.POST)
    public String gerarApontamentos(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
        SuporteNotaServiceActivity lServiceActivity = new SuporteNotaServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoNota(lCoQueryObject, KDAcaoSuporte.kdGerarApontamentos);
    }
    
    @RequestMapping(value = "/desfazerIntegracao", method = RequestMethod.POST)
    public String desfazerIntegracao(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
        SuporteNotaServiceActivity lServiceActivity = new SuporteNotaServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoNota(lCoQueryObject, KDAcaoSuporte.kdADesfazerIntegracao);
    }
    
    @RequestMapping(value = "/cancelarNota", method = RequestMethod.POST)
    public String cancelarNota(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
        SuporteNotaServiceActivity lServiceActivity = new SuporteNotaServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoNota(lCoQueryObject, KDAcaoSuporte.kdCancelarNota);
    }
    
    @RequestMapping(value = "/integrarNota", method = RequestMethod.POST)
    public String integrarNota(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
        SuporteNotaServiceActivity lServiceActivity = new SuporteNotaServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoNota(lCoQueryObject, KDAcaoSuporte.kdIntegrarNotaEspelho);
    }
    
    @RequestMapping(value = "/faturarContainer", method = RequestMethod.POST)
    public String faturarContainer(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
        SuporteNotaServiceActivity lServiceActivity = new SuporteNotaServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoNota(lCoQueryObject, KDAcaoSuporte.kdFaturarContainer);
    }
}