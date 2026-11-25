package tosp.plugin.programacaonavio.segregated.asm.activity;

import java.util.Calendar;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joda.time.DateTime;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.programacaonavio.segregated.asm.model.JobsEmapSpecification;
import tosp.product.alm.nucleus.segregated.bloqueio.activity.ManutenirBloqueioTaskActivity;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio;
import tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivo;

public class JobDesbloqueioPorTurnoTaskActivity extends CoTaskActivity {

	private Logger aLoggerBloqueio;

	private JobsEmapSpecification aJobsEmapSpecification;
	private ManutenirBloqueioTaskActivity aManutenirBloqueioTaskActivity;
	private List<Bloqueio> alistaDesbloqueio;
	private BloqueioMotivo aBloqueioMotivo;
	private DateTime aDataAtual = new DateTime(Calendar.getInstance().getTime());
	private DateTime aDataRef = aDataAtual.minusMinutes(655); // before it was dataAtual.minusHours(11);

	public JobDesbloqueioPorTurnoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aManutenirBloqueioTaskActivity = new ManutenirBloqueioTaskActivity(prCoContextExecution, prTransactionName);
		aJobsEmapSpecification = new JobsEmapSpecification(prCoContextExecution, prTransactionName);
		aLoggerBloqueio = LogManager.getLogger("jobsemapasm");
	}

	@Override
	protected boolean preConditional() {
		aBloqueioMotivo = aJobsEmapSpecification.findBloqueioMotivo();
		alistaDesbloqueio = aJobsEmapSpecification.findMotoristasParaDesbloqueio(aBloqueioMotivo.getId(), aDataRef.toDate());
		return !withError();
	}

	@Override
	protected boolean semantic() {
		for (Bloqueio lBloqueio: alistaDesbloqueio) {			
			if (!aManutenirBloqueioTaskActivity.Do(lBloqueio, KDPersistence.kdUpdate))
				this.aCoMessageList.addList(aManutenirBloqueioTaskActivity.aCoMessageList);
		}		
		return super.semantic();
	}

	@Override
	protected void afterTask() {
		aLoggerBloqueio.error("DESBLOQUEIO: Data atual: " + aDataAtual.toString("dd/MM/yyyy HH:mm") + "Data ref: " + aDataRef.toString("dd/MM/yyyy HH:mm"));
		for (Bloqueio lParam: alistaDesbloqueio)			
			aLoggerBloqueio.error("Id: " + lParam.getId() + " - EntidadeId: " + lParam.getEntidadeId());
	}


	public boolean Do() {
		return action(aTransactionName);
	}

	/*
	@Override
	protected boolean posConditional() {
		error("msgGenericDetail", "O estado da solicitação não permite esta operação.");		
		return !withError();
	}*/

}
