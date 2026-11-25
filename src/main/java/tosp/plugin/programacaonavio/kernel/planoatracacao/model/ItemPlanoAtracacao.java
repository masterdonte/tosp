package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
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
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ItemPlanoAtracacao")
@Table(schema = ConstantEmap.SCHEMA)
public class ItemPlanoAtracacao extends CoEntity {	

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "itemplanoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    @NotNull
    private Long planoAtracacaoId;
    @NotNull
    private Long operadorModalId;
    @NotNull
    private Long clienteId;
    @NotNull
    private Long ncmId;
    
    @NotNull(message = "peso.notnull")
    private Long peso;

    @NotNull(message = "quantidade.notnull")
    private Integer qtd;
    
    @NotNull(message = "classecarga.notnull")
    private KDCarga carga;
    
    private KDTipoItemPA tipo;
    private Boolean shipToShip;
    private Long navioIdOri;
    private Long navioIdDes;    
    private Long portoItemIdOri;    
    private Long portoItemIdDes;
    @Temporal(TemporalType.TIMESTAMP)
    private Date prontidaoDoc;
    @Temporal(TemporalType.TIMESTAMP)
    private Date prontidaoOper;
   
    public ItemPlanoAtracacao() {}
    
    public ItemPlanoAtracacao(Long prPlanoAtracacaoId, ItemPedidoAtracacao lItemPedido) {    	
    	this.setPlanoAtracacaoId(prPlanoAtracacaoId);
		this.setShipToShip(lItemPedido.getShipToShip());
		this.setCarga(lItemPedido.getCarga());
		this.setTipo(lItemPedido.getTipo());
		this.setNcmId(lItemPedido.getNcmId());
		this.setQtd(lItemPedido.getQtd());
		this.setPeso(lItemPedido.getPeso());
		this.setClienteId(lItemPedido.getObjetoClienteId());
		this.setOperadorModalId(lItemPedido.getOperadorModalId());			
		this.setPortoItemIdOri(lItemPedido.getPortoItemIdOri());
		this.setPortoItemIdDes(lItemPedido.getPortoItemIdDes());
		this.setProntidaoDoc(lItemPedido.getProntidaoDoc());
		this.setProntidaoOper(lItemPedido.getProntidaoOper());
		this.setNavioIdOri(lItemPedido.getNavioIdOri());
		this.setNavioIdDes(lItemPedido.getNavioIdDes());    	
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getPlanoAtracacaoId() {
		return planoAtracacaoId;
	}

	public void setPlanoAtracacaoId(Long planoAtracacaoId) {
		this.planoAtracacaoId = planoAtracacaoId;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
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

	public KDCarga getCarga() {
		return carga;
	}

	public void setCarga(KDCarga carga) {
		this.carga = carga;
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
	
	public Boolean getShipToShip() {
		return shipToShip;
	}

	public void setShipToShip(Boolean shipToShip) {
		this.shipToShip = shipToShip;
	}


}
