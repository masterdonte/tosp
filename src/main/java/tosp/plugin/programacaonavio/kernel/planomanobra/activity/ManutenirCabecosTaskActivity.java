package tosp.plugin.programacaonavio.kernel.planomanobra.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.Cabecos;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.CabecosDTO;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.CabecosResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.CabecosSpecification;

public class ManutenirCabecosTaskActivity extends CoMaintainTaskActivity<Cabecos, CabecosDTO, CabecosSpecification, CoResource, CabecosResourceDTO> {

    public ManutenirCabecosTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, Cabecos.class, CabecosDTO.class, CabecosSpecification.class,
                CoResource.class, CabecosResourceDTO.class);       
    }

}
