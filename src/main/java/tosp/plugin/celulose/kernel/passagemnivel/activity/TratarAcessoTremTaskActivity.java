package tosp.plugin.celulose.kernel.passagemnivel.activity;

import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDEstado;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoSpecification;

public class TratarAcessoTremTaskActivity extends CoTaskActivity {

	private KDEstado aNovoEstado;
	private CoQueryObject aCoQueryObject;
	
	private TremAutorizacaoAcesso aEntityOld = null;
	private TremAutorizacaoAcessoDTO aEntityDTO;
	private TremAutorizacaoAcessoSpecification aSpecification;
	private ManutenirTremAutorizacaoAcessoTaskActivity aTremAutorizacaoAcessoTaskActivity;
	
	public TratarAcessoTremTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aSpecification = new TremAutorizacaoAcessoSpecification(prCoContextExecution, prTransactionName);
		aTremAutorizacaoAcessoTaskActivity = new ManutenirTremAutorizacaoAcessoTaskActivity(prCoContextExecution, prTransactionName);
	}

	public boolean Do(CoQueryObject lCoQueryObject, KDEstado prEstado) {
		aNovoEstado = prEstado;
		aCoQueryObject = lCoQueryObject;
		aKDPersistence = KDPersistence.kdUpdate;
		return action(aTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		List<TremAutorizacaoAcessoDTO> lDTO = aCoQueryObject.fromType(TremAutorizacaoAcessoDTO.class);
		if (lDTO.isEmpty()) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
			return false;
		}
		aEntityDTO = lDTO.get(0);
		aEntityOld = aSpecification.findById(aEntityDTO.getId());
		return !withError();
	}
	
	@Override
	protected boolean preConditional() {
		
		if (!withError() && aNovoEstado.equals(aEntityOld.getEstado())) {
			error("msgGenericDetail", "Estado já atribuído.");			
		}
		
		return !withError();
	}

	@Override
	protected boolean semantic() {
		
		if(aNovoEstado.equals(KDEstado.kdAprovado)) {
			aEntityDTO.setAprovacao(CoDateUtils.toDateTimeString2(new Date(), getLocale()));
			aEntityDTO.setAprovadorId(getCoSession().getCoUserId());
		}
		
		if(aNovoEstado.equals(KDEstado.kdEmExecucao)) {
			aEntityDTO.setInicio(CoDateUtils.toDateTimeString2(new Date(), getLocale()));
			aEntityDTO.setIniciadorId(getCoSession().getCoUserId());
		}
		
		if(aNovoEstado.equals(KDEstado.kdCancelado)) {	
			if(aEntityDTO.getMotivoEstado() == null)
				aEntityDTO.setMotivoEstado("CANCELADO PELO USUÁRIO");
		}
		
		aEntityDTO.setEstado(aNovoEstado);
		if (!aTremAutorizacaoAcessoTaskActivity.Do(aEntityDTO, aKDPersistence)) {
			this.aCoMessageList.addList(aTremAutorizacaoAcessoTaskActivity.aCoMessageList);
		}
		return !withError();
	}

	public String getResult() {
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError() && aTremAutorizacaoAcessoTaskActivity != null) {
			lResult = aTremAutorizacaoAcessoTaskActivity.getResult();
		}
		return lResult;
	}
	
}
