package tosp.product.alm.management.exbillemap.segregated.asm.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.segregated.asm.activity.BillEmapServiceActivity;

@RestController
@RequestMapping(value = "/BillEmap", produces = CoConstant.PRODUCES)
public class BillEmapController extends CoController {

	@RequestMapping(value = "/billingContainer", method = RequestMethod.POST)
	public String billingContainer(@RequestBody String prJSON) {	       
		CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
    	lCQOD.fromJSON(prJSON);
    	BillEmapServiceActivity lService = new BillEmapServiceActivity(getCoContextExecution());
		return lService.tratarFaturamento(lCQOD, ConstantBILLEmap.EV_FATURAMENTO_CONTAINER);
	}
	
	@RequestMapping(value = "/billingDiversos", method = RequestMethod.POST)
	public String billingDiversos(@RequestBody String prJSON) {	       
		CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
    	lCQOD.fromJSON(prJSON);
    	BillEmapServiceActivity lService = new BillEmapServiceActivity(getCoContextExecution());
		return lService.tratarFaturamento(lCQOD, ConstantBILLEmap.EV_FATURAMENTO_DIVERSOS);
	}
}

