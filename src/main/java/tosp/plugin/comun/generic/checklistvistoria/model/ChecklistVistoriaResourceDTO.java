package tosp.plugin.comun.generic.checklistvistoria.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivo;
import tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivoSpecification;

public class ChecklistVistoriaResourceDTO extends CoResourceDTO {

    private BloqueioMotivoSpecification aBloqueioMotivoSpecification = null;

    public ChecklistVistoriaResourceDTO(ChecklistVistoriaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aBloqueioMotivoSpecification = new BloqueioMotivoSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        ChecklistVistoriaDTO lDTO = (ChecklistVistoriaDTO) prCoEntityDTO;
        BloqueioMotivo lBloqueio = aBloqueioMotivoSpecification.findById(lDTO.getBloqueioMotivoId());
        lDTO.setViewbloqueioMotivoId(lBloqueio.getNome());
        if(lDTO.getTipoVeiculo() != null)
        	lDTO.setViewtipoVeiculo(lDTO.getTipoVeiculo().toString().toUpperCase());               
    }
}
