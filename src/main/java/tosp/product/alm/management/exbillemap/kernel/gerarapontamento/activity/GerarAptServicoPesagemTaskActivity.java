package tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity;

import java.math.BigDecimal;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.product.alm.management.bill.kernel.apontamento.activity.GerarApontamentoTaskActivity;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class GerarAptServicoPesagemTaskActivity extends GerarApontamentoTaskActivity {
	
	private OperacaoModal aOperacaoModal;
	private ExTratarApontamentos aTratarAponts;
	private OperacaoModalSpecification aOperacaoModalSpecification;

	public GerarAptServicoPesagemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);			
		aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		if (!super.preConditional()) return false;
		
		Long lOperacaoModalId = aParametros.getAsLong(OperacaoModal.class.getSimpleName(), "id");
        Long lTransporteMovimentoId = aParametros.getAsLong(TransporteMovimento.class.getSimpleName(), "id");
        
        aOperacaoModal = aOperacaoModalSpecification.findById(lOperacaoModalId);
        aTransporteMovimento = aTransporteMovimentoSpecification.findById(lTransporteMovimentoId);

		aServicoFinanceiro = aServicoFinanceiroSpecification.findByUniqueField("CONSTANTE", ConstantBILLEmap.CS_TABELA_VII);
		if (aServicoFinanceiro == null) {
			aCoMessageList.add(aCoLocalization.getMessage("ErrorServicoFinanceiroNotFound", KDType.kdError));
		}
		
		return !aCoMessageList.withError();
	}

	@Override
	protected boolean semantic() {
		if (!super.semantic()) return false;
		
		aTratarAponts = new ExTratarApontamentos(aCoContextExecution, aTransactionName, ConstantBILLEmap.CS_TABELA_VII, aOperacaoModal, aTransporteMovimento.getId());
		List<BigDecimal> lObjetos = aTratarAponts.getObjetosDeApontamento();

		for(BigDecimal lObjetoId : lObjetos) {
			Mercadoria lMercadoria = getMercadoria(lObjetoId.longValue());
			
			if(lMercadoria == null) continue;
			
			Long lPagador = aTratarAponts.getResponsavel(lObjetoId.longValue());
			List<BigDecimal> lColClientesFinId = aTratarAponts.getClienteFatByTipoCarga(lObjetoId.longValue(), lMercadoria.getCarga(), lPagador);
			
			if(lColClientesFinId.isEmpty()) {
				continue;//aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Cliente Financeiro não encontrado para o apontamento da Tabela VII"));				
			}
			
			Long lRespPedido = lColClientesFinId.get(0).longValue();
			
			aApontamento.setId(null);
			aApontamento.setTransporteMovimentoId(aTransporteMovimento.getId());
			aApontamento.setServicoFinanceiroId(aServicoFinanceiro.getId());
			aApontamento.setOrganizacaoOperacionalIdOpe(lPagador);
			aApontamento.setOrganizacaoOperacionalIdFin(lRespPedido);
			aApontamento.setOperacaoModalId(aOperacaoModal.getId());
			aApontamento.setDiscriminador("0");
			aApontamento.setGrupoMercadoriaId(lObjetoId.longValue());			
			aApontamento.setMercadoriaId(lMercadoria.getId());
			
			persistirApontamento(lObjetoId.longValue());    
		}
		
		return !aCoMessageList.withError();
	}
	
	private void persistirApontamento(Long prGmId){
		BigDecimal lTotal = aTratarAponts.getTotalPorParametroTabela07(prGmId);
		if(lTotal.compareTo(BigDecimal.ZERO) <= 0) return;
		if (!aTaskManutenirApontamento.Do(aApontamento, KDPersistence.kdInsert)) {
			aCoMessageList.addAll(aTaskManutenirApontamento.aCoMessageList);
		}		
	}
	
	private Mercadoria getMercadoria(Long prObjetoDeApontId) {
		aHashMap.clear();
		aHashMap.put("grupomercadoriaid", prObjetoDeApontId); //KDParametroTarifa.kdMercadoria
		List<Mercadoria> lMercadorias = aMercadoriaSpecification.findByFilter(aHashMap);
		if(lMercadorias.size() == 0) return null;
		Mercadoria lMerc = lMercadorias.get(0);
		if(!(lMerc.getCarga().equals(KDCarga.kdGranelSolido) || lMerc.getCarga().equals(KDCarga.kdGranelLiquido))) return null;
		return lMerc;
	}		

}