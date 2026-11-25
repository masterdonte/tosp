package tosp.plugin.hardware.kernel.fluxos.activity;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.json.JSONObject;

import tosp.common.aam.cohesivemechanism.constant.ConstantAAM;
import tosp.common.aam.kernel.ativacao.activity.AtivacaoLeituraProcessActivity;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.ConsultaPainelSpecification;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisFis;
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;

@SuppressWarnings("unchecked")
public class FluxoBalancaTaskActivity extends CoTaskActivity {

	private AtivacaoLeituraProcessActivity aAtivacaoProcessActivity;
	private ConsultaPainelSpecification aSpecification;
	private FluxoPainelDTO aFluxoPainelDTO;

	public FluxoBalancaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aAtivacaoProcessActivity = new AtivacaoLeituraProcessActivity(prCoContextExecution, ConstantAAM.TRANSACTION);
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
	}

	@Override
	protected boolean prepareTask() {
		if(aFluxoPainelDTO == null)
			error("errorDadosInvalidos");
		
		if(!withError() && !FluxoPainelUtils.isPlacaValida(aFluxoPainelDTO.getPlaca()))
			error("erroPlacaIndefinida");
		
		if(!withError() && StringUtils.isEmpty(aFluxoPainelDTO.getUrlPlaca())) {
			String lUrlPlaca = aSpecification.findCosettingByModuleKey("PROGNAV", ConstantEmap.URL_DEFAULT_PLATE).getValue();
			aFluxoPainelDTO.setUrlPlaca(lUrlPlaca);
		}

		return !withError();
	}

	@Override
	protected boolean semantic() {
		Long lDispositivoFisId = aSpecification.getDispositivoIdByCodigo(aFluxoPainelDTO.getCodigoBal());
		AtivacaoDisFis lAtivacaoBalanca = aSpecification.findUltimaAtivacaoDisFis(lDispositivoFisId, FluxoPainelUtils.getDataReferencia());
		
		if (lAtivacaoBalanca == null) {
			error("msgGenericDetail", "Sem registro de pesagem nos últimos " + ConstantEmap.ATIVACAO_SEC_AGO + " segundos");
			return false;
		}

		String dataAtivacao = LocalDateTime.now().format(ConstantEmap.DATE_TIME_FORMATTER);
		
        gerarAtivacaoBalanca(lAtivacaoBalanca.getMensagem(), dataAtivacao);
        if(withError()) return false;
        
        gerarAtivacaoOCR(aFluxoPainelDTO.getCodigoOcr(), aFluxoPainelDTO.getPlaca(), aFluxoPainelDTO.getUrlPlaca(), dataAtivacao);        
        return !withError();
	}

	public void gerarAtivacaoOCR(String prDevice, String prPlaca, String prUrl, String prData) {
		String lJsonOcr = FluxoPainelUtils.getOcrJson(prDevice, prPlaca, prUrl, prData);
		aAtivacaoProcessActivity.DoAtivar(lJsonOcr);
		List<CoMessage> lColMess = CoJSON.fromJSON(aAtivacaoProcessActivity.getResult(), CoMessage.class);
		CoMessage lMessage = lColMess.get(0);
		if (KDType.kdError.equals(lMessage.akdType)) {
			aCoMessageList.add(lMessage);
		}
	}
	
	public void gerarAtivacaoBalanca(String prMensagem, String prData) {
		JSONObject lJsonBal = new JSONObject(prMensagem); // FluxoPainelUtils.getInstanceBalanca(lAtivacaoBalanca.getMensagem()); é muito lento
		lJsonBal.put("occurrence", prData);
		aAtivacaoProcessActivity.DoAtivar(lJsonBal.toString());
		List<CoMessage> lColMess = CoJSON.fromJSON(aAtivacaoProcessActivity.getResult(), CoMessage.class);
		CoMessage lMessage = lColMess.get(0);
		if (KDType.kdError.equals(lMessage.akdType)) {
			aCoMessageList.add(lMessage);
		}
	}

	public void Do(FluxoPainelDTO prFluxoPainelDTO) {
		this.aFluxoPainelDTO = prFluxoPainelDTO;
		action(aTransactionName);
	}

	@Override
	public String getResult(){
		if (this.aCoMessageList.withError() ) {
			return super.getResult();
		}
		return CoJSON.toJSON(Arrays.asList(aFluxoPainelDTO));
	}

}
