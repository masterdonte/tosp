package tosp.plugin.comun.generic.linha.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".LINHA")
@Table(schema = ConstantEmap.SCHEMA)
public class Linha extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "linha_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    
    @NotNull(message = "fluxoGrupoId.notnull")
    private Long fluxoGrupoId;

    @NotNull(message = "nome.notnull")
    @Size(min = 1, max = 60)
    private String nome;

    @NotNull(message = "sigla.notnull")
    @Size(min = 4)
    private String sigla;
    
    @NotNull
    private Integer polegada;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getFluxoGrupoId() {
		return fluxoGrupoId;
	}

	public void setFluxoGrupoId(Long fluxoGrupoId) {
		this.fluxoGrupoId = fluxoGrupoId;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public Integer getPolegada() {
		return polegada;
	}

	public void setPolegada(Integer polegada) {
		this.polegada = polegada;
	}

}
