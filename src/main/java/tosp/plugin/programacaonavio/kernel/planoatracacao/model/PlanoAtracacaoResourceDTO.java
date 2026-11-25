package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class PlanoAtracacaoResourceDTO extends CoResourceDTO {
   
	private CoLocalizationManager aCoLocalization = null; 
    private NavioSpecification aNavioSpecification = null;
    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification = null;
    private FluxoGrupoSpecification aFluxoGrupoSpecification = null;
    private OperacaoModalSpecification aOperacaoModalSpecification = null;

    public PlanoAtracacaoResourceDTO(PlanoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
        aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);       
        PlanoAtracacaoDTO lDTO = (PlanoAtracacaoDTO) prCoEntityDTO;
        
        lDTO.setViewacordo(aCoLocalization.getMessage(lDTO.getAcordo().name()).astMessage.toUpperCase());
        
        if (lDTO.getMareAdicional() != null)
        	lDTO.setViewmareAdicional(aCoLocalization.getMessage(lDTO.getMareAdicional().name()).astMessage.toUpperCase());
        
        if (lDTO.getDesatracouCarga() != null)
        	lDTO.setViewdesatracouCarga(aCoLocalization.getMessage(lDTO.getDesatracouCarga().name()).astMessage.toUpperCase());          
        
        if(lDTO.getPedidoAtracacaoId() != null) {
        	PedidoAtracacao lPedido = aPedidoAtracacaoSpecification.findById(lDTO.getPedidoAtracacaoId());        
        	Navio lNavio = aNavioSpecification.findById(lPedido.getNavioId());
        	lDTO.setViewatracacoes(lPedido.getAtracacoes() + "");
        	lDTO.setViewpedidoAtracacaoId(CoDateUtils.toDateString(lPedido.getEta(), getLocale()) + " - " + lNavio.getNome());
        	if(lDTO.getOperacaoModalId() != null) {
    			lDTO.setViewoperacaoModalId( lDTO.getOperacaoModalId()  + " - " + lNavio.getNome());
    			OperacaoModal lOperacaoModal = aOperacaoModalSpecification.findById(lDTO.getOperacaoModalId());
    			lDTO.setOperacaoEncerrada(lOperacaoModal.getEncerrado() != null);
    		}
        }
        	
		if(lDTO.getFluxoGrupoPrevId() != null) {
			FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findById(lDTO.getFluxoGrupoPrevId());
			lDTO.setViewfluxoGrupoPrevId(lFluxoGrupo.getNome());
		}
		
		if(lDTO.getFilaId() != null) {
			PlanoAtracacaoSpecification lSpec = new PlanoAtracacaoSpecification(aCoContextExecution, aTransactionName);
			List<ClassificacaoFila> filas = lSpec.findFilas(lDTO.getFilaId());
			lDTO.setViewfilaId(filas.get(0).getNome());
		}
		
		lDTO.setViewHorasPlan(minutosParaHoras(lDTO.getMinPlanejados()));
		lDTO.setViewHorasExcl(minutosParaHoras(lDTO.getMinExcludentes()));		
    }
    
    private String minutosParaHoras(Integer prMinutos) {
    	if(prMinutos == null) return null;
    	int horas = prMinutos / 60;
		int minutos = prMinutos % 60;
		return String.format("%03d:%02d", horas, minutos);
    }
}
