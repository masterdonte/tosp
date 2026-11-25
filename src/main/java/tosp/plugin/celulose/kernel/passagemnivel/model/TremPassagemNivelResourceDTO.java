package tosp.plugin.celulose.kernel.passagemnivel.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class TremPassagemNivelResourceDTO extends CoResourceDTO {
	
	private CoLocalizationManager aCoLocalization = null;
	private UsuarioSpecification aUsuarioSpecification= null;

	public TremPassagemNivelResourceDTO(TremPassagemNivelDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
		aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
	}
	
	@Override
	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		super.updateDTO(prCoEntityDTO, prView);
		
		TremPassagemNivelDTO lDTO = (TremPassagemNivelDTO) prCoEntityDTO;
		lDTO.setViewimpacto(aCoLocalization.getMessage(lDTO.getImpacto().name()).astMessage.toUpperCase());
		
		Usuario lUser = aUsuarioSpecification.findById(lDTO.getCouseridcre());
		if(lUser != null) {
			lDTO.setViewuserCriador(lUser.getName());
		}
	}

}
