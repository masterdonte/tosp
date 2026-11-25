package tosp.plugin.programacaonavio.generic.suporte.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.programacaonavio.generic.suporte.activity.SuporteBilheteServiceActivity;

@RestController
@RequestMapping(value = "/SuporteBilhete", produces = CoConstant.PRODUCES)
public class SuporteBilheteController extends CoController {
	
	@RequestMapping(value = "/buscarTicket", method = RequestMethod.POST)
    public String buscarTicket(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        SuporteBilheteServiceActivity lServiceActivity = new SuporteBilheteServiceActivity(getCoContextExecution());
        return lServiceActivity.doConsultaBilhete(lCoQueryObjectDynamic, KDAcaoSuporte.kdConsultaBilhete);
    }
    
    @RequestMapping(value = "/alterarTicket", method = RequestMethod.POST)
    public String alterarTicket(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
    	SuporteBilheteServiceActivity lServiceActivity = new SuporteBilheteServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoBilhete(lCoQueryObject, KDAcaoSuporte.kdAlterarPesagem);
    }
    
    @RequestMapping(value = "/excluirTicket", method = RequestMethod.POST)
    public String excluirTicket(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
    	SuporteBilheteServiceActivity lServiceActivity = new SuporteBilheteServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoBilhete(lCoQueryObject, KDAcaoSuporte.kdExcluirPesagem);
    }
    
    @RequestMapping(value = "/alterarProduto", method = RequestMethod.POST)
    public String alterarProduto(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
    	SuporteBilheteServiceActivity lServiceActivity = new SuporteBilheteServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoBilhete(lCoQueryObject, KDAcaoSuporte.kdAlterarProduto);
    }
    
    @RequestMapping(value = "/reabrirComposicao", method = RequestMethod.POST)
    public String reabrirComposicao(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        SuporteBilheteServiceActivity lServiceActivity = new SuporteBilheteServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoSuporte(lCoQueryObjectDynamic, KDAcaoSuporte.kdReabrirComposicao);
    }
    
    @RequestMapping(value = "/consultarAreaMotorista", method = RequestMethod.POST)
    public String consultarAreaMotorista(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        SuporteBilheteServiceActivity lServiceActivity = new SuporteBilheteServiceActivity(getCoContextExecution());
        return lServiceActivity.doExecutarAcaoSuporte(lCoQueryObjectDynamic, KDAcaoSuporte.kdConsultarMotorista);
    }
}