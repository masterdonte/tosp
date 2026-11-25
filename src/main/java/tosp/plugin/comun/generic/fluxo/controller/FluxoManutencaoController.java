package tosp.plugin.comun.generic.fluxo.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.plugin.comun.generic.fluxo.activity.FluxoManutencaoServiceActivity;

@RestController
@RequestMapping(value = "/FluxoManutencao", produces = CoConstant.PRODUCES)
public class FluxoManutencaoController extends CoMaintainController<FluxoManutencaoServiceActivity> {

    public FluxoManutencaoController() {
        super(FluxoManutencaoServiceActivity.class);
    }

    // region main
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

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }
    
 // endregion

}