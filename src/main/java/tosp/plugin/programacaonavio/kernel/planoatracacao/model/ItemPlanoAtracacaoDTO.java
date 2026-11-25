package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoItemPA;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;

@SuppressWarnings("serial")
public class ItemPlanoAtracacaoDTO extends CoEntityDTO {

	private Long id;
    private Long planoAtracacaoId;
    private Long operadorModalId;
    private Long clienteId;
    private Long ncmId;
    private Long peso;
    private Integer qtd;
    private KDCarga carga;
    
    private KDTipoItemPA tipo;
    private Boolean shipToShip;
    private Long navioIdOri;
    private Long navioIdDes;
    private Long portoItemIdOri;
    private Long portoItemIdDes;
    private String prontidaoDoc;
    private String prontidaoOper;  
    
    private String viewclienteId;
    private String viewncmId;
    private String viewoperadorModalId;
    private String viewcarga;
    
    private String viewtipo;    
    private String viewnavioIdOri;
    private String viewnavioIdDes;
    private String viewportoItemIdOri;
    private String viewportoItemIdDes;
    
    public ItemPlanoAtracacaoDTO() {
        super();
    }

    public ItemPlanoAtracacaoDTO(String prCulture) {
        this(new ItemPlanoAtracacao(), prCulture);
    }

    public ItemPlanoAtracacaoDTO(ItemPlanoAtracacao prItemPlanoAtracacao, String prCulture) {
        super(prItemPlanoAtracacao, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

	public Long getPlanoAtracacaoId() {
		return planoAtracacaoId;
	}

	public void setPlanoAtracacaoId(Long planoAtracacaoId) {
		this.planoAtracacaoId = planoAtracacaoId;
	}

	public Long getOperadorModalId() {
		return operadorModalId;
	}

	public void setOperadorModalId(Long operadorModalId) {
		this.operadorModalId = operadorModalId;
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

	public String getViewcarga() {
		return viewcarga;
	}

	public void setViewcarga(String viewcarga) {
		this.viewcarga = viewcarga;
	}
	
	public String getViewclienteId() {
		return viewclienteId;
	}

	public void setViewclienteId(String viewclienteId) {
		this.viewclienteId = viewclienteId;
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
	
	public Boolean getShipToShip() {
		return shipToShip;
	}

	public void setShipToShip(Boolean shipToShip) {
		this.shipToShip = shipToShip;
	}

	public String getViewtipo() {
		return viewtipo;
	}

	public void setViewtipo(String viewtipo) {
		this.viewtipo = viewtipo;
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
   
}
