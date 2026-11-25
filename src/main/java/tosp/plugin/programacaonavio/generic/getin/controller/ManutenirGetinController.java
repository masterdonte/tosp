package tosp.plugin.programacaonavio.generic.getin.controller;

import java.util.HashMap;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import tosp.common.abm.generic.mapeamento.model.Mapeamento;
import tosp.common.abm.kernel.mensagem.model.Mensagem;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.generic.getin.activity.GetinServiceActivity;
import tosp.plugin.programacaonavio.generic.getin.activity.GetinTaskActivity.KDAcaoGetin;
import tosp.plugin.programacaonavio.generic.getin.model.Getin;
import tosp.product.alm.management.exbillemap.segregated.EmapABMServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirGetin")
public class ManutenirGetinController extends CoController {

    @RequestMapping(value = "/atualizarQtdGranel", method = RequestMethod.POST)
    public String aprovarManobra(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdAtualizaRetencao);
    }

    @RequestMapping(value = "/entradaDuplicadaPan", method = RequestMethod.POST)
    public String corrigirEntradaDuplicadaPan(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdEntradaDuplicada);
    }

    @RequestMapping(value = "/atualizarEixo", method = RequestMethod.POST)
    public String corrigirEixoErrado(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdAtualizarEixo);
    }
    
    @RequestMapping(value = "/reabrirComposicao", method = RequestMethod.POST)
    public String reabrirComposicao(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdReabrirComposicao);
    }
    
    @RequestMapping(value = "/reabrirLiberacao", method = RequestMethod.POST)
    public String reabrirLiberacao(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdReabrirLiberacao);
    }
    
    @RequestMapping(value = "/apagarNotasCobranca", method = RequestMethod.POST)
    public String apagarNotasCobranca(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdApagarNotas);    	
    }
    
    @RequestMapping(value = "/apagarApontamento", method = RequestMethod.POST)
    public String apagarApontamento(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdApagarApontamento);    	
    }
    
    @RequestMapping(value = "/apagarNotaUnica", method = RequestMethod.POST)
    public String apagarNotaUnica(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdApagarNotaUnica);    	
    }
    
    @RequestMapping(value = "/mudarTipoMovimento", method = RequestMethod.POST)
    public String mudarTipoMovimento(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdMudarTipoMovimento);    	
    }
    
    @RequestMapping(value = "/ajusteCelulose", method = RequestMethod.POST)
    public String ajusteCelulose(@RequestBody String prJSON) {    	       
    	CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdAjusteCelulose);    		
    }
    
    @RequestMapping(value = "/desfazerIntegracao", method = RequestMethod.POST)
    public String desfazerIntegracao(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdDesfazerLiberacao);    	
    }
    
    @RequestMapping(value = "/validarNotaBilling", method = RequestMethod.POST)
    public String validarNotaBilling(@RequestBody String prJSON) throws JsonProcessingException {
    	CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
    	lCQOD.fromJSON(prJSON);
        
    	String lNomeMensagem = lCQOD.getAsString(Getin.class.getSimpleName(), "nomeMensagem");
    	Long lTipoMensagemId = lCQOD.getAsLong(Getin.class.getSimpleName(), "tipoMensagemId");
    	Long lProvedorId = lCQOD.getAsLong(Getin.class.getSimpleName(), "provedorId");
    	Integer lEntityId = lCQOD.getAsInteger(Getin.class.getSimpleName(), "entityId");
    	
        Mensagem lMensagem = new Mensagem();
        lMensagem.setTipoMensagemId(lTipoMensagemId);
        
        ObjectMapper objectMapper = new ObjectMapper();
        HashMap<String, Integer> lTemp = new HashMap<String, Integer>();
        lTemp.put("entityId", lEntityId);
        String lJson = objectMapper.writeValueAsString(lTemp);
        
        lMensagem.setParametros(lJson);
        
        Mapeamento lMapeamento = new Mapeamento();
        lMapeamento.setProvedorId(lProvedorId);
               
        EmapABMServiceActivity lServiceActivity = new EmapABMServiceActivity(getCoContextExecution());
        return lServiceActivity.tratarABM(lNomeMensagem, lMensagem, lMapeamento);
    }
    
    @RequestMapping(value = "/fecharOperacaoBilling", method = RequestMethod.POST)
    public String fecharOperacaoBilling(@RequestBody String prJSON){    	
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doFecharOperacaoModal(lCoQueryObjectDynamic);  
    } 
    
    @RequestMapping(value = "/testarQuery", method = RequestMethod.POST)
    public String realizarConsulta(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdEfetuarConsulta);
    }
    
    @RequestMapping(value = "/alterarClienteDoc", method = RequestMethod.POST)
    public String alterarClienteDoc(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdAlterarClienteDoc);    	
    }

    @RequestMapping(value = "/liberarDocumental", method = RequestMethod.POST)
    public String liberarDocumental(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdLiberarDocumental);    	
    }
    
    @RequestMapping(value = "/excluirDocumental", method = RequestMethod.POST)
    public String excluirDocumental(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdExcluirDocumental);    	
    }
    
    @RequestMapping(value = "/cancelarNotaCobranca", method = RequestMethod.POST)
    public String cancelarNotaCobranca(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdCancelarNotaCobranca);    	
    }
    
    @RequestMapping(value = "/consultarMotorista", method = RequestMethod.POST)
    public String consultarMotorista(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        GetinServiceActivity lGetinServiceActivity = new GetinServiceActivity(getCoContextExecution());
        return lGetinServiceActivity.doEfetuarAcao(lCoQueryObjectDynamic, KDAcaoGetin.kdConsultarMotorista);    	
    }
}
