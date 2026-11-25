package tosp.plugin.comun.generic.checklistvistoria.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.checklistvistoria.model.enums.KDTipoVeiculo;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ChecklistVistoria")
@Table(schema = ConstantEmap.SCHEMA)
public class ChecklistVistoria extends CoEntity {
	
	@Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    @SequenceGenerator(name = "default_gen", sequenceName = "checklistvistoria_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    private Long id;
    
    private Long bloqueioMotivoId;
    
    private String nome;

    private KDTipoVeiculo tipoVeiculo;
    
	@Override
	public Long getId() {	
		return id;
	}

	@Override
	public void setId(Long id) {
		this.id = id;		
	}
	
	public Long getBloqueioMotivoId() {
		return bloqueioMotivoId;
	}

	public void setBloqueioMotivoId(Long bloqueioMotivoId) {
		this.bloqueioMotivoId = bloqueioMotivoId;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public KDTipoVeiculo getTipoVeiculo() {
		return tipoVeiculo;
	}

	public void setTipoVeiculo(KDTipoVeiculo tipoVeiculo) {
		this.tipoVeiculo = tipoVeiculo;
	}
    
}