package tosp.plugin.comun.generic.suportelog.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".SuporteLog")
@Table(schema = ConstantEmap.SCHEMA)
public class SuporteLog extends CoEntity {

	@Id
    @Column(name = "id", nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "suportelog_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
	@NotNull @Size(max = 100)
    private String descricao;
	@NotNull @Size(max = 4000)
    private String conteudoAnt;
	@NotNull @Size(max = 4000)
    private String conteudoPos;
	@NotNull @Size(max = 512)
    private String observacao;
	
	public SuporteLog() {
    }

    public SuporteLog(String descricao, String conteudoAnt, String conteudoPos, String observacao) {		
		this.descricao = descricao;
		this.conteudoAnt = conteudoAnt;
		this.conteudoPos = conteudoPos;
		this.observacao = observacao;
	}

	@Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getConteudoAnt() {
		return conteudoAnt;
	}

	public void setConteudoAnt(String conteudoAnt) {
		this.conteudoAnt = conteudoAnt;
	}

	public String getConteudoPos() {
		return conteudoPos;
	}

	public void setConteudoPos(String conteudoPos) {
		this.conteudoPos = conteudoPos;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

}
