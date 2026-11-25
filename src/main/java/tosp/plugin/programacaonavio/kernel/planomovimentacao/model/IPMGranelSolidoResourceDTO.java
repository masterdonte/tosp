package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMSpecification;

public class IPMGranelSolidoResourceDTO extends ItemPlanoMovimentacaoResourceDTO {

    private NCMSpecification aNCMSpecification = null;

    public IPMGranelSolidoResourceDTO(IPMGranelSolidoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aNCMSpecification = new NCMSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    public void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        IPMGranelSolidoDTO lDTO = (IPMGranelSolidoDTO) prCoEntityDTO;

        if (lDTO.getNcmId() != null) {
            NCM lNCM = aNCMSpecification.findById(lDTO.getNcmId());
            lDTO.setViewncmId(lNCM.getDescricao());
        }

    }
}
