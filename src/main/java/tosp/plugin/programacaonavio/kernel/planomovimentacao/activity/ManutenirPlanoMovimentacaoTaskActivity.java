package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import java.util.Date;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoSpecification;

public class ManutenirPlanoMovimentacaoTaskActivity extends
        CoMaintainTaskActivity<PlanoMovimentacao, PlanoMovimentacaoDTO, PlanoMovimentacaoSpecification, CoResource, PlanoMovimentacaoResourceDTO> {

    private PlanoMovimentacao aPlanoMovimentacao;

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public ManutenirPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName, Class prEntityClass,
            Class prDTOClass, Class prSpecificationClass, Class prResourceClass, Class prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);

    }

    public ManutenirPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        this(prCoContextExecution, prTransactionName, PlanoMovimentacao.class, PlanoMovimentacaoDTO.class,
                PlanoMovimentacaoSpecification.class, CoResource.class, PlanoMovimentacaoResourceDTO.class);

    }

    @Override
    public boolean prepareTask() {

        PlanoMovimentacao lPlanoMovimentacao = aSpecification.getPlanoMovimentacao(aEntity.getPedidoAtracacaoId());
        if (lPlanoMovimentacao != null) {
            aPlanoMovimentacao = (PlanoMovimentacao) lPlanoMovimentacao.clone();
        } else if (!KDPersistence.kdSelect.equals(aKDPersistence) && !KDPersistence.kdState.equals(aKDPersistence)) {
            aKDPersistence = KDPersistence.kdInsert;
        }
        if (KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence)) {
            if (lPlanoMovimentacao != null) {
                aEntity = lPlanoMovimentacao;
            }
            aEntity.setEstado(KDEstado.kdProposto);
        }
        aEntity.setEstadoData(new Date());
        return !withError();
    }

    @Override
    public boolean preConditional() {

        boolean isUpdate = KDPersistence.kdUpdate.equals(aKDPersistence);
        boolean isDelete = KDPersistence.kdDelete.equals(aKDPersistence);
        boolean isState = KDPersistence.kdState.equals(aKDPersistence);
        boolean isInsert = KDPersistence.kdInsert.equals(aKDPersistence);

        if (!isInsert) {
            if ((isUpdate || isDelete)) {
                if (aPlanoMovimentacao == null || KDEstado.kdProcessado.equals(aPlanoMovimentacao.getEstado()) ) {
                    this.aCoMessageList.add(aCoLocalization.getMessage("errorAtualizarPlanoMovimentacao", KDType.kdError));
                }
            } else if (isState && !withError()) {
                if (!((PlanoMovimentacao) aEntity).isValidState(aPlanoMovimentacao, KDPersistence.kdState)) {
                    this.aCoMessageList.add(aCoLocalization.getMessage("InvalidStateEntity", KDType.kdError));
                }
            }
        }

        return !withError();

    }

}
