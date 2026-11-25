package tosp.plugin.programacaonavio.kernel.lineup.activity;

import java.util.List;

import org.joda.time.LocalDateTime;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpResourceDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.ManutenirPedidoAtracacaoTaskActivity;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.activity.ManutenirTransporteMovimentoTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

@SuppressWarnings("rawtypes")
public class ManutenirLineUpTaskActivity
        extends CoMaintainTaskActivity<LineUp, LineUpDTO, LineUpSpecification, CoResource, LineUpResourceDTO> {

    private TransporteMovimentoSpecification aTransporteMovimentoSpecification;
    // private OperacaoNavioSpecification aOperacaoNavioSpecification;
    private OperacaoModalSpecification aOperacaoModalSpecification;
    
	private ManutenirTransporteMovimentoTaskActivity aManutenirTransporteMovimentoTaskActivity;
    private ManutenirPedidoAtracacaoTaskActivity aManutenirPedidoAtracacaoTaskActivity;

    public ManutenirLineUpTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, LineUp.class, LineUpDTO.class, LineUpSpecification.class, CoResource.class,
                LineUpResourceDTO.class);
        aTransporteMovimentoSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
        aManutenirTransporteMovimentoTaskActivity = new ManutenirTransporteMovimentoTaskActivity(prCoContextExecution, prTransactionName);
        // aOperacaoNavioSpecification = new OperacaoNavioSpecification(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);

        aManutenirPedidoAtracacaoTaskActivity = new ManutenirPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
    }

    @Override
    protected boolean posConditional() {

        if (!KDPersistence.kdSelect.equals(aKDPersistence)) {
            PedidoAtracacaoSpecification lPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(aCoContextExecution,
                    aTransactionName);
            PedidoAtracacao lPedidoAtracacao = lPedidoAtracacaoSpecification.findById(aEntity.getPedidoAtracacaoId());
          
            // caso o navio esteja atracado ou o navio esteja com POB, ancorado e é a primeira atracação dele,
            // não é possível setar manualmente o berço
            if (aEntity.getSituacao().equals(KDSituacao.kdAtracado)
                    || (aEntity.getABordoPOB() != null && lPedidoAtracacao.getAtracacao() == null
                            && aEntity.getSituacao().equals(KDSituacao.kdAncorado))
                    || LineUp.KDTipo.kdAutomatico.equals(aEntity.getTipo())) {
                lPedidoAtracacao.setFluxoGrupoId(aEntity.getFluxoGrupoIdAut());
            } else {
                lPedidoAtracacao.setFluxoGrupoId(aEntity.getFluxoGrupoIdMan());
            }

            lPedidoAtracacao.setPrevisaoAtracacao(aEntity.getAAtracacao());

            if (aEntity.getMSaida() != null) {
                lPedidoAtracacao.setPrevisaoSaida(aEntity.getMSaida());
            } else if (aEntity.getSituacao().equals(KDSituacao.kdAtracado)) {
                lPedidoAtracacao.setPrevisaoSaida(LocalDateTime.now().plusMinutes(aEntity.getSaida()).toDate());
            } else {
                lPedidoAtracacao.setPrevisaoSaida(new LocalDateTime(aEntity.getAAtracacao()).plusMinutes(aEntity.getSaida()).toDate());
                lPedidoAtracacao.setPrevisaoSaidaInterno(lPedidoAtracacao.getPrevisaoSaida());
            }

            
            aCoContextExecution.put(ConstantEmap.TASK_MANUTENIR_LINEUP, true);
           
            
            TransporteMovimento lTransporteMovimento =null;
            if (lPedidoAtracacao.getNavioMovimentoId() != null && KDPersistence.kdInsert.equals(aKDPersistence)) {
            	lTransporteMovimento= aTransporteMovimentoSpecification.findById(lPedidoAtracacao.getNavioMovimentoId());
            }
            
            OperacaoModal lOperacaoModal=null;
            if(lTransporteMovimento!=null) {
            	 aHashMap.clear();
                 aHashMap.put("transporteMovimentoId", lTransporteMovimento.getId());
                 List<OperacaoModal>  lCoOperacaoModal = aOperacaoModalSpecification.findByFilter(aHashMap);
                if(lCoOperacaoModal!=null && lCoOperacaoModal.size() > 0) {
                	 lOperacaoModal = lCoOperacaoModal.get(0);
                 }	 
            }
           
            
            if (!aManutenirPedidoAtracacaoTaskActivity.Do(lPedidoAtracacao, KDPersistence.kdUpdate)) {
                this.aCoMessageList.addAll(aManutenirPedidoAtracacaoTaskActivity.aCoMessageList);
                if(lTransporteMovimento!=null) {
                	this.aCoMessageList.add("Erro no pedido de atracação: " + lTransporteMovimento.getNomeTransporte() ,KDType.kdError, "");
                }else {
                	this.aCoMessageList.add("Erro no pedido de atracação: " + lPedidoAtracacao.getId() ,KDType.kdError, "");	
                }
                
            } 
            
            if (!withError() && lTransporteMovimento!=null && (lOperacaoModal==null || lOperacaoModal.getTermino() == null)) {
            	lTransporteMovimento.setPrevisaoSaida(lPedidoAtracacao.getPrevisaoSaida());
                if (!aManutenirTransporteMovimentoTaskActivity.Do(lTransporteMovimento, KDPersistence.kdUpdate)) {
                    this.aCoMessageList.addList(aManutenirTransporteMovimentoTaskActivity.aCoMessageList);
                    this.aCoMessageList.add("Erro no transportemovimento: " + lTransporteMovimento.getNomeTransporte() ,KDType.kdError, "");
                }
                
               
            }
        }

        return !withError() && super.posConditional();
    }

}
