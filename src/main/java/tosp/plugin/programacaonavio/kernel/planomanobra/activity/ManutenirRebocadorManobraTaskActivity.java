package tosp.plugin.programacaonavio.kernel.planomanobra.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobraDTO;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobraResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobraSpecification;

public class ManutenirRebocadorManobraTaskActivity extends CoMaintainTaskActivity<RebocadorManobra, RebocadorManobraDTO, RebocadorManobraSpecification, CoResource, RebocadorManobraResourceDTO> {

    public ManutenirRebocadorManobraTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, RebocadorManobra.class, RebocadorManobraDTO.class, RebocadorManobraSpecification.class, CoResource.class, RebocadorManobraResourceDTO.class);
    }
}
