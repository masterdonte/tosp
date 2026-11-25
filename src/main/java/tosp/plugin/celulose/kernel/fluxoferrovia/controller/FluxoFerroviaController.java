package tosp.plugin.celulose.kernel.fluxoferrovia.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.celulose.kernel.fluxoferrovia.activity.FluxoFerroviaServiceActivity;

@RestController
@RequestMapping(value="/FluxoFerroviaEmap", produces= CoConstant.PRODUCES)
public class FluxoFerroviaController extends CoController {

	@RequestMapping(value = "/processar", method = RequestMethod.POST)
	public String processar(@RequestBody String prJSON) {
		FluxoFerroviaServiceActivity lService = new FluxoFerroviaServiceActivity(getCoContextExecution());
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		return lService.Do(lCoQueryObject);
	}
	
	@RequestMapping(value = "/filtrarTransporte", method = RequestMethod.POST)
	public String filtrarTransporte(@RequestBody String prJSON) {
		FluxoFerroviaServiceActivity lService = new FluxoFerroviaServiceActivity(getCoContextExecution());
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		return lService.DoComposicaoTransporte(lCoQueryObjectDynamic);
	}

}