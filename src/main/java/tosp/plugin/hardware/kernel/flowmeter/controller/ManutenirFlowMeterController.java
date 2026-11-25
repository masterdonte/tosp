package tosp.plugin.hardware.kernel.flowmeter.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.flowmeter.activity.ManutenirFlowMeterServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirFlowMeterControl", produces = CoConstant.PRODUCES)
public class ManutenirFlowMeterController extends CoMaintainController<ManutenirFlowMeterServiceActivity> {

    public ManutenirFlowMeterController() {
        super(ManutenirFlowMeterServiceActivity.class);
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
    	ManutenirFlowMeterServiceActivity lService = new ManutenirFlowMeterServiceActivity(getCoContextExecution());
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		return lService.DoExcluirDadosFlowMeter(lCoQueryObject);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }

    @RequestMapping(value = "/filterDispositivos", method = RequestMethod.POST)
    public String filtrarDispositivos(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ManutenirFlowMeterServiceActivity lService = new ManutenirFlowMeterServiceActivity(getCoContextExecution());
        return lService.DoFindDevices(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/totalViagem", method = RequestMethod.POST)
    public String totalViagemMecanoviario(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ManutenirFlowMeterServiceActivity lService = new ManutenirFlowMeterServiceActivity(getCoContextExecution());
        return lService.DoTotalMecanoviario(lCoQueryObjectDynamic);
    }  
}
