package tosp.product.alm.management.exbillemap.kernel.estabilizar.activity;

import java.math.BigDecimal;
import java.math.RoundingMode;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.product.alm.management.bill.kernel.notacobranca.activity.EstabilizarItemCobrancaTaskActivity;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.utils.PlanoAtracacaoDTO;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class EstabilizarCS_TABELA_IITaskActivity extends EstabilizarItemCobrancaTaskActivity {

	private TransporteMovimentoSpecification aTransporteMovimentoSpecification;
	private OperacaoModalSpecification aOperacaoModalSpecification;
	private BillEmapSpecification aBillEMapBillEmapSpecification;
	private NavioSpecification aNavioSpecification;	
	private PlanoAtracacaoDTO aPlanoAtracacao;
	
	private BigDecimal aHorasAtracado = null;
	private BigDecimal aHorasExtras = null;
	private Navio aNavio;
	private Boolean isContraBordo=null;

	public EstabilizarCS_TABELA_IITaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aTransporteMovimentoSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
		aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
		aBillEMapBillEmapSpecification = new BillEmapSpecification(prCoContextExecution, prTransactionName);
		aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean preConditional() {		
		OperacaoModal lOperacaoModal = aOperacaoModalSpecification.findById(aApontamento.getOperacaoModalId());
				
		long lDiffInMillis = lOperacaoModal.getDesatracacao().getTime() - lOperacaoModal.getAtracacao().getTime(); //definindo as Horas Atracado
		BigDecimal lBigMillis= new BigDecimal(lDiffInMillis);		
		aHorasAtracado = lBigMillis.divide(new BigDecimal(3600000), 4, RoundingMode.HALF_EVEN);// Transformando para horas
		aPlanoAtracacao = aBillEMapBillEmapSpecification.getPlanoAtracacao(aApontamento.getOperacaoModalId());
		
		isContraBordo = aBillEMapBillEmapSpecification.isAtracacaoContraBordo(aApontamento.getOperacaoModalId());
		
		if (aPlanoAtracacao == null) 
			aCoMessageList.add(aCoLocalization.getMessage("ErrorPlanoAtracacaoNotFound", KDType.kdError));
		
		if (!withError() && aPlanoAtracacao.getPlanejadas() == null) 
			aCoMessageList.add(aCoLocalization.getMessage("ErrorPlanejadasPlanoAtracacaoNotFound", KDType.kdError));
		
		if(withError()) return false;
				
		long lMillisHorasExecutadas = lOperacaoModal.getTermino().getTime() - lOperacaoModal.getInicio().getTime(); //definindo as Horas Operacionais
		BigDecimal lBigMillisHorasExecutadas= new BigDecimal(lMillisHorasExecutadas);		
		BigDecimal lHorasExecutadas = lBigMillisHorasExecutadas.divide(new BigDecimal(3600000), 4, RoundingMode.HALF_EVEN);// Transformando para horas		
		BigDecimal lHorasPlanejadas = aPlanoAtracacao.getPlanejadas().divide(new BigDecimal(60), 4, RoundingMode.HALF_EVEN);
		BigDecimal lHorasExcludentes= aPlanoAtracacao.getExcludentes().divide(new BigDecimal(60), 4, RoundingMode.HALF_EVEN);		
		aHorasExtras = lHorasExecutadas.subtract(lHorasPlanejadas.add(lHorasExcludentes));
		
		if(aHorasExtras.intValue() > 0 && aPlanoAtracacao.getAcordo() == null)
			this.aCoMessageList.add(aCoLocalization.getMessage("ErrorAcordoPlanoAtracacaoNotFound", KDType.kdError));

		TransporteMovimento lTransporteMovimento = aTransporteMovimentoSpecification.findById(aApontamento.getTransporteMovimentoId());
		aNavio = aNavioSpecification.findById(lTransporteMovimento.getTransporteId());	
		return super.preConditional();
	}

	@Override
	protected boolean semantic() {
		if (!super.semantic())
			return Boolean.FALSE;
		
		Double loaNavio = isContraBordo ? aNavio.getVpComprimento(): aNavio.getVpComprimento() + 30;
		semPersistirPropriedadeEvento("LOA_NAVIOD", String.valueOf(loaNavio));
		semPersistirPropriedadeEvento("TEMPO_OCUPACAO_NAVIOD", aHorasAtracado.toString());
		semPersistirPropriedadeEvento("ACORDO_EMAPD", aPlanoAtracacao.getAcordo() == null ? BigDecimal.ZERO : aPlanoAtracacao.getAcordo());		
		semPersistirPropriedadeEvento("DIAS_EXTRASD", aHorasExtras.divide(new BigDecimal("24"), 0, RoundingMode.CEILING));
		semPersistirPropriedadeEvento("HORAS_EXTRAS_NAVIOD", aHorasExtras.compareTo(BigDecimal.ZERO) > 0 ? aHorasExtras : BigDecimal.ZERO);
		semPersistirPropriedadeEvento("CONTRABORDOD", isContraBordo);
		return !aCoMessageList.withError();
	}
}
