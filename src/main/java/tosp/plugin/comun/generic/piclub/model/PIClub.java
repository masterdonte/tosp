package tosp.plugin.comun.generic.piclub.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".PIclub")
@Table(schema = ConstantEmap.SCHEMA)
public class PIClub extends CoEntity {
	
	@Id
	@Column(name = "id", unique = true, nullable = false)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
	@SequenceGenerator(name = "default_gen", sequenceName = "piclub_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
	private Long id;

	@NotNull(message = "nome.notnull")
	@Size(min = 1, max = 60, message = "nome.size.60")
	private String nome;
	    
	public Long getId(){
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
	
}