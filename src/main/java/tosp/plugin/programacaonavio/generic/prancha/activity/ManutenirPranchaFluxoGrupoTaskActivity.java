package tosp.plugin.programacaonavio.generic.prancha.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupo;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupoDTO;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupoResourceDTO;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupoSpecification;

public class ManutenirPranchaFluxoGrupoTaskActivity extends
        CoMaintainTaskActivity<PranchaFluxoGrupo, PranchaFluxoGrupoDTO, PranchaFluxoGrupoSpecification, CoResource, PranchaFluxoGrupoResourceDTO> {

    public ManutenirPranchaFluxoGrupoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {

        super(prCoContextExecution, prTransactionName, PranchaFluxoGrupo.class, PranchaFluxoGrupoDTO.class,
                PranchaFluxoGrupoSpecification.class, CoResource.class, PranchaFluxoGrupoResourceDTO.class);

    }

    @Override
    protected boolean preConditional() {

        return !withError();
    }
}
