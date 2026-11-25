package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamento;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoSpecification;

public class ManutenirIPMGSSequenciamentoTaskActivity extends
        CoMaintainTaskActivity<IPMGSSequenciamento, IPMGSSequenciamentoDTO, IPMGSSequenciamentoSpecification, CoResource, IPMGSSequenciamentoResourceDTO> {

    private IPMGSSequenciamentoSpecification aIpmgsSequenciamentoSpecification = null;
//    private IPMGranelSolidoSpecification aIPMGranelSolidoSpecification = null;
//    private PlanoMovimentacaoSpecification aPlanoMovimentacaoSpecification = null;
//    private ItemPedidoAtracacaoSpecification aItemPedidoAtracacaoSpecification = null;

    public ManutenirIPMGSSequenciamentoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName,
            Class<IPMGSSequenciamento> prEntityClass, Class<IPMGSSequenciamentoDTO> prDTOClass,
            Class<IPMGSSequenciamentoSpecification> prSpecificationClass, Class<CoResource> prResourceClass,
            Class<IPMGSSequenciamentoResourceDTO> prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);
        aIpmgsSequenciamentoSpecification = new IPMGSSequenciamentoSpecification(prCoContextExecution, prTransactionName);
//        aIPMGranelSolidoSpecification = new IPMGranelSolidoSpecification(prCoContextExecution, prTransactionName);
//        aItemPedidoAtracacaoSpecification = new ItemPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
//        aPlanoMovimentacaoSpecification = new PlanoMovimentacaoSpecification(prCoContextExecution, prTransactionName);
    }

    public ManutenirIPMGSSequenciamentoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        this(prCoContextExecution, prTransactionName, IPMGSSequenciamento.class, IPMGSSequenciamentoDTO.class,
                IPMGSSequenciamentoSpecification.class, CoResource.class, IPMGSSequenciamentoResourceDTO.class);

    }

    @Override
    protected boolean prepareTask() {

        if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
            Long loperadorModalId = aEntity.getOperadorModalId();
            Long lFila = aEntity.getFila();
            Double lTempo = aEntity.getTempo();
            Double lDeslocamento = aEntity.getDeslocamento();
            Long lSequencia = aEntity.getSequencia();
            Long lPeso = aEntity.getPeso();
            aEntity = aSpecification.findById(aEntity.getId());
            if (aEntity == null) {
                this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
            } else {
                aEntity.setOperadorModalId(loperadorModalId);
                aEntity.setFila(lFila);
                aEntity.setTempo(lTempo);
                aEntity.setDeslocamento(lDeslocamento);
                aEntity.setSequencia(lSequencia);
                aEntity.setPeso(lPeso);
            }

        }

        return !withError();
    }

    @Override
    protected boolean preConditional() {
        if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
            verificaRegrasAlteracao();
        }
        return !withError();
    }

    private void verificaRegrasAlteracao() {

        Long lFila = aEntity.getFila();
        Long lSequencia = aEntity.getSequencia();
        Long lIPMGranelSolidoId = aEntity.getIpmGranelSolidoId();
        Long lSequenciamentoId = aEntity.getId();
        if (!aIpmgsSequenciamentoSpecification.findSequenciamento(lFila, lSequencia, lIPMGranelSolidoId, lSequenciamentoId).isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorJaExisteSequenciaNestaFila", KDType.kdError));
        }
//
//        IPMGranelSolido lIPMGranelSolido = aIPMGranelSolidoSpecification.findById(lIPMGranelSolidoId);
//        if (lIPMGranelSolido != null) {
//            PlanoMovimentacao lPlanoMovimentacao = aPlanoMovimentacaoSpecification.findById(lIPMGranelSolido.getPlanoMovimentacaoId());
//            if (lPlanoMovimentacao != null) {
//                Long lOperadorModalId = aEntity.getOperadorModalId();
//                aHashMap.clear();
//                aHashMap.put("pedidoAtracacaoId", lPlanoMovimentacao.getPedidoAtracacaoId());
//                aHashMap.put("ncmId", lIPMGranelSolido.getNcmId());
//                aHashMap.put("marca", lIPMGranelSolido.getMarca());
//                aHashMap.put("operadorModalId", lOperadorModalId);
//
//                List<ItemPedidoAtracacao> lItemPedidoAtracacao = aItemPedidoAtracacaoSpecification.findByFilter(aHashMap);
//                if (lItemPedidoAtracacao.isEmpty()) {
//                    this.aCoMessageList.add(aCoLocalization.getMessage("errorOperadorModalNaoEstaVinculadoAEstaCarga", KDType.kdError));
//                }
//            }
//        }
    }

    @Override
    public String getResult() {
        if (aKDPersistence == null) {
            return CoJSON.toJSON(this.aCoMessageList);
        }
        return super.getResult();
    }

}