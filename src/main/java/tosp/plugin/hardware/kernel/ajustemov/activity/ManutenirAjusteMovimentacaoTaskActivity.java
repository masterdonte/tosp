package tosp.plugin.hardware.kernel.ajustemov.activity;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.segregated.coreverse.activity.MaintainCoReverseTaskActivity;
import tosp.foundation.core.segregated.coreverse.activity.MaintainCoReverseValueTaskActivity;
import tosp.foundation.core.segregated.coreverse.model.CoReverse;
import tosp.foundation.core.segregated.coreverse.model.CoReverseSpecification;
import tosp.foundation.core.segregated.coreverse.model.CoReverseValue;
import tosp.foundation.core.segregated.coreverse.model.CoReverseValueSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao.KDEstado;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoDTO;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoResourceDTO;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoriaSpecification;

public class ManutenirAjusteMovimentacaoTaskActivity extends CoMaintainTaskActivity<AjusteMovimentacao, AjusteMovimentacaoDTO, AjusteMovimentacaoSpecification, CoResource, AjusteMovimentacaoResourceDTO> {

	private final static Long CRV_TYP = 1L; //CoreverseTypeID
	private final static Long COD_QTD = 1L; //CoreverseItemID QTD
	private final static Long COD_FME = 2L; //CoreverseItemID FME
	
	private MaintainCoReverseTaskActivity aMaintainCoReverseTaskActivity = null;
	private MaintainCoReverseValueTaskActivity aMaintainCoReverseValueTaskActivity = null;

	private FluxoMercadoriaSpecification aFluxoMercSpecification = null;
	private CoReverseSpecification aCoReverseSpecification = null;
	private CoReverseValueSpecification aCoReverseValueSpecification = null;
	
	private boolean aTaksAjuste;

