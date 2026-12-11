package tosp.plugin.comun.generic.vistoriaemap.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.vistoriaemap.activity.VistoriaEmapServiceActivity;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap.KDEstado;

@RestController
@RequestMapping(value = "/ManutenirVistoriaEmap", produces = CoConstant.PRODUCES)
public class VistoriaEmapController extends CoMaintainController<VistoriaEmapServiceActivity> {

    public VistoriaEmapController() {
        super(VistoriaEmapServiceActivity.class);
    }

    @RequestMapping(value = "/incluir", method = RequestMethod.POST)
    public String incluir(@RequestBody String prJSON, HttpServletRequest request) {
        getCoContextExecution().put("IPUSUARIO", request.getRemoteAddr());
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

    @RequestMapping(value = "/buscarEstadosVistoria", method = RequestMethod.GET)
    public String buscarEstado() {
        return CoEnumUtil.toJSON(KDEstado.class, getCulture());
    }

    @RequestMapping(value = "/buscarItens", method = RequestMethod.POST)
    public String itens(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        VistoriaEmapServiceActivity lservice = new VistoriaEmapServiceActivity(getCoContextExecution());
        return lservice.DoItensVistoria(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/ativarInativarItem", method = RequestMethod.POST)
    public String validarVistoriaItem(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        VistoriaEmapServiceActivity lServiceActivity = new VistoriaEmapServiceActivity(getCoContextExecution());
        return lServiceActivity.DoAtivarDesativarItem(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/ativarInativarTodosItens", method = RequestMethod.POST)
    public String ativarInativarTodosItensDaVistoria(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        VistoriaEmapServiceActivity lServiceActivity = new VistoriaEmapServiceActivity(getCoContextExecution());
        return lServiceActivity.DoAtivarInativarTodosItens(lCoQueryObject);
    }

}