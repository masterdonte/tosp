package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

public class BloqueioPedidoAtracacaoResourceDTO extends CoResourceDTO {
	
	private UsuarioSpecification  aUsuarioSpecification = null;
	
	private CoLocalizationManager aCoLocalization = null;
	
	public BloqueioPedidoAtracacaoResourceDTO(BloqueioPedidoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);	
		aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
		aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
	}
	
	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		super.updateDTO(prCoEntityDTO, prView);		
		BloqueioPedidoAtracacaoDTO lDTO = (BloqueioPedidoAtracacaoDTO) prCoEntityDTO;	
		
		if(lDTO.getUsuarioIdBlo() != null){
			Usuario lUsuarioBlo = aUsuarioSpecification.findById(lDTO.getUsuarioIdBlo());		
			lDTO.setViewusuarioIdBlo(lUsuarioBlo.getLogin());
		}
		
		if(lDTO.getUsuarioIdDes() != null){
			Usuario lUsuarioDes = aUsuarioSpecification.findById(lDTO.getUsuarioIdDes());		
			lDTO.setViewusuarioIdDes(lUsuarioDes.getLogin());
		}
		
        if (lDTO.getClienteId() != null) {
            OrganizacaoOperacionalSpecification lOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(
                    aCoContextExecution, aTransactionName);
            /* Cliente */
            OrganizacaoOperacional lCliente = lOrganizacaoOperacionalSpecification.findById(lDTO.getClienteId());
            lDTO.setViewclienteId(lCliente.getNome());

        }
        
        lDTO.setViewtipoBloqueio(aCoLocalization.getMessage(lDTO.getTipoBloqueio().name()).astMessage.toUpperCase());
    }

	

}
