package tosp.product.alm.management.exbillemap.kernel.estabilizar.activity;

import java.math.BigDecimal;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.product.alm.management.bill.kernel.notacobranca.activity.EstabilizarItemCobrancaTaskActivity;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class EstabilizarCS_TABELA_VIITaskActivity extends EstabilizarItemCobrancaTaskActivity {

	private OperacaoModalSpecification aOperacaoModalSpecification;
	private BillEmapSpecification aBillEmapSpecification;
	private OperacaoModal aOperacaoModal;

	public EstabilizarCS_TABELA_VIITaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
		aBillEmapSpecification = new BillEmapSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		if(aApontamento.getOperacaoModalId() != null)
			aOperacaoModal = aOperacaoModalSpecification.findById(aApontamento.getOperacaoModalId());
		return super.preConditional();
	}

	@Override
	protected boolean semantic() {
		if (!super.semantic()) {
			return Boolean.FALSE;
		}
		
		// Para ignorar os apts de container ja que as variáveis sao geradas juntas na criação do apontamento
		if(aMercadoria.getCarga().equals(KDCarga.kdGranelSolido) || aMercadoria.getCarga().equals(KDCarga.kdGranelLiquido)) {

			int lIndex = aMercadoria.getCarga().ordinal();
			String lChave = ConstantBILLEmap.DYNPROPS[lIndex];

			//se for granel, a consulta 
			// BigDecimal lTotal = aBillEmapSpecification.getPesoLiquidoFromPesagens(aOperacaoModal.getTransporteMovimentoId(), null, aApontamento.getGrupoMercadoriaId(), aOperacaoModal.getAtracacao(), aOperacaoModal.getDesatracacao(),null );
			BigDecimal lTotal = aBillEmapSpecification.getNonMechanizedNetWeight(aOperacaoModal.getId(), null, aApontamento.getGrupoMercadoriaId());
			
			semPersistirPropriedadeEvento(lChave, lTotal.toString());
		}

		return !aCoMessageList.withError();
	}   
}
