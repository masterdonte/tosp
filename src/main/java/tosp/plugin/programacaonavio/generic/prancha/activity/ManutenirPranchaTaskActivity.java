package tosp.plugin.programacaonavio.generic.prancha.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.generic.prancha.model.Prancha;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaDTO;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaResourceDTO;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaSpecification;

public class ManutenirPranchaTaskActivity
        extends CoMaintainTaskActivity<Prancha, PranchaDTO, PranchaSpecification, CoResource, PranchaResourceDTO> {
    public ManutenirPranchaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, Prancha.class, PranchaDTO.class, PranchaSpecification.class, CoResource.class,
                PranchaResourceDTO.class);
    }
}
