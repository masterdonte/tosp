package tosp.plugin.comun.generic.inadimplencia.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.inadimplencia.model.Inadimplencia.KDStatusNFInadimplente;

public class InadimplenciaDTO extends CoEntityDTO {

	private static final long serialVersionUID = 1L;
	
	private Long id;
	private Long clienteId;
	private String numeroNF;
	private String dataEmissaoNF;
	private String dataVencimentoNF;
	private KDStatusNFInadimplente status;
	private String prazo;
	private String observacao;
	private String viewclienteId;
	private String viewstatus;
	
	public InadimplenciaDTO() {
		super();
	}

	public InadimplenciaDTO(String prCulture) {
        this(new Inadimplencia(), prCulture);
    }

    public InadimplenciaDTO(Inadimplencia prContainer, String prCulture) {
        super(prContainer, prCulture);
    }
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getClienteId() {
		return clienteId;
	}
	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
	public String getNumeroNF() {
		return numeroNF;
	}
	public void setNumeroNF(String numeroNF) {
		this.numeroNF = numeroNF;
	}

	public KDStatusNFInadimplente getStatus() {
		return status;
	}

	public void setStatus(KDStatusNFInadimplente status) {
		this.status = status;
	}

	public String getObservacao() {
		return observacao;
	}
	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
	
	public String getViewclienteId() {
		return viewclienteId;
	}

	public void setViewclienteId(String viewclienteId) {
		this.viewclienteId = viewclienteId;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getDataEmissaoNF() {
		return dataEmissaoNF;
	}
	public void setDataEmissaoNF(String dataEmissaoNF) {
		this.dataEmissaoNF = dataEmissaoNF;
	}
	public String getDataVencimentoNF() {
		return dataVencimentoNF;
	}
	public void setDataVencimentoNF(String dataVencimentoNF) {
		this.dataVencimentoNF = dataVencimentoNF;
	}
	public String getPrazo() {
		return prazo;
	}
	public void setPrazo(String prazo) {
		this.prazo = prazo;
	}

	public String getViewstatus() {
		return viewstatus;
	}

	public void setViewstatus(String viewstatus) {
		this.viewstatus = viewstatus;
	}

}
