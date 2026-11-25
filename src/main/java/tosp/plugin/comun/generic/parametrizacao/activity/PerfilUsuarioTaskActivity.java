package tosp.plugin.comun.generic.parametrizacao.activity;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.foundation.core.kernel.cosession.model.CoSession;
import tosp.plugin.comun.generic.parametrizacao.model.UserEmapSpecification;
import tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;

public class PerfilUsuarioTaskActivity extends CoTaskActivity {

	private UsuarioEmapDTO aUsuarioEmapDTO;

	private UserEmapSpecification aUserSpec = null;
	private OrganizacaoOperacionalSpecification aOOSpec = null;

	public PerfilUsuarioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aUserSpec = new UserEmapSpecification(aCoContextExecution, aTransactionName);
		aOOSpec = new OrganizacaoOperacionalSpecification(aCoContextExecution, aTransactionName);
		//ClienteController
	}

	@Override
	protected boolean semantic() {		
		CoSession lCoSession = (CoSession) aCoContextExecution.get(CoConstant.COSESSION);

		if (lCoSession != null) {
			Usuario lUsuario = aUserSpec.findById(lCoSession.getCoUserId());
			String perfis = aUserSpec.findPerfisDoUsuario(lUsuario.getId());
			OrganizacaoOperacional lCliente = aOOSpec.findByUsuarioLogado();	            
			CoResourceDTO lCoResourceDTO = new CoResourceDTO(new UsuarioEmapDTO(new Usuario(), lCoSession.getCulture()), aCoContextExecution, aTransactionName);
			aUsuarioEmapDTO = (UsuarioEmapDTO) lCoResourceDTO.getDTO(lUsuario);
			aUsuarioEmapDTO.setPerfisUsuario(perfis);
			aUsuarioEmapDTO.setRemoteAdress(getUsuarioIp());
			if(lCliente != null){
				lCoResourceDTO = new CoResourceDTO(new OrganizacaoOperacionalDTO(new OrganizacaoOperacional(), lCoSession.getCulture()), aCoContextExecution, aTransactionName);	            	
				OrganizacaoOperacionalDTO lClienteDTO = (OrganizacaoOperacionalDTO) lCoResourceDTO.getDTO(lCliente);	            	
				OrganizacaoOperacional lTerminal = aUserSpec.findTerminalDoUsuario(lCliente.getId());
				aUsuarioEmapDTO.setPerfisCliente(lClienteDTO.getViewPerfil());
				aUsuarioEmapDTO.setViewclienteId(lClienteDTO.getNome());
				aUsuarioEmapDTO.setClienteId(lClienteDTO.getId());
				if(lTerminal != null) {
					aUsuarioEmapDTO.setViewterminalId(lTerminal.getNome());
					aUsuarioEmapDTO.setTerminalId(lTerminal.getId());
				}
			}
		} else {
			this.aCoMessageList.add("Usuario nao encontrado e/ou conectado.", CoMessage.KDType.kdError, "");
		}

		return !withError();
	}

	private String getUsuarioIp() {
		HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
		String remoteAddr = "";
    	if (request != null) {
            remoteAddr = request.getHeader("X-FORWARDED-FOR");
            if (remoteAddr == null || "".equals(remoteAddr)) {
                remoteAddr = request.getRemoteAddr();
            }
        }
		return remoteAddr;
	}

	public boolean Do() {
		return action(aTransactionName);
	}

	public String getResult() {
		String lResult = super.getResult();
        if (!this.aCoMessageList.withError()) {
            lResult = aUsuarioEmapDTO.toJSON();
        }
        return lResult;
	}

}
