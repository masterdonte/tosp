package tosp.plugin.comun.generic.inadimplencia.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".Inadimplencia")
@Table(schema = ConstantEmap.SCHEMA)
public class Inadimplencia extends CoEntity {
	
    public enum KDStatusNFInadimplente {
        kdAberto, kdEmNegociacao, kdQuitado
    }

	@Id
	@Column(name = "id", unique = true, nullable = false)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
	@SequenceGenerator(name = "default_gen", sequenceName = "inadimplencia_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
	private Long id;
	
	private Long clienteId;
	
	private String numeroNF;
	
	@NotNull(message = "dataEmissaoNf.notnull")
    @Temporal(TemporalType.TIMESTAMP)
	private Date dataEmissaoNF;

	@NotNull(message = "dataVencimentoNf.notnull")
    @Temporal(TemporalType.TIMESTAMP)
	private Date dataVencimentoNF;
	
	@Enumerated(EnumType.ORDINAL)
	private KDStatusNFInadimplente status;
	
    @Temporal(TemporalType.TIMESTAMP)
	private Date prazo;
	
	private String observacao;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public String getNumeroNF() {
		return numeroNF;
	}

	public void setNumeroNF(String numeroNF) {
		this.numeroNF = numeroNF;
	}

	public Date getDataEmissaoNF() {
		return dataEmissaoNF;
	}

	public void setDataEmissaoNF(Date dataEmissaoNF) {
		this.dataEmissaoNF = dataEmissaoNF;
	}

	public Date getDataVencimentoNF() {
		return dataVencimentoNF;
	}

	public void setDataVencimentoNF(Date dataVencimentoNF) {
		this.dataVencimentoNF = dataVencimentoNF;
	}

	public KDStatusNFInadimplente getStatus() {
		return status;
	}

	public void setStatus(KDStatusNFInadimplente status) {
		this.status = status;
	}

	public Date getPrazo() {
		return prazo;
	}

	public void setPrazo(Date prazo) {
		this.prazo = prazo;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	
}
