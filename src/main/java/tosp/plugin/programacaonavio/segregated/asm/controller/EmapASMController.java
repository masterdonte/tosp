package tosp.plugin.programacaonavio.segregated.asm.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tosp.common.asm.segregated.asm.activity.ASMServiceActivity;
import tosp.common.asm.segregated.asm.controller.ASMController;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.plugin.programacaonavio.segregated.asm.activity.EmapASMServiceActivity;

@RestController
@RequestMapping(value = "/EMAPASM", produces = CoConstant.PRODUCES)
public class EmapASMController extends ASMController {
	
	@Override
    protected ASMServiceActivity getASMServiceActivity(CoContextExecution prCoContextExecution) {
        return new EmapASMServiceActivity(prCoContextExecution);
    }
	
	/*public String filtrar(@RequestBody String prJSON) {	       
		PesagemWSServiceActivity lService = new PesagemWSServiceActivity(getCoContextExecution());
		CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
		lCoQueryObjectDynamic.fromJSON(prJSON);
		return lService.Do(lCoQueryObjectDynamic);	        
	}*/
}