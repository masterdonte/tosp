package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.BloqueioPedidoAtracacao.KDTipoBloqueioPA;

@SuppressWarnings("serial")
public class BloqueioPedidoAtracacaoDTO extends CoEntityDTO {

	private Long id;
	private Long pedidoAtracacaoId;
	private Long usuarioIdBlo;
	private Long usuarioIdDes;
	private String bloqueio;
	private String desbloqueio;
	private String observacao;
	private Long clienteId;
	private KDTipoBloqueioPA tipoBloqueio;
	private String obsDesbloqueio;
	private String viewclienteId;
	private String viewtipoBloqueio;
	private String viewusuarioIdBlo;
	private String viewusuarioIdDes;
	
    public BloqueioPedidoAtracacaoDTO() {
        super();
    }

    public BloqueioPedidoAtracacaoDTO(String prCulture) {
        this(new BloqueioPedidoAtracacao(), prCulture);
    }

    public BloqueioPedidoAtracacaoDTO(BloqueioPedidoAtracacao prBloqueioPedidoAtracacao, String prCulture) {
        super(prBloqueioPedidoAtracacao, prCulture);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getPedidoAtracacaoId() {
		return pedidoAtracacaoId;
	}

	public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
		this.pedidoAtracacaoId = pedidoAtracacaoId;
	}

	public Long getUsuarioIdBlo() {
		return usuarioIdBlo;
	}

	public void setUsuarioIdBlo(Long usuarioIdBlo) {
		this.usuarioIdBlo = usuarioIdBlo;
	}

	public Long getUsuarioIdDes() {
		return usuarioIdDes;
	}

	public void setUsuarioIdDes(Long usuarioIdDes) {
		this.usuarioIdDes = usuarioIdDes;
	}

	public String getBloqueio() {
		return bloqueio;
	}

	public void setBloqueio(String bloqueio) {
		this.bloqueio = bloqueio;
	}

	public String getDesbloqueio() {
		return desbloqueio;
	}

	public void setDesbloqueio(String desbloqueio) {
		this.desbloqueio = desbloqueio;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String getViewusuarioIdBlo() {
		return viewusuarioIdBlo;
	}

	public void setViewusuarioIdBlo(String viewusuarioIdBlo) {
		this.viewusuarioIdBlo = viewusuarioIdBlo;
	}

	public String getViewusuarioIdDes() {
		return viewusuarioIdDes;
	}

	public void setViewusuarioIdDes(String viewusuarioIdDes) {
		this.viewusuarioIdDes = viewusuarioIdDes;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public KDTipoBloqueioPA getTipoBloqueio() {
		return tipoBloqueio;
	}

	public void setTipoBloqueio(KDTipoBloqueioPA tipoBloqueio) {
		this.tipoBloqueio = tipoBloqueio;
	}

	public String getObsDesbloqueio() {
		return obsDesbloqueio;
	}

	public void setObsDesbloqueio(String obsDesbloqueio) {
		this.obsDesbloqueio = obsDesbloqueio;
	}

	public String getViewclienteId() {
		return viewclienteId;
	}

	public void setViewclienteId(String viewclienteId) {
		this.viewclienteId = viewclienteId;
	}

	public String getViewtipoBloqueio() {
		return viewtipoBloqueio;
	}

	public void setViewtipoBloqueio(String viewtipoBloqueio) {
		this.viewtipoBloqueio = viewtipoBloqueio;
	}
	
    
}
