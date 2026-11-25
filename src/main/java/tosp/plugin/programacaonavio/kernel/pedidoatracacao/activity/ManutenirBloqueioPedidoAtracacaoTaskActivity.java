package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.util.Date;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;

public class ManutenirBloqueioPedidoAtracacaoTaskActivity extends
        CoMaintainTaskActivity<BloqueioPedidoAtracacao, BloqueioPedidoAtracacaoDTO, BloqueioPedidoAtracacaoSpecification, CoResource, BloqueioPedidoAtracacaoResourceDTO> {

    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification;

    public ManutenirBloqueioPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, BloqueioPedidoAtracacao.class, BloqueioPedidoAtracacaoDTO.class,
                BloqueioPedidoAtracacaoSpecification.class, CoResource.class, BloqueioPedidoAtracacaoResourceDTO.class);

        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
    }
    
    @Override
    protected boolean prepareTask() {
    	if (KDPersistence.kdInsert.equals(aKDPersistence)) {
            if (aEntity.getDesbloqueio() != null) {
            	this.aCoMessageList.add(aCoLocalization.getMessage("errorDesbloqPedidoNaoPermitidoInclusao", KDType.kdError));
            } else {
                aEntity.setBloqueio(new Date());
                aEntity.setUsuarioIdBlo(getCoSession().getCoUserId());
            }
        }

        if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
            if (aEntity.getDesbloqueio() != null) {
            	this.aCoMessageList.add(aCoLocalization.getMessage("errorBloqueioPedidoJaDesbloqueado", KDType.kdError));                	
            } else {
                aEntity.setDesbloqueio(new Date());
                aEntity.setUsuarioIdDes(getCoSession().getCoUserId());
            }
        }
    	
        return !withError();
    }

    @Override
    protected boolean preConditional() {

        if (KDPersistence.kdDelete.equals(aKDPersistence)) {
        	this.aCoMessageList.add(aCoLocalization.getMessage("errorRegistroBloqueioNaoPodeSerExcluido", KDType.kdError));        	
        }

        if (KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence)) {
            PedidoAtracacao lPedidoAtracacao = aPedidoAtracacaoSpecification.findById(aEntity.getPedidoAtracacaoId());
            if (lPedidoAtracacao == null) {
            	this.aCoMessageList.add(aCoLocalization.getMessage("errorPedidoAtracacaoNaoEncontrado", KDType.kdError));
            } else {
                if (lPedidoAtracacao.getEstado() == PedidoAtracacao.KDEstado.kdCancelado || lPedidoAtracacao.getEstado() == PedidoAtracacao.KDEstado.kdEncerrado) {
                	this.aCoMessageList.add(aCoLocalization.getMessage("errorPedidoAtracacaoNaoPodeSerBloqueado", KDType.kdError));              
                }
            }
        }

        return !withError();
    }
}
