package tosp.plugin.hardware.kernel.fluxocargageral.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoDTO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoResourceDTO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;

public class FluxoCargaGeralResourceDTO extends CoResourceDTO {

    private ComposicaoSpecification aComposicaoSpecification = null;    

    public FluxoCargaGeralResourceDTO(FluxoCargaGeralDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);        
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        FluxoCargaGeralDTO lDTO = (FluxoCargaGeralDTO) prCoEntityDTO;        
        
        Composicao lComposicao = aComposicaoSpecification.findById(lDTO.getComposicaoId());
        ComposicaoResourceDTO lComposicaoResourceDTO = new ComposicaoResourceDTO(new ComposicaoDTO(), aCoContextExecution, aTransactionName);
        ComposicaoDTO lComposicaoDTO = (ComposicaoDTO) lComposicaoResourceDTO.getDTO(lComposicao);

        lDTO.setViewtransporteMovimentoId(lComposicaoDTO.getViewtransporteMovimentoId());
        lDTO.setViewtipoComposicaoId(lComposicaoDTO.getViewtipoComposicaoId());        
        lDTO.setViewcarrierId(lComposicaoDTO.getViewcarrierId());
        lDTO.setViewmodal(lComposicaoDTO.getViewModal());        
        lDTO.setViewestado(lComposicaoDTO.getViewEstado());        
        lDTO.setInicio(lComposicaoDTO.getInicio());
        lDTO.setTermino(lComposicaoDTO.getTermino());
    }

}
