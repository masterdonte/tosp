package tosp.plugin.hardware.kernel.fluxos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;
import tosp.product.alm.nucleus.kernel.movimentacao.model.Movimentacao;
import tosp.product.alm.nucleus.kernel.movimentacao.model.MovimentacaoDTO;
import tosp.product.alm.nucleus.kernel.movimentacao.model.MovimentacaoResourceDTO;

public class CheckVeiculoComPesoTaskActivity extends CoTaskActivity {

	private ConsultaPainelSpecification aSpecification;
	private MovimentacaoDTO aMovimentacaoDTO = null;
	private String aPlaca;

	public CheckVeiculoComPesoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);       				
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if(!FluxoPainelUtils.isPlacaValida(aPlaca))				
			this.aCoMessageList.add(aCoLocalization.getMessage("erroPlacaIndefinida", KDType.kdError));				
		return !withError();
	}

	@Override
	protected boolean semantic() {
		Movimentacao lTempMov = aSpecification.findPesagemAnteriorNaArea(aPlaca);
		if(lTempMov != null) {
			MovimentacaoDTO lDTO = new MovimentacaoDTO(new Movimentacao(), getCoSession().getCulture());
			MovimentacaoResourceDTO lCoResourceDTO = new MovimentacaoResourceDTO(lDTO, aCoContextExecution, aTransactionName);
			aMovimentacaoDTO = (MovimentacaoDTO) lCoResourceDTO.getDTO(lTempMov);			
		}
		return !withError();
	}

	@Override
	public String getResult() {	    	
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError() && aMovimentacaoDTO != null) {
			lResult = aMovimentacaoDTO.toJSON();
		}
		return lResult;			
	}

	public void Do(String prPlaca) {
		aPlaca = prPlaca;		
		action(aTransactionName);
	}

}
