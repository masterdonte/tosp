package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.porto.model.Porto;
import tosp.product.alm.nucleus.generic.parametrizacao.porto.model.PortoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;

public class ItemPedidoAtracacaoResourceDTO extends CoResourceDTO {

	private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
    private CoLocalizationManager aCoLocalization = null;
    private NavioSpecification aNavioSpecification = null;
    private PortoSpecification aPortoSpecification = null;
    private NCMSpecification aNCMSpecification = null;

    public ItemPedidoAtracacaoResourceDTO(ItemPedidoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        aPortoSpecification = new PortoSpecification(prCoContextExecution, prTransactionName);
        aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
        aNCMSpecification = new NCMSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        ItemPedidoAtracacaoDTO lDTO = (ItemPedidoAtracacaoDTO) prCoEntityDTO;

        /* ENUM */
        lDTO.setViewcarga(aCoLocalization.getMessage(lDTO.getCarga().name()).astMessage.toUpperCase());
        
        if(lDTO.getTipo() != null) {
        	lDTO.setViewtipo(lDTO.getTipo().toString().toUpperCase());
        }
        
        /* PORTO ORI */
        Porto lPortoOri = aPortoSpecification.findById(lDTO.getPortoItemIdOri());
        lDTO.setViewportoItemIdOri(lPortoOri.getNome());

        /* PORTO DES */
        Porto lPortoDes = aPortoSpecification.findById(lDTO.getPortoItemIdDes());
        lDTO.setViewportoItemIdDes(lPortoDes.getNome());

        /* CLIENTE */
        OrganizacaoOperacional lCliente = aOrganizacaoOperacionalSpecification.findById(lDTO.getObjetoClienteId());
        lDTO.setViewobjetoClienteId(lCliente.getNome());

        /* OPERADOR */
        OrganizacaoOperacional lOperadorModal = aOrganizacaoOperacionalSpecification.findById(lDTO.getOperadorModalId());
        lDTO.setViewoperadorModalId(lOperadorModal.getNome());

        /* NCM */
        NCM lNCM = aNCMSpecification.findById(lDTO.getNcmId());
        lDTO.setViewncmId(lNCM.getCodigoCompleto().concat(" - ").concat(lNCM.getDescricao()));
        
        /* NAVIO */
        if(lDTO.getNavioIdOri() != null) {
        	Navio lNavio = aNavioSpecification.findById(lDTO.getNavioIdOri());
            lDTO.setViewnavioIdOri(lNavio.getNome());
        }
        
        if(lDTO.getNavioIdDes() != null) {
        	Navio lNavio = aNavioSpecification.findById(lDTO.getNavioIdDes());
            lDTO.setViewnavioIdDes(lNavio.getNome());
        }
        //BooleanUtils.toIntegerObject(lDTO.getFlagShipToShip(), 1, 0, 0);
    	//lDTO.setFlagShipToShip(BooleanUtils.toBooleanObject(lDTO.getShipToShip()));
    }

}
