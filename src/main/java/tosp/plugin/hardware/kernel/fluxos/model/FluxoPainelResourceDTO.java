package tosp.plugin.hardware.kernel.fluxos.model;

import org.apache.commons.lang.StringUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

public class FluxoPainelResourceDTO extends CoResourceDTO {
	private OrganizacaoOperacionalSpecification aOOSpecification;
	
	public FluxoPainelResourceDTO(FluxoPainelDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aOOSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
    }
	
	@Override
	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		super.updateDTO(prCoEntityDTO, prView);
		FluxoPainelDTO lDTO = (FluxoPainelDTO) prCoEntityDTO;
		lDTO.setOcorrencia(lDTO.getCreatedCoEntity());
		lDTO.preparaMensagemDV(lDTO.getMensagem(), lDTO.getStatus());
		if(StringUtils.isNotBlank(lDTO.getCpf())) {
			OrganizacaoOperacional lMotorista = aOOSpecification.findByOOIdPerfilOO(lDTO.getCpf(), null);
			if(lMotorista != null) {
				lDTO.setMsgCpf(lMotorista.getNome());
			}
		}
	}

}
