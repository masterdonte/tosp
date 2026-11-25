package tosp.plugin.celulose.kernel.passagemnivel.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDOpcoes;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".TREMPASSAGEMNIVEL")
@Table(schema = ConstantEmap.SCHEMA)
public class TremPassagemNivel extends CoEntity {
	
	public enum KDCondicaoLocomotiva {
		kdRuim  (0, "RUIM"),
		kdRegular (1, "REGULAR"),
		kdBoa (2, "BOA"); 
		KDCondicaoLocomotiva(Integer codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }
        Integer codigo;
        String  descricao;
        @Override
        public String toString() {
        	return this.descricao;
        }
    }
	
	@Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "trempassagemnivel_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
	private Long id;
	
	@NotNull(message= "tremAutorizacaoAcessoId.notnull")
	private Long tremAutorizacaoAcessoId;
	
	@NotNull(message = "qtdVagoes.notnull")
	private Integer qtdVagoes;
	private Integer qtdVeiculos;
	private KDOpcoes impacto;
	
	@NotNull(message = "ErrorInvalidDateIn")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInicio;
	
	@NotNull(message = "ErrorInvalidDateIn")
	@Temporal(TemporalType.TIMESTAMP)	
	private Date dataFim;
	
	@NotNull(message = "condicaoLocomotiva.notnull")
	private KDCondicaoLocomotiva condicaoLocomotiva;
	
	@Size(max = 500, message = "observacao.size")
	private String observacao;
	
	@Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getTremAutorizacaoAcessoId() {
		return tremAutorizacaoAcessoId;
	}

	public void setTremAutorizacaoAcessoId(Long tremAutorizacaoAcessoId) {
		this.tremAutorizacaoAcessoId = tremAutorizacaoAcessoId;
	}

	public Integer getQtdVagoes() {
		return qtdVagoes;
	}

	public void setQtdVagoes(Integer qtdVagoes) {
		this.qtdVagoes = qtdVagoes;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public KDOpcoes getImpacto() {
		return impacto;
	}

	public void setImpacto(KDOpcoes impacto) {
		this.impacto = impacto;
	}

	public Integer getQtdVeiculos() {
		return qtdVeiculos;
	}

	public void setQtdVeiculos(Integer qtdVeiculos) {
		this.qtdVeiculos = qtdVeiculos;
	}

	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Date getDataFim() {
		return dataFim;
	}

	public void setDataFim(Date dataFim) {
		this.dataFim = dataFim;
	}

	public KDCondicaoLocomotiva getCondicaoLocomotiva() {
		return condicaoLocomotiva;
	}

	public void setCondicaoLocomotiva(KDCondicaoLocomotiva condicaoLocomotiva) {
		this.condicaoLocomotiva = condicaoLocomotiva;
	}

	public boolean isIntervaloMaiorQue15Minutos() {
        long lDiferencaMinutos = Math.abs((this.dataFim.getTime() - this.dataInicio.getTime())/ (60 * 1000));
        return lDiferencaMinutos > 15; // 15 minutos
    }
}
