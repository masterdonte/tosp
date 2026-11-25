package tosp.plugin.comun.generic.vistoriaemap.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoria;
import tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoriaSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteSpecification;

public class VistoriaEmapResourceDTO extends CoResourceDTO {

    private CoLocalizationManager aCoLocalization = null;
    private ChecklistVistoriaSpecification aChecklistVistoriaSpec = null;

    public VistoriaEmapResourceDTO(VistoriaEmapDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aChecklistVistoriaSpec = new ChecklistVistoriaSpecification(prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        VistoriaEmapDTO lDTO = (VistoriaEmapDTO) prCoEntityDTO;
        TransporteSpecification lTranspSpec = new TransporteSpecification(aCoContextExecution, aTransactionName);
        Transporte lTransporte = lTranspSpec.findById(lDTO.getTransporteId());
        lDTO.setViewtransporteId(lTransporte.getIdentificador());
        UsuarioSpecification lUserSpec = new UsuarioSpecification(aCoContextExecution, aTransactionName);
        Usuario lUsuario = lUserSpec.findById(lDTO.getCouseridcre());
        lDTO.setView(lUsuario.getLogin());
        lDTO.setViewestado(aCoLocalization.getMessage(lDTO.getEstado().name()).astMessage.toUpperCase());
        ChecklistVistoria lChecklist = aChecklistVistoriaSpec.findById(lDTO.getChecklistVistoriaId());
        lDTO.setViewchecklistVistoriaId(lChecklist.getNome());        
    }
}
