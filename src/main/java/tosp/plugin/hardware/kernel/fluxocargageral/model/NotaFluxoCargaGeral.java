package tosp.plugin.hardware.kernel.fluxocargageral.model;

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

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTurno;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".NotaFluxoCargaGeral")
@Table(schema = ConstantEmap.SCHEMA)
public class NotaFluxoCargaGeral extends CoEntity {

    @Id
    @Column(name = "id", nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "notafluxocargageral_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    
    @NotNull
    private Long fluxoCargaGeralId;
    
    @NotNull
    private Long notaFiscalId;
    
    @NotNull(message = "operacaoJanelaId.notnull")
    private Long operacaoJanelaId;
           
    @NotNull(message = "erroTransporteNaoDefinido")
    private Long transporteId;   
    
    @NotNull(message = "dispositivoFisicoId.notnull")
    private Long dispositivoId;    
    
    @NotNull(message = "turno.notnull")
    private KDTurno turno;
    
    @Temporal(TemporalType.TIMESTAMP)    
    @NotNull(message = "erroOcorrenciaNaoDefinido")
    private Date ocorrencia;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getFluxoCargaGeralId() {
		return fluxoCargaGeralId;
	}

	public void setFluxoCargaGeralId(Long fluxoCargaGeralId) {
		this.fluxoCargaGeralId = fluxoCargaGeralId;
	}

	public Long getNotaFiscalId() {
		return notaFiscalId;
	}

	public void setNotaFiscalId(Long notaFiscalId) {
		this.notaFiscalId = notaFiscalId;
	}

	public Long getOperacaoJanelaId() {
		return operacaoJanelaId;
	}

	public void setOperacaoJanelaId(Long operacaoJanelaId) {
		this.operacaoJanelaId = operacaoJanelaId;
	}

	public Long getTransporteId() {
		return transporteId;
	}

	public void setTransporteId(Long transporteId) {
		this.transporteId = transporteId;
	}

	public Long getDispositivoId() {
		return dispositivoId;
	}

	public void setDispositivoId(Long dispositivoId) {
		this.dispositivoId = dispositivoId;
	}

	public KDTurno getTurno() {
		return turno;
	}

	public void setTurno(KDTurno turno) {
		this.turno = turno;
	}

	public Date getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(Date ocorrencia) {
		this.ocorrencia = ocorrencia;
	}

}