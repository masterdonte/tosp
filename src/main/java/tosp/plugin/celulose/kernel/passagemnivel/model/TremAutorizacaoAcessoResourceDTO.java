package tosp.plugin.celulose.kernel.passagemnivel.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoSpecification;

public class TremAutorizacaoAcessoResourceDTO extends CoResourceDTO {
	
	private TremMovimentoSpecification aTremMovimentoSpecification = null;
	private CarrierSpecification aCarrierSpecification = null;
	private UsuarioSpecification aUsuarioSpecification= null;

	public TremAutorizacaoAcessoResourceDTO(TremAutorizacaoAcessoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		aTremMovimentoSpecification = new TremMovimentoSpecification(prCoContextExecution, prTransactionName);
		aCarrierSpecification = new CarrierSpecification(prCoContextExecution, prTransactionName);
		aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
	}

	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		super.updateDTO(prCoEntityDTO, prView);

		CoLocalizationManager aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
		TremAutorizacaoAcessoDTO lDTO = (TremAutorizacaoAcessoDTO) prCoEntityDTO;
		
		lDTO.setViewestado(aCoLocalization.getMessage(lDTO.getEstado().name()).astMessage.toUpperCase());
		lDTO.setViewtipo(aCoLocalization.getMessage(lDTO.getTipo().name()).astMessage.toUpperCase());
		lDTO.setViewsituacao(aCoLocalization.getMessage(lDTO.getSituacaoVagao().name()).astMessage.toUpperCase());
		
		TremMovimento lTremMovimento = aTremMovimentoSpecification.findById(lDTO.getTremMovimentoId());
		if (lTremMovimento != null) {
			lDTO.setViewtremMovimentoId(lTremMovimento.getNomeTransporte());			
			if (lTremMovimento.getCarrierId() != null) {
	            OrganizacaoOperacional lCarrier = aCarrierSpecification.findById(lTremMovimento.getCarrierId());
	            lDTO.setViewcarrierId(lCarrier.getNome());
	        }
		}
		
		Usuario lUser = aUsuarioSpecification.findById(lDTO.getCouseridcre());
		if(lUser != null) {
			lDTO.setViewuserSolicitacao(lUser.getName());
		}
	}
}
