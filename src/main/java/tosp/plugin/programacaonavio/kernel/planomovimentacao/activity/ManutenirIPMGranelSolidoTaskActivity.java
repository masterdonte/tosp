package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolido;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDOperacaoModal;

@SuppressWarnings("rawtypes")
public class ManutenirIPMGranelSolidoTaskActivity<T extends IPMGranelSolido, S extends IPMGranelSolidoDTO, U extends CoSpecification<T>, V extends CoResource, W extends IPMGranelSolidoResourceDTO>
        extends ManutenirItemPlanoMovimentacaoTaskActivity<T, S, U, V, W> {

    private IPMGranelSolidoSpecification aIpmGranelSolidoSpecification;

    public ManutenirIPMGranelSolidoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, IPMGranelSolido.class, IPMGranelSolidoDTO.class, IPMGranelSolidoSpecification.class,
                CoResource.class, IPMGranelSolidoResourceDTO.class);
        aIpmGranelSolidoSpecification = new IPMGranelSolidoSpecification(prCoContextExecution, prTransactionName);

    }

    public ManutenirIPMGranelSolidoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName, Class prEntityClass,
            Class prDTOClass, Class prSpecificationClass, Class prResourceClass, Class prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);
        aIpmGranelSolidoSpecification = new IPMGranelSolidoSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean prepareTask() {
        if (KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence)) {
            if (aCoQueryObject != null) {
                List<IPMGranelSolidoDTO> lCoPMDTO = aCoQueryObject.fromType(IPMGranelSolidoDTO.class);
                if (lCoPMDTO.isEmpty()) {
                    this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
                } else {
                    Long lPedidoAtracacaoId = ((IPMGranelSolidoDTO) lCoPMDTO.get(0)).getPedidoAtracacaoId();
                    aPlanoMovimentacao.setPedidoAtracacaoId(lPedidoAtracacaoId);
                }
            } else {
                Long lPedidoAtracacaoId = aEntity.getPedidoAtracacaoId();
                aPlanoMovimentacao.setPedidoAtracacaoId(lPedidoAtracacaoId);
            }

        }
        super.prepareTask();
        return !withError();
    }

    @Override
    protected boolean preConditional() {

        if (KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence)) {
            if (super.preConditional()) {
                verificarRegrasGranelSolido();
            }
        }

        return !withError();
    }

    private void verificarRegrasGranelSolido() {
        IPMGranelSolido lIpmGranelSolido = (IPMGranelSolido) aEntity;
        Long lPlanoMovimentacaoId = lIpmGranelSolido.getPlanoMovimentacaoId();
        String lPorao = lIpmGranelSolido.getPorao();
        KDOperacaoModal lOperacaoModal = lIpmGranelSolido.getOperacaoModal();
        Long lIPMGranelSolidoId = lIpmGranelSolido.getId();
        boolean hasIPMGranelSolido = aIpmGranelSolidoSpecification.hasPlanoMovimentacaoPoraoSaved(lPlanoMovimentacaoId, lOperacaoModal,
                lPorao, lIPMGranelSolidoId);
        if (hasIPMGranelSolido) {
            aCoMessageList.add(aCoLocalization.getMessage("erroPoraoCadastrado", KDType.kdError));
        }

//        Long lNCM = lIpmGranelSolido.getNcmId();
//        String lMarca = lIpmGranelSolido.getMarca();
//        boolean flag = aIpmGranelSolidoSpecification.hasNcmMarcaSaved(lPlanoMovimentacaoId, lNCM, lMarca);
//        if (!flag) { // se não tiver nenhum item com o NCM e marca passado, deve informar o erro
//            aCoMessageList.add(aCoLocalization.getMessage("erroNcmNaoEncontrado", KDType.kdError));
//        }

        boolean isOperacaoModalCorreto = aIpmGranelSolidoSpecification.isOperacaoModalCorreto(lPlanoMovimentacaoId,
                lIpmGranelSolido.getOperacaoModal());
        if (!isOperacaoModalCorreto) { // se não tiver nenhum item com o NCM e marca passado, deve informar o erro
            aCoMessageList.add(aCoLocalization.getMessage("errorOperacaoModalIncorreto", KDType.kdError));
        }
    }
}
