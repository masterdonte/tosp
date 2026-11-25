package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import java.util.List;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioSpecification;

public class ServicoBordoResourceDTO extends CoResourceDTO {

	private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification = null;
	private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
	private NavioSpecification aNavioSpecification = null;
	private CoLocalizationManager aCoLocalization= null;
	private UsuarioSpecification aUsuarioSpecification = null;
	private FluxoGrupoSpecification aFluxoGrupoSpecification = null;
	private ServicoBordoSpecification aServicoBordoSpecification = null;
	private OperacaoNavioSpecification aOperacaoNavioSpecification = null;
	
	public ServicoBordoResourceDTO(ServicoBordoDTO prCoEntityDTO,  CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
		aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
		aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
		aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
		aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
		aServicoBordoSpecification = new ServicoBordoSpecification(prCoContextExecution, prTransactionName);
		aOperacaoNavioSpecification = new OperacaoNavioSpecification(prCoContextExecution, prTransactionName);
	}
	
    @Override
    public void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        ServicoBordoDTO lDTO = (ServicoBordoDTO) prCoEntityDTO;

        Navio lNavio = null;
        
        lDTO.setViewfluxoGrupoId("BXXX");
        
        if(lDTO.getNavioId() != null)
        	lNavio = aNavioSpecification.findById(lDTO.getNavioId());
        
        if (lDTO.getPedidoAtracacaoId() != null) {
        	 PedidoAtracacao lPedidoAtracacao = aPedidoAtracacaoSpecification.findById(lDTO.getPedidoAtracacaoId());
        	 OperacaoNavio lOperacaoNavio = aOperacaoNavioSpecification.findByViagem(lPedidoAtracacao.getNavioMovimentoId());
        	 Long lFluxoGrupoId = lOperacaoNavio != null ? lOperacaoNavio.getFluxoGrupoId() : lPedidoAtracacao.getFluxoGrupoId();
        	 FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findById(lFluxoGrupoId);        	 
    		 lDTO.setViewfluxoGrupoId(lFluxoGrupo != null ? lFluxoGrupo.getNome() : "N/A");
        	 lNavio = aNavioSpecification.findById(lPedidoAtracacao.getNavioId());
        }
        
        lDTO.setViewnavioId(lNavio.getNome());
    	lDTO.setViewpedidoAtracacaoId(lNavio.getNome());
        
        OrganizacaoOperacional lOrganizacao = aOrganizacaoOperacionalSpecification.findById(lDTO.getClienteFinId());

        if (lOrganizacao != null) {
        	lDTO.setViewclienteFinId(lOrganizacao.getNome());
        }
        
        lOrganizacao = aOrganizacaoOperacionalSpecification.findById(lDTO.getEmpresaExecutanteId());

        if (lOrganizacao != null) {
        	lDTO.setViewempresaExecutanteId(lOrganizacao.getNome());
        }
        
        Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
        
        if (lUsuario != null) {
        	lDTO.setUsuarioSolicitacao(lUsuario.getName());
        	lDTO.setEmailUsuarioSolicitacao(lUsuario.getEmail());
            String lCliente = aUsuarioSpecification.findClienteById(lUsuario.getId());
            lDTO.setEmpresaSolicitacao(lCliente);
        }
        
        if(lDTO.getModalidade() != null)
   		 	lDTO.setViewmodalidade(aCoLocalization.getMessage(lDTO.getModalidade().name()).astMessage.toUpperCase());
        
        lDTO.setViewestado(aCoLocalization.getMessage(lDTO.getEstado().name()).astMessage.toUpperCase());
        
        if(lDTO.getTipoAtividade() != null) {
        	List<AtividadeBordo> atividades = aServicoBordoSpecification.findAtividadeBordo(lDTO.getTipoAtividade());
        	lDTO.setViewtipoAtividade(atividades.get(0).getNome());
        }
        
        lDTO.setViewtipoFornecimento(lDTO.getTipoFornecimento() != null ? lDTO.getTipoFornecimento().toString().toUpperCase() : null);        
    }
}
