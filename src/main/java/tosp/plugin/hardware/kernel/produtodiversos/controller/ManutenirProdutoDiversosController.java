package tosp.plugin.hardware.kernel.produtodiversos.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.plugin.hardware.kernel.produtodiversos.activity.ManutenirProdutoDiversosServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirProdutoDiversos", produces = CoConstant.PRODUCES)
public class ManutenirProdutoDiversosController extends CoMaintainController<ManutenirProdutoDiversosServiceActivity> {

    public ManutenirProdutoDiversosController() {
        super(ManutenirProdutoDiversosServiceActivity.class);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }

    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON) {
        return super.insert(prJSON);
    }

    @RequestMapping(value = "/alterar", method = RequestMethod.POST)
    public String alterar(@RequestBody String prJSON) {
        return super.update(prJSON);
    }
    
    @RequestMapping(value = "/deletar", method = RequestMethod.POST)
    public String deletar(@RequestBody String prJSON) {
        return super.delete(prJSON);
    }
}
