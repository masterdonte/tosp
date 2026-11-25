package tosp.plugin.programacaonavio.generic.prancha.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;

public class PranchaFluxoGrupoResourceDTO extends CoResourceDTO {

    private FluxoGrupoSpecification aFluxoGrupoSpecification = null;

    public PranchaFluxoGrupoResourceDTO(PranchaFluxoGrupoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);

        aFluxoGrupoSpecification = new FluxoGrupoSpecification(aCoContextExecution, aTransactionName);

    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        PranchaFluxoGrupoDTO lDTO = (PranchaFluxoGrupoDTO) prCoEntityDTO;

        if (lDTO.getFluxoGrupoId() != null) {

            FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findById(lDTO.getFluxoGrupoId());
            lDTO.setViewfluxoGrupoId(lFluxoGrupo.getNome());
        }
    }

}
