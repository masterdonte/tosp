package tosp.plugin.comun.generic.suportelog.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.plugin.comun.generic.suportelog.activity.ManutenirSuporteLogServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirSuporteLog", produces = CoConstant.PRODUCES)
public class ManutenirSuporteLogController extends CoMaintainController<ManutenirSuporteLogServiceActivity> {

    public ManutenirSuporteLogController() {
        super(ManutenirSuporteLogServiceActivity.class);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }
    
    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        return super.insert(prJSON);
    }
}
