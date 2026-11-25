package tosp.product.alm.management.exbillemap.kernel.estabilizar.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.product.alm.management.bill.kernel.notacobranca.activity.EstabilizarItemCobrancaTaskActivity;

public class EstabilizarCS_TABELA_VII_AMTaskActivity extends EstabilizarItemCobrancaTaskActivity {
	
    
    public EstabilizarCS_TABELA_VII_AMTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}

	@Override
    protected boolean semantic() {
        if (!super.semantic()) {
            return Boolean.FALSE;
        }
    
        semPersistirPropriedadeEvento("QTD_MANOBRASD", Integer.valueOf(1));
          
        return !aCoMessageList.withError();
    }   
}
