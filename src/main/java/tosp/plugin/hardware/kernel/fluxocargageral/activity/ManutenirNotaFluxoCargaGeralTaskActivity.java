package tosp.plugin.hardware.kernel.fluxocargageral.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeral;
import tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeralDTO;
import tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeralResourceDTO;
import tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeralSpecification;

public class ManutenirNotaFluxoCargaGeralTaskActivity extends CoMaintainTaskActivity<NotaFluxoCargaGeral, NotaFluxoCargaGeralDTO, NotaFluxoCargaGeralSpecification, CoResource, NotaFluxoCargaGeralResourceDTO> {
       
    public ManutenirNotaFluxoCargaGeralTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, NotaFluxoCargaGeral.class, NotaFluxoCargaGeralDTO.class, NotaFluxoCargaGeralSpecification.class, CoResource.class, NotaFluxoCargaGeralResourceDTO.class);
    }

}
