package tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity;

import java.math.BigDecimal;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.product.alm.management.bill.kernel.apontamento.activity.GerarApontamentoTaskActivity;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class GerarAptServicoAmarracaoTaskActivity extends GerarApontamentoTaskActivity {
	
	private OperacaoModal aOperacaoModal;
	private OperacaoModalSpecification aOperacaoModalSpecification;
	private ExTratarApontamentos aTratarAponts;

	public GerarAptServicoAmarracaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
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

		aServicoFinanceiro = aServicoFinanceiroSpecification.findByUniqueField("CONSTANTE", ConstantBILLEmap.CS_TABELA_VII_AM);
		if (aServicoFinanceiro == null) {
			aCoMessageList.add(aCoLocalization.getMessage("ErrorServicoFinanceiroNotFound", KDType.kdError));
		}
		
		return !aCoMessageList.withError();
	}

	@Override
	protected boolean semantic() {
		if (!super.semantic()) return false;
				
		aTratarAponts = new ExTratarApontamentos(aCoContextExecution, aTransactionName, ConstantBILLEmap.CS_TABELA_VII_AM, aOperacaoModal, aTransporteMovimento.getId());
			
		List<BigDecimal> lObjetos = aTratarAponts.getObjetosDeApontamento();

		for(BigDecimal lObjetoId : lObjetos) {
			Long lResponsavel = aTratarAponts.getResponsavel(lObjetoId.longValue());
			Long lClienteFaturamento = aTratarAponts.getClienteFatFromPedidoByTabela(aTratarAponts.getTarifa(), lResponsavel);
			aApontamento.setId(null);
			aApontamento.setDiscriminador("0");		        
			aApontamento.setTransporteMovimentoId(aTransporteMovimento.getId());
			aApontamento.setOperacaoModalId(aOperacaoModal.getId());
			aApontamento.setServicoFinanceiroId(aServicoFinanceiro.getId());
			aApontamento.setOrganizacaoOperacionalIdOpe(lResponsavel);
			aApontamento.setOrganizacaoOperacionalIdFin(lClienteFaturamento);
			
			
			if (!aTaskManutenirApontamento.Do(aApontamento, KDPersistence.kdInsert))
				aCoMessageList.addAll(aTaskManutenirApontamento.aCoMessageList); 
		}

		return !aCoMessageList.withError();
	}
	
}