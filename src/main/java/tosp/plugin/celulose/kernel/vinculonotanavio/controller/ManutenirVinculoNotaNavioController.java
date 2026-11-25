package tosp.plugin.celulose.kernel.vinculonotanavio.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.celulose.kernel.vinculonotanavio.activity.VinculoNotaNavioServiceActivity;

@RestController
@RequestMapping(value = "/ManutenirVinculoNotaNavio", produces = CoConstant.PRODUCES)
public class ManutenirVinculoNotaNavioController extends CoMaintainController<VinculoNotaNavioServiceActivity> {

    public ManutenirVinculoNotaNavioController() {
        super(VinculoNotaNavioServiceActivity.class);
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
    
    @RequestMapping(value = "/processar", method = RequestMethod.POST)
    public String processar(@RequestParam("file") MultipartFile prArquivoCsv, @RequestParam("prJSON") String prJSON) {
    	CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prJSON);	
		VinculoNotaNavioServiceActivity IService = new VinculoNotaNavioServiceActivity(getCoContextExecution());
		return IService.DoArquivoNotas(prArquivoCsv, lCoQueryObject);
    }    
      
}