package tosp.plugin.programacaonavio.kernel.reatracacaonavio.model;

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

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ReatracacaoNavio")
@Table(schema = ConstantEmap.SCHEMA)
public class ReatracacaoNavio extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "reatracacaonavio_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    
    private Long viagemId;
    private Long operacaoId;
    private Integer estadoOperacao;    // estado da tabela OPERACAOMODAL
    private Integer estadoViagem;      // estado da tabela TRANSPORTEMOVIMENTO        
    
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date saida;
    @Temporal(TemporalType.TIMESTAMP)
    private Date termino;
    @Temporal(TemporalType.TIMESTAMP)
    private Date desatracacao;
    @Temporal(TemporalType.TIMESTAMP)
    private Date encerrado;
    
    private String motivo;
    private KDSituacao situacao; 	   // situacao do processo (REATRACADO, CONCLUIDO)
    
    public enum KDSituacao {
    	kdReaberto  (0, "REATRACADO"),
    	kdConcluido (1, "CONCLUÍDO");      
		KDSituacao(Integer codigo, String descricao) {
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

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getViagemId() {
		return viagemId;
	}

	public void setViagemId(Long viagemId) {
		this.viagemId = viagemId;
	}

	public Long getOperacaoId() {
		return operacaoId;
	}

	public void setOperacaoId(Long operacaoId) {
		this.operacaoId = operacaoId;
	}

	public Integer getEstadoOperacao() {
		return estadoOperacao;
	}

	public void setEstadoOperacao(Integer estadoOperacao) {
		this.estadoOperacao = estadoOperacao;
	}

	public Integer getEstadoViagem() {
		return estadoViagem;
	}

	public void setEstadoViagem(Integer estadoViagem) {
		this.estadoViagem = estadoViagem;
	}

	public Date getSaida() {
		return saida;
	}

	public void setSaida(Date saida) {
		this.saida = saida;
	}

	public Date getTermino() {
		return termino;
	}

	public void setTermino(Date termino) {
		this.termino = termino;
	}

	public Date getDesatracacao() {
		return desatracacao;
	}

	public void setDesatracacao(Date desatracacao) {
		this.desatracacao = desatracacao;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public KDSituacao getSituacao() {
		return situacao;
	}

	public void setSituacao(KDSituacao situacao) {
		this.situacao = situacao;
	}

	public Date getEncerrado() {
		return encerrado;
	}

	public void setEncerrado(Date encerrado) {
		this.encerrado = encerrado;
	}
}
