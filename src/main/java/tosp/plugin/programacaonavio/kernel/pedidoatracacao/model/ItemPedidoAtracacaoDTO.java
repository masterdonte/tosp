package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoItemPA;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;

@SuppressWarnings("serial")
public class ItemPedidoAtracacaoDTO extends CoEntityDTO {

    private Long id;
    private Long pedidoAtracacaoId;
    private Long portoItemIdOri;
    private Long portoItemIdDes;
    private Long ncmId;
    private Long operadorModalId;
    private Long objetoClienteId;    
    private String liberado;
    private String marca;
    private Long peso;
    private Integer qtd;
    private Double tempo;
    private KDCarga carga;
    private KDTipoItemPA tipo;
    private Long navioIdOri;
    private Long navioIdDes;
    private String prontidaoDoc;
    private String prontidaoOper;
    private Integer atracacao;
    private Boolean shipToShip;
    private Long usuarioIdDoc;
    private Long usuarioIdOper;

    private String viewcarga;
    private String viewpedidoAtracacaoId;
    private String viewportoItemIdOri;
    private String viewportoItemIdDes;
    private String viewncmId;
    private String viewoperadorModalId;
    private String viewobjetoClienteId;
    private String viewnavioIdOri;
    private String viewnavioIdDes;
    private String viewtipo;

    public ItemPedidoAtracacaoDTO() {
        super();
    }

    public ItemPedidoAtracacaoDTO(String prCulture) {
        this(new ItemPedidoAtracacao(), prCulture);
    }

    public ItemPedidoAtracacaoDTO(ItemPedidoAtracacao prItemPedidoAtracacao, String prCulture) {
        super(prItemPedidoAtracacao, prCulture);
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

    public Long getPortoItemIdOri() {
        return portoItemIdOri;
    }

    public void setPortoItemIdOri(Long portoItemIdOri) {
        this.portoItemIdOri = portoItemIdOri;
    }

    public Long getPortoItemIdDes() {
        return portoItemIdDes;
    }

    public void setPortoItemIdDes(Long portoItemIdDes) {
        this.portoItemIdDes = portoItemIdDes;
    }

    public Long getNcmId() {
        return ncmId;
    }

    public void setNcmId(Long ncmId) {
        this.ncmId = ncmId;
    }

    public Long getOperadorModalId() {
        return operadorModalId;
    }

    public void setOperadorModalId(Long operadorModalId) {
        this.operadorModalId = operadorModalId;
    }
    
    public KDCarga getCarga() {
        return carga;
    }

    public void setCarga(KDCarga carga) {
        this.carga = carga;
    }

    public String getLiberado() {
        return liberado;
    }

    public void setLiberado(String liberado) {
        this.liberado = liberado;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public String getViewcarga() {
        return viewcarga;
    }

    public void setViewcarga(String viewcarga) {
        this.viewcarga = viewcarga;
    }

    public String getViewpedidoAtracacaoId() {
        return viewpedidoAtracacaoId;
    }

    public void setViewpedidoAtracacaoId(String viewpedidoAtracacaoId) {
        this.viewpedidoAtracacaoId = viewpedidoAtracacaoId;
    }

    public String getViewportoItemIdOri() {
        return viewportoItemIdOri;
    }

    public void setViewportoItemIdOri(String viewportoItemIdOri) {
        this.viewportoItemIdOri = viewportoItemIdOri;
    }

    public String getViewportoItemIdDes() {
        return viewportoItemIdDes;
    }

    public void setViewportoItemIdDes(String viewportoItemIdDes) {
        this.viewportoItemIdDes = viewportoItemIdDes;
    }

    public String getViewncmId() {
        return viewncmId;
    }

    public void setViewncmId(String viewncmId) {
        this.viewncmId = viewncmId;
    }

    public String getViewoperadorModalId() {
        return viewoperadorModalId;
    }

    public void setViewoperadorModalId(String viewoperadorModalId) {
        this.viewoperadorModalId = viewoperadorModalId;
    }

    public Double getTempo() {
        return tempo;
    }

    public void setTempo(Double tempo) {
        this.tempo = tempo;
    }

	public Long getObjetoClienteId() {
		return objetoClienteId;
	}

	public void setObjetoClienteId(Long objetoClienteId) {
		this.objetoClienteId = objetoClienteId;
	}

	public String getViewobjetoClienteId() {
		return viewobjetoClienteId;
	}

	public void setViewobjetoClienteId(String viewobjetoClienteId) {
		this.viewobjetoClienteId = viewobjetoClienteId;
	}

	public KDTipoItemPA getTipo() {
		return tipo;
	}

	public void setTipo(KDTipoItemPA tipo) {
		this.tipo = tipo;
	}

	public String getViewtipo() {
		return viewtipo;
	}

	public void setViewtipo(String viewtipo) {
		this.viewtipo = viewtipo;
	}

	public Long getNavioIdOri() {
		return navioIdOri;
	}

	public void setNavioIdOri(Long navioIdOri) {
		this.navioIdOri = navioIdOri;
	}

	public Long getNavioIdDes() {
		return navioIdDes;
	}

	public void setNavioIdDes(Long navioIdDes) {
		this.navioIdDes = navioIdDes;
	}

	public Boolean getShipToShip() {
		return shipToShip;
	}

	public void setShipToShip(Boolean shipToShip) {
		this.shipToShip = shipToShip;
	}

	public Integer getAtracacao() {
		return atracacao;
	}

	public void setAtracacao(Integer atracacao) {
		this.atracacao = atracacao;
	}

	public String getProntidaoDoc() {
		return prontidaoDoc;
	}

	public void setProntidaoDoc(String prontidaoDoc) {
		this.prontidaoDoc = prontidaoDoc;
	}

	public String getProntidaoOper() {
		return prontidaoOper;
	}

	public void setProntidaoOper(String prontidaoOper) {
		this.prontidaoOper = prontidaoOper;
	}

	public String getViewnavioIdOri() {
		return viewnavioIdOri;
	}

	public void setViewnavioIdOri(String viewnavioIdOri) {
		this.viewnavioIdOri = viewnavioIdOri;
	}

	public String getViewnavioIdDes() {
		return viewnavioIdDes;
	}

	public void setViewnavioIdDes(String viewnavioIdDes) {
		this.viewnavioIdDes = viewnavioIdDes;
	}

	public Long getUsuarioIdDoc() {
		return usuarioIdDoc;
	}

	public void setUsuarioIdDoc(Long usuarioIdDoc) {
		this.usuarioIdDoc = usuarioIdDoc;
	}

	public Long getUsuarioIdOper() {
		return usuarioIdOper;
	}

	public void setUsuarioIdOper(Long usuarioIdOper) {
		this.usuarioIdOper = usuarioIdOper;
	}
}
