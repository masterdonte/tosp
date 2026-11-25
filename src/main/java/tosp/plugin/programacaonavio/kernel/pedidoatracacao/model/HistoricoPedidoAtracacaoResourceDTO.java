package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class HistoricoPedidoAtracacaoResourceDTO extends CoResourceDTO {
	
	private UsuarioSpecification aUsuarioSpecification = null;

    public HistoricoPedidoAtracacaoResourceDTO(HistoricoPedidoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);        
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);        
    }
    
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        HistoricoPedidoAtracacaoDTO lDTO = (HistoricoPedidoAtracacaoDTO) prCoEntityDTO;       
        Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
        if (lUsuario != null) {
            lDTO.setViewusuarioId(lUsuario.getName());
        }        
        lDTO.setViewtipo(lDTO.getTipo().toString());
    }
}
