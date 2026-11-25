package tosp.plugin.programacaonavio.segregated.asm.activity;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.List;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.programacaonavio.segregated.asm.model.JobsEmapSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDEntidade;
import tosp.product.alm.nucleus.segregated.bloqueio.activity.ManutenirBloqueioTaskActivity;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio;
import tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivo;

public class JobBloqueioPorTurnoTaskActivity extends CoTaskActivity {

	private JobsEmapSpecification aJobsEmapSpecification;
	private ManutenirBloqueioTaskActivity aManutenirBloqueioTaskActivity;
	private List<BigDecimal> alistaBloqueio;
	private BloqueioMotivo aBloqueioMotivo;
	private Calendar aCalendar = Calendar.getInstance();

	public JobBloqueioPorTurnoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aManutenirBloqueioTaskActivity = new ManutenirBloqueioTaskActivity(prCoContextExecution, prTransactionName);
		aJobsEmapSpecification = new JobsEmapSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		DateTime dataAtual = new DateTime(aCalendar.getTime());
		DateTimeFormatter dtFormat = DateTimeFormat.forPattern("dd/MM/yyyy HH:mm");
		DateTime dataInicio, dataFim;
		if (dataAtual.getHourOfDay() > 18) {
			dataInicio = DateTime.parse(dataAtual.toString("dd/MM/yyyy") + " 08:00", dtFormat);
			dataFim = DateTime.parse(dataAtual.toString("dd/MM/yyyy") + " 19:00", dtFormat);
		}else {
			dataInicio = DateTime.parse(dataAtual.minusDays(1).toString("dd/MM/yyyy") + " 20:00", dtFormat);
			dataFim = DateTime.parse(dataAtual.toString("dd/MM/yyyy") + " 07:00", dtFormat);
		}
		aBloqueioMotivo = aJobsEmapSpecification.findBloqueioMotivo();
		alistaBloqueio = aJobsEmapSpecification.findMotoristasParaBloqueio(aBloqueioMotivo.getId(), dataInicio.toDate(), dataFim.toDate());
		return !withError();
	}

	@Override
	protected boolean semantic() {
		for (BigDecimal lCondutorId : alistaBloqueio) {		
			Bloqueio lBloqueio = new Bloqueio();
			lBloqueio.setBloqueioMotivoId(aBloqueioMotivo.getId());		
			lBloqueio.setComentario("BLOQUEIO AUTOMATICO - TURNO TRABALHADO");
			lBloqueio.setEntidade(KDEntidade.kdMotorista);
			lBloqueio.setEntidadeId(lCondutorId.longValue());

			if (!aManutenirBloqueioTaskActivity.Do(lBloqueio, KDPersistence.kdInsert)) {
				this.aCoMessageList.addList(aManutenirBloqueioTaskActivity.aCoMessageList);
			}
		}
		return super.semantic();
	}

	public boolean Do() {
		return action(aTransactionName);
	}

}
