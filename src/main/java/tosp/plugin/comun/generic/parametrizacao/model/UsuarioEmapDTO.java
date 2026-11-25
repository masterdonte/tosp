package tosp.plugin.comun.generic.parametrizacao.model;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioDTO;

public class UsuarioEmapDTO extends UsuarioDTO {

	private static final long serialVersionUID = 1L;
	
	private Long clienteId;
	private Long terminalId;
	private String viewclienteId;
	private String viewterminalId;
	private String perfisCliente;
	private String perfisUsuario;
	private String remoteAdress;
	
	public UsuarioEmapDTO(Usuario prUsuario, String prCulture) {
        super(prUsuario, prCulture);
    }

    public UsuarioEmapDTO() {
        super(new Usuario(), "");
    }
	public Long getClienteId() {
		return clienteId;
	}
	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
	public Long getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(Long terminalId) {
		this.terminalId = terminalId;
	}
	public String getViewclienteId() {
		return viewclienteId;
	}
	public void setViewclienteId(String viewclienteId) {
		this.viewclienteId = viewclienteId;
	}
	public String getViewterminalId() {
		return viewterminalId;
	}
	public void setViewterminalId(String viewterminalId) {
		this.viewterminalId = viewterminalId;
	}
	public String getPerfisCliente() {
		return perfisCliente;
	}
	public void setPerfisCliente(String perfisCliente) {
		this.perfisCliente = perfisCliente;
	}
	public String getPerfisUsuario() {
		return perfisUsuario;
	}
	public void setPerfisUsuario(String perfisUsuario) {
		this.perfisUsuario = perfisUsuario;
	}
	public String getRemoteAdress() {
		return remoteAdress;
	}
	public void setRemoteAdress(String remoteAdress) {
		this.remoteAdress = remoteAdress;
	}
	
}
