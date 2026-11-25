package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacao.KDField;

@SuppressWarnings("serial")
public class HistoricoPedidoAtracacaoDTO extends CoEntityDTO {

    private Long id;    
    private Long pedidoAtracacaoId;
    private Long usuarioId;
    private KDField tipo;
    private String valor;    
    private String ocorrencia;    
    private String viewusuarioId;
    private String viewtipo;

    public HistoricoPedidoAtracacaoDTO() {
        super();
    }

    public HistoricoPedidoAtracacaoDTO(String prCulture) {
        this(new HistoricoPedidoAtracacao(), prCulture);
    }

    public HistoricoPedidoAtracacaoDTO(HistoricoPedidoAtracacao prBloqueioPedidoAtracacao, String prCulture) {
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

	public Long getUsuarioId() {
		return usuarioId;
	}

	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}

	public KDField getTipo() {
		return tipo;
	}

	public void setTipo(KDField tipo) {
		this.tipo = tipo;
	}

	public String getValor() {
		return valor;
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public String getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(String ocorrencia) {
		this.ocorrencia = ocorrencia;
	}

	public String getViewusuarioId() {
		return viewusuarioId;
	}

	public void setViewusuarioId(String viewusuarioId) {
		this.viewusuarioId = viewusuarioId;
	}

	public String getViewtipo() {
		return viewtipo;
	}

	public void setViewtipo(String viewtipo) {
		this.viewtipo = viewtipo;
	}

    
}
