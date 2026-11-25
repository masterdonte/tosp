package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacaoSpecification;

public class ManutenirTarifaPedidoAtracacaoTaskActivity extends
        CoMaintainTaskActivity<TarifaPedidoAtracacao, TarifaPedidoAtracacaoDTO, TarifaPedidoAtracacaoSpecification, CoResource, TarifaPedidoAtracacaoResourceDTO> {

    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification = null;

    public ManutenirTarifaPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, TarifaPedidoAtracacao.class, TarifaPedidoAtracacaoDTO.class,
                TarifaPedidoAtracacaoSpecification.class, CoResource.class, TarifaPedidoAtracacaoResourceDTO.class);
        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean preConditional() {
        if (aKDPersistence.equals(KDPersistence.kdSelect)) return !withError();
   
        boolean lUserInterno = false;
        boolean lHasDesatracacao = aPedidoAtracacaoSpecification.existeTipoManobraDesatracacao(aEntity.getPedidoAtracacaoId());
        
        if(aCoQueryObject != null) {
        	 TarifaPedidoAtracacaoDTO tpa = aCoQueryObject.fromType(TarifaPedidoAtracacaoDTO.class).get(0);
        	 lUserInterno = (tpa != null && tpa.isUsuarioInterno());
        }
        
        if (lHasDesatracacao && lUserInterno == false) {// Usuários internos podem alterar mesmo apos a desatracacao. COPLA makes mistakes all the time
        	this.aCoMessageList.add(aCoLocalization.getMessage("estadoProibidoAlterar", KDType.kdError));        	
        }
   
        return !withError();
    }

}
