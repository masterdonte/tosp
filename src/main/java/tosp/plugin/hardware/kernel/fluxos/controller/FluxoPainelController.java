package tosp.plugin.hardware.kernel.fluxos.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.fluxos.activity.FluxoPainelServiceActivity;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;

@RestController
@RequestMapping(value = "/FluxoPainel", produces = CoConstant.PRODUCES)
public class FluxoPainelController extends CoController {

    @RequestMapping(value = "/painel", method = RequestMethod.POST)
    public String painel(@RequestBody String prJSON) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        return lService.DoPainel(lCoQueryObjectDynamic);
    }
    
    @RequestMapping(value = "/filtrarAtivacao", method = RequestMethod.POST)
    public String filtrarPorAtivacao(@RequestBody String prJSON) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);
        return lService.DoFiltrarPorAtivacao(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/processarFluxoPrc", method = RequestMethod.POST)
    public String processarFluxoPrc(@RequestBody FluxoPainelDTO prFluxoPainelDTO) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoProcessarFluxoPrc(prFluxoPainelDTO);
    }
   
    @RequestMapping(value = "/processarFluxoBalanca", method = RequestMethod.POST)
    public String processarFluxoBalanca(@RequestBody FluxoPainelDTO prFluxoPainelDTO) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoProcessarFluxoBalanca(prFluxoPainelDTO);
    }
    
    @RequestMapping(value = "/processarFluxoPan", method = RequestMethod.POST)
    public String processarFluxoPan(@RequestBody FluxoPainelDTO prFluxoPainelDTO) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoProcessarFluxoPan(prFluxoPainelDTO);
    }

    @RequestMapping(value = "/imprimirBilhete")
    public String imprimirBilhete(@RequestBody String prPlaca) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoImprimirBilhete(prPlaca);
    }
    
    @RequestMapping(value = "/checkVeiculoComPeso")// Verifica se o veiculo ja tem uma pesagem cheia. Nesse caso, o user decide se sobrescreve o peso.
    public String verificarVeiculoComPeso(@RequestBody String prPlaca) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoVerificarVeiculoPesagem(prPlaca);
    }
    
    @RequestMapping(value = "/checkUltimaPesagem", method = RequestMethod.POST)
    public String verificarUltimaPesagem(@RequestBody FluxoPainelDTO prFluxoPainelDTO) {
        FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoVerificarUltimaPesagem(prFluxoPainelDTO);
    }
    
    @RequestMapping(value = "/acionarCancela", method = RequestMethod.POST)
    public String acionarCancela(@RequestBody FluxoPainelDTO prFluxoPainelDTO) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoAcionarCancela(prFluxoPainelDTO);
    }
    
    @RequestMapping(value = "/processarBalancaAdmin", method = RequestMethod.POST)
    public String processarBalancaAdmin(@RequestBody FluxoPainelDTO prFluxoPainelDTO) {
    	FluxoPainelServiceActivity lService = new FluxoPainelServiceActivity(getCoContextExecution());
        return lService.DoProcessarBalancaAdmin(prFluxoPainelDTO);
    }
}
