package tosp.plugin.hardware.kernel.pesagemdiversos.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.pesagemdiversos.activity.ManutenirPesagemDiversosServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirPesagemDiversos", produces = CoConstant.PRODUCES)
public class ManutenirPesagemDiversosController extends CoMaintainController<ManutenirPesagemDiversosServiceActivity> {

    public ManutenirPesagemDiversosController() {
        super(ManutenirPesagemDiversosServiceActivity.class);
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
    
    @RequestMapping(value = "/ultimaPesagem", method = RequestMethod.POST)
    public String ultimaPesagem(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ManutenirPesagemDiversosServiceActivity lService = new ManutenirPesagemDiversosServiceActivity(getCoContextExecution());
        return lService.DoUltimaPesagem(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/cancelar", method = RequestMethod.POST)
    public String cancelar(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
        ManutenirPesagemDiversosServiceActivity lService = new ManutenirPesagemDiversosServiceActivity(getCoContextExecution());
        return lService.DoCancelarPesagem(lCoQueryObject);
    }
    
    @RequestMapping(value = "/resetar", method = RequestMethod.POST)
    public String resetar(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
        ManutenirPesagemDiversosServiceActivity lService = new ManutenirPesagemDiversosServiceActivity(getCoContextExecution());
        return lService.DoResetarPesagem(lCoQueryObject);
    }
    
}
