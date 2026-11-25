package tosp.plugin.hardware.kernel.pesagemdiversos.activity;

import org.apache.commons.lang3.StringUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainel;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisFis;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;
import tosp.product.alm.operating.iot.abstraction.conector.model.Balanca;

public class UltimaPesagemTaskActivity extends CoTaskActivity{

	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private ConsultaPainelSpecification aSpecification;
	private AtivacaoDisFis aAtivacao = null;
	private FluxoPainel aFluxo = null;

	public UltimaPesagemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
		aFluxo = new FluxoPainel();
	}

	@Override
	protected boolean prepareTask() {
		String lCodigo  = aCoQueryObjectDynamic.getAsString(FluxoPainel.class.getSimpleName(), "codigoBal");
		if(StringUtils.isBlank(lCodigo)){
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
			return false;
		}

		Long lDispositivoId = aSpecification.getDispositivoIdByCodigo(lCodigo);	
		if(lDispositivoId == null ){
			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrDispositivoInvalido", KDType.kdError));
			return false;
		}
		
		aAtivacao = aSpecification.findUltimaAtivacaoDisFis(lDispositivoId, FluxoPainelUtils.getDataReferencia());				
		if(aAtivacao == null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nenhuma pesagem encontrada."));
		}
		
		return !withError();
	}

	@Override
	protected boolean semantic() {
		Balanca lBal = FluxoPainelUtils.getInstanceBalanca(aAtivacao.getMensagem());	

		if(lBal == null || StringUtils.isBlank(lBal.getWeight()))			
			this.aCoMessageList.add(aCoLocalization.getMessage("msgAtivacaoInexistente", KDType.kdError));
		
		if(!withError())			
			aFluxo.setPeso(Double.parseDouble(lBal.getWeight()));
		
		return !withError();
	}

	public void Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		aCoQueryObjectDynamic = prCoQueryObjectDynamic;	
		action(aTransactionName);
	}

	public String getResult() {
		String lResult = this.aCoMessageList.withError()? super.getResult() : CoJSON.toJSON(aFluxo);
		return lResult;
	}

}
