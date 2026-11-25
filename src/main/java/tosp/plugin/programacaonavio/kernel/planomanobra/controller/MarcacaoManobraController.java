package tosp.plugin.programacaonavio.kernel.planomanobra.controller;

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
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDMotivoDesatracacao;
import tosp.plugin.programacaonavio.kernel.planomanobra.activity.MarcacaoManobraServiceActivity;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.KDAcaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra.KDTipoManobra;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento.KDDirecao;

@RestController
@RequestMapping(value = "/ManutenirMarcacaoManobra", produces = CoConstant.PRODUCES)
public class MarcacaoManobraController extends CoMaintainController<MarcacaoManobraServiceActivity> {

    public MarcacaoManobraController() {
        super(MarcacaoManobraServiceActivity.class);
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

    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public String delete(@RequestBody String prJSON) {
        return super.delete(prJSON);
    }

    @RequestMapping(value = "/validarManobra", method = RequestMethod.POST)
    public String validarManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdValidar);
    }

    @RequestMapping(value = "/aprovarManobra", method = RequestMethod.POST)
    public String aprovarManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdAprovar);
    }

    @RequestMapping(value = "/reprovarManobra", method = RequestMethod.POST)
    public String reprovarManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdReprovar);
    }

    @RequestMapping(value = "/cancelarManobra", method = RequestMethod.POST)
    public String cancelarManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdCancelar);
    }

    @RequestMapping(value = "/praticoABordo", method = RequestMethod.POST)
    public String praticoABordo(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdPOB);
    }

    @RequestMapping(value = "/efetivarManobra", method = RequestMethod.POST)
    public String efetivarManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdEfetivar);
    }
    
    @RequestMapping(value = "/desatracarFundeioDefinitivo", method = RequestMethod.POST)
    public String desatracarFundeioDefinitivo(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdDesatracarFundeioDefinitivo);
    }
    
    @RequestMapping(value = "/desatracarDefinitivoFundeio", method = RequestMethod.POST)
    public String desatracarDefinitivoFundeio(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lServiceActivity.DoTratarMarcacaoManobra(lCoQueryObject, KDAcaoManobra.kdDesatracarDefinitivoFundeio);
    }

    // region Rebocador Manobra
    @RequestMapping(value = "/filtrarRebocadorManobra", method = RequestMethod.POST)
    public String filtrarRebocadorManobra(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lMarcacaoManobraServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lMarcacaoManobraServiceActivity.doRebocadorManobra(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/incluirRebocadorManobra", method = RequestMethod.POST)
    public String incluirRebocadorManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lMarcacaoManobraServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lMarcacaoManobraServiceActivity.doRebocadorManobra(lCoQueryObject, KDPersistence.kdInsert);
    }

    @RequestMapping(value = "/alterarRebocadorManobra", method = RequestMethod.POST)
    public String alterarRebocadorManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lMarcacaoManobraServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lMarcacaoManobraServiceActivity.doRebocadorManobra(lCoQueryObject, KDPersistence.kdUpdate);
    }

    @RequestMapping(value = "/deletarRebocadorManobra", method = RequestMethod.POST)
    public String deletarRebocadorManobra(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        MarcacaoManobraServiceActivity lMarcacaoManobraServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lMarcacaoManobraServiceActivity.doRebocadorManobra(lCoQueryObject, KDPersistence.kdDelete);
    }

    @RequestMapping(value = "/buscarEstadosManobra", method = RequestMethod.GET)
    public String buscarEstado() {
        return CoEnumUtil.toJSON(MarcacaoManobra.KDEstado.class, getCulture());
    }

    @RequestMapping(value = "/buscarTiposManobra", method = RequestMethod.GET)
    public String buscarTipoManobra() {
        return CoEnumUtil.toJSON(KDTipoManobra.class, getCulture());
    }

    @RequestMapping(value = "/buscarMotivosCancelamento", method = RequestMethod.GET)
    public String buscarMotivosCancelamento() {
    	MarcacaoManobraServiceActivity lService = new MarcacaoManobraServiceActivity(getCoContextExecution());
		return lService.DoGetTiposCancelamento();
    }
    
    @RequestMapping(value = "/buscarMotivosDesatracacao", method = RequestMethod.GET)
    public String buscarMotivosDesatracacao() {  
        return CoEnumUtil.toJSON(KDMotivoDesatracacao.class, getCulture());
    }
    
    @RequestMapping(value = "/filtrarPedidoAtracacao", method = RequestMethod.POST)
    public String filtrarPedidoAtracacao(@RequestBody String prJSON) {

        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);

        MarcacaoManobraServiceActivity lMarcacaoManobraServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lMarcacaoManobraServiceActivity.DoFindPedidoAtracacao(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/buscarCabecos", method = RequestMethod.GET)
    public String buscarCabecos() {
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();        
        MarcacaoManobraServiceActivity lMarcacaoManobraServiceActivity = new MarcacaoManobraServiceActivity(getCoContextExecution());
        return lMarcacaoManobraServiceActivity.DoFindCabecos(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/buscarDirecoes", method = RequestMethod.GET)
    public String buscarDirecoes() {
        return CoEnumUtil.toJSON(KDDirecao.class, getCulture());
    }
}