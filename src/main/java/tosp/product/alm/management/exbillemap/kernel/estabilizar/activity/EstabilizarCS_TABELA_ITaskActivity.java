package tosp.product.alm.management.exbillemap.kernel.estabilizar.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.product.alm.management.bill.kernel.notacobranca.activity.EstabilizarItemCobrancaTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;

public class EstabilizarCS_TABELA_ITaskActivity extends EstabilizarItemCobrancaTaskActivity {

	private TransporteMovimentoSpecification aTransporteMovimentoSpecification;
	//private BillEmapSpecification aBillEmapSpecification;
	private NavioSpecification aNavioSpecification;
	private Navio aNavio;

	public EstabilizarCS_TABELA_ITaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aTransporteMovimentoSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
		//aBillEmapSpecification = new BillEmapSpecification(prCoContextExecution, prTransactionName);
		aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean preConditional() {
		TransporteMovimento lTransporteMovimento = aTransporteMovimentoSpecification.findById(aApontamento.getTransporteMovimentoId());
		aNavio = aNavioSpecification.findById(lTransporteMovimento.getTransporteId());
		
		if(aNavio.getVpPorte() == null)
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Porte do navio não cadastrado"));
		
		return super.preConditional();
	}
	
    @Override
    protected boolean semantic() {
        if (!super.semantic()) {
            return Boolean.FALSE;
        }
        
        //boolean isContainer = aBillEmapSpecification.isViagemDeContainer(aApontamento.getTransporteMovimentoId());
        double realDwt = aNavio.getVpPorte(); // Alterado para o porte do navio estar em toneladas 03/01/2021 -- 20/05/2022 adding intValue();
        //double tempDwt = (isContainer) ? 100.0 : realDwt;  
        
        semPersistirPropriedadeEvento("VLR_TABELAID", getTarifa(realDwt).toString());
        semPersistirPropriedadeEvento("DWT_NAVIOD",   String.valueOf(realDwt));
       
        return !aCoMessageList.withError();
    }

	private Double getTarifa(double tons) {
		//Double [] lTarifasRN32 = {0.2, 1.69, 1.88, 2.00, 2.13, 2.25};
		//Double [] lTarifasRN61FEV26   = {0.23, 1.95, 2.17, 2.31, 2.46, 2.60};
		Double [] lTarifas = {0.26, 2.22, 2.47, 2.62, 2.79, 2.95}; //RN61ABR26
        Integer[] lDwtTemp = {101 ,20001, 40001, 60001, 80001 };
        int index;
        for(index = 0 ; index <= lDwtTemp.length ; index ++ ) {
        	if(index == lDwtTemp.length || tons < lDwtTemp[index]) {
        		break;
        	}
        }
        return lTarifas[index];// o array de tarifas é maior em uma unidade do que DwtTemp
	}    
}