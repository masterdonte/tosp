package tosp.plugin.celulose.kernel.passagemnivel.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremPassagemNivel.KDCondicaoLocomotiva;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDOpcoes;

@SuppressWarnings("serial")
public class TremPassagemNivelDTO extends CoEntityDTO {

	private Long id;
	private Long tremAutorizacaoAcessoId;
	private Integer qtdVagoes;
	private Integer qtdVeiculos;	
	private String dataInicio;
	private String dataFim;	
	private String observacao;
	private String viewuserCriador;
	private String viewimpacto;
	private KDOpcoes impacto;
	private KDCondicaoLocomotiva condicaoLocomotiva;
	
	public TremPassagemNivelDTO() {
		super();
	}

	public TremPassagemNivelDTO(String prCulture) {
		this(new TremPassagemNivel(), prCulture);
	}

	public TremPassagemNivelDTO(TremPassagemNivel prTremPassagemNivel, String prCulture) {
		super(prTremPassagemNivel, prCulture);
	}

	public Long getId() {
		return id;
	}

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

	public String getViewuserCriador() {
		return viewuserCriador;
	}

	public void setViewuserCriador(String viewuserCriador) {
		this.viewuserCriador = viewuserCriador;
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

	public String getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(String dataInicio) {
		this.dataInicio = dataInicio;
	}

	public String getDataFim() {
		return dataFim;
	}

	public void setDataFim(String dataFim) {
		this.dataFim = dataFim;
	}

	public String getViewimpacto() {
		return viewimpacto;
	}

	public void setViewimpacto(String viewimpacto) {
		this.viewimpacto = viewimpacto;
	}
	
	public KDCondicaoLocomotiva getCondicaoLocomotiva() {
		return condicaoLocomotiva;
	}

	public void setCondicaoLocomotiva(KDCondicaoLocomotiva condicaoLocomotiva) {
		this.condicaoLocomotiva = condicaoLocomotiva;
	}

}
