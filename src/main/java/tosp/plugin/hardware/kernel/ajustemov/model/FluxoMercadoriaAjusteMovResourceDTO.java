package tosp.plugin.hardware.kernel.ajustemov.model;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoSpecification;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnalise;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnaliseSpecification;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoes.model.FluxoES;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoes.model.FluxoESSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class FluxoMercadoriaAjusteMovResourceDTO extends CoResourceDTO {

   
    private FluxoAnaliseSpecification aFluxoAnaliseSpecification =null;
    private FluxoESSpecification aFluxoESSpecification=null;
    private OperacaoJanelaSpecification aOperacaoJanelaSpecification=null;
    private AjusteMovimentacaoSpecification aAjusteMovimentacaoSpecification=null;
    private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification=null;
    private FluxoSpecification aFluxoSpecification=null;
    private GrupoMercadoriaSpecification aGrupoMercadoriaSpecification=null;
    public FluxoMercadoriaAjusteMovResourceDTO(FluxoMercadoriaAjusteMovDTO fluxoMercadoriaAjusteMovDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(fluxoMercadoriaAjusteMovDTO, prCoContextExecution, prTransactionName);
       
        aFluxoAnaliseSpecification = new FluxoAnaliseSpecification(prCoContextExecution, prTransactionName);
        aFluxoESSpecification = new FluxoESSpecification(prCoContextExecution, prTransactionName);
        aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
        aAjusteMovimentacaoSpecification=new AjusteMovimentacaoSpecification(prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        aFluxoSpecification = new FluxoSpecification(prCoContextExecution, prTransactionName);
        aGrupoMercadoriaSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        
        FluxoMercadoriaAjusteMovDTO lDTO = (FluxoMercadoriaAjusteMovDTO) prCoEntityDTO;
        
        FluxoMercadoria lFluxoMercadoriaPortuario; 
        
        if (lDTO.getTipoES().equals(KDTipoES.kdEntrada)) {  
        	lFluxoMercadoriaPortuario = aAjusteMovimentacaoSpecification.getFluxoMercadoriaSaidaEquivalente(lDTO.getTransporteMovimentoId(), lDTO.getId());
        }else {
        	lFluxoMercadoriaPortuario = aAjusteMovimentacaoSpecification.getFluxoMercadoriaEntradaEquivalente(lDTO.getTransporteMovimentoId(), lDTO.getId());
        }
        
        List<FluxoAnalise> lCoFluxoAnalise = aFluxoAnaliseSpecification.findByField("fluxoMercadoriaId", lFluxoMercadoriaPortuario.getId());
        if(lCoFluxoAnalise!=null && lCoFluxoAnalise.size()>0) {
        	FluxoES lFluxoES = aFluxoESSpecification.findById( lCoFluxoAnalise.get(0).getFluxoESId());
        	if(lFluxoES!=null) {
        		OperacaoJanela lOperacaoJanela = aOperacaoJanelaSpecification.findById(lFluxoES.getOperacaoJanelaId());
        		if(lOperacaoJanela!=null) {
        			OrganizacaoOperacional lOperadorModal = aOrganizacaoOperacionalSpecification.findById(lOperacaoJanela.getOperadorModalId());
        			lDTO.setViewOperadorModalId(lOperadorModal!=null? lOperadorModal.getNome() : "");
        			
        			Fluxo lFluxo = aFluxoSpecification.findById(lOperacaoJanela.getFluxoId());
        			lDTO.setViewFluxoGrupoIdPortuario(lFluxo!=null? lFluxo.getNome(): "");
        			
        			GrupoMercadoria lGrupoMercadoria = aGrupoMercadoriaSpecification.findById(lOperacaoJanela.getGrupoMercadoriaId());
        			lDTO.setExviewgrupoMercadoriaId(lGrupoMercadoria!=null? lGrupoMercadoria.getNroGrupo() : "");
        		}
        	}
        }
    }
}
