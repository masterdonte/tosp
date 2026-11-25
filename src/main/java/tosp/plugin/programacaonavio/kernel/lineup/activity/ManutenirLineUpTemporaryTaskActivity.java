package tosp.plugin.programacaonavio.kernel.lineup.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpTemporaryResourceDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpTemporary;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpTemporaryDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpTemporarySpecification;

public class ManutenirLineUpTemporaryTaskActivity extends CoMaintainTaskActivity<LineUpTemporary, LineUpTemporaryDTO, LineUpTemporarySpecification, CoResource, LineUpTemporaryResourceDTO>{

	public ManutenirLineUpTemporaryTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, LineUpTemporary.class, LineUpTemporaryDTO.class, LineUpTemporarySpecification.class, CoResource.class,
				LineUpTemporaryResourceDTO.class);
	}

}
