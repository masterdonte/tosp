package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import java.util.List;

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
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoSpecification;

public class TratarItemPlanoMovimentacaoTaskActivity<T extends ItemPlanoMovimentacao, S extends ItemPlanoMovimentacaoDTO, U extends CoSpecification<T>, V extends CoResource, W extends ItemPlanoMovimentacaoResourceDTO>
        extends CoMaintainTaskActivity<T, S, U, V, W> {

    protected PlanoMovimentacaoSpecification aPlanoMovimentacaoSpecification;
    protected ItemPlanoMovimentacaoDTO aItemPlanoMotimentacaoDTO;
    protected KDEstado aEstado;
    protected PlanoMovimentacao aPlanoMovimentacao;
    protected ManutenirPlanoMovimentacaoTaskActivity aManutenirPlanoMovimentacaoTaskActivity;

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public TratarItemPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName, Class prEntityClass,
            Class prDTOClass, Class prSpecificationClass, Class prResourceClass, Class prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);

        aPlanoMovimentacaoSpecification = new PlanoMovimentacaoSpecification(prCoContextExecution, prTransactionName);
        aManutenirPlanoMovimentacaoTaskActivity = new ManutenirPlanoMovimentacaoTaskActivity(prCoContextExecution, prTransactionName);
    }

    public TratarItemPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        this(prCoContextExecution, prTransactionName, IPMGranelSolido.class, IPMGranelSolidoDTO.class, IPMGranelSolidoSpecification.class,
                CoResource.class, IPMGranelSolidoResourceDTO.class);
    }

    @Override
    protected boolean prepareTask() {

        List<ItemPlanoMovimentacaoDTO> lCoMMDTO = aCoQueryObject.fromType(ItemPlanoMovimentacaoDTO.class);
        if (lCoMMDTO.isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        } else {
            aItemPlanoMotimentacaoDTO = lCoMMDTO.get(0);
            List<PlanoMovimentacao> lPlanoMovimentacao = aPlanoMovimentacaoSpecification.findByField("pedidoAtracacaoId",
                    aItemPlanoMotimentacaoDTO.getPedidoAtracacaoId());
            if (lPlanoMovimentacao.isEmpty()) {
                this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
            } else {
                aPlanoMovimentacao = lPlanoMovimentacao.get(0);
            }
        }

        return !withError();
    }

    @Override
    protected boolean preConditional() {

        return !withError();
    }

    @Override
    protected boolean semantic() {
        PlanoMovimentacaoDTO lPlanoMovimentacaoDTO = new PlanoMovimentacaoDTO();
        lPlanoMovimentacaoDTO.setEstado(aEstado);
        lPlanoMovimentacaoDTO.setId(aPlanoMovimentacao.getId());
        lPlanoMovimentacaoDTO.setPedidoAtracacaoId(aPlanoMovimentacao.getPedidoAtracacaoId());

        if (!aManutenirPlanoMovimentacaoTaskActivity.Do(lPlanoMovimentacaoDTO, KDPersistence.kdState))
            this.aCoMessageList.addList(aManutenirPlanoMovimentacaoTaskActivity.aCoMessageList);

        return !withError();
    }

}