	public ManutenirAjusteMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, AjusteMovimentacao.class, AjusteMovimentacaoDTO.class, AjusteMovimentacaoSpecification.class, CoResource.class, AjusteMovimentacaoResourceDTO.class);
		aMaintainCoReverseTaskActivity = new MaintainCoReverseTaskActivity(prCoContextExecution, prTransactionName);
		aMaintainCoReverseValueTaskActivity = new MaintainCoReverseValueTaskActivity(prCoContextExecution, prTransactionName);
		aFluxoMercSpecification = new FluxoMercadoriaSpecification(prCoContextExecution, prTransactionName);
		aCoReverseSpecification = new CoReverseSpecification(prCoContextExecution, prTransactionName);
		aCoReverseValueSpecification = new CoReverseValueSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {
		if (isPersistence(KDPersistence.kdSelect)) return true;

		if (isPersistence(KDPersistence.kdInsert))			
			aEntity.setEstado(KDEstado.kdProposto);
		
		return super.prepareTask();
	}

	@Override
	protected boolean preConditional() {
		if (isPersistence(KDPersistence.kdSelect)) return true;
		
		aTaksAjuste = Objects.requireNonNullElse((Boolean) aCoContextExecution.get(ConstantEmap.TASK_EXECUTAR_AJUSTEMOV), false);
		
		if (isPersistence(KDPersistence.kdInsert,KDPersistence.kdUpdate) && aTaksAjuste == false) {
			List<AjusteMovimentacao> lAjustes = aSpecification.findAjustePendente(aEntity.getMercadoriaId());        	
			if (lAjustes.size() > 0)
				error("msgGenericDetail", "Existem ajustes pendentes desta <b>mercadoria</b> para a Viagem. Conclua os ajustes pendentes antes de adicionar novos.");
			aEntity.setEstado(KDEstado.kdProposto);
		}
		
		if (isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate))
			validarDados();

		return !withError();
	}

	/**
	 * Valida se for insert ou uma atualizacao que nao eh aprovação do ajuste
	 */  
	private void validarDados() {	
		if(aTaksAjuste) return;
		
		AjusteMovimentacao lAjuste = aSpecification.findById(aEntity.getId());
		if (lAjuste != null && lAjuste.getEstado().equals(KDEstado.kdProcessado))
			error("errorAjusteMovimentacaoProcessado");//ALTERAR A MENSAGEM AQUI

		if (withError()) return;

		FluxoMercadoria lFluxoMercadoriaTemp = aFluxoMercSpecification.findById(aEntity.getFluxoMercadoriaEntradaId());
		FluxoMercadoria lFluxoMercadoriaEnt,lFluxoMercadoriaSai; 

		if (lFluxoMercadoriaTemp.getTipoES().equals(KDTipoES.kdEntrada)) {        	
			lFluxoMercadoriaEnt = lFluxoMercadoriaTemp;
			lFluxoMercadoriaSai = aSpecification.getFluxoMercadoriaSaidaEquivalente(aEntity.getNavioMovimentoId(), aEntity.getFluxoMercadoriaEntradaId());
		}else {
			lFluxoMercadoriaSai = lFluxoMercadoriaTemp;
			lFluxoMercadoriaEnt = aSpecification.getFluxoMercadoriaEntradaEquivalente(aEntity.getNavioMovimentoId(), aEntity.getFluxoMercadoriaEntradaId());
		}

		if (lFluxoMercadoriaEnt == null || lFluxoMercadoriaSai == null)
			error("errorFluxoMercadoriaNaoEncontrado");

		if (lFluxoMercadoriaEnt.getMercadoriaId().longValue() != lFluxoMercadoriaSai.getMercadoriaId())
			error("errorGranelInDiffGranelOut");

		if (lFluxoMercadoriaEnt.getQtd().intValue() != lFluxoMercadoriaSai.getQtd().intValue())
			error("errorQtdGranelInDiffQtdGranelOut");

		if (aEntity.getQtdEntradaAnterior().intValue() != lFluxoMercadoriaEnt.getQtd().intValue())
			error("msgGenericDetail", "Essa entidade sofreu atualização. Refaça a consulta da viagem");

		if (!aEntity.isEstornoPossivel())
			error("messageValorEstornoInvalido");

		if (withError()) return;
		aEntity.setFluxoMercadoriaEntradaId(lFluxoMercadoriaEnt.getId());
		aEntity.setFluxoMercadoriaSaidaId(lFluxoMercadoriaSai.getId());
		aEntity.setQtdSaidaAnterior(aEntity.getQtdEntradaAnterior());
		aEntity.setQtdSaidaAjustada(aEntity.getQtdEntradaAjustada());
	}

	@Override
	protected boolean semantic() {
		if ( ( KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence) ) && !aTaksAjuste ) {
			manterCoReverse(aEntity.getFluxoMercEntIdStr(), aEntity.getQtdEntAjustadaStr() , aEntity.getCoReverseEntradaId(), aEntity::setCoReverseEntradaId);			
			manterCoReverse(aEntity.getFluxoMercSaiIdStr(), aEntity.getQtdSaidAjustadaStr(), aEntity.getCoReverseSaidaId(), aEntity::setCoReverseSaidaId);			
			manterCoReverse(aEntity.getFluxoMercEntIdStr(), aEntity.getQtdEntradaAnteriorStr(), aEntity.getCoreverseEntIdDel(), aEntity::setCoreverseEntIdDel);
			manterCoReverse(aEntity.getFluxoMercSaiIdStr(), aEntity.getQtdSaidaAnteriorStr(), aEntity.getCoreverseSaiIdDel(), aEntity::setCoreverseSaiIdDel);
		}
		return super.semantic();
	}

	private void manterCoReverse(String prFmeId, String prQtd, Long prCoreverseId, Consumer<Long> setter) {		
		CoReverse lCoReverse = aCoReverseSpecification.findById(prCoreverseId);		
		lCoReverse = (lCoReverse == null) ? new CoReverse() : lCoReverse;				
		lCoReverse.setId(lCoReverse.getId());
		lCoReverse.setNote(aDTO.getViewmotivoId());
		lCoReverse.setOccurrence(lCoReverse.getOccurrence());
		lCoReverse.setCoReverseTypeId(CRV_TYP);		
		aMaintainCoReverseTaskActivity.Do(lCoReverse, aKDPersistence);
		aCoMessageList.addAll(aMaintainCoReverseTaskActivity.aCoMessageList);		
		lCoReverse = aMaintainCoReverseTaskActivity.getEntity();
		List<CoReverseValue> lCRVList = aCoReverseValueSpecification.findByField("coreverseid", lCoReverse.getId());		
		processarValor(lCRVList, COD_QTD, prQtd, lCoReverse.getId());
		processarValor(lCRVList, COD_FME, prFmeId, lCoReverse.getId());
		setter.accept(lCoReverse.getId());
	}

	private void processarValor(List<CoReverseValue> prList, Long itemId, String valor, Long coReverseId) {
		CoReverseValue lCoReverseValue = prList.stream().filter(x -> x.getCoReverseItemId().longValue() == itemId).findFirst().orElse(new CoReverseValue());	    	 
		lCoReverseValue.setId(lCoReverseValue.getId());
		lCoReverseValue.setCoReverseId(coReverseId);
		lCoReverseValue.setCoReverseItemId(itemId);
		lCoReverseValue.setValue(valor);
		aMaintainCoReverseValueTaskActivity.Do(lCoReverseValue, aKDPersistence);
		this.aCoMessageList.addAll(aMaintainCoReverseValueTaskActivity.aCoMessageList);
	}

}
