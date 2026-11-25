package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.util.Date;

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
@Entity(name = ConstantEmap.SCHEMA + ".PlanoMovimentacaoEstado")
@SequenceGenerator(name = "default_gen", sequenceName = "PLANOMOVIMENTACAOESTADO_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
@Table(schema = ConstantEmap.SCHEMA)
public class PlanoMovimentacaoEstado extends CoEntity {
	
	/*OK */
	 public enum KDEstado {
	        kdProposto, kdValidado, kdReprovado, kdAprovado, kdProcessado
	    }
	
	@Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
	
	@NotNull(message = "usuarioid.notnull")//msg criada no banco
	private Long usuarioId; 
			
	private KDEstado estadoA;
	
	@NotNull(message = "estado.notnull")
	private KDEstado estadoN;
	
	private String motivo;
	
	@NotNull(message = "ocorrencia.notnull")// a msg já havia sido criada no banco
	private Date ocorrencia;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUsuarioId() {
		return usuarioId;
	}

	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}
	
	public KDEstado getEstadoA() {
		return estadoA;
	}

	public void setEstadoA(KDEstado estadoA) {
		this.estadoA = estadoA;
	}

	public KDEstado getEstadoN() {
		return estadoN;
	}

	public void setEstadoN(KDEstado estadoN) {
		this.estadoN = estadoN;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public Date getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(Date ocorrencia) {
		this.ocorrencia = ocorrencia;
	}
	
	


}
