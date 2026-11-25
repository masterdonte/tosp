package tosp.plugin.hardware.kernel.relatorios.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.relatorios.activity.RelatorioMovContainerServiceActivity;
import tosp.plugin.hardware.kernel.relatorios.model.RelatorioMovContainer;
import tosp.product.alm.nucleus.generic.padroes.codigoiso.model.CodigoISO;

@RestController
@RequestMapping(value = "/RelatorioContainer", produces = CoConstant.PRODUCES)
public class RelatorioMovContainerController extends CoController {

	@RequestMapping(value = "/filtrar", method = RequestMethod.POST)
	public String filtrar(@RequestBody String prJSON) {	       
		RelatorioMovContainerServiceActivity lService = new RelatorioMovContainerServiceActivity(getCoContextExecution());
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		return lService.Do(lCoQueryObjectDynamic);	        
	}

	@RequestMapping(value = "/tipoGrupoIso", method = RequestMethod.GET)
	public String buscarTipoEstorno() {
		return CoEnumUtil.toJSON(CodigoISO.KDGrupoISO.class, getCulture());
	}
	
    @RequestMapping(value = "/buscarCheioVazio", method = RequestMethod.GET)
    public String buscarCheioVazio() {
        return CoEnumUtil.toJSON(RelatorioMovContainer.KDCheioVazio.class, getCulture());
    }
}
