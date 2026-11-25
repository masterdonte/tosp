package tosp.plugin.comun.generic.checklistvistoria.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class ItemChecklistVistoriaResourceDTO extends CoResourceDTO {

    private ChecklistVistoriaSpecification aChecklistVistoriaSpecification = null;

    public ItemChecklistVistoriaResourceDTO(ItemChecklistVistoriaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aChecklistVistoriaSpecification = new ChecklistVistoriaSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        ItemChecklistVistoriaDTO lDTO = (ItemChecklistVistoriaDTO) prCoEntityDTO;
        ChecklistVistoria lChecklist = aChecklistVistoriaSpecification.findById(lDTO.getChecklistVistoriaId());        
        lDTO.setViewchecklistVistoriaId(lChecklist.getNome());
        lDTO.setViewestado((lDTO.getEstado()) ? "Ativo" : "Inativo");
    }
}
