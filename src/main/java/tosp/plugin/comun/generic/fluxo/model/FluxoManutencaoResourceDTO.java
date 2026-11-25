package tosp.plugin.comun.generic.fluxo.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;

public class FluxoManutencaoResourceDTO extends CoResourceDTO {

    public FluxoManutencaoResourceDTO(FluxoManutencaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {

        super.updateDTO(prCoEntityDTO, prView);

        FluxoManutencaoDTO ldto = (FluxoManutencaoDTO) prCoEntityDTO;

        FluxoGrupoSpecification lFluxoGrupoSpecification = new FluxoGrupoSpecification(aCoContextExecution, aTransactionName);

        FluxoGrupo lFluxoGrupo = lFluxoGrupoSpecification.findById(ldto.getFluxoGrupoId());

        ldto.setViewfluxoGrupoId(lFluxoGrupo.getNome());

    }
}
