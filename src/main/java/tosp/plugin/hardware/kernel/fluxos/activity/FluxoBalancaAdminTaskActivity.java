package tosp.plugin.hardware.kernel.fluxos.activity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;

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
import tosp.plugin.hardware.kernel.fluxos.utils.FluxoPainelUtils;

@SuppressWarnings("unchecked")
public class FluxoBalancaAdminTaskActivity extends CoTaskActivity {

	private AtivacaoLeituraProcessActivity aAtivacaoProcessActivity;
	private ConsultaPainelSpecification aSpecification;
	private FluxoPainelDTO aDTO;

	public FluxoBalancaAdminTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aAtivacaoProcessActivity = new AtivacaoLeituraProcessActivity(prCoContextExecution, ConstantAAM.TRANSACTION);
		aSpecification = new ConsultaPainelSpecification(prCoContextExecution, ConstantEmap.TRANSACTION_ACTIVATION);
	}

	@Override
	protected boolean prepareTask() {
		if(aDTO == null)
			error("errorDadosInvalidos");
		
		if(!withError() && !FluxoPainelUtils.isPlacaValida(aDTO.getPlaca()))
			error("erroPlacaIndefinida");
		
		if(!withError() && StringUtils.isEmpty(aDTO.getUrlPlaca())) {
			String lUrlPlaca = aSpecification.findCosettingByModuleKey("PROGNAV", ConstantEmap.URL_DEFAULT_PLATE).getValue();
			aDTO.setUrlPlaca(lUrlPlaca);
		}

		if(!withError() && !FluxoPainelUtils.isPesoValido(aDTO.getPeso()))
			error("erroPesoNaoDefinido");

		return !withError();
	}

	@Override
	protected boolean semantic() {
		String dataAtivacao = LocalDateTime.now().format(ConstantEmap.DATE_TIME_FORMATTER);
		
		String lJsonBal = FluxoPainelUtils.getBalancaJson(aDTO.getCodigoBal(), aDTO.getPeso(), dataAtivacao);
		gerarAtivacao(lJsonBal);
		
        if(withError()) return false;
        
        String lJsonOcr = FluxoPainelUtils.getOcrJson(aDTO.getCodigoOcr(), aDTO.getPlaca(), aDTO.getUrlPlaca(), dataAtivacao);
        gerarAtivacao(lJsonOcr);
        
        return !withError();
	}
	
	public void gerarAtivacao(String prJson) {
		aAtivacaoProcessActivity.DoAtivar(prJson);
		List<CoMessage> lColMess = CoJSON.fromJSON(aAtivacaoProcessActivity.getResult(), CoMessage.class);
		CoMessage lMessage = lColMess.get(0);
		if (KDType.kdError.equals(lMessage.akdType)) {
			aCoMessageList.add(lMessage);
		}
	}

	public void Do(FluxoPainelDTO prFluxoPainelDTO) {
		this.aDTO = prFluxoPainelDTO;
		action(aTransactionName);
	}

	@Override
	public String getResult(){
		if (this.aCoMessageList.withError() ) {
			return super.getResult();
		}
		return CoJSON.toJSON(Arrays.asList(aDTO));
	}

}
