package tosp.plugin.hardware.kernel.relatorios.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.relatorios.model.RelatorioPesagemSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

public class RelatorioPesagemTaskActivity extends CoTaskActivity{
	
	private RelatorioPesagemSpecification aRelatorioPesagemSpecification = null;
	private OrganizacaoOperacionalSpecification aOOSpec = null;
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private List<?> aResultList; 

	public RelatorioPesagemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aRelatorioPesagemSpecification = new RelatorioPesagemSpecification(prCoContextExecution, prTransactionName);
		aOOSpec = new OrganizacaoOperacionalSpecification(aCoContextExecution, aTransactionName);
	}
	
	@Override
	protected boolean preConditional() {		
		OrganizacaoOperacional lCliente = aOOSpec.findByUsuarioLogado();
		
		if(lCliente != null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Funcionalidade disponível apenas para usuarios internos"));
		}
		
		return !withError();
	}

	@Override
	protected boolean semantic() {
  		aResultList = aRelatorioPesagemSpecification.findByFilter(aCoQueryObjectDynamic);		
		return !withError();
	}
	
	public void Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCoQueryObjectDynamic = prCoQueryObjectDynamic;		   
		action(aTransactionName);
	}
	
	@Override
	public String getResult() {	    	
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = CoJSON.toJSON(this.aResultList);
		}
		return lResult;			
	}

}
