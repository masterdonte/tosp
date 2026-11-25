package tosp.plugin.hardware.kernel.fluxocargageral.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.hardware.kernel.fluxocargageral.model.FluxoCargaGeral;
import tosp.plugin.hardware.kernel.fluxocargageral.model.FluxoCargaGeralDTO;
import tosp.plugin.hardware.kernel.fluxocargageral.model.FluxoCargaGeralResourceDTO;
import tosp.plugin.hardware.kernel.fluxocargageral.model.FluxoCargaGeralSpecification;
import tosp.product.alm.nucleus.generic.transportes.composicao.activity.IniciarTerminarComposicaoTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.composicao.activity.ManutenirComposicaoTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.composicao.activity.ManutenirComposicaoTransporteTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoDTO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteDTO;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoCarrier;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoCarrierSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class ManutenirFluxoCargaGeralTaskActivity extends CoMaintainTaskActivity<FluxoCargaGeral, FluxoCargaGeralDTO, FluxoCargaGeralSpecification, CoResource, FluxoCargaGeralResourceDTO> {

	private ManutenirComposicaoTaskActivity aComposicaoTask = null;
	private ManutenirComposicaoTransporteTaskActivity aComposicaoTransporteTask = null;
	private VeiculoCarrierSpecification aVeiculoCarrierSpecification = null;
	private IniciarTerminarComposicaoTaskActivity aIniciarTerminarComposicaoTaskActivity = null;
	private OperacaoJanelaSpecification aOperacaoJanelaSpecification = null;	
	private Composicao aComposicao;

	public ManutenirFluxoCargaGeralTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, FluxoCargaGeral.class, FluxoCargaGeralDTO.class, FluxoCargaGeralSpecification.class, CoResource.class, FluxoCargaGeralResourceDTO.class);
		aComposicaoTask = new ManutenirComposicaoTaskActivity(prCoContextExecution, prTransactionName);
		aComposicaoTransporteTask = new ManutenirComposicaoTransporteTaskActivity(prCoContextExecution, prTransactionName);
		aVeiculoCarrierSpecification = new VeiculoCarrierSpecification(prCoContextExecution, prTransactionName);
		aIniciarTerminarComposicaoTaskActivity = new IniciarTerminarComposicaoTaskActivity(prCoContextExecution, prTransactionName);
		aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean preConditional() {		
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			aHashMap.clear();
	        aHashMap.put("transporteMovimentoId", aEntity.getTransporteMovimentoId());
	        List<OperacaoJanela> lColOperacao = aOperacaoJanelaSpecification.findByFilter(aHashMap);	       
	        if (lColOperacao.isEmpty()) 
	        	this.aCoMessageList.add(aCoLocalization.getMessage("operacaoJanelaNaoEncontrada", KDType.kdError));
  
		}						
		return !withError();
	}

	@Override
	protected boolean semantic() {
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			salvarComposicao();
			if(!withError()) {
				salvarComposicaoTransporte();
			}        		                   
		}
		return super.semantic();
	}
	
	protected boolean posConditional() {
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {    		
			if(!aIniciarTerminarComposicaoTaskActivity.DoIniciar(aComposicao)) {
				this.aCoMessageList.addAll(aIniciarTerminarComposicaoTaskActivity.aCoMessageList);
			}		
		}
		return super.posConditional();
	}

	private void salvarComposicaoTransporte() {    	
		List<VeiculoCarrier> lColVeiculoCarrier = aVeiculoCarrierSpecification.findByField("carrierId", aDTO.getCarrierId());

		if(lColVeiculoCarrier.isEmpty())
			this.aCoMessageList.add(aCoLocalization.getMessage("erroCarrierSemVeiculoAssociado", KDType.kdError));

		if(withError()) return;

		for(VeiculoCarrier vc : lColVeiculoCarrier) {
			ComposicaoTransporteDTO lCompoTransDTO = new ComposicaoTransporteDTO();
			lCompoTransDTO.setTransporteId(vc.getVeiculoId());
			lCompoTransDTO.setComposicaoId(aEntity.getComposicaoId());
			lCompoTransDTO.setNroEixos(aDTO.getNroEixos());

			if(!aComposicaoTransporteTask.Do(lCompoTransDTO, KDPersistence.kdInsert)) {
				this.aCoMessageList.addAll(aComposicaoTransporteTask.aCoMessageList);
				return;
			}
		}    	    	
	}

	private void salvarComposicao() {
		ComposicaoDTO lComposicaoDTO = new ComposicaoDTO();
		lComposicaoDTO.setTipoComposicaoId(aDTO.getTipoComposicaoId());    	
		lComposicaoDTO.setCarrierId(aDTO.getCarrierId());    	
		lComposicaoDTO.setTransporteMovimentoId(aDTO.getTransporteMovimentoId());    	
		lComposicaoDTO.setModal(aDTO.getModal());
		lComposicaoDTO.setNome("COMPO_" + aDTO.getViewtransporteMovimentoId() + "_" + aDTO.getTransporteMovimentoId());    	
		if(!aComposicaoTask.Do(lComposicaoDTO, KDPersistence.kdInsert)) {
			this.aCoMessageList.addAll(aComposicaoTask.aCoMessageList);
		}else {
			aComposicao = aComposicaoTask.getEntity();
			aEntity.setComposicaoId(aComposicao.getId());
		}
	}

}
