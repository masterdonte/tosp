package tosp.plugin.hardware.kernel.ajustemov.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.ajustemov.activity.ExecutarAjusteMovimentacaoTaskActivity.KDAcao;
import tosp.plugin.hardware.kernel.ajustemov.activity.ManutenirAjusteMovimentacaoServiceActivity;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao.KDEstado;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao.KDEstorno;
import tosp.plugin.hardware.kernel.ajustemov.model.MotivoAjusteMovDTO;

@RestController
@RequestMapping(value = "/AjusteMovimentacao", produces = CoConstant.PRODUCES)
public class ManutenirAjusteMovimentacaoController extends CoMaintainController<ManutenirAjusteMovimentacaoServiceActivity> {

    public ManutenirAjusteMovimentacaoController() {
        super(ManutenirAjusteMovimentacaoServiceActivity.class);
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

    @RequestMapping(value = "/excluir", method = RequestMethod.POST)
    public String excluir(@RequestBody String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ManutenirAjusteMovimentacaoServiceActivity lService = new ManutenirAjusteMovimentacaoServiceActivity(getCoContextExecution());
        return lService.DoExecutar(lCoQueryObject, KDAcao.kdExcluir);
    }

    @RequestMapping(value = "/aprovar", method = RequestMethod.POST)
    public String aprovar(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        ManutenirAjusteMovimentacaoServiceActivity lService = new ManutenirAjusteMovimentacaoServiceActivity(getCoContextExecution());
        return lService.DoExecutar(lCoQueryObject, KDAcao.kdAprovar);
    }

    @RequestMapping(value = "/tipoEstorno", method = RequestMethod.GET)
    public String buscarTipoEstorno() {
        return CoEnumUtil.toJSON(KDEstorno.class, getCulture());
    }

    @RequestMapping(value = "/estadosAjusteMovimentacao", method = RequestMethod.GET)
    public String buscarEstados() {
        return CoEnumUtil.toJSON(KDEstado.class, getCulture());
    }
    
    @RequestMapping(value = "/filtrarFluxoMercadoria", method = RequestMethod.POST)
    public String filtrarFluxoMercadoria(@RequestBody String prJSON) {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ManutenirAjusteMovimentacaoServiceActivity lServiceActivity = new ManutenirAjusteMovimentacaoServiceActivity(getCoContextExecution());
        return lServiceActivity.DoFindFluxoMercadoria(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/motivos", method = RequestMethod.GET)
    public List<MotivoAjusteMovDTO> motivos() {
        ManutenirAjusteMovimentacaoServiceActivity lService = new ManutenirAjusteMovimentacaoServiceActivity(getCoContextExecution());
        return lService.DoFindMotivos();
    }
}
