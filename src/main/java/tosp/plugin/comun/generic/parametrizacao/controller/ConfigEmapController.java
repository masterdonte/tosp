package tosp.plugin.comun.generic.parametrizacao.controller;

import java.io.IOException;
import java.util.Arrays;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.activity.ClienteUsuarioEmapTaskActivity.KDAcao;
import tosp.plugin.comun.generic.parametrizacao.activity.ConfigEmapServiceActivity;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDBordoPA;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDCategoria;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDNivelSeguranca;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDOpcoes;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDShipType;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoArquivoPA;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoEquipamento;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoFornecimento;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoItemPA;
import tosp.plugin.comun.generic.parametrizacao.util.EmapUtil;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModalidade;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDOperacaoModal;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte.KDClasse;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;

@RequestMapping(value = "/ConfiguracaoEmap", produces = CoConstant.PRODUCES)
@RestController
public class ConfigEmapController extends CoController {

    @RequestMapping(value = "/buscarEmbarcacao", method = RequestMethod.GET)
    public String buscarEmbaracao() {
        return CoEnumUtil.toJSON(KDClasse.class, getCulture());
    }

    @RequestMapping(value = "/buscarObjetivoAtracacao", method = RequestMethod.GET)
    public String buscarObjetivoAtracacao() {
        return CoEnumUtil.toJSON(KDFinalidade.class, getCulture());
    }

    @RequestMapping(value = "/buscarCarga", method = RequestMethod.GET)
    public String buscarCarga() {
        return CoEnumUtil.toJSON(KDCarga.class, getCulture());
    }
    
    @RequestMapping(value = "/buscarClasseCarga", method = RequestMethod.GET)
    public String buscarClasseCarga() {
        return CoEnumUtil.toJSON(KDClasseCarga.class, getCulture());
    }

    @RequestMapping(value = "/buscarCategoria", method = RequestMethod.GET)
    public String buscarCategoria() {

        return EmapUtil.parcialEnumToJSON(KDCategoria.class,
                Arrays.asList(KDCategoria.kdImportacao, KDCategoria.kdExportacao, KDCategoria.kdTransbordo), getCulture());
    }

    @RequestMapping(value = "/buscarModalidade", method = RequestMethod.GET)
    public String buscarModalidade() {
        return CoEnumUtil.toJSON(KDModalidade.class, getCulture());
    }

    @RequestMapping(value = "/buscarBordos", method = RequestMethod.GET)
    public String buscarBordos() {
    	return EmapUtil.toJSON(KDBordoPA.class);
    }
    
    @RequestMapping(value = "/buscarNiveisSeguranca", method = RequestMethod.GET)
    public String buscarNiveisSeguranca() {
        return CoEnumUtil.toJSON(KDNivelSeguranca.class, getCulture());
    }
    
    @RequestMapping(value = "/buscarTiposItemPA", method = RequestMethod.GET)
    public String buscarTiposItemPA() {
        return EmapUtil.toJSON(KDTipoItemPA.class);
    }
    
    @RequestMapping(value = "/buscarTiposArquivoPA", method = RequestMethod.GET)
	public String buscarTiposArquivoPA() {
		return EmapUtil.toJSON(KDTipoArquivoPA.class);
	}
    
    @RequestMapping(value = "/buscarTiposFornecimento", method = RequestMethod.GET)
    public String buscarTiposFornecimento() {
        return EmapUtil.toJSON(KDTipoFornecimento.class);
    }
    
    @RequestMapping(value = "/buscarTiposEquipamentos", method = RequestMethod.GET)
    public String buscarTiposEquipamentos() {
        return EmapUtil.toJSON(KDTipoEquipamento.class);
    }

    @RequestMapping(value = "/buscarOperacaoModalEmbarqueOuDescarga", method = RequestMethod.GET)
    public String buscarOperacaoModalEmbarqueOuDescarga() {
        return EmapUtil.parcialEnumToJSON(KDOperacaoModal.class, Arrays.asList(KDOperacaoModal.kdDescarga, KDOperacaoModal.kdEmbarque),
                getCulture());
    }

    @RequestMapping(value = "/perfisUsuarioLogado", method = RequestMethod.GET)
    public String buscarPerfisUsuarioLogado() {
        ConfigEmapServiceActivity lService = new ConfigEmapServiceActivity(getCoContextExecution());
        return lService.DoPerfisDoUsuarioLogado();
    }

    @RequestMapping(value = "/report", method = RequestMethod.POST)
    public String report(@RequestBody String prJSON) throws IOException {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ConfigEmapServiceActivity lService = new ConfigEmapServiceActivity(getCoContextExecution());
        return lService.doRelatorio(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/consultaClienteUsuario", method = RequestMethod.POST)
    public String consultaClienteUsuario(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ConfigEmapServiceActivity lService = new ConfigEmapServiceActivity(getCoContextExecution());
        return lService.doClienteUsuario(lCoQueryObjectDynamic, KDAcao.kdConsulta);
    }
    
    @RequestMapping(value = "/trocarMasterCliente", method = RequestMethod.POST)
    public String trocarMasterCliente(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ConfigEmapServiceActivity lService = new ConfigEmapServiceActivity(getCoContextExecution());
        return lService.doClienteUsuario(lCoQueryObjectDynamic, KDAcao.kdTrocarMaster);
    }    

    @RequestMapping(value = "/consultaPerfilUsuario", method = RequestMethod.POST)
    public String consultaPerfilUsuario(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        ConfigEmapServiceActivity lService = new ConfigEmapServiceActivity(getCoContextExecution());
        return lService.doClienteUsuario(lCoQueryObjectDynamic, KDAcao.kdPerfil);
    }
    
    @RequestMapping(value = "/buscarOpcoes", method = RequestMethod.GET)
    public String buscarOpcoes() {
        return CoEnumUtil.toJSON(KDOpcoes.class, getCulture());
    }
    
    @RequestMapping(value = "/buscarShipType", method = RequestMethod.GET)
    public String buscarShipType() {
        return EmapUtil.toJSON(KDShipType.class);
    }
}
