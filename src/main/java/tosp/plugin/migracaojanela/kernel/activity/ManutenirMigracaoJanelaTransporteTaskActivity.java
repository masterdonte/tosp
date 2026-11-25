package tosp.plugin.migracaojanela.kernel.activity;

import java.util.List;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.Predicate;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaTransporte;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaTransporteDTO;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaTransporteResourceDTO;
import tosp.plugin.migracaojanela.kernel.model.MigracaoJanelaTransporteSpecification;
import tosp.product.alm.management.age.kernel.agendamento.model.Agendamento;
import tosp.product.alm.management.age.kernel.agendamento.model.AgendamentoSpecification;
import tosp.product.alm.management.age.kernel.agendamentomodal.model.JanelaModal;
import tosp.product.alm.management.age.kernel.agendamentomodal.model.JanelaModalSpecification;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBuffer;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBufferSpecification;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnalise;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnaliseSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;
import tosp.product.alm.nucleus.segregated.registro.model.RegistroTransporte;
import tosp.product.alm.nucleus.segregated.registro.model.RegistroTransporteSpecification;

public class ManutenirMigracaoJanelaTransporteTaskActivity extends
CoMaintainTaskActivity<MigracaoJanelaTransporte, MigracaoJanelaTransporteDTO, MigracaoJanelaTransporteSpecification, CoResource, MigracaoJanelaTransporteResourceDTO> {

	private AgendamentoSpecification aAgendamentoSpecification;
	private FluxoAnaliseSpecification aFluxoAnaliseSpecification;
	private RegistroTransporteSpecification aRegistroTransporteSpecification;
	private TransporteBufferSpecification aTransporteBufferSpecification;
	private JanelaModalSpecification aJanelaModalSpecification;
	private OperacaoJanelaSpecification aOperacaoJanelaSpecification;
	private Long aMercadoriaDestinoId = null;
	private Long aJanelaPlanoDestinoId = null;
	private Long aClienteDestinoId = null;

	public ManutenirMigracaoJanelaTransporteTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, MigracaoJanelaTransporte.class, MigracaoJanelaTransporteDTO.class,
				MigracaoJanelaTransporteSpecification.class, CoResource.class, MigracaoJanelaTransporteResourceDTO.class);
		aAgendamentoSpecification = new AgendamentoSpecification(prCoContextExecution, prTransactionName);
		aFluxoAnaliseSpecification = new FluxoAnaliseSpecification(prCoContextExecution, prTransactionName);
		aRegistroTransporteSpecification = new RegistroTransporteSpecification(prCoContextExecution, prTransactionName);
		aTransporteBufferSpecification = new TransporteBufferSpecification(prCoContextExecution, prTransactionName);
		aJanelaModalSpecification = new JanelaModalSpecification(prCoContextExecution, prTransactionName);
		aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		if(aKDPersistence.equals(KDPersistence.kdInsert)){
			JanelaModal lJanelaModal = aJanelaModalSpecification.findByUniqueField("operacaoJanelaId", aEntity.getJanelaDestinoId());												
			
			if(lJanelaModal == null) 
				this.aCoMessageList.add(aCoLocalization.getMessage("operacaoJanelaNaoEncontrada", KDType.kdError));			
			
			OperacaoJanela lOperacaoJanela = aOperacaoJanelaSpecification.findById(aEntity.getJanelaDestinoId());					
			
			if(lOperacaoJanela == null || lOperacaoJanela.getMercadoriaId() == null) 
				this.aCoMessageList.add(aCoLocalization.getMessage("ErroMercadoriaNaoEncontrado", KDType.kdError));			
			
			verificarVeiculoNaJanelaDestino(lJanelaModal.getId());			
			
			if(withError()) return false;
			
			aMercadoriaDestinoId = lOperacaoJanela.getMercadoriaId();							
			aJanelaPlanoDestinoId = lJanelaModal.getId();
			aClienteDestinoId = lOperacaoJanela.getClienteId();
			
			carregarDadosAgendamento();			
		}
		return !withError();
	}
		
	@Override
	protected boolean posConditional() {
		if(aKDPersistence.equals(KDPersistence.kdInsert)){			
			aSpecification.migrarVeiculo(aEntity.getTransporteBufferId(), aMercadoriaDestinoId, aJanelaPlanoDestinoId, aClienteDestinoId);
		}
		return super.posConditional();
	}
	
	private void verificarVeiculoNaJanelaDestino(Long prJanelaModalId){
		aHashMap.clear();						
        aHashMap.put("veiculoId", aEntity.getTransporteId());
        aHashMap.put("janelaPlanoId", prJanelaModalId);        
        List<TransporteBuffer> lColTBufferPrev = aTransporteBufferSpecification.findByFilter(aHashMap);
		if(lColTBufferPrev.isEmpty()){
			this.aCoMessageList.add(aCoLocalization.getMessage("erroTransporteNaoPrevisto", KDType.kdError));
		}else{
			aHashMap.put("vetado", Boolean.TRUE);
			List<TransporteBuffer> lColTBufferVet = aTransporteBufferSpecification.findByFilter(aHashMap);
			if(!lColTBufferVet.isEmpty()){
				this.aCoMessageList.add(aCoLocalization.getMessage("errorVeiculoVetadoJanelaDestino", KDType.kdError));
			}			
		}
	}
	
	private void carregarDadosAgendamento(){
		aHashMap.clear();
        aHashMap.put("transporteMovimentoId", aEntity.getTransporteMovimentoId());
       
        FluxoAnalise lFLuxoAnalise = (FluxoAnalise) CollectionUtils.find(aFluxoAnaliseSpecification.findByFilter(aHashMap), new Predicate() {           
			@Override
			public boolean evaluate(Object object) {
				FluxoAnalise fa = (FluxoAnalise) object;
				return fa.getAgendamentoId() != null;
			}
        });
        
		if (lFLuxoAnalise != null) {
			Agendamento lAgendamento = aAgendamentoSpecification.findById(lFLuxoAnalise.getAgendamentoId());
			if (lAgendamento != null) {
				aEntity.setAgendamentoId(lAgendamento.getId());
				RegistroTransporte lRegistroTransporte = aRegistroTransporteSpecification.findByAgendamentoId(lAgendamento.getId(), null);
				if (lRegistroTransporte != null) {
					aEntity.setMotoristaId(lRegistroTransporte.getCondutorId());
				}
			}			
		}else{
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		}
	}

}
