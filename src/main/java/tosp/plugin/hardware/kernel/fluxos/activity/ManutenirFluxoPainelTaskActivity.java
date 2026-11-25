package tosp.plugin.hardware.kernel.fluxos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainel;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelDTO;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelResourceDTO;
import tosp.plugin.hardware.kernel.fluxos.model.FluxoPainelSpecification;

public class ManutenirFluxoPainelTaskActivity extends CoMaintainTaskActivity<FluxoPainel, FluxoPainelDTO, FluxoPainelSpecification, CoResource, FluxoPainelResourceDTO> {

	public ManutenirFluxoPainelTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, FluxoPainel.class, FluxoPainelDTO.class, FluxoPainelSpecification.class, CoResource.class, FluxoPainelResourceDTO.class);
	}

}
