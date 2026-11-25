package tosp.plugin.comun.generic.checklistvistoria.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.checklistvistoria.activity.ChecklistVistoriaServiceActivity;
import tosp.plugin.comun.generic.checklistvistoria.model.enums.KDTipoVeiculo;
import tosp.plugin.comun.generic.parametrizacao.util.EmapUtil;

@RestController
@RequestMapping(value = "/ManutenirChecklistVistoria", produces = CoConstant.PRODUCES)
public class ChecklistVistoriaController extends CoMaintainController<ChecklistVistoriaServiceActivity> {

    public ChecklistVistoriaController() {
        super(ChecklistVistoriaServiceActivity.class);
    }

    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON, HttpServletRequest request) {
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
    
    @RequestMapping(value = "/buscarCheklists", method = RequestMethod.GET)
    public String buscarCheklists() {       
        ChecklistVistoriaServiceActivity lServiceActivity = new ChecklistVistoriaServiceActivity(getCoContextExecution());
        CoQueryObjectDynamic lCQODynamic = new CoQueryObjectDynamic();
        return lServiceActivity.Do(lCQODynamic);
    }
    
    @RequestMapping(value = "/buscarTipoVeiculo", method = RequestMethod.GET)
    public String buscarTipoVeiculo() {
        return EmapUtil.toJSON(KDTipoVeiculo.class);
    }
    
    @RequestMapping(value = "/incluirItemChecklist", method = RequestMethod.POST)
    public String incluirItemChecklist(@RequestBody String prJSON, HttpServletRequest request) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ChecklistVistoriaServiceActivity lServiceActivity = new ChecklistVistoriaServiceActivity(getCoContextExecution());
        return lServiceActivity.DoItemChecklist(lCoQueryObject, KDPersistence.kdInsert);
    }

    @RequestMapping(value = "/alterarItemChecklist", method = RequestMethod.POST)
    public String alterarItemChecklist(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ChecklistVistoriaServiceActivity lServiceActivity = new ChecklistVistoriaServiceActivity(getCoContextExecution());
        return lServiceActivity.DoItemChecklist(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/deletarItemChecklist", method = RequestMethod.POST)
    public String deleteItemChecklist(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ChecklistVistoriaServiceActivity lServiceActivity = new ChecklistVistoriaServiceActivity(getCoContextExecution());
        return lServiceActivity.DoItemChecklist(lCoQueryObject, KDPersistence.kdDelete);
    }

    @RequestMapping(value = "/filtrarItemChecklist", method = RequestMethod.POST)
    public String filtrarItemChecklist(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ChecklistVistoriaServiceActivity lServiceActivity = new ChecklistVistoriaServiceActivity(getCoContextExecution());
        return lServiceActivity.DoItemChecklist(lCoQueryObjectDynamic);
    }
    
}