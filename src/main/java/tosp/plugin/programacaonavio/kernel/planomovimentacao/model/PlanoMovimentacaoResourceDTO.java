package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.area.model.Area;
import tosp.product.alm.nucleus.generic.parametrizacao.area.model.AreaSpecification;

public class PlanoMovimentacaoResourceDTO extends CoResourceDTO {

    private AreaSpecification aAreaSpecification;

    public PlanoMovimentacaoResourceDTO(PlanoMovimentacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aAreaSpecification = new AreaSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    public void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {

        PlanoMovimentacaoDTO lDTO = (PlanoMovimentacaoDTO) prCoEntityDTO;
        if (lDTO.getAreaId() != null) {
            Area lArea = aAreaSpecification.findById(lDTO.getAreaId());
            if (lArea != null) {
                lDTO.setViewAreaId(lArea.getNome());
            }
        }

    }
}
