package tosp.plugin.programacaonavio.kernel.servicobordo.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoQueryActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.AtividadeBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoResourceDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalResourceDTO;

public class ServicoBordoQueryActivity
extends CoQueryActivity<ServicoBordo, ServicoBordoDTO, ServicoBordoSpecification, ServicoBordoResourceDTO> {

	private KDQuery aQuery;
	private String aResult;

	public enum KDQuery {
		kdMotoristasServicoBordo, // CONDUTOR, MOTORISTA, VISITANTE, PROFISSIONAL (32 + 1024 + 8192 + 16384 = 25632)
		kdAtividadeBordo
	}

	public ServicoBordoQueryActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, ServicoBordo.class, ServicoBordoDTO.class, ServicoBordoSpecification.class, ServicoBordoResourceDTO.class);
	}

	protected boolean semantic() {
		if (aQuery == KDQuery.kdMotoristasServicoBordo) {
			aResult = getMotoristas();
		}
		
		if (aQuery == KDQuery.kdAtividadeBordo) {
			aResult = getAtividades();
		}
		return !withError();
	}

	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic, KDQuery prKDQuery) {
		this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;
		this.aQuery = prKDQuery;
		return action(aTransactionName);
	}
	
	public boolean Do(KDQuery prKDQuery) {
		this.aQuery = prKDQuery;
		return action(aTransactionName);
	}

	@Override
	public String getResult() {		
		return aResult;	        
	}

	@SuppressWarnings({"unchecked"})
	private String getMotoristas() {
		List<OrganizacaoOperacional> list = (List<OrganizacaoOperacional>) aSpecification.findMotoristasParaServicoBordo(aCoQueryObjectDynamic);
		CoAggregate<OrganizacaoOperacional> lCoAggregate = new CoAggregate<OrganizacaoOperacional>(list);
		OrganizacaoOperacionalResourceDTO lCoResourceDTO = new OrganizacaoOperacionalResourceDTO(new OrganizacaoOperacionalDTO(), aCoContextExecution, aTransactionName);
		return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
	}
	
	private String getAtividades() {
		List<AtividadeBordo> list = aSpecification.findAtividadeBordo(null);
		return CoJSON.toJSONFast(list);		
	}

}