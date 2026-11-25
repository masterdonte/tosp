package tosp.plugin.celulose.kernel.passagemnivel.controller;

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
import tosp.plugin.celulose.kernel.passagemnivel.activity.TremAutorizacaoAcessoServiceActivity;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDEstado;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDSituacao;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDTipoESM;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivel.KDCondicaoLocomotiva;
import tosp.plugin.comun.generic.parametrizacao.util.EmapUtil;

@RestController
@RequestMapping(value = "/ManutenirTremAutorizacaoAcesso", produces = CoConstant.PRODUCES)
public class ManutenirTremAutorizacaoAcessoController extends CoMaintainController<TremAutorizacaoAcessoServiceActivity> {

	public ManutenirTremAutorizacaoAcessoController() {
		super(TremAutorizacaoAcessoServiceActivity.class);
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
	
	@RequestMapping(value = "/aprovarAcesso", method = RequestMethod.POST)
    public String aprovarAcesso(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        TremAutorizacaoAcessoServiceActivity lServiceActivity = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarAcessoTrem(lCoQueryObject, KDEstado.kdAprovado);
    }
	
	@RequestMapping(value = "/reprovarAcesso", method = RequestMethod.POST)
    public String reprovarAcesso(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        TremAutorizacaoAcessoServiceActivity lServiceActivity = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarAcessoTrem(lCoQueryObject, KDEstado.kdReprovado);
    }
	
	@RequestMapping(value = "/cancelarAcesso", method = RequestMethod.POST)
    public String cancelarAcesso(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        TremAutorizacaoAcessoServiceActivity lServiceActivity = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarAcessoTrem(lCoQueryObject, KDEstado.kdCancelado);
    }
	
	@RequestMapping(value = "/iniciarAcesso", method = RequestMethod.POST)
    public String iniciarAcesso(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        TremAutorizacaoAcessoServiceActivity lServiceActivity = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarAcessoTrem(lCoQueryObject, KDEstado.kdEmExecucao);
    }
	
	@RequestMapping(value = "/concluirAcesso", method = RequestMethod.POST)
    public String entradaAcesso(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        TremAutorizacaoAcessoServiceActivity lServiceActivity = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarAcessoTrem(lCoQueryObject, KDEstado.kdConcluido);
    }
	
	@RequestMapping(value = "/filtrarTremPN", method = RequestMethod.POST)
	public String filtrarTremPN(@RequestBody String prJSON) {
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		TremAutorizacaoAcessoServiceActivity lService = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
		return lService.DoTremPassagemNivel(lCoQueryObjectDynamic);
	}
	
	@RequestMapping(value = "/incluirTremPN", method = RequestMethod.POST)
	public String incluirTremPN(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		TremAutorizacaoAcessoServiceActivity lService = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
		return lService.DoTremPassagemNivel(lCoQueryObject, KDPersistence.kdInsert);
	}
	
	@RequestMapping(value = "/alterarTremPN", method = RequestMethod.POST)
	public String alterarTremPN(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		TremAutorizacaoAcessoServiceActivity lService = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
		return lService.DoTremPassagemNivel(lCoQueryObject, KDPersistence.kdUpdate);
	}
	
	@RequestMapping(value = "/excluirTremPN", method = RequestMethod.POST)
	public String excluirTremPN(@RequestBody String prJSON) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);
		TremAutorizacaoAcessoServiceActivity lService = new TremAutorizacaoAcessoServiceActivity(getCoContextExecution());
		return lService.DoTremPassagemNivel(lCoQueryObject, KDPersistence.kdDelete);
	}
	
	@RequestMapping(value = "/buscarTipos", method = RequestMethod.GET)
    public String listarTipos() {
        return CoEnumUtil.toJSON(KDTipoESM.class, getCulture());
    }
	
	@RequestMapping(value = "/buscarEstados", method = RequestMethod.GET)
    public String listarEstados() {
        return CoEnumUtil.toJSON(KDEstado.class, getCulture());
    }
	
	@RequestMapping(value = "/buscarSituacoes", method = RequestMethod.GET)
    public String listarSituacoes() {
        return CoEnumUtil.toJSON(KDSituacao.class, getCulture());
    }
	
	@RequestMapping(value = "/buscarCondicoes", method = RequestMethod.GET)
    public String listarCondicoes() {
        return EmapUtil.toJSON(KDCondicaoLocomotiva.class);
    }
}
