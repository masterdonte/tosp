package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.porto.model.Porto;
import tosp.product.alm.nucleus.generic.parametrizacao.porto.model.PortoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;

public class PedidoFundeioResourceDTO extends CoResourceDTO {

    private CoLocalizationManager aCoLocalization = null;
    private NavioSpecification aNavioSpecification = null;
    private PortoSpecification aPortoSpecification = null;
    private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;

    public PedidoFundeioResourceDTO(PedidoFundeioDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
        aPortoSpecification = new PortoSpecification(prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);

    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        PedidoFundeioDTO lDTO = (PedidoFundeioDTO) prCoEntityDTO;

        /* ENUM */
        lDTO.setViewareaFundeio(aCoLocalization.getMessage(lDTO.getAreaFundeio().name()).astMessage.toUpperCase());

        /* NAVIO */
        Navio lNavio = aNavioSpecification.findById(lDTO.getNavioId());
        lDTO.setViewnavioId(lNavio.getNome());

        /* AGENCIA */
        OrganizacaoOperacional lAgencia = aOrganizacaoOperacionalSpecification.findById(lDTO.getAgenciaId());
        lDTO.setViewagenciaId(lAgencia.getNome());

        /* PORTO DESTINO */
        Porto lPortoDestino = aPortoSpecification.findById(lDTO.getPortoIdDes());
        lDTO.setViewportoIdDes(lPortoDestino.getNome());

    }

}
