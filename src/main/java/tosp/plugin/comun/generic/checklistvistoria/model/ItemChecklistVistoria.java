package tosp.plugin.comun.generic.checklistvistoria.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ItemChecklistVistoria")
@Table(schema = ConstantEmap.SCHEMA)
public class ItemChecklistVistoria extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    @SequenceGenerator(name = "default_gen", sequenceName = "itemchecklistvistoria_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    private Long id;
    
    private Long checklistVistoriaId;

    @NotNull(message = "descricao.notnull")
    private String descricao;

    @NotNull(message = "estado.notnull")
    private Boolean estado;
    
    private Integer ordem;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getChecklistVistoriaId() {
		return checklistVistoriaId;
	}

	public void setChecklistVistoriaId(Long checklistVistoriaId) {
		this.checklistVistoriaId = checklistVistoriaId;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Boolean getEstado() {
		return estado;
	}

	public void setEstado(Boolean estado) {
		this.estado = estado;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
    
   

}