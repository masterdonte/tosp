package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolido;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoSpecification;

public class TratarPlanoMovimentacaoTaskActivity extends
        CoMaintainTaskActivity<PlanoMovimentacao, PlanoMovimentacaoDTO, PlanoMovimentacaoSpecification, CoResource, PlanoMovimentacaoResourceDTO> {

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public TratarPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName, Class prEntityClass,
            Class prDTOClass, Class prSpecificationClass, Class prResourceClass, Class prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);

    }

    public TratarPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        this(prCoContextExecution, prTransactionName, IPMGranelSolido.class, IPMGranelSolidoDTO.class, IPMGranelSolidoSpecification.class,
                CoResource.class, IPMGranelSolidoResourceDTO.class);
    }

}