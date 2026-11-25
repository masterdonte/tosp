package tosp.plugin.comun.generic.autorizacaoemap.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteSpecification;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoResourceDTO;

public class AutorizacaoEmapResourceDTO extends AutorizacaoResourceDTO {

	private CoLocalizationManager aCoLocalization = null;
	private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification;
	private TransporteSpecification aTransporteSpecification;

	public AutorizacaoEmapResourceDTO(AutorizacaoEmapDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
			String prTransactionName) {
		super(prCoEntityDTO, prCoContextExecution, prTransactionName);
		aTransporteSpecification = new TransporteSpecification(prCoContextExecution, prTransactionName);
		aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName, OrganizacaoOperacional.class);
		aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
	}


	@Override
	protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
		super.updateDTO(prCoEntityDTO, prView);

		AutorizacaoEmapDTO ldto = (AutorizacaoEmapDTO) prCoEntityDTO;
		Transporte lTransporte = aTransporteSpecification.findById(ldto.getTransporteId());        
		OrganizacaoOperacional lTransportadora = aOrganizacaoOperacionalSpecification.findById(ldto.getCarrierId());
		OrganizacaoOperacional lCliente = aOrganizacaoOperacionalSpecification.findById(ldto.getClienteIdFin());
		OrganizacaoOperacional lMotorista = aOrganizacaoOperacionalSpecification.findById(ldto.getCondutorId());

		ldto.setViewtransporteId(lTransporte.getIdentificador());
		ldto.setViewcarrierId(lTransportadora.getNome());
		ldto.setViewclienteIdFin(lCliente.getCoEntityName());
		ldto.setViewcondutorId(lMotorista.getNome());
		ldto.setViewestado(aCoLocalization.getMessage(ldto.getEstado().name()).astMessage.toUpperCase());
	}

}
