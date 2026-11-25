package tosp.plugin.comun.generic.autorizacaoemap.controller;


import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.autorizacaoemap.activity.AutorizacaoEmapServiceActivity;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao.KDEstado;;

@RestController
@RequestMapping(value = "/AutorizacaoEmap", produces = CoConstant.PRODUCES)
public class AutorizacaoEmapController extends CoController {

    public AutorizacaoEmapController() {
        super();
    }
        
    @RequestMapping(value = "/buscarEstadosAutorizacao", method = RequestMethod.GET)
    public String buscarEstado() {
        return CoEnumUtil.toJSON(KDEstado.class, getCulture());
    }
    
    @RequestMapping(value = "/buscarEntradaSaida", method = RequestMethod.GET)
    public String buscarEntradaSaida() {
        return CoEnumUtil.toJSON(KDTipoES.class, getCulture());
    }
    
    @RequestMapping(value = "/autorizar", method = RequestMethod.POST)
    public String criarAutorizacao(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        AutorizacaoEmapServiceActivity lservice = new AutorizacaoEmapServiceActivity(getCoContextExecution());
    	return lservice.Do(lCoQueryObject);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        AutorizacaoEmapServiceActivity lService = new AutorizacaoEmapServiceActivity(getCoContextExecution());
        return lService.Do(lCoQueryObjectDynamic);
    }

}