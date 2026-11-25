package tosp.plugin.comun.generic.vistoriaemap.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".Vistoria")
@Table(schema = ConstantEmap.SCHEMA)
public class VistoriaEmap extends CoEntity {
	
	public enum KDEstado {
		kdReprovado, kdAprovado, kdEmAnalise
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    @SequenceGenerator(name = "default_gen", sequenceName = "vistoria_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    private Long id;

    @NotNull(message = "transporte.notnull")
    private Long transporteId;
    
    @NotNull
    private Long checklistVistoriaId;

    @NotNull(message = "estado.notnull")
    private KDEstado estado;
        
    private Integer dias;
    
    @NotNull(message = "data.notnull")
    private Date vistoria;
    
    @NotNull(message = "rntrc.notnull")
    @Size(min=1,max=30, message = "rntrc.size")
    private String rntrc;
    
    @Size(min = 1, max = 200, message = "descricao.size")
    private String observacao;

    private String ip;
    
    private Date validade;
        
    public KDEstado getEstado() {
        return estado;
    }

    public void setEstado(KDEstado estado) {
        this.estado = estado;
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

    public void setIp(String ip) {
        this.ip = ip;
    }

    public Long getTransporteId() {
        return transporteId;
    }

    public void setTransporteId(Long transporteId) {
        this.transporteId = transporteId;
    }

	public Integer getDias() {
		return dias;
	}

	public void setDias(Integer dias) {
		this.dias = dias;
	}

	public Date getVistoria() {
		return vistoria;
	}

	public void setVistoria(Date vistoria) {
		this.vistoria = vistoria;
	}

	public Date getValidade() {
		return validade;
	}

	public void setValidade(Date validade) {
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

}