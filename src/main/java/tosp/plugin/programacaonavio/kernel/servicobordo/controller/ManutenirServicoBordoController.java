package tosp.plugin.programacaonavio.kernel.servicobordo.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDAcaoArquivo;
import tosp.plugin.programacaonavio.kernel.servicobordo.activity.ServicoBordoServiceActivity;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo.KDEstadoServicoBordo;

@RestController
@RequestMapping(value="/ManutenirServicoBordo", produces= CoConstant.PRODUCES)
public class ManutenirServicoBordoController  extends CoMaintainController<ServicoBordoServiceActivity> {

	public ManutenirServicoBordoController() {
		super(ServicoBordoServiceActivity.class);
	}
	
	@RequestMapping(value="/incluir", method = RequestMethod.POST)	
	public String incluir(@RequestBody String prJSON){
		return super.insert(prJSON);
	}

	@RequestMapping(value="/alterar", method = RequestMethod.POST)
	public String alterar(@RequestBody String prJSON){
		return super.update(prJSON);
	}

	@RequestMapping(value="/delete", method = RequestMethod.POST)
	public String delete(@RequestBody String prJSON){
		
		return super.delete(prJSON);
	}

	@RequestMapping(value="/filtrar", method = RequestMethod.POST)
	public String filtrar(@RequestBody String prJSON){
		return super.filter(prJSON);
	}
	
	@RequestMapping(value="/estados", method = RequestMethod.GET)
	public String estados(){
		return CoEnumUtil.toJSON(KDEstadoServicoBordo.class, getCulture());
	}

	@RequestMapping(value="/mudarEstado", method = RequestMethod.POST)
	public String mudarEstado(@RequestBody String prJSON){
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
        return lServicoBordoServiceActivity.Do(lCoQueryObject, KDPersistence.kdState);
	}
	
	@RequestMapping(value = "/atividades", method = RequestMethod.GET)
	public String classificacaoFila() {
		ServicoBordoServiceActivity lService = new ServicoBordoServiceActivity(getCoContextExecution());
		return lService.DoGetAtividades();
	}
	
	@RequestMapping(value="/filtrarDocumento", method = RequestMethod.POST)
	public String filtrarDocumento(@RequestBody String prJSON) {        
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
        return lServicoBordoServiceActivity.doDocumentoServicoBordo(lCoQueryObjectDynamic);
	}
	
	@RequestMapping(value="/uploadDocumento", method = RequestMethod.POST)
    public String uploadDocumento(@RequestParam("file") MultipartFile prArquivo, @RequestParam("prJSON") String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
        String resultado = lServicoBordoServiceActivity.doDocumento(prArquivo, KDAcaoArquivo.KdUpload, lCoQueryObject);
        return resultado;
    }
	
	@RequestMapping(value="/excluirDocumento", method = RequestMethod.POST)
    public String excluirDocumento(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
        return lServicoBordoServiceActivity.doDocumentoServicoBordo(lCoQueryObject, KDPersistence.kdDelete);
    }
	
    @RequestMapping(value = "/downloadDocumento", method = RequestMethod.POST)
    public void downloadArquivoPedidoAtracacao(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
        lServicoBordoServiceActivity.doDocumento(null, KDAcaoArquivo.KdDownload, lCoQueryObject);
    }
    
    @RequestMapping(value = "/registrarEntrada", method = RequestMethod.POST)
    public String registrarEntrada(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
    	ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
    	String resultado = lServicoBordoServiceActivity.doAcesso(lCoQueryObject, KDPersistence.kdInsert);
    	return resultado;
    }
    
    @RequestMapping(value = "/registrarSaida", method = RequestMethod.POST)
    public String registrarSaida(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
    	lCoQueryObject.fromJSON(prJSON);
    	ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
    	String resultado = lServicoBordoServiceActivity.doAcesso(lCoQueryObject, KDPersistence.kdUpdate);
    	return resultado;
    }
    
	@RequestMapping(value="/filtrarAcesso", method = RequestMethod.POST)
	public String filtrarAcesso(@RequestBody String prJSON) {        
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
        return lServicoBordoServiceActivity.doAcesso(lCoQueryObjectDynamic);
	}
	
	@RequestMapping(value="/filtrarMotoristas", method = RequestMethod.POST)
	public String filtrarMotoristas(@RequestBody String prJSON) {        
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		ServicoBordoServiceActivity lServicoBordoServiceActivity = new ServicoBordoServiceActivity(getCoContextExecution());
		return lServicoBordoServiceActivity.doFiltrarMotoristas(lCoQueryObjectDynamic);
	}
 
}
