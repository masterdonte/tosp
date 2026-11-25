package tosp.plugin.programacaonavio.segregated.asm.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.celulose.kernel.passagemnivel.activity.TratarAcessoTremTaskActivity;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDEstado;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoResourceDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcessoSpecification;

public class JobCancelarPassagemNivelTaskActivity extends CoTaskActivity {

	private TremAutorizacaoAcessoSpecification aTremAutorizacaoAcessoSpec;
	private TratarAcessoTremTaskActivity aTratarAcessoTremTaskActivity;
	private List<TremAutorizacaoAcesso> alistaCancelamento;

	public JobCancelarPassagemNivelTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aTratarAcessoTremTaskActivity = new TratarAcessoTremTaskActivity(prCoContextExecution, prTransactionName);
		aTremAutorizacaoAcessoSpec = new TremAutorizacaoAcessoSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		alistaCancelamento = aTremAutorizacaoAcessoSpec.findRegistrosParaCancelamento();
		return !withError();
	}

	@Override
	protected boolean semantic() {
		for (TremAutorizacaoAcesso lAutorizacaoAcesso : alistaCancelamento) {		
			TremAutorizacaoAcessoResourceDTO lCoResourceDTO = new TremAutorizacaoAcessoResourceDTO(new TremAutorizacaoAcessoDTO(new TremAutorizacaoAcesso(), aCulture), aCoContextExecution, aTransactionName);
			TremAutorizacaoAcessoDTO lDTO = (TremAutorizacaoAcessoDTO) lCoResourceDTO.getDTO(lAutorizacaoAcesso);
			CoQueryObject lCoQueryObject = new CoQueryObject();
			lDTO.setMotivoEstado("CANCELADO AUTOMATICAMENTE");
			lCoQueryObject.add(lDTO);

			if (!aTratarAcessoTremTaskActivity.Do(lCoQueryObject, KDEstado.kdCancelado)) {
				this.aCoMessageList.addList(aTratarAcessoTremTaskActivity.aCoMessageList);
			}
		}
		return super.semantic();
	}

	public boolean Do() {
        return action(aTransactionName);
    }
}
