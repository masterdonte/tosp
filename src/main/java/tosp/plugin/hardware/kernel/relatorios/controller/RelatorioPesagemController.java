package tosp.plugin.hardware.kernel.relatorios.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.relatorios.activity.DASRelatorioPesagemAcitivity;
import tosp.plugin.hardware.kernel.relatorios.activity.PesagemRelatorioServiceActivity;

@RestController
@RequestMapping(value = "/RelatorioPesagem", produces = CoConstant.PRODUCES)
public class RelatorioPesagemController extends CoController{

	@RequestMapping(value = "/filtrar", method = RequestMethod.POST)
	public String filtrar(@RequestBody String prJSON) {	       
		PesagemRelatorioServiceActivity lService = new PesagemRelatorioServiceActivity(getCoContextExecution());
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		return lService.Do(lCoQueryObjectDynamic);	        
	}
	
    @RequestMapping(value = "/pesagemReport", method = RequestMethod.POST)
    public String agendamentoReport(@RequestBody String prJSON) {
        CoQueryObjectDynamic lQueryObjectDynamic = new CoQueryObjectDynamic();
        lQueryObjectDynamic.fromJSON(prJSON);
        DASRelatorioPesagemAcitivity lService = new DASRelatorioPesagemAcitivity(getCoContextExecution());

        return lService.Do(lQueryObjectDynamic);

    }
}
