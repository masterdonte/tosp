package tosp.plugin.programacaonavio.kernel.reatracacaonavio.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReaberturaJanela;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio.KDSituacao;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavioDTO;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavioResourceDTO;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavioSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDEstado;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class ReatracacaoNavioTaskActivity extends CoMaintainTaskActivity<ReatracacaoNavio, ReatracacaoNavioDTO, ReatracacaoNavioSpecification, CoResource, ReatracacaoNavioResourceDTO> {

	private OperacaoModal aOperacaoModal;
	private TransporteMovimento aViagem;
	private TransporteMovimentoSpecification aViagemSpecification;
	private OperacaoModalSpecification aOperacaoSpecification = null;
	private ReaberturaJanelaTaskActivity aReaberturaJanelaTaskActivity = null;

	public ReatracacaoNavioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, ReatracacaoNavio.class, ReatracacaoNavioDTO.class, ReatracacaoNavioSpecification.class,
				CoResource.class, ReatracacaoNavioResourceDTO.class);			
		aOperacaoSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
		aViagemSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
		aReaberturaJanelaTaskActivity = new ReaberturaJanelaTaskActivity(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {
		if(aKDPersistence.equals(KDPersistence.kdSelect)) return !withError();
		
		aOperacaoModal = aOperacaoSpecification.findById(aEntity.getOperacaoId());
		aViagem = aViagemSpecification.findById(aOperacaoModal.getTransporteMovimentoId());
		
		if(isPersistence(KDPersistence.kdInsert))
			validacoesReatracacao();
		
		if(isPersistence(KDPersistence.kdUpdate) && aEntity.getSituacao().equals(KDSituacao.kdConcluido))
			error("msgGenericDetail", "Não é possivel realizar este procedimento para este registro (situação: <b>CONCLUÍDO</b> ).");
		
		
		return super.prepareTask();
	}
	
	@Override
	protected boolean preConditional() {
		
		if(isPersistence(KDPersistence.kdInsert)) { // A entidade ja vem com o ID da operacao la da tela
			aEntity.setSituacao(KDSituacao.kdReaberto);
			aEntity.setViagemId(aViagem.getId());   // Guardando o ID pra facilitar a busca do nome no ResourceDTO
			
			aEntity.setTermino(aOperacaoModal.getTermino());
			aEntity.setEncerrado(aOperacaoModal.getEncerrado());
			aEntity.setDesatracacao(aOperacaoModal.getDesatracacao());
			aEntity.setEstadoOperacao(aOperacaoModal.getEstado().ordinal());
			
			aEntity.setSaida(aViagem.getSaida());
			aEntity.setEstadoViagem(aViagem.getEstado().ordinal());
			
			aOperacaoModal.setTermino(null);
			aOperacaoModal.setEncerrado(null);
			aOperacaoModal.setDesatracacao(null);
			aOperacaoModal.setEstado(KDEstado.kdEmOperacao);
			
			aViagem.setSaida(null);
			aViagem.setEstado(TransporteMovimento.KDEstado.kdEmOperacao);
		}
				 
		
		if(isPersistence(KDPersistence.kdUpdate)) {			
			aEntity.setSituacao(KDSituacao.kdConcluido);
			
			aOperacaoModal.setTermino(aEntity.getTermino());
			aOperacaoModal.setEncerrado(aEntity.getEncerrado());
			aOperacaoModal.setDesatracacao(aEntity.getDesatracacao());
			aOperacaoModal.setEstado(KDEstado.values()[aEntity.getEstadoOperacao()]);
			
			aViagem.setSaida(aEntity.getSaida());
			aViagem.setEstado(TransporteMovimento.KDEstado.values()[aEntity.getEstadoViagem()]);			
		}
		
		return super.preConditional();
	}
	
	@Override
	protected boolean semantic() {		
		if(isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)) {
			aSpecification.atualizarOperacaoModal(aOperacaoModal);
			aSpecification.atualizarViagem(aViagem);
		}
		
		if(isPersistence(KDPersistence.kdUpdate)) {
			List<ReaberturaJanela> lJanelas = aSpecification.findJanelasReabertas(aEntity.getId());
			for(ReaberturaJanela janela : lJanelas) {
				aReaberturaJanelaTaskActivity.Do(janela, aKDPersistence);
				aCoMessageList.addAll(aReaberturaJanelaTaskActivity.aCoMessageList);
			}
		}
			
		return super.semantic();
	}
	
	private void validacoesReatracacao() {		
		
		KDEstado lEstado = aOperacaoModal.getEstado();
		boolean lIsValido = lEstado.equals(KDEstado.kdDesatracado) || lEstado.equals(KDEstado.kdEncerrado) || lEstado.equals(KDEstado.kdSaido);
		
		if(lIsValido == false) 
			error("msgGenericDetail", "Estado da operação inadequado para reatracação");
		
		if(withError()) return;
					
		aHashMap.clear();
		aHashMap.put("transporteMovimentoId", aViagem.getId());
		aHashMap.put("emOperacao", Boolean.TRUE);
		List<OperacaoModal> lColOperacao = aOperacaoSpecification.findByFilter(aHashMap);
		
		if(lColOperacao.size() > 0)
			error("msgGenericDetail", "Já existe uma operação iniciada para essa viagem. Só pode existir uma operação rodando por vez.");
		
	}
	
}
