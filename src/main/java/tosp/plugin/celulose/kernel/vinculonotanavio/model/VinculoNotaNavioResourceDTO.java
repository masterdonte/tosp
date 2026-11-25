package tosp.plugin.celulose.kernel.vinculonotanavio.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;

public class VinculoNotaNavioResourceDTO extends CoResourceDTO {
	
	TransporteMovimentoSpecification aTransporteMovimentoSpecification = null;

    public VinculoNotaNavioResourceDTO(VinculoNotaNavioDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);       
        aTransporteMovimentoSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        
        VinculoNotaNavioDTO lDTO = (VinculoNotaNavioDTO) prCoEntityDTO;
        
        TransporteMovimento lNavioMov = aTransporteMovimentoSpecification.findById(lDTO.getNavioMovimentoId());
        TransporteMovimento lTremMov = aTransporteMovimentoSpecification.findById(lDTO.getTransporteMovimentoId());        
        
        lDTO.setViewnavioMovimentoId(lNavioMov.getNomeTransporte());
        lDTO.setViewtransporteMovimentoId(lTremMov.getNomeTransporte());        
    }


}
