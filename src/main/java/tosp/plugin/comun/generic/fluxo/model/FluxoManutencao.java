package tosp.plugin.comun.generic.fluxo.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".FLUXOMANUTENCAO")
@Table(schema = ConstantEmap.SCHEMA)
public class FluxoManutencao extends CoEntity {

	@Id
	@Column(name = "id", unique = true, nullable = false)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
	@SequenceGenerator(name = "default_gen", sequenceName = "FLUXOMANUTENCAO_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
	private Long id;

	@NotNull(message = "fluxogrupoid.notnull")
	private Long fluxoGrupoId;

	@NotNull(message = "inicio.notnull")
	private Date inicio;

	private Date termino;

	@NotNull(message = "terminoPrevisto.notnull")
	private Date terminoPrevisto;

	@NotNull(message = "motivo.notnull")
	@Size(min = 1, max = 256, message = "motivo.size")
	private String motivo;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getInicio() {
		return inicio;
	}

	public void setInicio(Date inicio) {
		this.inicio = inicio;
	}

	public Date getTermino() {
		return termino;
	}

	public void setTermino(Date termino) {
		this.termino = termino;
	}

	public Date getTerminoPrevisto() {
		return terminoPrevisto;
	}

	public void setTerminoPrevisto(Date terminoPrevisto) {
		this.terminoPrevisto = terminoPrevisto;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public Long getFluxoGrupoId() {
		return fluxoGrupoId;
	}

	public void setFluxoGrupoId(Long fluxoGrupoId) {
		this.fluxoGrupoId = fluxoGrupoId;
	}

}