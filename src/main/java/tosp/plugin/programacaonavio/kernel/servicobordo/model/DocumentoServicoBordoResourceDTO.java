package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class DocumentoServicoBordoResourceDTO extends CoResourceDTO {
	
	public DocumentoServicoBordoResourceDTO(DocumentoServicoBordoDTO  prCoEntityDTO,  CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
	}
}
