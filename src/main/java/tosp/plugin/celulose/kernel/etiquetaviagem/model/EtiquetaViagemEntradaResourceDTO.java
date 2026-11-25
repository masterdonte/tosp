package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;

public class EtiquetaViagemEntradaResourceDTO extends CoResourceDTO {

    private CoLocalizationManager aCoLocalization = null;
    private UsuarioSpecification aUsuarioSpecification = null;
    private GrupoMercadoriaSpecification aGrupoMercadoriaSpecification = null;

    public EtiquetaViagemEntradaResourceDTO(EtiquetaViagemEntradaDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
        aGrupoMercadoriaSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);

    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        EtiquetaViagemEntradaDTO lDTO = (EtiquetaViagemEntradaDTO) prCoEntityDTO;

        if (lDTO.getTurno() != null)
            lDTO.setViewturno(aCoLocalization.getMessage(lDTO.getTurno().name()).astMessage.toUpperCase());

        Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
        if (lUsuario != null) {
            lDTO.setViewusuarioCreatedId(lUsuario.getName());
        }

        GrupoMercadoria lGrupoMercadoria = aGrupoMercadoriaSpecification.findById(lDTO.getNotaFiscalId());
        if (lGrupoMercadoria != null) {
            lDTO.setViewnotaFiscalId(lGrupoMercadoria.getNroGrupo());
        }

    }

}
