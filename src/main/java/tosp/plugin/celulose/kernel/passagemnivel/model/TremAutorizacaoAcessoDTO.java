package tosp.plugin.celulose.kernel.passagemnivel.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDEstado;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDSituacao;
import tosp.plugin.celulose.kernel.passagemnivel.model.TremAutorizacaoAcesso.KDTipoESM;

@SuppressWarnings("serial")
public class TremAutorizacaoAcessoDTO extends CoEntityDTO {

	private Long id;
    private Long tremMovimentoId;
    private String previsao;
    private String solicitacao;
    private String aprovacao;  			 
    private String inicio;
    private KDTipoESM tipo;
    private String observacao;
    private String motivoEstado;//Guarda o motivo da alteracao do estado
    private Long interdicoes;
    private Long peso;
    private Long duracao;
    private Long iniciadorId; // Usuario que iniciar a operação
    private Long aprovadorId; // Usuario que aprovar a solicitacao
    private KDEstado estado;
    private KDSituacao situacaoVagao;
    private Integer qtdVagoes;
	private String numeroLocomotiva;

    private String viewtremMovimentoId;
    private String viewcarrierId;
    private String viewestado;
    private String viewuserSolicitacao;
    private String viewtipo;
    private String viewsituacao;

    public TremAutorizacaoAcessoDTO() {
        super();
    }

    public TremAutorizacaoAcessoDTO(String prCulture) {
        this(new TremAutorizacaoAcesso(), prCulture);
    }

    public TremAutorizacaoAcessoDTO(TremAutorizacaoAcesso prTremAutorizacaoAcesso, String prCulture) {
        super(prTremAutorizacaoAcesso, prCulture);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTremMovimentoId() {
		return tremMovimentoId;
	}

	public void setTremMovimentoId(Long tremMovimentoId) {
		this.tremMovimentoId = tremMovimentoId;
	}

	public String getPrevisao() {
		return previsao;
	}

	public void setPrevisao(String previsao) {
		this.previsao = previsao;
	}

	public String getSolicitacao() {
		return solicitacao;
	}

	public void setSolicitacao(String solicitacao) {
		this.solicitacao = solicitacao;
	}

	public String getAprovacao() {
		return aprovacao;
	}

	public void setAprovacao(String aprovacao) {
		this.aprovacao = aprovacao;
	}

	public String getInicio() {
		return inicio;
	}

	public void setInicio(String inicio) {
		this.inicio = inicio;
	}

	public KDTipoESM getTipo() {
		return tipo;
	}

	public void setTipo(KDTipoESM tipo) {
		this.tipo = tipo;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String getMotivoEstado() {
		return motivoEstado;
	}

	public void setMotivoEstado(String motivoEstado) {
		this.motivoEstado = motivoEstado;
	}

	public Long getInterdicoes() {
		return interdicoes;
	}

	public void setInterdicoes(Long interdicoes) {
		this.interdicoes = interdicoes;
	}

	public Long getPeso() {
		return peso;
	}

	public void setPeso(Long peso) {
		this.peso = peso;
	}

	public Long getDuracao() {
		return duracao;
	}

	public void setDuracao(Long duracao) {
		this.duracao = duracao;
	}

	public Long getIniciadorId() {
		return iniciadorId;
	}

	public void setIniciadorId(Long iniciadorId) {
		this.iniciadorId = iniciadorId;
	}

	public Long getAprovadorId() {
		return aprovadorId;
	}

	public void setAprovadorId(Long aprovadorId) {
		this.aprovadorId = aprovadorId;
	}

	public KDEstado getEstado() {
		return estado;
	}

	public void setEstado(KDEstado estado) {
		this.estado = estado;
	}

	public KDSituacao getSituacaoVagao() {
		return situacaoVagao;
	}

	public void setSituacaoVagao(KDSituacao situacaoVagao) {
		this.situacaoVagao = situacaoVagao;
	}

	public String getViewtremMovimentoId() {
		return viewtremMovimentoId;
	}

	public void setViewtremMovimentoId(String viewtremMovimentoId) {
		this.viewtremMovimentoId = viewtremMovimentoId;
	}

	public String getViewcarrierId() {
		return viewcarrierId;
	}

	public void setViewcarrierId(String viewcarrierId) {
		this.viewcarrierId = viewcarrierId;
	}

	public String getViewestado() {
		return viewestado;
	}

	public void setViewestado(String viewestado) {
		this.viewestado = viewestado;
	}

	public String getViewuserSolicitacao() {
		return viewuserSolicitacao;
	}

	public void setViewuserSolicitacao(String viewuserSolicitacao) {
		this.viewuserSolicitacao = viewuserSolicitacao;
	}

	public String getViewtipo() {
		return viewtipo;
	}

	public void setViewtipo(String viewtipo) {
		this.viewtipo = viewtipo;
	}

	public String getViewsituacao() {
		return viewsituacao;
	}

	public void setViewsituacao(String viewsituacao) {
		this.viewsituacao = viewsituacao;
	}

	public Integer getQtdVagoes() {
		return qtdVagoes;
	}

	public void setQtdVagoes(Integer qtdVagoes) {
		this.qtdVagoes = qtdVagoes;
	}

	public String getNumeroLocomotiva() {
		return numeroLocomotiva;
	}

	public void setNumeroLocomotiva(String numeroLocomotiva) {
		this.numeroLocomotiva = numeroLocomotiva;
	}

}
