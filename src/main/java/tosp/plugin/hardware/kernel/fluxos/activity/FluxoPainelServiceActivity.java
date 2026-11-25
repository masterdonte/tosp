package tosp.plugin.hardware.kernel.fluxos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;

public class FluxoPainelServiceActivity extends CoServiceActivity {

	public FluxoPainelServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}

	public String DoPainel(CoQueryObjectDynamic prCoQueryObjectDynamic){
		FluxoPainelTaskActivity lTask = new FluxoPainelTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObjectDynamic);
		return lTask.getResult();
	}

	public String DoFiltrarPorAtivacao(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		ListarResumoAtivacoesTaskActivity lTask = new ListarResumoAtivacoesTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObjectDynamic);
		return lTask.getResult();
	}

	public String DoProcessarFluxoPrc(FluxoPainelDTO prFluxoPainelDTO){
		FluxoPrcTaskActivity lTask = new FluxoPrcTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prFluxoPainelDTO);
		return lTask.getResult();
	}
	
	public String DoProcessarFluxoBalanca(FluxoPainelDTO prFluxoPainelDTO){
		FluxoBalancaTaskActivity lTask = new FluxoBalancaTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prFluxoPainelDTO);
		return lTask.getResult();
	}

	public String DoImprimirBilhete(String prPlaca) {
		ImprimirBilheteTaskActivity lTask = new ImprimirBilheteTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prPlaca);
		return lTask.getResult();
	}

	public String DoProcessarFluxoPan(FluxoPainelDTO prFluxoPainelDTO) {
		FluxoPanTaskActivity lTask = new FluxoPanTaskActivity(aCoContextExecution, ConstantEmap.TRANSACTION);
		lTask.Do(prFluxoPainelDTO);
		return lTask.getResult();
	}

	public String DoVerificarVeiculoPesagem(String prPlaca) {
		CheckVeiculoComPesoTaskActivity lTask = new CheckVeiculoComPesoTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prPlaca);
		return lTask.getResult();
	}
	
	public String DoVerificarUltimaPesagem(FluxoPainelDTO prFluxoPainelDTO) {
		CheckUltimaPesagemTaskActivity lTask = new CheckUltimaPesagemTaskActivity(aCoContextExecution, ConstantEmap.TRANSACTION);
		lTask.Do(prFluxoPainelDTO);
		return lTask.getResult();
	}

	public String DoAcionarCancela(FluxoPainelDTO prFluxoPainelDTO){
		FluxoPrcTaskActivity lTask = new FluxoPrcTaskActivity(aCoContextExecution, aTransactionName);
		lTask.DoAcionarCancela(prFluxoPainelDTO);
		return lTask.getResult();
	}
	
	public String DoProcessarBalancaAdmin(FluxoPainelDTO prFluxoPainelDTO){
		FluxoBalancaAdminTaskActivity lTask = new FluxoBalancaAdminTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prFluxoPainelDTO);
		return lTask.getResult();
	}
}
