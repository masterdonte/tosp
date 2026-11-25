package tosp.plugin.programacaonavio.kernel.lineup.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp.KDTipo;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;

@SuppressWarnings("serial")
public class LineUpDTO extends CoEntityDTO {

    private Long id;
    private Long pedidoAtracacaoId;
    private Long fluxoGrupoId;
    private Long fluxoGrupoIdMan;
    private Long fluxoGrupoIdAut;
    private String aAtracacao;
    private String geracao;
    private String manual;

    private KDTipo tipo;
    private Integer saida; // em horas a partir da atracação
    private String aBordoPOB;
    private String mAtracacao;
    private String observacao;
    private KDSituacao situacao;
    private String viewsituacao;
    private Double viewcaladoIn;
    private Double viewcaladoOut;
    private String viewnavio;
    private String viewviagem;
    private String viewagencia;
    private String viewoperador;
    private String viewcliente;
    private String viewfluxoGrupoId;
    private Double viewloa;
    private Double viewboca;
    private String viewcarga;
    private String viewqtd;
    private String viewPlr;
    private Integer viewfixado;
    private String viewobjetivoAtracacao;
    private String viewCategoria;
    private String viewfluxoGrupoIdMan;

    private String previsaoAtracacao;
    private String viewETA;
    private String viewNOR;
    private String viewETB;
    private String viewETS;
    private String viewETSInicial;

    public LineUpDTO() {
        super();
    }

    public LineUpDTO(String prCulture) {
        this(new LineUp(), prCulture);
    }

