package tosp.plugin.comun.generic.empresa.model;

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
import tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".EmpresaObjeto")
@Table(schema = ConstantEmap.SCHEMA)
public class EmpresaObjeto extends CoEntity{
	
	@Id
	@Column(name = "id", unique = true, nullable = false)
	@SequenceGenerator(name = "default_gen", sequenceName = "empresaobjeto_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")	
	private Long id;
	
	@NotNull
	private Long empresaId;
	
	@NotNull
	@Size(min=1, max=30, message="nomeempresaobjeto.size")
	private String nome;
	
	private KDTipo tipo;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Long getEmpresaId() {
		return empresaId;
	}

	public void setEmpresaId(Long empresaId) {
		this.empresaId = empresaId;
	}

	public KDTipo getTipo() {
		return tipo;
	}

	public void setTipo(KDTipo tipo) {
		this.tipo = tipo;
	}
	

}
