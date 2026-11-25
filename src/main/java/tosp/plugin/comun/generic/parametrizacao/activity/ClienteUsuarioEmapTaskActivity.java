package tosp.plugin.comun.generic.parametrizacao.activity;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tosp.foundation.aut.generic.perfil.model.Perfil;
import tosp.foundation.aut.generic.perfil.model.PerfilDTO;
import tosp.foundation.aut.generic.perfil.model.PerfilResourceDTO;
import tosp.foundation.aut.generic.perfil.model.PerfilSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.model.UserEmapSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteUsuario;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteUsuarioDTO;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteUsuarioResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteUsuarioSpecification;

public class ClienteUsuarioEmapTaskActivity extends CoTaskActivity{

	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private ClienteUsuarioSpecification aClienteUsuarioSpecification;
	private UserEmapSpecification aUserEmapSpecification;
	private PerfilSpecification aPerfilSpecification;
	private String aResultList = null;
	private KDAcao aAcao;
	
	public enum KDAcao{
		kdConsulta, kdTrocarMaster, kdPerfil
	}
	
	public ClienteUsuarioEmapTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aClienteUsuarioSpecification = new ClienteUsuarioSpecification(prCoContextExecution, prTransactionName);
		aUserEmapSpecification = new UserEmapSpecification(prCoContextExecution, prTransactionName);
		aPerfilSpecification = new PerfilSpecification(prCoContextExecution, prTransactionName);
	}	
	
    public boolean Do(CoQueryObjectDynamic coQueryObjectDynamic, KDAcao prAcao) {
    	aCoQueryObjectDynamic = coQueryObjectDynamic;
    	aAcao = prAcao;
        return action(aTransactionName);
    }
	
	@Override
	protected boolean semantic() {
		if(aAcao.equals(KDAcao.kdConsulta)) {
			getClienteUsuarioResult();
		}
		
		if(aAcao.equals(KDAcao.kdTrocarMaster)) {
			trocarMasterUsuario();			
		}

		if(aAcao.equals(KDAcao.kdPerfil)) {
			getPerfilUsuarioResult();			
		}
		
		return !withError();
	}
	
	private void trocarMasterUsuario() {
		Long lId = aCoQueryObjectDynamic.getAsLong(ClienteUsuario.class.getSimpleName(), "id");
		
		if(lId == null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Cliente não informado."));
			return;
		}
		
		ClienteUsuario lClienteUsuario = aClienteUsuarioSpecification.findById(lId);
		aUserEmapSpecification.trocarMasterCliente(lClienteUsuario);
	}

	private void getClienteUsuarioResult() {
		Long lClienteId = aCoQueryObjectDynamic.getAsLong(ClienteUsuario.class.getSimpleName(), "clienteid");
		
		if(lClienteId == null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Cliente não informado."));
			return;
		}
		
		List<ClienteUsuario> lColClienteUsuario = aClienteUsuarioSpecification.findByFilter(aCoQueryObjectDynamic);
		ClienteUsuarioResourceDTO lResourceDTO = new ClienteUsuarioResourceDTO(new ClienteUsuarioDTO(), aCoContextExecution, aTransactionName);
		CoAggregate<ClienteUsuario> lCoAggregate = new CoAggregate<ClienteUsuario>(lColClienteUsuario);
		aResultList = lResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
	}
	

	private void getPerfilUsuarioResult() {
		String lLogin = aCoQueryObjectDynamic.getAsString(Perfil.class.getSimpleName(), "login");
		
		if(StringUtils.isBlank(lLogin)) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Login não informado."));
			return;
		}

		List<Perfil> lPerfilUsuario = aPerfilSpecification.findByUserId(lLogin);
		PerfilResourceDTO lResourceDTO = new PerfilResourceDTO(new PerfilDTO(), aCoContextExecution, aTransactionName);
		CoAggregate<Perfil> lCoAggregate = new CoAggregate<Perfil>(lPerfilUsuario);
		aResultList = lResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
	}
	
	@Override
	public String getResult() {
		String lResult = super.getResult();
		if(!withError() && !aAcao.equals(KDAcao.kdTrocarMaster)) {			
			lResult = aResultList;			
		}
		return lResult;
	}
}
