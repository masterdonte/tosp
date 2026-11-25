package tosp.plugin.celulose.kernel.viagemtrem.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.terminal.model.TerminalSpecification;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoResourceDTO;

public class ViagemTremResourceDTO extends TremMovimentoResourceDTO {
	
	 private OrganizacaoOperacionalSpecification aOOSpecification;
	 private CarrierSpecification aCarrierSpecification;
	 private TerminalSpecification aTerminalSpecification;
	 private ComposicaoSpecification aComposicaoSpecification;
	
	public ViagemTremResourceDTO(ViagemTremDTO prCoEntityDTO, CoContextExecution prCoContextExecution,String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		
		aOOSpecification = new OrganizacaoOperacionalSpecification(aCoContextExecution, aTransactionName, OrganizacaoOperacional.class);
		aCarrierSpecification = new CarrierSpecification(prCoContextExecution, prTransactionName);
		aTerminalSpecification = new TerminalSpecification(prCoContextExecution, prTransactionName);
		aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);
	}

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        
        ViagemTremDTO lDTO = (ViagemTremDTO) prCoEntityDTO;
               
        if (lDTO.getTransporteId() != null) {
            lDTO.setViewtremId(lDTO.getViewtransporteId());
            lDTO.setTremId(lDTO.getTransporteId());
            lDTO.setViewtransporteId(lDTO.getViewtransporteId());
        }

        if (lDTO.getCondutorId() != null) {
            OrganizacaoOperacional lCondutor = (OrganizacaoOperacional) aOOSpecification.findById(lDTO.getCondutorId());
            lDTO.setViewcondutorId(lCondutor.getNome());
        }
        
        if (lDTO.getCarrierId() != null) {
            OrganizacaoOperacional lCarrier = aCarrierSpecification.findById(lDTO.getCarrierId());
            lDTO.setViewcarrierId(lCarrier.getNome());
        }

        if (lDTO.getTerminalId() != null) {
            OrganizacaoOperacional lTerminal = aTerminalSpecification.findById(lDTO.getTerminalId());
            lDTO.setViewterminalId(lTerminal.getNome());
        }
        
        Composicao lComposicao = aComposicaoSpecification.findByTransporteMovimentoId(lDTO.getId());
        
        if (lComposicao != null) {
        	lDTO.setComposicaoId(lComposicao.getId());
        	lDTO.setTipoComposicaoId(lComposicao.getTipoComposicaoId());
        	lDTO.setViewcomposicaoId(lComposicao.getNome());
        }
       
    }
}
