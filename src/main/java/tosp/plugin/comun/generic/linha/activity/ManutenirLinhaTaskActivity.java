package tosp.plugin.comun.generic.linha.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.linha.model.Linha;
import tosp.plugin.comun.generic.linha.model.LinhaDTO;
import tosp.plugin.comun.generic.linha.model.LinhaResourceDTO;
import tosp.plugin.comun.generic.linha.model.LinhaSpecification;

public class ManutenirLinhaTaskActivity extends CoMaintainTaskActivity<Linha, LinhaDTO, LinhaSpecification, CoResource, LinhaResourceDTO> {

	public ManutenirLinhaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, Linha.class, LinhaDTO.class, LinhaSpecification.class, CoResource.class, LinhaResourceDTO.class);
	}

}
