package tosp.plugin.comun.generic.checklistvistoria.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoria;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoriaDTO;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoriaResourceDTO;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoriaSpecification;

public class ItemChecklistVistoriaTaskActivity extends CoMaintainTaskActivity<ItemChecklistVistoria, ItemChecklistVistoriaDTO, ItemChecklistVistoriaSpecification, CoResource, ItemChecklistVistoriaResourceDTO> {
	
    public ItemChecklistVistoriaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, ItemChecklistVistoria.class, ItemChecklistVistoriaDTO.class, ItemChecklistVistoriaSpecification.class, CoResource.class, ItemChecklistVistoriaResourceDTO.class);
    }    
    
}
