package tosp.plugin.migracaojanela.kernel.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanela;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaDTO;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaResourceDTO;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class ManutenirMigracaoJanelaTaskActivity extends
        CoMaintainTaskActivity<MigracaoJanela, MigracaoJanelaDTO, MigracaoJanelaSpecification, CoResource, MigracaoJanelaResourceDTO> {

    private OperacaoJanelaSpecification aOperacaoJanelaSpecification;
    private ClienteSpecification aClienteSpecification;
    private OperacaoModalSpecification aOperacaoModalSpecification;

    public ManutenirMigracaoJanelaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, MigracaoJanela.class, MigracaoJanelaDTO.class, MigracaoJanelaSpecification.class,
                CoResource.class, MigracaoJanelaResourceDTO.class);

        aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
        aClienteSpecification = new ClienteSpecification(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean prepareTask() {

        if (KDPersistence.kdInsert.equals(aKDPersistence)) {

            if (aEntity.getTransporteMovimentoId() != null) {

                List<OperacaoModal> lCoOperacaoModal = aOperacaoModalSpecification
                        .findByTransporteMovimento(aEntity.getTransporteMovimentoId());
                if (lCoOperacaoModal.size() == 0) {
                    aCoMessageList.add(aCoLocalization.getMessage("errorDadosNavioIncompleto", KDType.kdError));
                } else if (lCoOperacaoModal.get(0).getTermino() != null) {
                    aCoMessageList.add(aCoLocalization.getMessage("errorNavioEncerrado", KDType.kdError));
                }
            }
        }

        return super.prepareTask();
    }

    @Override
    protected boolean preConditional() {

        if (!withError() && !KDPersistence.kdSelect.equals(aKDPersistence)) {
            OperacaoJanela lOperacaoJanelaOrigem = aOperacaoJanelaSpecification.findById(aEntity.getOperacaoJanelaOrigemId());
            OperacaoJanela lOperacaoJanelaDestino = aOperacaoJanelaSpecification.findById(aEntity.getOperacaoJanelaDestinoId());

            if (lOperacaoJanelaOrigem == null || lOperacaoJanelaDestino == null) {
                aCoMessageList.add(aCoLocalization.getMessage("errorDadosNavioIncompleto", KDType.kdError));
            } else if (!lOperacaoJanelaOrigem.getEstado().equals(OperacaoJanela.KDEstado.kdEncerrado)
                    && !lOperacaoJanelaDestino.getEstado().equals(OperacaoJanela.KDEstado.kdEmOperacao)) {
                aCoMessageList.add(aCoLocalization.getMessage("errorMigracaoJanelaOrigemEncerradaouDestinoSemInicio", KDType.kdError));
            } else {
                Cliente lClienteOrigem = aClienteSpecification.findByCliente(lOperacaoJanelaOrigem.getClienteId());
                Cliente lClienteDestino = aClienteSpecification.findByCliente(lOperacaoJanelaDestino.getClienteId());

                // caso as janelas não sejam do mesmo cliente ou não possuam vinculo através de matriz
                if (!(comparar(lClienteOrigem.getId(), lClienteDestino.getId())
                        || comparar(lClienteOrigem.getClienteIdMat(), lClienteDestino.getClienteIdMat())
                        || comparar(lClienteOrigem.getId(), lClienteDestino.getClienteIdMat())
                        || comparar(lClienteOrigem.getClienteIdMat(),lClienteDestino.getId()))) {
                    aCoMessageList.add(aCoLocalization.getMessage("errorJanelasNaoSaoDoMesmoClienteMatriz", KDType.kdError));
                }
            }

        }

        return super.preConditional();
    }
    
    private boolean comparar(Long a, Long b ) {
    	if(a == null || b == null) return false;
    	return a.equals(b);
    }

}
