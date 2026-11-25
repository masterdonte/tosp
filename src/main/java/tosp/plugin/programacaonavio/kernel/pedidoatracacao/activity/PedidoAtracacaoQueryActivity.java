package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoQueryActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ExMarcasNcmsGranel;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalDTO;
import tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;

public class PedidoAtracacaoQueryActivity
extends CoQueryActivity<PedidoAtracacao, PedidoAtracacaoDTO, PedidoAtracacaoSpecification, PedidoAtracacaoResourceDTO> {

	private KDQuery aQuery;
	private List<?> aResultList;
	private String aResult;

	public enum KDQuery {
		findClientesItemPedido,
		findOperadoresItemPedido,
		findMarcasNCMsDoGranel,
		findOOFromPedidoByTarifa,
		findClienteAndOperadorFromPedido,
		findClientesMatrizes,
	}

	public PedidoAtracacaoQueryActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, PedidoAtracacao.class, PedidoAtracacaoDTO.class, PedidoAtracacaoSpecification.class,
				PedidoAtracacaoResourceDTO.class);
	}

	protected boolean semantic() {
		if (aQuery.equals(KDQuery.findClientesItemPedido)) {
			aResultList = aSpecification.findClientesItemPedido(aCoQueryObjectDynamic);
			aResult = getResultClientes();
		}
		
		if (aQuery.equals(KDQuery.findOperadoresItemPedido)) {
			aResultList = aSpecification.findOperadoresItemPedido(aCoQueryObjectDynamic);
			aResult = getResultOperadores();
		}
		
		if (aQuery.equals(KDQuery.findMarcasNCMsDoGranel)) {
			List<ExMarcasNcmsGranel> list = aSpecification.findMarcasNCMsDoGranel(aCoQueryObjectDynamic);			
			aResult = CoJSON.toJSON(list);		
		}
		
		if (aQuery.equals(KDQuery.findClienteAndOperadorFromPedido)) {
			aResultList = aSpecification.findClienteAndOperadorFromPedido(aCoQueryObjectDynamic);
			aResult = getResultClientes();
		}
		
		if (aQuery.equals(KDQuery.findOOFromPedidoByTarifa)) {
			aResultList = aSpecification.findOrganizacaoFromPedidoByTarifa(aCoQueryObjectDynamic);
			aResult = getResultClientes();
		}
		
		if (aQuery.equals(KDQuery.findClientesMatrizes)) {
			aResultList = aSpecification.findClientesMatrizes(aCoQueryObjectDynamic);
			aResult = getResultClientes();
		}
		
		/*if (aQuery.equals(KDQuery.findPedidoAtracacao)) {
		 * // Mostra como retornar sem usar uma entidade sem usar o manutenir
			CoAggregate<PedidoAtracacao> lCoAggregate = new CoAggregate<PedidoAtracacao>(aSpecification.findByFilter(aCoQueryObjectDynamic));
			PedidoAtracacaoResourceDTO lCoResourceDTO = new PedidoAtracacaoResourceDTO(new PedidoAtracacaoDTO(), aCoContextExecution, aTransactionName);
			aResult = lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
		}*/
		return !aCoMessageList.withError();
	}

	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic, KDQuery prKDQuery) {
		this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;
		this.aQuery = prKDQuery;
		return action(aTransactionName);
	}

	@Override
	public String getResult() {		
		return aResult;	        
	}
	
	@SuppressWarnings({"unchecked"})
	private String getResultClientes() {
		List<OrganizacaoOperacional> list = (List<OrganizacaoOperacional>) aResultList;
		CoAggregate<OrganizacaoOperacional> lCoAggregate = new CoAggregate<OrganizacaoOperacional>(list);
		ClienteResourceDTO lCoResourceDTO = new ClienteResourceDTO(new ClienteDTO(), aCoContextExecution, aTransactionName);
		return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
	}

	@SuppressWarnings({"unchecked"})
	private String getResultOperadores() {
		List<OrganizacaoOperacional> list = (List<OrganizacaoOperacional>) aResultList;
		CoAggregate<OrganizacaoOperacional> lCoAggregate = new CoAggregate<OrganizacaoOperacional>(list);
		OperadorModalResourceDTO lCoResourceDTO = new OperadorModalResourceDTO(new OperadorModalDTO(), aCoContextExecution, aTransactionName);
		return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
	}

}