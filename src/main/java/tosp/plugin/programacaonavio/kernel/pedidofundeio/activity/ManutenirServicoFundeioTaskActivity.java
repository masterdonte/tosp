package tosp.plugin.programacaonavio.kernel.pedidofundeio.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeio;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeioDTO;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeioResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeioSpecification;

public class ManutenirServicoFundeioTaskActivity extends
        CoMaintainTaskActivity<ServicoFundeio, ServicoFundeioDTO, ServicoFundeioSpecification, CoResource, ServicoFundeioResourceDTO> {

    public ManutenirServicoFundeioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, ServicoFundeio.class, ServicoFundeioDTO.class, ServicoFundeioSpecification.class,
                CoResource.class, ServicoFundeioResourceDTO.class);

    }
}
