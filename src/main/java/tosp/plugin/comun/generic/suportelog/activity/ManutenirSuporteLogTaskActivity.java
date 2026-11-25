package tosp.plugin.comun.generic.suportelog.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.suportelog.model.SuporteLog;
import tosp.plugin.comun.generic.suportelog.model.SuporteLogDTO;
import tosp.plugin.comun.generic.suportelog.model.SuporteLogResourceDTO;
import tosp.plugin.comun.generic.suportelog.model.SuporteLogSpecification;

public class ManutenirSuporteLogTaskActivity extends CoMaintainTaskActivity<SuporteLog, SuporteLogDTO, SuporteLogSpecification, CoResource, SuporteLogResourceDTO> {
	
    public ManutenirSuporteLogTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, SuporteLog.class, SuporteLogDTO.class, SuporteLogSpecification.class, CoResource.class, SuporteLogResourceDTO.class);        
    }
    
}