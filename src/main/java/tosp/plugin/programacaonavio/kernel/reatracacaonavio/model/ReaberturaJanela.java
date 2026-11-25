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
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio.KDSituacao;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ReaberturaJanela")
@Table(schema = ConstantEmap.SCHEMA)
public class ReaberturaJanela extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "reaberturajanela_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date termino;
    private Long reatracacaoNavioId;
    private Long operacaoJanelaId;
    private Integer estado;      // estado da tabela operacaojanela        
    private KDSituacao situacao; // situacao do processo (REABERTO, CONCLUIDO)
   
    public ReaberturaJanela() {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getReatracacaoNavioId() {
		return reatracacaoNavioId;
	}

	public void setReatracacaoNavioId(Long reatracacaoNavioId) {
		this.reatracacaoNavioId = reatracacaoNavioId;
	}

	public Long getOperacaoJanelaId() {
		return operacaoJanelaId;
	}

	public void setOperacaoJanelaId(Long operacaoJanelaId) {
		this.operacaoJanelaId = operacaoJanelaId;
	}

	public Date getTermino() {
		return termino;
	}

	public void setTermino(Date termino) {
		this.termino = termino;
	}

	public Integer getEstado() {
		return estado;
	}

	public void setEstado(Integer estado) {
		this.estado = estado;
	}

	public KDSituacao getSituacao() {
		return situacao;
	}

	public void setSituacao(KDSituacao situacao) {
		this.situacao = situacao;
	}

}
