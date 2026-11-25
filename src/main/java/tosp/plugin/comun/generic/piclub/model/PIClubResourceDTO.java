package tosp.plugin.comun.generic.piclub.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class PIClubResourceDTO extends CoResourceDTO {

	public PIClubResourceDTO(PIClubDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {		
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
	}   
}
