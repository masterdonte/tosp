package tosp.plugin.hardware.kernel.fluxocargageral.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeralSpecification;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalDTO;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalResourceDTO;

public class NotasNaoProcessadasTaskActivity extends CoTaskActivity {

	private NotaFluxoCargaGeralSpecification aSpecification;		
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private String aResult;

	public NotasNaoProcessadasTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);       				
		aSpecification = new NotaFluxoCargaGeralSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean semantic() {
		List<NotaFiscal> lNotas = aSpecification.findNotasNaoProcessadas(aCoQueryObjectDynamic);				
		aResult = getResultNotas(lNotas);
		return !withError();
	}

	public void Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCoQueryObjectDynamic = prCoQueryObjectDynamic;			
		action(aTransactionName);
	}
	
	private String getResultNotas(List<NotaFiscal> prNotas ) {
		CoAggregate<NotaFiscal> lCoAggregate = new CoAggregate<NotaFiscal>(prNotas);
		NotaFiscalResourceDTO lCoResourceDTO = new NotaFiscalResourceDTO(new NotaFiscalDTO(), aCoContextExecution, aTransactionName);
		return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
	}

	@Override
	public String getResult() {	    	
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = this.aResult;
		}
		return lResult;			
	}

}
