package tosp.plugin.comun.generic.empresa.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class EmpresaObjetoResourceDTO  extends CoResourceDTO {

	public EmpresaObjetoResourceDTO(EmpresaObjetoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);	
	}
	
	@Override
	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		CoLocalizationManager aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
		super.updateDTO(prCoEntityDTO, prView);
		EmpresaObjetoDTO lDTO = (EmpresaObjetoDTO) prCoEntityDTO;				
		lDTO.setViewtipo(aCoLocalization.getMessage(lDTO.getTipo().name()).astMessage.toUpperCase());
	}

}
