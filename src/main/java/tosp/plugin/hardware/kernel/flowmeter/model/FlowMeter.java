package tosp.plugin.hardware.kernel.flowmeter.model;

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
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".FlowMeter")
@Table(schema = ConstantEmap.SCHEMA)
public class FlowMeter extends CoEntity {

    @Id
    @Column(name = "id", nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "flowmeter_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "naviomovimento.notnull")
    @Column(name = "naviomovimentoid")
    private Long viagemId;
    
    @NotNull(message = "operacaoJanelaId.notnull")
    private Long operacaoJanelaId;
    
    @NotNull(message = "peso.notnull")
    private Double peso;
    
    @NotNull(message = "fluxoId.notnull")
    private Long fluxoCargaId;

    @NotNull(message = "dispositivoFisicoId.notnull")
    private Long dispositivoFisicoId;
    
    @NotNull(message = "terminalId.notnull")
    private Long terminalId;
    
    private Long linhaId;

    private Long ativacaoId;
    private Long mercadoriaId;
    private Long grupoMercadoriaId;
    private KDTipoES tipoES;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date ocorrencia;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date inicio; // Fim do processamento
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date fim; // Fim do processamento
        
    private Long fluxoMercadoriaIdEnt;
    private Long fluxoMercadoriaIdSai;
    private Long movimentacaoIdEnt;
    private Long movimentacaoIdSai;
    
    private Boolean api;
    
    @Transient
    private Long userId;
    
	@Transient
    private Long empresaId;
    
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

	public Long getOperacaoJanelaId() {
		return operacaoJanelaId;
	}

	public void setOperacaoJanelaId(Long operacaoJanelaId) {
		this.operacaoJanelaId = operacaoJanelaId;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public Long getFluxoCargaId() {
		return fluxoCargaId;
	}

	public void setFluxoCargaId(Long fluxoCargaId) {
		this.fluxoCargaId = fluxoCargaId;
	}

	public Long getDispositivoFisicoId() {
		return dispositivoFisicoId;
	}

	public void setDispositivoFisicoId(Long dispositivoFisicoId) {
		this.dispositivoFisicoId = dispositivoFisicoId;
	}

	public Long getTerminalId() {
		return terminalId;
	}

	public void setTerminalId(Long terminalId) {
		this.terminalId = terminalId;
	}

	public Long getLinhaId() {
		return linhaId;
	}

	public void setLinhaId(Long linhaId) {
		this.linhaId = linhaId;
	}

	public Long getAtivacaoId() {
		return ativacaoId;
	}

	public void setAtivacaoId(Long ativacaoId) {
		this.ativacaoId = ativacaoId;
	}

	public Long getMercadoriaId() {
		return mercadoriaId;
	}

	public void setMercadoriaId(Long mercadoriaId) {
		this.mercadoriaId = mercadoriaId;
	}

	public Long getGrupoMercadoriaId() {
		return grupoMercadoriaId;
	}

	public void setGrupoMercadoriaId(Long grupoMercadoriaId) {
		this.grupoMercadoriaId = grupoMercadoriaId;
	}

	public KDTipoES getTipoES() {
		return tipoES;
	}

	public void setTipoES(KDTipoES tipoES) {
		this.tipoES = tipoES;
	}

	public Date getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(Date ocorrencia) {
		this.ocorrencia = ocorrencia;
	}

	public Date getInicio() {
		return inicio;
	}

	public void setInicio(Date inicio) {
		this.inicio = inicio;
	}

	public Date getFim() {
		return fim;
	}

	public void setFim(Date fim) {
		this.fim = fim;
	}

	public Long getFluxoMercadoriaIdEnt() {
		return fluxoMercadoriaIdEnt;
	}

	public void setFluxoMercadoriaIdEnt(Long fluxoMercadoriaIdEnt) {
		this.fluxoMercadoriaIdEnt = fluxoMercadoriaIdEnt;
	}

	public Long getFluxoMercadoriaIdSai() {
		return fluxoMercadoriaIdSai;
	}

	public void setFluxoMercadoriaIdSai(Long fluxoMercadoriaIdSai) {
		this.fluxoMercadoriaIdSai = fluxoMercadoriaIdSai;
	}

	public Long getMovimentacaoIdEnt() {
		return movimentacaoIdEnt;
	}

	public void setMovimentacaoIdEnt(Long movimentacaoIdEnt) {
		this.movimentacaoIdEnt = movimentacaoIdEnt;
	}

	public Long getMovimentacaoIdSai() {
		return movimentacaoIdSai;
	}

	public void setMovimentacaoIdSai(Long movimentacaoIdSai) {
		this.movimentacaoIdSai = movimentacaoIdSai;
	}
	
	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	public Long getEmpresaId() {
		return empresaId;
	}

	public void setEmpresaId(Long empresaId) {
		this.empresaId = empresaId;
	}

	public Boolean getApi() {
		return api;	
	}

	public void setApi(Boolean api) {
		this.api = api == null ? Boolean.FALSE : api;
	}
}
