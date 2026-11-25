package tosp.plugin.hardware.kernel.fluxos.activity;

import org.apache.commons.lang3.StringUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisFis;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;
import tosp.product.alm.operating.iot.abstraction.conector.model.Balanca;

public class CheckUltimaPesagemTaskActivity extends CoTaskActivity{

	private ConsultaPainelSpecification aSpecification;
	private FluxoPainelDTO aFluxoPainelDTO = null;

	public CheckUltimaPesagemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
	}

	@Override
	protected boolean prepareTask() {
		if(aFluxoPainelDTO == null || StringUtils.isBlank(aFluxoPainelDTO.getCodigoBal())) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrDispositivoInvalido", KDType.kdError));
			return false;
		}
		
		Long lDispositivoId = aSpecification.getDispositivoIdByCodigo(aFluxoPainelDTO.getCodigoBal());	
		if(lDispositivoId == null ){
			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrDispositivoInvalido", KDType.kdError));
			return false;
		}
		
		aFluxoPainelDTO.setDispositivoId(lDispositivoId);// Apenas para este caso, o dispositivo é fisico. Este atributo é utilizado em outros locais o id do dispositivo virtual
		return !withError();
	}

	@Override
	protected boolean semantic() {
		AtivacaoDisFis lAtivacao = aSpecification.findUltimaAtivacaoDisFis(aFluxoPainelDTO.getDispositivoId(), null);// null representa sem restricao de tempo			
		
		if(lAtivacao == null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nenhuma pesagem encontrada."));
			return false;
		}
		
		Balanca lBal = FluxoPainelUtils.getInstanceBalanca(lAtivacao.getMensagem());	

		if(lBal == null || StringUtils.isBlank(lBal.getWeight()))			
			this.aCoMessageList.add(aCoLocalization.getMessage("msgAtivacaoInexistente", KDType.kdError));

		if(!withError())			
			aFluxoPainelDTO.setPeso(lBal.getWeight());
		
		return !withError();
	}

	public void Do(FluxoPainelDTO prFluxoPainelDTO) {
		aFluxoPainelDTO = prFluxoPainelDTO;	
		action(aTransactionName);
	}

	public String getResult() {
		String lResult = this.aCoMessageList.withError()? super.getResult() : CoJSON.toJSON(aFluxoPainelDTO);
		return lResult;
	}

}
