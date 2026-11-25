package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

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

public class ItemPlanoAtracacaoResourceDTO extends CoResourceDTO {

	private NCMSpecification aNCMSpecification = null;
	private NavioSpecification aNavioSpecification = null;
	private PortoSpecification aPortoSpecification = null;
	private CoLocalizationManager aCoLocalization = null;    
	private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;

	public ItemPlanoAtracacaoResourceDTO(ItemPlanoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
		aNCMSpecification = new NCMSpecification(prCoContextExecution, prTransactionName);
		aPortoSpecification = new PortoSpecification(prCoContextExecution, prTransactionName);
		aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
		aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
	}

	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		super.updateDTO(prCoEntityDTO, prView);

		ItemPlanoAtracacaoDTO lDTO = (ItemPlanoAtracacaoDTO) prCoEntityDTO;

		lDTO.setViewcarga(aCoLocalization.getMessage(lDTO.getCarga().name()).astMessage.toUpperCase());

		if(lDTO.getTipo() != null) {
			lDTO.setViewtipo(lDTO.getTipo().toString());
		}

		OrganizacaoOperacional lCliente = aOrganizacaoOperacionalSpecification.findById(lDTO.getClienteId());
		lDTO.setViewclienteId(lCliente.getNome());

		OrganizacaoOperacional lOperador = aOrganizacaoOperacionalSpecification.findById(lDTO.getOperadorModalId());
		lDTO.setViewoperadorModalId(lOperador.getNome());

		NCM lNCM = aNCMSpecification.findById(lDTO.getNcmId());
		lDTO.setViewncmId(lNCM.getCodigoCompleto().concat(" - ").concat(lNCM.getDescricao()));

		if(lDTO.getPortoItemIdOri() != null) {
			Porto lPorto = aPortoSpecification.findById(lDTO.getPortoItemIdOri());
			lDTO.setViewportoItemIdOri(lPorto.getNome());
		}

		if(lDTO.getPortoItemIdDes() != null) {
			Porto lPorto = aPortoSpecification.findById(lDTO.getPortoItemIdDes());
			lDTO.setViewportoItemIdDes(lPorto.getNome());
		}

		if(lDTO.getNavioIdOri() != null) {
			Navio lNavio = aNavioSpecification.findById(lDTO.getNavioIdOri());
			lDTO.setViewnavioIdOri(lNavio.getNome());
		}

		if(lDTO.getNavioIdDes() != null) {
			Navio lNavio = aNavioSpecification.findById(lDTO.getNavioIdDes());
			lDTO.setViewnavioIdDes(lNavio.getNome());
		}
	}

}
