package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;


import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class ItemPlanoMovimentacaoSpecification extends CoSpecification<ItemPlanoMovimentacao> {

    public ItemPlanoMovimentacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ItemPlanoMovimentacao.class, prTransactionName);
    }

   

}
