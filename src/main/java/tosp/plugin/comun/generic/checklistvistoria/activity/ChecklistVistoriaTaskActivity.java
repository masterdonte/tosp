package tosp.plugin.comun.generic.checklistvistoria.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoria;
import tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoriaDTO;
import tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoriaResourceDTO;
import tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoriaSpecification;

public class ChecklistVistoriaTaskActivity extends CoMaintainTaskActivity<ChecklistVistoria, ChecklistVistoriaDTO, ChecklistVistoriaSpecification, CoResource, ChecklistVistoriaResourceDTO> {
	
    public ChecklistVistoriaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, ChecklistVistoria.class, ChecklistVistoriaDTO.class, ChecklistVistoriaSpecification.class, CoResource.class, ChecklistVistoriaResourceDTO.class);
    }    
    
}
