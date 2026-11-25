package tosp.plugin.programacaonavio.generic.suporte.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.programacaonavio.generic.suporte.activity.SuporteCoplaServiceActivity;

@RestController
@RequestMapping(value = "/SuporteCopla")
public class SuporteCoplaController extends CoController {

	@RequestMapping(value = "/excluirDocumental", method = RequestMethod.POST)
    public String excluirDocumental(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        SuporteCoplaServiceActivity lServiceActivity = new SuporteCoplaServiceActivity(getCoContextExecution());
        return lServiceActivity.doEfetuarAcao(lCoQueryObject, KDAcaoSuporte.kdExcluirDocumental);    	
    }
	
	@RequestMapping(value = "/alterarDocumental", method = RequestMethod.POST)
    public String alterarNumeroDocumento(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        SuporteCoplaServiceActivity lServiceActivity = new SuporteCoplaServiceActivity(getCoContextExecution());
        return lServiceActivity.doEfetuarAcao(lCoQueryObject, KDAcaoSuporte.kdAlterarDocumental);    	
    }
	
	@RequestMapping(value = "/alterarGM", method = RequestMethod.POST)
    public String alterarGM(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        SuporteCoplaServiceActivity lServiceActivity = new SuporteCoplaServiceActivity(getCoContextExecution());
        return lServiceActivity.doEfetuarAcao(lCoQueryObject, KDAcaoSuporte.kdAlterarGrupoMerc);    	
    }
}
