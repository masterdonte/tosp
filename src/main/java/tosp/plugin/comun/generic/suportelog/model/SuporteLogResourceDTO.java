package tosp.plugin.comun.generic.suportelog.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class SuporteLogResourceDTO extends CoResourceDTO {

    private UsuarioSpecification aUsuarioSpecification = null;

    public SuporteLogResourceDTO(SuporteLogDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);      
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        SuporteLogDTO lDTO = (SuporteLogDTO) prCoEntityDTO;
                
        if(lDTO.getCouseridcre() != null) {        	
            Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
            lDTO.setViewcouseridcre(lUsuario.getLogin());
        }
    }
}
