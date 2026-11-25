package tosp.plugin.comun.generic.tarifaportuaria.controller;

import java.util.Arrays;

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
import tosp.plugin.comun.generic.parametrizacao.util.EmapUtil;
import tosp.plugin.comun.generic.tarifaportuaria.activity.ManutenirTarifaPortuariaServiceActivity;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria.KDParametroTarifa;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;

@RequestMapping(value = "/ManutenirTarifaPortuaria", produces = CoConstant.PRODUCES)
@RestController
public class ManutenirTarifaPortuariaController extends CoMaintainController<ManutenirTarifaPortuariaServiceActivity> {

	public ManutenirTarifaPortuariaController() {
		super(ManutenirTarifaPortuariaServiceActivity.class);		
	}
	
	//CRUD Taria Portuária
	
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
	
	@RequestMapping(value = "/filtrar", method = RequestMethod.POST)
	public String filtrar(@RequestBody String prJSON) {
		return super.filter(prJSON);
	}
	
	@RequestMapping(value = "/incluirItemTarifaPortuaria", method = RequestMethod.POST)
	public String incluirItemTarifaPortuaria(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		ManutenirTarifaPortuariaServiceActivity lTarifaPortuariaServiceActivity = new ManutenirTarifaPortuariaServiceActivity(getCoContextExecution());
		return lTarifaPortuariaServiceActivity.doItemTarifaPortuaria(lCoQueryObject,KDPersistence.kdInsert);	
	}

	@RequestMapping(value = "/alterarItemTarifaPortuaria", method = RequestMethod.POST)
	public String alterarItemTarifaPortuaria(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		ManutenirTarifaPortuariaServiceActivity lTarifaPortuariaServiceActivity = new ManutenirTarifaPortuariaServiceActivity(getCoContextExecution());
		return lTarifaPortuariaServiceActivity.doItemTarifaPortuaria(lCoQueryObject,KDPersistence.kdUpdate);
	}
	
	@RequestMapping(value = "/deletarItemTarifaPortuaria", method = RequestMethod.POST)
	public String deletarItemTarifaPortuaria(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		ManutenirTarifaPortuariaServiceActivity lTarifaPortuariaServiceActivity = new ManutenirTarifaPortuariaServiceActivity(getCoContextExecution());
		return	lTarifaPortuariaServiceActivity.doItemTarifaPortuaria(lCoQueryObject,KDPersistence.kdDelete);	 
	}
	
	@RequestMapping(value = "/filtrarItemTarifaPortuaria", method = RequestMethod.POST)
	public String filtrarItemTarifaPortuaria(@RequestBody String prJSON) {
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		ManutenirTarifaPortuariaServiceActivity lTarifaPortuariaServiceActivity = new ManutenirTarifaPortuariaServiceActivity(getCoContextExecution());
		return lTarifaPortuariaServiceActivity.doItemTarifaPortuaria(lCoQueryObjectDynamic);	
	}
    
    @RequestMapping(value = "/buscarReponsaveis", method = RequestMethod.GET)
    public String buscarReponsaveis() {
        //return CoEnumUtil.toJSON(kdPerfilOO.class, getCulture());
        return EmapUtil.parcialEnumToJSON(kdPerfilOO.class, Arrays.asList(kdPerfilOO.AGENCIA, kdPerfilOO.CLIENTE, kdPerfilOO.OPERADORMODAL, kdPerfilOO.CARRIER ), getCulture());
    }
    
    @RequestMapping(value = "/buscarParametrosTarifa", method = RequestMethod.GET)
    public String buscarParametrosTarifa() {
        return CoEnumUtil.toJSON(KDParametroTarifa.class, getCulture());
    }
}
