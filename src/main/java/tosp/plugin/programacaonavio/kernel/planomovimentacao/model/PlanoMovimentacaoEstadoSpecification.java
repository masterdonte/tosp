package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class PlanoMovimentacaoEstadoSpecification extends CoSpecification<PlanoMovimentacaoEstado> {

    public PlanoMovimentacaoEstadoSpecification(CoContextExecution prCoContextExecution, Class<PlanoMovimentacaoEstado> prTClass,
            String prTransactionName) {
        super(prCoContextExecution, prTClass, prTransactionName);
    }
}