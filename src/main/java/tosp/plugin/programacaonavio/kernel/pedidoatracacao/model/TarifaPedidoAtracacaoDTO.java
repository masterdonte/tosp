package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class TarifaPedidoAtracacaoDTO extends CoEntityDTO {

    private Long id;
    private Long clienteTarifaId;
    private Long tarifaPortuariaId;
    private Long pedidoAtracacaoId;
    private Long clienteFaturamentoId;
    private Long itemPedidoAtracacaoId;
    private String viewtarifaPortuariaId;
    private String viewclienteTarifaId;
    private String viewclienteFaturamentoId;
    private String viewcnpjCliente;
    private String viewcnpjClienteFat;
    private Integer responsaveisTarifa;
    private String observacao;
    private boolean usuarioInterno;
 
    public TarifaPedidoAtracacaoDTO() {
        super();
    }

    public TarifaPedidoAtracacaoDTO(String prCulture) {
        this(new TarifaPedidoAtracacao(), prCulture);
    }

    public TarifaPedidoAtracacaoDTO(TarifaPedidoAtracacao prTarifaPedidoAtracacao, String prCulture) {
        super(prTarifaPedidoAtracacao, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTarifaPortuariaId() {
        return tarifaPortuariaId;
    }

    public void setTarifaPortuariaId(Long tarifaPortuariaId) {
        this.tarifaPortuariaId = tarifaPortuariaId;
    }

    public Long getItemPedidoAtracacaoId() {
        return itemPedidoAtracacaoId;
    }

    public void setItemPedidoAtracacaoId(Long itemPedidoAtracacaoId) {
        this.itemPedidoAtracacaoId = itemPedidoAtracacaoId;
    }

    public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String getViewtarifaPortuariaId() {
        return viewtarifaPortuariaId;
    }

    public void setViewtarifaPortuariaId(String viewtarifaPortuariaId) {
        this.viewtarifaPortuariaId = viewtarifaPortuariaId;
    }

    public Long getClienteTarifaId() {
        return clienteTarifaId;
    }

    public void setClienteTarifaId(Long clienteTarifaId) {
        this.clienteTarifaId = clienteTarifaId;
    }

    public String getViewclienteTarifaId() {
        return viewclienteTarifaId;
    }

    public void setViewclienteTarifaId(String viewclienteTarifaId) {
        this.viewclienteTarifaId = viewclienteTarifaId;
    }

	public Long getPedidoAtracacaoId() {
		return pedidoAtracacaoId;
	}

	public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
		this.pedidoAtracacaoId = pedidoAtracacaoId;
	}

	public Long getClienteFaturamentoId() {
		return clienteFaturamentoId;
	}

	public void setClienteFaturamentoId(Long clienteFaturamentoId) {
		this.clienteFaturamentoId = clienteFaturamentoId;
	}

	public String getViewclienteFaturamentoId() {
		return viewclienteFaturamentoId;
	}

	public void setViewclienteFaturamentoId(String viewclienteFaturamentoId) {
		this.viewclienteFaturamentoId = viewclienteFaturamentoId;
	}

	public String getViewcnpjCliente() {
		return viewcnpjCliente;
	}

	public void setViewcnpjCliente(String viewcnpjCliente) {
		this.viewcnpjCliente = viewcnpjCliente;
	}

	public String getViewcnpjClienteFat() {
		return viewcnpjClienteFat;
	}

	public void setViewcnpjClienteFat(String viewcnpjClienteFat) {
		this.viewcnpjClienteFat = viewcnpjClienteFat;
	}

	public Integer getResponsaveisTarifa() {
		return responsaveisTarifa;
	}

	public void setResponsaveisTarifa(Integer responsaveisTarifa) {
		this.responsaveisTarifa = responsaveisTarifa;
	}

	public boolean isUsuarioInterno() {
		return usuarioInterno;
	}

	public void setUsuarioInterno(boolean usuarioInterno) {
		this.usuarioInterno = usuarioInterno;
	}

}
