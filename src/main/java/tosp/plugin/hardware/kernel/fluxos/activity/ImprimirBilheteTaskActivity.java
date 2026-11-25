package tosp.plugin.hardware.kernel.fluxos.activity;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.BilhetePesagem;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;

public class ImprimirBilheteTaskActivity extends CoTaskActivity {

	private ConsultaPainelSpecification aSpecification;
	private BilhetePesagem aBilhete;
	private String aPlaca;

	public ImprimirBilheteTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);       				
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
	}

	@Override
	protected boolean prepareTask() {
		if(!FluxoPainelUtils.isPlacaValida(aPlaca))				
			this.aCoMessageList.add(aCoLocalization.getMessage("erroPlacaIndefinida", KDType.kdError));
		
		if(withError()) return false;
		
		aBilhete = aSpecification.findUltimaPesagemVeiculo(aPlaca, FluxoPainelUtils.getDataReferencia());
		
		if(aBilhete == null)
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));	
				
		return !withError();
	}

	@Override
	protected boolean semantic() {
   		Usuario lUsuario = aSpecification.findUsuarioById(getCoSession().getCoUserId());
   		aBilhete.setOperador(lUsuario.getLogin().toUpperCase());    	
		return !withError();
	}

	@Override
	public String getResult() {	    	
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = CoJSON.toJSON(aBilhete);
		}
		return lResult;			
	}

	public void Do(String prPlaca) {
		aPlaca = prPlaca;		
		action(aTransactionName);
	}

}
