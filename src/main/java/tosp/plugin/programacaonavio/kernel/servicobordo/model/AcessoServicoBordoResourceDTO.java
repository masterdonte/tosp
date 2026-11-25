package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteSpecification;

public class AcessoServicoBordoResourceDTO extends CoResourceDTO {

	private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification;
	private TransporteSpecification aTranSpecification;
	
	public AcessoServicoBordoResourceDTO(AcessoServicoBordoDTO prCoEntityDTO,  CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
		aTranSpecification = new TransporteSpecification(prCoContextExecution, prTransactionName);
	}

	
	@Override
    public void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        AcessoServicoBordoDTO lDTO = (AcessoServicoBordoDTO) prCoEntityDTO;

        OrganizacaoOperacional lMotorista = aOrganizacaoOperacionalSpecification.findById(lDTO.getMotoristaId());

        if (lMotorista != null) {
        	lDTO.setViewmotoristaId(lMotorista.getNome());
        }
        
        Transporte lVeiculo = aTranSpecification.findById(lDTO.getVeiculoId());
        
        if (lVeiculo != null) {
        	lDTO.setViewveiculoId(lVeiculo.getNome());
        }
	}
}
