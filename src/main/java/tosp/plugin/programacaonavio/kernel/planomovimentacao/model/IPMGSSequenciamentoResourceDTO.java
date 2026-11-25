package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

@SuppressWarnings("unused")
public class IPMGSSequenciamentoResourceDTO extends CoResourceDTO {
    private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;

    // private IPMGSSequenciamentoSpecification aSequenciamentoPMGSSpecification;
    private IPMGranelSolidoSpecification aIPMGranelSolidoSpecification;

    public IPMGSSequenciamentoResourceDTO(IPMGSSequenciamentoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);

        aIPMGranelSolidoSpecification = new IPMGranelSolidoSpecification(prCoContextExecution, prTransactionName);
        // aSequenciamentoPMGSSpecification = new IPMGSSequenciamentoSpecification(prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    public void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {

    	CoLocalizationManager aColocalization = new CoLocalizationManager(getClass(), getCulture());
        IPMGSSequenciamentoDTO lDTO = (IPMGSSequenciamentoDTO) prCoEntityDTO;
        if (lDTO.getIpmGranelSolidoId() != null) {
            Long lPedidoAtracacaoId = (Long) aIPMGranelSolidoSpecification.getPedidoAtracaoId(lDTO.getIpmGranelSolidoId());
            lDTO.setPedidoAtracacaoId(lPedidoAtracacaoId);
        }
        if (lDTO.getOperadorModalId() != null) {
            OrganizacaoOperacional lOrganizacaoOperacional = aOrganizacaoOperacionalSpecification.findById(lDTO.getOperadorModalId());
            lDTO.setViewoperadorModalId(lOrganizacaoOperacional.getNome());
        }
    }
}
