package tosp.plugin.comun.generic.linha.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;

public class LinhaResourceDTO extends CoResourceDTO {
	
	private FluxoGrupoSpecification aFluxoGrupoSpecification = null;

    public LinhaResourceDTO(LinhaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        LinhaDTO lDTO = (LinhaDTO) prCoEntityDTO;
        FluxoGrupo lBerco = aFluxoGrupoSpecification.findById(lDTO.getFluxoGrupoId());
        lDTO.setViewfluxoGrupoId(lBerco.getNome());
    };

}
