package tosp.plugin.comun.generic.vistoriaemap.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoria;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoriaSpecification;

public class VistoriaItemResourceDTO extends CoResourceDTO {
	
	private ItemChecklistVistoriaSpecification aItemVistoria = null;
    
    public VistoriaItemResourceDTO(VistoriaItemDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aItemVistoria = new ItemChecklistVistoriaSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        VistoriaItemDTO lDTO = (VistoriaItemDTO) prCoEntityDTO;               
        ItemChecklistVistoria lItemVistoria = aItemVistoria.findById(lDTO.getItemVistoriaId());
        lDTO.setDescricao(lItemVistoria.getDescricao());
    }
}
