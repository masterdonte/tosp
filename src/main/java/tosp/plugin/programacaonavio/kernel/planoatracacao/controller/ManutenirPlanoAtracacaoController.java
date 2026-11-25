package tosp.plugin.programacaonavio.kernel.planoatracacao.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.planoatracacao.activity.PlanoAtracacaoServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirPlanoAtracacao", produces = CoConstant.PRODUCES)
public class ManutenirPlanoAtracacaoController extends CoMaintainController<PlanoAtracacaoServiceActivity> {

	public ManutenirPlanoAtracacaoController() {
		super(PlanoAtracacaoServiceActivity.class);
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

	@RequestMapping(value = "/filtrarItemPlano", method = RequestMethod.POST)
	public String filtrarItemPlano(@RequestBody String prJSON) {
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoItemPlanoAtracacao(lCoQueryObjectDynamic);
	}

	@RequestMapping(value = "/incluirItemPlano", method = RequestMethod.POST)
	public String incluirItemPlano(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoItemPlanoAtracacao(lCoQueryObject, KDPersistence.kdInsert);
	}

	@RequestMapping(value = "/alterarItemPlano", method = RequestMethod.POST)
	public String alterarItemPlano(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoItemPlanoAtracacao(lCoQueryObject, KDPersistence.kdUpdate);
	}

	@RequestMapping(value = "/excluirItemPlano", method = RequestMethod.POST)
	public String excluirItemPlano(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoItemPlanoAtracacao(lCoQueryObject, KDPersistence.kdDelete);
	}

	@RequestMapping(value = "/processarCsvAtualizacao", method = RequestMethod.POST)   
	public String importarComposicaoTrem(@RequestParam("file") MultipartFile prCsvAtualizacao, @RequestParam("prJSON") String prJSON) {
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);		
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoProcessarCsvAtualizacao(prCsvAtualizacao,lCoQueryObjectDynamic);
	}
	
	@RequestMapping(value = "/calcularCobrancasNavio", method = RequestMethod.POST)
	public String calcularCobrancasNavio(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoCalcularCobrancasNavio(lCoQueryObject);
	}
	
	@RequestMapping(value = "/gerarPlanoAtracacao", method = RequestMethod.POST)
	public String gerarPlanoAtracacao(@RequestBody String prJSON) {
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);		
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoGerarPlanoFromPedidoAtracacao(lCoQueryObjectDynamic);
	}
	
	@RequestMapping(value = "/filas", method = RequestMethod.GET)
	public String classificacaoFila() {			
		PlanoAtracacaoServiceActivity lService = new PlanoAtracacaoServiceActivity(getCoContextExecution());
		return lService.DoGetFilas();
	}	

}
