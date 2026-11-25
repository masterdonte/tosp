package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoItemPA;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ItemPedidoAtracacao")
@Table(schema = ConstantEmap.SCHEMA)
public class ItemPedidoAtracacao extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "itempedidoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "pedidoatracacao.notnull")
    private Long pedidoAtracacaoId;

    @NotNull(message = "cargaidori.notnull")
    @Column(name = "portoidori")
    private Long portoItemIdOri;

    @NotNull(message = "cargaiddest.notnull")
    @Column(name = "portoiddes")
    private Long portoItemIdDes;

    @NotNull(message = "ncmId.notnull")
    private Long ncmId;

    @NotNull(message = "operadormodal.notnull")
    private Long operadorModalId;

    @NotNull(message = "clienteId.notnull")@Column(name = "clienteid")
    private Long objetoClienteId;

    @NotNull(message = "classecarga.notnull")
    @Enumerated(EnumType.ORDINAL)
    private KDCarga carga;

    @Temporal(TemporalType.TIMESTAMP)
    private Date liberado;

    private String marca;

    @NotNull(message = "peso.notnull")
    private Long peso;

    @NotNull(message = "quantidade.notnull")
    private Integer qtd;
    
    @NotNull(message = "tipo.notnull")
    @Enumerated(EnumType.ORDINAL)
    private KDTipoItemPA tipo;
    
    private Long navioIdOri;
    private Long navioIdDes;
    private Boolean shipToShip;
    private Integer atracacao;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date prontidaoDoc; // Dado pelo operador ou agencia
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date prontidaoOper; // Dado pelo operador
    
    private Long usuarioIdDoc;
    private Long usuarioIdOper;

	private Double tempo;

    public ItemPedidoAtracacao() {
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

    public Date getLiberado() {
        return liberado;
    }

    public void setLiberado(Date liberado) {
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
	
	public KDTipoItemPA getTipo() {
		return tipo;
	}

	public void setTipo(KDTipoItemPA tipo) {
		this.tipo = tipo;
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

	public Date getProntidaoDoc() {
		return prontidaoDoc;
	}

	public void setProntidaoDoc(Date prontidaoDoc) {
		this.prontidaoDoc = prontidaoDoc;
	}

	public Date getProntidaoOper() {
		return prontidaoOper;
	}

	public void setProntidaoOper(Date prontidaoOper) {
		this.prontidaoOper = prontidaoOper;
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
	
	public boolean isLiberado() {
		return prontidaoDoc != null && prontidaoOper != null;
	}

	public void limparProntidoes() {
		prontidaoDoc = null;
		prontidaoOper = null;
		usuarioIdDoc = null;
		usuarioIdOper = null;		
	}
	
	public Date getMaiorProntidao(){
		Date lMaior = null;
		if(prontidaoDoc != null && prontidaoOper == null)
			lMaior = prontidaoDoc;
		if(prontidaoDoc == null && prontidaoOper != null)
			lMaior = prontidaoOper;
		if(prontidaoDoc != null && prontidaoOper != null)
			lMaior = prontidaoDoc.after(prontidaoOper) ? prontidaoDoc : prontidaoOper;
		return lMaior;
	}

}
