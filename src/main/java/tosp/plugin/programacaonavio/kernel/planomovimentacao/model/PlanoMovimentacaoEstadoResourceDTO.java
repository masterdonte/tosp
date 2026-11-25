package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class PlanoMovimentacaoEstadoResourceDTO extends CoResourceDTO {

    public PlanoMovimentacaoEstadoResourceDTO(PlanoMovimentacaoEstadoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
    }

}
