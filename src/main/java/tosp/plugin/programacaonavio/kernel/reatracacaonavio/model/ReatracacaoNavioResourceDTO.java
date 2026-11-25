package tosp.plugin.programacaonavio.kernel.reatracacaonavio.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;

public class ReatracacaoNavioResourceDTO extends CoResourceDTO {

	private UsuarioSpecification aUsuarioSpecification = null;
    private TransporteMovimentoSpecification aViagemSpecification = null;

    public ReatracacaoNavioResourceDTO(ReatracacaoNavioDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);;
        aViagemSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        ReatracacaoNavioDTO lDTO = (ReatracacaoNavioDTO) prCoEntityDTO;
        
        Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
        TransporteMovimento lViagem = aViagemSpecification.findById(lDTO.getViagemId());      
        lDTO.setViewcouseridcre(lUsuario.getName());
        lDTO.setViewnavio(lViagem.getNomeTransporte());
        lDTO.setViewsituacao(lDTO.getSituacao().toString());
    }

}
