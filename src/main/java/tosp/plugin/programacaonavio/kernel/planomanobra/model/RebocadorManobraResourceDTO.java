package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjeto;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjetoSpecification;

public class RebocadorManobraResourceDTO extends CoResourceDTO {

    private EmpresaObjetoSpecification aRebocadorSpecification = null;

    public RebocadorManobraResourceDTO(RebocadorManobraDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);

        aRebocadorSpecification = new EmpresaObjetoSpecification(aCoContextExecution, aTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        RebocadorManobraDTO lDTO = (RebocadorManobraDTO) prCoEntityDTO;
        EmpresaObjeto lRebocador = aRebocadorSpecification.findById(lDTO.getRebocadorId());
        lDTO.setViewrebocadorId(lRebocador.getNome());
    }

}
