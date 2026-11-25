package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

public class IPMGSSequenciamentoClienteResourceDTO extends CoResourceDTO {

    GrupoMercadoriaSpecification aGrupoMercadoriaSpecification = null;
    MercadoriaSpecification aMercadoriaSpecification = null;
    OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;

    public IPMGSSequenciamentoClienteResourceDTO(IPMGSSequenciamentoClienteDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aGrupoMercadoriaSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);
        aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    public void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {

        IPMGSSequenciamentoClienteDTO lDTO = (IPMGSSequenciamentoClienteDTO) prCoEntityDTO;
        if (lDTO.getGrupoMercadoriaId() != null) {
            GrupoMercadoria lGrupoMercadoria = aGrupoMercadoriaSpecification.findById(lDTO.getGrupoMercadoriaId());
            lDTO.setViewGrupoMercadoriaId(lGrupoMercadoria.getNroGrupo());
        }
        if (lDTO.getMercadoriaId() != null) {
            Mercadoria lMercadoria = aMercadoriaSpecification.findById(lDTO.getMercadoriaId());
            lDTO.setViewMercadoriaId(lMercadoria.getNome());
        }
        if (lDTO.getClienteId() != null) {
            OrganizacaoOperacional lCliente = aOrganizacaoOperacionalSpecification.findById(lDTO.getClienteId());
            lDTO.setViewClienteId(lCliente.getNome());
        }
    }

}
