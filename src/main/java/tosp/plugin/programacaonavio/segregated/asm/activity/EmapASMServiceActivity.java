package tosp.plugin.programacaonavio.segregated.asm.activity;

import tosp.common.asm.segregated.asm.activity.ASMServiceActivity;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.management.exbillemap.segregated.asm.activity.BillEmapServiceActivity;

public class EmapASMServiceActivity extends ASMServiceActivity {

	public EmapASMServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}

	@Override
	protected String tratarASM(String prJobConfigNome, String prJobMessage) {

		String lResult = "PROCESSAMENTO_OK";

		switch (prJobConfigNome) {
		case ConstantEmap.JB_CANCELAR_PUXADAS:
			JobCancelarPuxadasTaskActivity lJobCancelarTask = new JobCancelarPuxadasTaskActivity(aCoContextExecution, aTransactionName);
			lJobCancelarTask.Do();
			this.aCoMessageList.addAll(lJobCancelarTask.aCoMessageList);
			break;
		case ConstantEmap.JB_BLOQUEIO_VISTORIA:
			JobVistoriaTaskActivity lJobBloqVistoriaTask = new JobVistoriaTaskActivity(aCoContextExecution, aTransactionName);
			lJobBloqVistoriaTask.Do();
			this.aCoMessageList.addAll(lJobBloqVistoriaTask.aCoMessageList);
			break;
		case ConstantEmap.JB_FATURAMENTO_CONTAINER:
	    	BillEmapServiceActivity lBillEmapService = new BillEmapServiceActivity(aCoContextExecution);
	    	lBillEmapService.tratarFatContainer(prJobMessage);
			this.aCoMessageList.addAll(lBillEmapService.aCoMessageList);
			break;
		case ConstantEmap.JB_BLOQ_TURNO_TRABALHADO:
			JobBloqueioPorTurnoTaskActivity lJobBloqTurnoTrabTask = new JobBloqueioPorTurnoTaskActivity(aCoContextExecution, aTransactionName);
			lJobBloqTurnoTrabTask.Do();
			this.aCoMessageList.addAll(lJobBloqTurnoTrabTask.aCoMessageList);
			break;
		case ConstantEmap.JB_CANCELAR_PASSAGEM_NIVEL:
			JobCancelarPassagemNivelTaskActivity lJobCancPassagemNivelTask = new JobCancelarPassagemNivelTaskActivity(aCoContextExecution, aTransactionName);
			lJobCancPassagemNivelTask.Do();
			this.aCoMessageList.addAll(lJobCancPassagemNivelTask.aCoMessageList);
			break;
		case ConstantEmap.JB_DESBLOQ_TURNO_TRABALHADO:
			JobDesbloqueioPorTurnoTaskActivity lJobDesbloqTurnoTrabTask = new JobDesbloqueioPorTurnoTaskActivity(aCoContextExecution, aTransactionName);
			lJobDesbloqTurnoTrabTask.Do();
			this.aCoMessageList.addAll(lJobDesbloqTurnoTrabTask.aCoMessageList);
			break;
		}

		if(withError())
			lResult = super.getResult();

		return lResult;
	}
    
}