    public LineUpDTO(LineUp prLineUp, String prCulture) {
        super(prLineUp, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Long getFluxoGrupoIdMan() {
        return fluxoGrupoIdMan;
    }

    public void setFluxoGrupoIdMan(Long fluxoGrupoIdMan) {
        this.fluxoGrupoIdMan = fluxoGrupoIdMan;
    }

    public Long getFluxoGrupoIdAut() {
        return fluxoGrupoIdAut;
    }

    public void setFluxoGrupoIdAut(Long fluxoGrupoIdAut) {
        this.fluxoGrupoIdAut = fluxoGrupoIdAut;
    }

    public String getGeracao() {
        return geracao;
    }

    public void setGeracao(String geracao) {
        this.geracao = geracao;
    }

    public String getManual() {
        return manual;
    }

    public void setManual(String manual) {
        this.manual = manual;
    }

    public KDTipo getTipo() {
        return tipo;
    }

    public void setTipo(KDTipo tipo) {
        this.tipo = tipo;
    }

    public Integer getSaida() {
        return saida;
    }

    public void setSaida(Integer saida) {
        this.saida = saida;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public KDSituacao getSituacao() {
        return situacao;
    }

    public void setSituacao(KDSituacao situacao) {
        this.situacao = situacao;
    }

    public String getAAtracacao() {
        return aAtracacao;
    }

    public void setAAtracacao(String aAtracacao) {
        this.aAtracacao = aAtracacao;
    }

    public String getABordoPOB() {
        return aBordoPOB;
    }

    public void setABordoPOB(String aBordoPOB) {
        this.aBordoPOB = aBordoPOB;
    }

    public String getMAtracacao() {
        return mAtracacao;
    }

    public void setMAtracacao(String mAtracacao) {
        this.mAtracacao = mAtracacao;
    }

    public String getViewsituacao() {
        return viewsituacao;
    }

    public void setViewsituacao(String viewsituacao) {
        this.viewsituacao = viewsituacao;
    }

    public Double getViewcaladoIn() {
        return viewcaladoIn;
    }

    public void setViewcaladoIn(Double viewcaladoIn) {
        this.viewcaladoIn = viewcaladoIn;
    }

    public Double getViewcaladoOut() {
        return viewcaladoOut;
    }

    public void setViewcaladoOut(Double viewcaladoOut) {
        this.viewcaladoOut = viewcaladoOut;
    }

    public String getViewnavio() {
        return viewnavio;
    }

    public void setViewnavio(String viewnavio) {
        this.viewnavio = viewnavio;
    }

    public String getViewviagem() {
        return viewviagem;
    }

    public void setViewviagem(String viewviagem) {
        this.viewviagem = viewviagem;
    }

    public String getViewagencia() {
        return viewagencia;
    }

    public void setViewagencia(String viewagencia) {
        this.viewagencia = viewagencia;
    }

    public String getViewoperador() {
        return viewoperador;
    }

    public void setViewoperador(String viewoperador) {
        this.viewoperador = viewoperador;
    }

    public String getViewcliente() {
        return viewcliente;
    }

    public void setViewcliente(String viewcliente) {
        this.viewcliente = viewcliente;
    }

    public String getViewfluxoGrupoId() {
        return viewfluxoGrupoId;
    }

    public void setViewfluxoGrupoId(String viewfluxoGrupoId) {
        this.viewfluxoGrupoId = viewfluxoGrupoId;
    }

    public Double getViewloa() {
        return viewloa;
    }

    public void setViewloa(Double viewloa) {
        this.viewloa = viewloa;
    }

    public Double getViewboca() {
        return viewboca;
    }

    public void setViewboca(Double viewboca) {
        this.viewboca = viewboca;
    }

    public String getViewcarga() {
        return viewcarga;
    }

    public void setViewcarga(String viewcarga) {
        this.viewcarga = viewcarga;
    }

    public String getViewqtd() {
        return viewqtd;
    }

    public void setViewqtd(String viewqtd) {
        this.viewqtd = viewqtd;
    }

    public Integer getViewfixado() {
        return viewfixado;
    }

    public void setViewfixado(Integer viewfixado) {
        this.viewfixado = viewfixado;
    }

    public String getViewobjetivoAtracacao() {
        return viewobjetivoAtracacao;
    }

    public void setViewobjetivoAtracacao(String viewobjetivoAtracacao) {
        this.viewobjetivoAtracacao = viewobjetivoAtracacao;
    }

    public String getViewETA() {
        return viewETA;
    }

    public void setViewETA(String viewETA) {
        this.viewETA = viewETA;
    }

    public String getViewETB() {
        return viewETB;
    }

    public void setViewETB(String viewETB) {
        this.viewETB = viewETB;
    }

    public String getViewETS() {
        return viewETS;
    }

    public void setViewETS(String viewETS) {
        this.viewETS = viewETS;
    }

    public Long getFluxoGrupoId() {
        return fluxoGrupoId;
    }

    public void setFluxoGrupoId(Long fluxoGrupoId) {
        this.fluxoGrupoId = fluxoGrupoId;
    }

    public String getPrevisaoAtracacao() {
        return previsaoAtracacao;
    }

    public void setPrevisaoAtracacao(String previsaoAtracacao) {
        this.previsaoAtracacao = previsaoAtracacao;
    }

    public String getViewNOR() {
        return viewNOR;
    }

    public void setViewNOR(String viewNOR) {
        this.viewNOR = viewNOR;
    }

    public String getViewfluxoGrupoIdMan() {
        return viewfluxoGrupoIdMan;
    }

    public void setViewfluxoGrupoIdMan(String viewfluxoGrupoIdMan) {
        this.viewfluxoGrupoIdMan = viewfluxoGrupoIdMan;
    }

    public String getViewCategoria() {
        return viewCategoria;
    }

    public void setViewCategoria(String viewCategoria) {
        this.viewCategoria = viewCategoria;
    }

    public String getViewPlr() {
        return viewPlr;
    }

    public void setViewPlr(String viewPlr) {
        this.viewPlr = viewPlr;
    }

    public String getViewETSInicial() {
        return viewETSInicial;
    }

    public void setViewETSInicial(String viewETSReal) {
        this.viewETSInicial = viewETSReal;
    }

}
