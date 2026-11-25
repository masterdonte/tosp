package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDOpcoes;

@SuppressWarnings("serial")
public class PlanoAtracacaoDTO extends CoEntityDTO {

	private Long id;

	private Long pedidoAtracacaoId;
	private Long operacaoModalId;
	private Long fluxoGrupoPrevId;
    
	private Integer minPlanejados;
	private Integer minExcludentes;
	private Double prancha;
	
	private String etb;
	private String ets;
	private String prontidao;
	private String nor;

	private String viewpedidoAtracacaoId;
	private String viewoperacaoModalId;
	private String viewfluxoGrupoPrevId;
	
	private String viewHorasPlan;
	private String viewHorasExcl;
	
	private Boolean operacaoEncerrada;
	
	private Integer nroAtracacao;
	private String viewatracacoes;
	
	private Long filaId;
	private String viewfilaId;
	
	private KDOpcoes acordo;
	private KDOpcoes desatracouCarga;
	private KDOpcoes mareAdicional;
	
	private String viewacordo;
	private String viewdesatracouCarga;
	private String viewmareAdicional;
	private String mareDesatracacao;
	
	public PlanoAtracacaoDTO() {
		super();
	}

	public PlanoAtracacaoDTO(String prCulture) {
		this(new PlanoAtracacao(), prCulture);
	}

	public PlanoAtracacaoDTO(PlanoAtracacao prPlanoAtracacao, String prCulture) {
		super(prPlanoAtracacao, prCulture);
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEtb() {
		return etb;
	}

	public void setEtb(String etb) {
		this.etb = etb;
	}

	public String getEts() {
		return ets;
	}

	public void setEts(String ets) {
		this.ets = ets;
	}

	public String getProntidao() {
		return prontidao;
	}

	public void setProntidao(String prontidao) {
		this.prontidao = prontidao;
	}
	
	public Double getPrancha() {
		return prancha;
	}

	public void setPrancha(Double prancha) {
		this.prancha = prancha;
	}

	public Long getPedidoAtracacaoId() {
		return pedidoAtracacaoId;
	}

	public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
		this.pedidoAtracacaoId = pedidoAtracacaoId;
	}

	public Long getOperacaoModalId() {
		return operacaoModalId;
	}

	public void setOperacaoModalId(Long operacaoModalId) {
		this.operacaoModalId = operacaoModalId;
	}

	public Long getFluxoGrupoPrevId() {
		return fluxoGrupoPrevId;
	}

	public void setFluxoGrupoPrevId(Long fluxoGrupoPrevId) {
		this.fluxoGrupoPrevId = fluxoGrupoPrevId;
	}

	public String getViewpedidoAtracacaoId() {
		return viewpedidoAtracacaoId;
	}

	public void setViewpedidoAtracacaoId(String viewpedidoAtracacaoId) {
		this.viewpedidoAtracacaoId = viewpedidoAtracacaoId;
	}

	public String getViewoperacaoModalId() {
		return viewoperacaoModalId;
	}

	public void setViewoperacaoModalId(String viewoperacaoModalId) {
		this.viewoperacaoModalId = viewoperacaoModalId;
	}

	public String getViewfluxoGrupoPrevId() {
		return viewfluxoGrupoPrevId;
	}

	public void setViewfluxoGrupoPrevId(String viewfluxoGrupoPrevId) {
		this.viewfluxoGrupoPrevId = viewfluxoGrupoPrevId;
	}	

	public Integer getMinPlanejados() {
		return minPlanejados;
	}

	public void setMinPlanejados(Integer minPlanejados) {
		this.minPlanejados = minPlanejados;
	}

	public Integer getMinExcludentes() {
		return minExcludentes;
	}

	public void setMinExcludentes(Integer minExcludentes) {
		this.minExcludentes = minExcludentes;
	}

	public String getViewHorasPlan() {
		return viewHorasPlan;
	}

	public void setViewHorasPlan(String viewHorasPlan) {
		this.viewHorasPlan = viewHorasPlan;
	}

	public String getViewHorasExcl() {
		return viewHorasExcl;
	}

	public void setViewHorasExcl(String viewHorasExcl) {
		this.viewHorasExcl = viewHorasExcl;
	}
	
	public Boolean getOperacaoEncerrada() {
		return operacaoEncerrada;
	}

	public void setOperacaoEncerrada(Boolean operacaoEncerrada) {
		this.operacaoEncerrada = operacaoEncerrada;
	}
	
	public String minToHours(Integer prMinutos) {
    	if(prMinutos == null) return null;
    	int horas = prMinutos / 60;
		int minutos = prMinutos % 60;
		return String.format("%03d:%02d", horas, minutos);
    }

	public Integer getNroAtracacao() {
		return nroAtracacao;
	}

	public void setNroAtracacao(Integer nroAtracacao) {
		this.nroAtracacao = nroAtracacao;
	}

	public String getViewatracacoes() {
		return viewatracacoes;
	}

	public void setViewatracacoes(String viewatracacoes) {
		this.viewatracacoes = viewatracacoes;
	}

	public Long getFilaId() {
		return filaId;
	}

	public void setFilaId(Long filaId) {
		this.filaId = filaId;
	}

	public String getViewfilaId() {
		return viewfilaId;
	}

	public void setViewfilaId(String viewfilaId) {
		this.viewfilaId = viewfilaId;
	}

	public String getNor() {
		return nor;
	}

	public void setNor(String nor) {
		this.nor = nor;
	}

	public KDOpcoes getAcordo() {
		return acordo;
	}

	public void setAcordo(KDOpcoes acordo) {
		this.acordo = acordo;
	}

	public KDOpcoes getDesatracouCarga() {
		return desatracouCarga;
	}

	public void setDesatracouCarga(KDOpcoes desatracouCarga) {
		this.desatracouCarga = desatracouCarga;
	}

	public KDOpcoes getMareAdicional() {
		return mareAdicional;
	}

	public void setMareAdicional(KDOpcoes mareAdicional) {
		this.mareAdicional = mareAdicional;
	}

	public String getViewacordo() {
		return viewacordo;
	}

	public void setViewacordo(String viewacordo) {
		this.viewacordo = viewacordo;
	}

	public String getViewdesatracouCarga() {
		return viewdesatracouCarga;
	}

	public void setViewdesatracouCarga(String viewdesatracouCarga) {
		this.viewdesatracouCarga = viewdesatracouCarga;
	}

	public String getViewmareAdicional() {
		return viewmareAdicional;
	}

	public void setViewmareAdicional(String viewmareAdicional) {
		this.viewmareAdicional = viewmareAdicional;
	}

	public String getMareDesatracacao() {
		return mareDesatracacao;
	}

	public void setMareDesatracacao(String mareDesatracacao) {
		this.mareDesatracacao = mareDesatracacao;
	}

}
