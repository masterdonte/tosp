package tosp.plugin.migracaojanela.kernel.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteSpecification;

public class MigracaoJanelaTransporteResourceDTO extends CoResourceDTO {

    private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
    private TransporteSpecification aTransporteSpecification = null;

    public MigracaoJanelaTransporteResourceDTO(MigracaoJanelaTransporteDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        aTransporteSpecification = new TransporteSpecification(prCoContextExecution, prTransactionName);

    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        MigracaoJanelaTransporteDTO lDTO = (MigracaoJanelaTransporteDTO) prCoEntityDTO;

        Transporte lTransporte = aTransporteSpecification.findById(lDTO.getTransporteId());
        lDTO.setViewTransporteId(lTransporte.getNome());

        OrganizacaoOperacional lMotorista = aOrganizacaoOperacionalSpecification.findById(lDTO.getMotoristaId());
        lDTO.setViewMotoristaId(lMotorista.getNome());

    }

}
