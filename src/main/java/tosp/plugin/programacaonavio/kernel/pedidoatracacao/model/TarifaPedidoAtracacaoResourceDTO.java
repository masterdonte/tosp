package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuariaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

public class TarifaPedidoAtracacaoResourceDTO extends CoResourceDTO {

    private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
    private TarifaPortuariaSpecification aTarifaPortuariaSpecification = null;

    public TarifaPedidoAtracacaoResourceDTO(TarifaPedidoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        aTarifaPortuariaSpecification = new TarifaPortuariaSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        TarifaPedidoAtracacaoDTO lDTO = (TarifaPedidoAtracacaoDTO) prCoEntityDTO;
        
        OrganizacaoOperacional lCliente = aOrganizacaoOperacionalSpecification.findById(lDTO.getClienteTarifaId());
        OrganizacaoOperacional lClienteFat = aOrganizacaoOperacionalSpecification.findById(lDTO.getClienteFaturamentoId());
        TarifaPortuaria lTarifa = aTarifaPortuariaSpecification.findById(lDTO.getTarifaPortuariaId());
        
        lDTO.setViewclienteTarifaId(lCliente.getNome());
        lDTO.setViewcnpjCliente(lCliente.getIdOO());
        if(lClienteFat != null) {
        	lDTO.setViewclienteFaturamentoId(lClienteFat.getNome());
        	lDTO.setViewcnpjClienteFat(lClienteFat.getIdOO());
        }
        lDTO.setViewtarifaPortuariaId(lTarifa.getCodigo() + " : " + lTarifa.getDescricao());
        lDTO.setResponsaveisTarifa(lTarifa.getResponsaveis());
    }

}
