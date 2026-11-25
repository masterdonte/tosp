package tosp.plugin.programacaonavio.kernel.reatracacaonavio.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.util.EmapUtil;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.activity.ReatracacaoNavioServiceActivity;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio.KDSituacao;

@RestController
@RequestMapping(value = "/ManutenirReatracacaoNavio", produces = CoConstant.PRODUCES)
public class ReatracacaoNavioController extends CoMaintainController<ReatracacaoNavioServiceActivity> {

    public ReatracacaoNavioController() {
        super(ReatracacaoNavioServiceActivity.class);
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
    
    @RequestMapping(value = "/filtrarReabertura", method = RequestMethod.POST)
    public String filtrarReabertura(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ReatracacaoNavioServiceActivity lServiceActivity = new ReatracacaoNavioServiceActivity(getCoContextExecution());
        return lServiceActivity.DoReaberturaJanela(lCoQueryObjectDynamic);
    }     
   
    @RequestMapping(value = "/incluirReabertura", method = RequestMethod.POST)
    public String incluirItemPedido(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ReatracacaoNavioServiceActivity lServiceActivity = new ReatracacaoNavioServiceActivity(getCoContextExecution());
        return lServiceActivity.DoReaberturaJanela(lCoQueryObject, KDPersistence.kdInsert);
    }
    
    @RequestMapping(value = "/buscarSituacoes", method = RequestMethod.GET)
    public String buscarSituacoes() {
        return EmapUtil.toJSON(KDSituacao.class);
    }

}
