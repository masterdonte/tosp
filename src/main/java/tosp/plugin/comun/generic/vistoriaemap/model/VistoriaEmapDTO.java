package tosp.plugin.comun.generic.vistoriaemap.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap.KDEstado;

@SuppressWarnings("serial")
public class VistoriaEmapDTO extends CoEntityDTO {

    private Long id;
    private Long transporteId;
    private Long checklistVistoriaId;
    private String ip;
    private KDEstado estado;
    private Integer dias;
    private String vistoria;
    private String validade;   
    private String rntrc;
    private String observacao;
    private String viewestado;
    private String viewtransporteId;
    private String viewchecklistVistoriaId;

    public VistoriaEmapDTO() {
    }

    public VistoriaEmapDTO(String prCulture) {
        this(new VistoriaEmap(), prCulture);
    }

    public VistoriaEmapDTO(VistoriaEmap prVistoria, String prCulture) {
        super(prVistoria, prCulture);
    }

    public Long getTransporteId() {
        return transporteId;
    }

    public String getViewtransporteId() {
        return viewtransporteId;
    }

    public void setTransporteId(Long transporteId) {
        this.transporteId = transporteId;
    }

    public void setViewtransporteId(String viewtransporteId) {
        this.viewtransporteId = viewtransporteId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIp() {
        return ip;
    }

    public KDEstado getEstado() {
        return estado;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void setEstado(KDEstado estado) {
        this.estado = estado;
    }

    public String getViewestado() {
        return viewestado;
    }

    public void setViewestado(String viewestado) {
        this.viewestado = viewestado;
    }

	public Integer getDias() {
		return dias;
	}

	public void setDias(Integer dias) {
		this.dias = dias;
	}	

	public String getVistoria() {
		return vistoria;
	}

	public void setVistoria(String vistoria) {
		this.vistoria = vistoria;
	}

	public String getValidade() {
		return validade;
	}

	public void setValidade(String validade) {
		this.validade = validade;
	}

	public String getRntrc() {
		return rntrc;
	}

	public void setRntrc(String rntrc) {
		this.rntrc = rntrc;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Long getChecklistVistoriaId() {
		return checklistVistoriaId;
	}

	public void setChecklistVistoriaId(Long checklistVistoriaId) {
		this.checklistVistoriaId = checklistVistoriaId;
	}

	public String getViewchecklistVistoriaId() {
		return viewchecklistVistoriaId;
	}

	public void setViewchecklistVistoriaId(String viewchecklistVistoriaId) {
		this.viewchecklistVistoriaId = viewchecklistVistoriaId;
	}

}
