package tosp.plugin.hardware.kernel.flowmeter.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;

@SuppressWarnings("serial")
public class FlowMeterDTO extends CoEntityDTO {

	private Long linhaId;
	private Long viagemId;
	private Long ativacaoId;
	private Long terminalId;
	private Long fluxoCargaId;
	private Long mercadoriaId;
	private Long operacaoModalId;
	private Long operacaoJanelaId;
	private Long grupoMercadoriaId;
	private Long dispositivoFisicoId;

	private Double peso;
	private KDTipoES tipoES;

	private String viewlinhaId;
	private String viewviagemId;
	private String viewterminalId;
	private String viewfluxoCargaId;
	private String viewoperacaoJanelaId;
	private String viewdispositivoFisicoId;

	private String viewtipoES;
	private String viewmercadoriaId;
	private String viewgrupoMercadoriaId;
	private String viewoperacaoModalId;
	
	private String ocorrencia;
	private String inicio;
	private String fim;
	
    private Long fluxoMercadoriaIdEnt;
    private Long fluxoMercadoriaIdSai;
    private Long movimentacaoIdEnt;
    private Long movimentacaoIdSai;
    
    private Integer saldoJanela;
    
    private Long userId;
    private Long empresaId;
    private Boolean api;
    private String observacao;
  
	public FlowMeterDTO() {
		super();
	}

	public FlowMeterDTO(String prCulture) {
		this(new FlowMeter(), prCulture);
	}

	public FlowMeterDTO(FlowMeter prFlowMeter, String prCulture) {
		super(prFlowMeter, prCulture);
	}

	public Long getLinhaId() {
		return linhaId;
	}

	public void setLinhaId(Long linhaId) {
		this.linhaId = linhaId;
	}

	public Long getViagemId() {
		return viagemId;
	}

	public void setViagemId(Long viagemId) {
		this.viagemId = viagemId;
	}

	public Long getAtivacaoId() {
		return ativacaoId;
	}

	public void setAtivacaoId(Long ativacaoId) {
		this.ativacaoId = ativacaoId;
	}

	public Long getTerminalId() {
		return terminalId;
	}

	public void setTerminalId(Long terminalId) {
		this.terminalId = terminalId;
	}

	public Long getFluxoCargaId() {
		return fluxoCargaId;
	}

	public void setFluxoCargaId(Long fluxoCargaId) {
		this.fluxoCargaId = fluxoCargaId;
	}

	public Long getMercadoriaId() {
		return mercadoriaId;
	}

	public void setMercadoriaId(Long mercadoriaId) {
		this.mercadoriaId = mercadoriaId;
	}

	public Long getOperacaoModalId() {
		return operacaoModalId;
	}

	public void setOperacaoModalId(Long operacaoModalId) {
		this.operacaoModalId = operacaoModalId;
	}

	public Long getOperacaoJanelaId() {
		return operacaoJanelaId;
	}

	public void setOperacaoJanelaId(Long operacaoJanelaId) {
		this.operacaoJanelaId = operacaoJanelaId;
	}

	public Long getGrupoMercadoriaId() {
		return grupoMercadoriaId;
	}

	public void setGrupoMercadoriaId(Long grupoMercadoriaId) {
		this.grupoMercadoriaId = grupoMercadoriaId;
	}

	public Long getDispositivoFisicoId() {
		return dispositivoFisicoId;
	}

	public void setDispositivoFisicoId(Long dispositivoFisicoId) {
		this.dispositivoFisicoId = dispositivoFisicoId;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public KDTipoES getTipoES() {
		return tipoES;
	}

	public void setTipoES(KDTipoES tipoES) {
		this.tipoES = tipoES;
	}

	public String getViewlinhaId() {
		return viewlinhaId;
	}

	public void setViewlinhaId(String viewlinhaId) {
		this.viewlinhaId = viewlinhaId;
	}

	public String getViewviagemId() {
		return viewviagemId;
	}

	public void setViewviagemId(String viewviagemId) {
		this.viewviagemId = viewviagemId;
	}

	public String getViewterminalId() {
		return viewterminalId;
	}

	public void setViewterminalId(String viewterminalId) {
		this.viewterminalId = viewterminalId;
	}

	public String getViewfluxoCargaId() {
		return viewfluxoCargaId;
	}

	public void setViewfluxoCargaId(String viewfluxoCargaId) {
		this.viewfluxoCargaId = viewfluxoCargaId;
	}

	public String getViewoperacaoJanelaId() {
		return viewoperacaoJanelaId;
	}

	public void setViewoperacaoJanelaId(String viewoperacaoJanelaId) {
		this.viewoperacaoJanelaId = viewoperacaoJanelaId;
	}

	public String getViewdispositivoFisicoId() {
		return viewdispositivoFisicoId;
	}

	public void setViewdispositivoFisicoId(String viewdispositivoFisicoId) {
		this.viewdispositivoFisicoId = viewdispositivoFisicoId;
	}

	public String getViewtipoES() {
		return viewtipoES;
	}

	public void setViewtipoES(String viewtipoES) {
		this.viewtipoES = viewtipoES;
	}

	public String getViewmercadoriaId() {
		return viewmercadoriaId;
	}

	public void setViewmercadoriaId(String viewmercadoriaId) {
		this.viewmercadoriaId = viewmercadoriaId;
	}

	public String getViewgrupoMercadoriaId() {
		return viewgrupoMercadoriaId;
	}

	public void setViewgrupoMercadoriaId(String viewgrupoMercadoriaId) {
		this.viewgrupoMercadoriaId = viewgrupoMercadoriaId;
	}

	public String getViewoperacaoModalId() {
		return viewoperacaoModalId;
	}

	public void setViewoperacaoModalId(String viewoperacaoModalId) {
		this.viewoperacaoModalId = viewoperacaoModalId;
	}

	public String getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(String ocorrencia) {
		this.ocorrencia = ocorrencia;
	}

	public String getInicio() {
		return inicio;
	}

	public void setInicio(String inicio) {
		this.inicio = inicio;
	}

	public String getFim() {
		return fim;
	}

	public void setFim(String fim) {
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

	public Integer getSaldoJanela() {
		return saldoJanela;
	}

	public void setSaldoJanela(Integer saldoJanela) {
		this.saldoJanela = saldoJanela;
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

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Boolean getApi() {
		return api;
	}

	public void setApi(Boolean api) {
		this.api = api;
	}
}