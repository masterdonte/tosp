package tosp.plugin.comun.generic.empresa.controller;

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
import tosp.plugin.comun.generic.empresa.activity.ManutenirEmpresaServiceActivity;
import tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo;

@RestController
@RequestMapping(value = "/ManutenirEmpresaEmap", produces = CoConstant.PRODUCES)
public class ManutenirEmpresaEmapController extends CoMaintainController<ManutenirEmpresaServiceActivity> {

    public ManutenirEmpresaEmapController() {
        super(ManutenirEmpresaServiceActivity.class);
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
        return super.delete(prJSON);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        return super.filter(prJSON);
    }

    @RequestMapping(value = "/buscarTiposEmpresa", method = RequestMethod.GET)
    public String buscarTiposEmpresa() {
        return CoEnumUtil.toJSON(KDTipo.class, getCulture());
    }

    @RequestMapping(value = "/incluirEmpresaObjeto", method = RequestMethod.POST)
    public String incluirEmpresaObjeto(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ManutenirEmpresaServiceActivity service = new ManutenirEmpresaServiceActivity(getCoContextExecution());
        return service.doEmpresaObjeto(lCoQueryObject, KDPersistence.kdInsert);
        // return service.getResult(); diff
    }

    @RequestMapping(value = "/alterarEmpresaObjeto", method = RequestMethod.POST)
    public String alterarEmpresaObjeto(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ManutenirEmpresaServiceActivity service = new ManutenirEmpresaServiceActivity(getCoContextExecution());
        return service.doEmpresaObjeto(lCoQueryObject, KDPersistence.kdUpdate);
        // return service.getResult();
    }

    @RequestMapping(value = "/deleteEmpresaObjeto", method = RequestMethod.POST)
    public String deleteEmpresaObjeto(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ManutenirEmpresaServiceActivity service = new ManutenirEmpresaServiceActivity(getCoContextExecution());
        return service.doEmpresaObjeto(lCoQueryObject, KDPersistence.kdDelete);
        // return service.getResult();
    }

    @RequestMapping(value = "/filtrarEmpresaObjeto", method = RequestMethod.POST)
    public String filtrarEmpresaObjeto(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ManutenirEmpresaServiceActivity service = new ManutenirEmpresaServiceActivity(getCoContextExecution());
        return service.doEmpresaObjeto(lCoQueryObjectDynamic);
    }

}
