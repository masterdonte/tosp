package tosp.plugin.celulose.kernel.vinculonotanavio.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".VINCULONOTANAVIO")
@Table(schema = ConstantEmap.SCHEMA)
public class VinculoNotaNavio extends CoEntity {
	
	@Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "VINCULONOTANAVIO_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
	
	@NotNull(message = "naviomovimento.notnull")
	private Long navioMovimentoId;
	
	@NotNull(message = "transporteMovimentoId.notnull")
	private Long transporteMovimentoId;
	
	@NotNull
	private Long notaFiscalId;
	
	private String nroNotaFiscal;
	
	private Date ocorrencia;

	@Override
	public Long getId() {
		return id;
	}

	@Override
	public void setId(Long id) {
		this.id = id;
	}

	public Long getNavioMovimentoId() {
		return navioMovimentoId;
	}

	public void setNavioMovimentoId(Long navioMovimentoId) {
		this.navioMovimentoId = navioMovimentoId;
	}

	public Long getTransporteMovimentoId() {
		return transporteMovimentoId;
	}

	public void setTransporteMovimentoId(Long transporteMovimentoId) {
		this.transporteMovimentoId = transporteMovimentoId;
	}

	public Long getNotaFiscalId() {
		return notaFiscalId;
	}

	public void setNotaFiscalId(Long notaFiscalId) {
		this.notaFiscalId = notaFiscalId;
	}

	public String getNroNotaFiscal() {
		return nroNotaFiscal;
	}

	public void setNroNotaFiscal(String nroNotaFiscal) {
		this.nroNotaFiscal = nroNotaFiscal;
	}

	public Date getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(Date ocorrencia) {
		this.ocorrencia = ocorrencia;
	}
}
