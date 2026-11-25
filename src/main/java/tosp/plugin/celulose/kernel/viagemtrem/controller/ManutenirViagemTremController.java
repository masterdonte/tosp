package tosp.plugin.celulose.kernel.viagemtrem.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.celulose.kernel.viagemtrem.activity.ViagemTremServiceActivity;

@RestController
@RequestMapping(value="/ManutenirViagemTrem", produces= CoConstant.PRODUCES)
public class ManutenirViagemTremController extends CoController {
		
	@RequestMapping(value="/incluir", method = RequestMethod.POST)
	public String incluir(@RequestBody String prJSON) {
		ViagemTremServiceActivity lService = new ViagemTremServiceActivity(getCoContextExecution());
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		return lService.Do(lCoQueryObject, KDPersistence.kdInsert);		
	}
	
	@RequestMapping(value="/alterar", method = RequestMethod.POST)
	public String alterar(@RequestBody String prJSON) {
		ViagemTremServiceActivity lService = new ViagemTremServiceActivity(getCoContextExecution());
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		return lService.Do(lCoQueryObject, KDPersistence.kdUpdate);
	}
	
	@RequestMapping(value="/excluir", method = RequestMethod.POST)
	public String excluir(@RequestBody String prJSON) {
		ViagemTremServiceActivity lService = new ViagemTremServiceActivity(getCoContextExecution());
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		return lService.Do(lCoQueryObject, KDPersistence.kdDelete);
	}
	
    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
    	ViagemTremServiceActivity lService = new ViagemTremServiceActivity(getCoContextExecution());
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        return lService.Do(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/uploadComposicao", method = RequestMethod.POST)
    public String uploadComposicaoTransporte(@RequestParam("file") MultipartFile prArquivo, @RequestParam("prJSON") String prJSON) {
    	ViagemTremServiceActivity lService= new ViagemTremServiceActivity(getCoContextExecution());
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        return lService.DoProcessarArquivo(prArquivo, lCoQueryObject);      
    }
    
    @RequestMapping(value="/excluirTransporte", method = RequestMethod.POST)
	public String excluirComposicao(@RequestBody String prJSON) {
		ViagemTremServiceActivity lService = new ViagemTremServiceActivity(getCoContextExecution());
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		return lService.DoExcluirTransporte(lCoQueryObject);
	}
}
