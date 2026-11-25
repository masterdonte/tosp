package tosp.plugin.comun.generic.inadimplencia.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

public class InadimplenciaResourceDTO extends CoResourceDTO {
	
	private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification;
	
	private CoLocalizationManager aCoLocalization = null;
	 
	public InadimplenciaResourceDTO(InadimplenciaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
		aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
	}
	
	@Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        InadimplenciaDTO lDTO = (InadimplenciaDTO) prCoEntityDTO;               
        OrganizacaoOperacional organizacaoOperacional = aOrganizacaoOperacionalSpecification.findById(lDTO.getClienteId());
        lDTO.setViewclienteId(organizacaoOperacional.getNome());
        lDTO.setViewstatus(aCoLocalization.getMessage(lDTO.getStatus().name()).astMessage.toUpperCase());
        lDTO.setDataEmissaoNF(lDTO.getDataEmissaoNF().substring(0, 10));
        lDTO.setDataVencimentoNF(lDTO.getDataVencimentoNF().substring(0, 10));

    }
}
