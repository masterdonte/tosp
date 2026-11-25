package tosp.plugin.programacaonavio.kernel.reatracacaonavio.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReaberturaJanela;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReaberturaJanelaDTO;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReaberturaJanelaResourceDTO;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReaberturaJanelaSpecification;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio.KDSituacao;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela.KDEstado;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class ReaberturaJanelaTaskActivity extends CoMaintainTaskActivity<ReaberturaJanela, ReaberturaJanelaDTO, ReaberturaJanelaSpecification, CoResource, ReaberturaJanelaResourceDTO> {

	private OperacaoJanelaSpecification aOperacaoJanelaSpecification = null;
	
	private OperacaoJanela aOperacaoJanela;

	public ReaberturaJanelaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, ReaberturaJanela.class, ReaberturaJanelaDTO.class, ReaberturaJanelaSpecification.class,
				CoResource.class, ReaberturaJanelaResourceDTO.class);
		aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);		
	}
	
	@Override
	protected boolean prepareTask() {
		if(aKDPersistence.equals(KDPersistence.kdSelect)) return !withError();
		
		aOperacaoJanela = aOperacaoJanelaSpecification.findById(aEntity.getOperacaoJanelaId());
		
		if(isPersistence(KDPersistence.kdInsert)) {
			aHashMap.clear();
			aHashMap.put("operacaoJanelaId", aEntity.getOperacaoJanelaId());
			aHashMap.put("situacao", KDSituacao.kdReaberto.ordinal());
			List<ReaberturaJanela> lCollection = aSpecification.findByFilter(aHashMap);
			
			if(lCollection.size() > 1) {
				error("msgGenericDetail", "Janela já foi reaberta e o processo de fechamento ainda está em andamento.");
			}
		}
		
		return super.prepareTask();
	}
	
	@Override
	protected boolean preConditional() {
		
		if(isPersistence(KDPersistence.kdInsert)) {			
			aEntity.setSituacao(KDSituacao.kdReaberto);
			aEntity.setTermino(aOperacaoJanela.getTermino());
			aEntity.setEstado(aOperacaoJanela.getEstado().ordinal());
			
			aOperacaoJanela.setEstado(KDEstado.kdEmOperacao);
			aOperacaoJanela.setTermino(null);
		}
		
		if(isPersistence(KDPersistence.kdUpdate)) {			
			aEntity.setSituacao(KDSituacao.kdConcluido);
			aOperacaoJanela.setTermino(aEntity.getTermino());
			aOperacaoJanela.setEstado(KDEstado.values()[aEntity.getEstado()]);					
		}
		
		return super.preConditional();
	}
	
	@Override
	protected boolean semantic() {		
		if(isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate))
			aSpecification.atualizarOperacaoJanela(aOperacaoJanela);
			
		return super.semantic();
	}
	
}
