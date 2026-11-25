package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolido;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.ItemPlanoMovimentacao;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.ItemPlanoMovimentacaoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.ItemPlanoMovimentacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoSpecification;

public class ManutenirItemPlanoMovimentacaoTaskActivity<T extends ItemPlanoMovimentacao, S extends ItemPlanoMovimentacaoDTO, U extends CoSpecification<T>, V extends CoResource, W extends ItemPlanoMovimentacaoResourceDTO>
        extends CoMaintainTaskActivity<T, S, U, V, W> {

    protected PlanoMovimentacao aPlanoMovimentacao;
    protected PlanoMovimentacaoSpecification aPlanoMovimentacaoSpecification;

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public ManutenirItemPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName,
            Class prEntityClass, Class prDTOClass, Class prSpecificationClass, Class prResourceClass, Class prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);
        aPlanoMovimentacao = new PlanoMovimentacao();
        aPlanoMovimentacaoSpecification = new PlanoMovimentacaoSpecification(prCoContextExecution, prTransactionName);

    }

    public ManutenirItemPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        this(prCoContextExecution, prTransactionName, IPMGranelSolido.class, IPMGranelSolidoDTO.class, IPMGranelSolidoSpecification.class,
                CoResource.class, IPMGranelSolidoResourceDTO.class);
    }

    @Override
    protected boolean prepareTask() {
        if (aKDPersistence.equals(KDPersistence.kdInsert)) {
            vincularPlanoMovimentacao();
        }
        return !withError();
    }

    @Override
    protected boolean preConditional() {

        return !withError();
    }

    private void vincularPlanoMovimentacao() {
        PlanoMovimentacao lPlanoMovimentacao = aPlanoMovimentacaoSpecification
                .getPlanoMovimentacao(aPlanoMovimentacao.getPedidoAtracacaoId());
        if (lPlanoMovimentacao != null) {
            aEntity.setPlanoMovimentacaoId(lPlanoMovimentacao.getId());
        } else {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        }

    }

}