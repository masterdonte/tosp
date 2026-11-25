package tosp.plugin.programacaonavio.kernel.lineup.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class LineUpTemporaryResourceDTO extends CoResourceDTO {

	public LineUpTemporaryResourceDTO(LineUpTemporaryDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);        
	}

	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		super.updateDTO(prCoEntityDTO, prView);		
	}
}
