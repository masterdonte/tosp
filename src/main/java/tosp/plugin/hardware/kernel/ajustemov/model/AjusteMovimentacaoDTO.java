package tosp.plugin.hardware.kernel.ajustemov.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao.KDEstado;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao.KDEstorno;

@SuppressWarnings("serial")
public class AjusteMovimentacaoDTO extends CoEntityDTO {
	
	private Long id;
    private Long mercadoriaId;
    private Long navioMovimentoId;
    private Long fluxoMercadoriaEntradaId;
    private Long fluxoMercadoriaSaidaId;
    private Double qtdEntradaAjustada;
    private Double qtdEntradaAnterior;
    private Double qtdSaidaAjustada;
    private Double qtdSaidaAnterior;
    private Double qtdEstorno;
    
    private KDEstorno tipoEstorno;
    private KDEstado estado;
    
    private Long aprovadorId;
    private String senhaAprovador;
    
    private Long coReverseTypeId;
    private Long coReverseEntradaId;
    private Long coReverseSaidaId; 
    private Long motivoId;
    
    private String viewmotivoId;
    private String viewgrupoMercadoria;
    private String viewtipoEstorno;
    private String viewnavioMovimentoId;    
    private String viewaprovadorId;
    
    private String cancelado;
    private Long coreverseEntIdDel;
	private Long coreverseSaiIdDel;

    public AjusteMovimentacaoDTO() {
        super();
    }

    public AjusteMovimentacaoDTO(String prCulture) {
        this(new AjusteMovimentacao(), prCulture);
    }

    public AjusteMovimentacaoDTO(AjusteMovimentacao prAjusteMovimentacao, String prCulture) {
        super(prAjusteMovimentacao, prCulture);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getMercadoriaId() {
		return mercadoriaId;
	}

	public void setMercadoriaId(Long mercadoriaId) {
		this.mercadoriaId = mercadoriaId;
	}

	public Long getNavioMovimentoId() {
		return navioMovimentoId;
	}

	public void setNavioMovimentoId(Long navioMovimentoId) {
		this.navioMovimentoId = navioMovimentoId;
	}

	public Long getFluxoMercadoriaEntradaId() {
		return fluxoMercadoriaEntradaId;
	}

	public void setFluxoMercadoriaEntradaId(Long fluxoMercadoriaEntradaId) {
		this.fluxoMercadoriaEntradaId = fluxoMercadoriaEntradaId;
	}

	public Long getFluxoMercadoriaSaidaId() {
		return fluxoMercadoriaSaidaId;
	}

	public void setFluxoMercadoriaSaidaId(Long fluxoMercadoriaSaidaId) {
		this.fluxoMercadoriaSaidaId = fluxoMercadoriaSaidaId;
	}

	public Double getQtdEntradaAjustada() {
		return qtdEntradaAjustada;
	}

	public void setQtdEntradaAjustada(Double qtdEntradaAjustada) {
		this.qtdEntradaAjustada = qtdEntradaAjustada;
	}

	public Double getQtdEntradaAnterior() {
		return qtdEntradaAnterior;
	}

	public void setQtdEntradaAnterior(Double qtdEntradaAnterior) {
		this.qtdEntradaAnterior = qtdEntradaAnterior;
	}

	public Double getQtdSaidaAjustada() {
		return qtdSaidaAjustada;
	}

	public void setQtdSaidaAjustada(Double qtdSaidaAjustada) {
		this.qtdSaidaAjustada = qtdSaidaAjustada;
	}

	public Double getQtdSaidaAnterior() {
		return qtdSaidaAnterior;
	}

	public void setQtdSaidaAnterior(Double qtdSaidaAnterior) {
		this.qtdSaidaAnterior = qtdSaidaAnterior;
	}

	public Double getQtdEstorno() {
		return qtdEstorno;
	}

	public void setQtdEstorno(Double qtdEstorno) {
		this.qtdEstorno = qtdEstorno;
	}

	public KDEstorno getTipoEstorno() {
		return tipoEstorno;
	}

	public void setTipoEstorno(KDEstorno tipoEstorno) {
		this.tipoEstorno = tipoEstorno;
	}

	public KDEstado getEstado() {
		return estado;
	}

	public void setEstado(KDEstado estado) {
		this.estado = estado;
	}

	public Long getAprovadorId() {
		return aprovadorId;
	}

	public void setAprovadorId(Long aprovadorId) {
		this.aprovadorId = aprovadorId;
	}

	public String getSenhaAprovador() {
		return senhaAprovador;
	}

	public void setSenhaAprovador(String senhaAprovador) {
		this.senhaAprovador = senhaAprovador;
	}

	public Long getCoReverseTypeId() {
		return coReverseTypeId;
	}

	public void setCoReverseTypeId(Long coReverseTypeId) {
		this.coReverseTypeId = coReverseTypeId;
	}

	public Long getCoReverseEntradaId() {
		return coReverseEntradaId;
	}

	public void setCoReverseEntradaId(Long coReverseEntradaId) {
		this.coReverseEntradaId = coReverseEntradaId;
	}

	public Long getCoReverseSaidaId() {
		return coReverseSaidaId;
	}

	public void setCoReverseSaidaId(Long coReverseSaidaId) {
		this.coReverseSaidaId = coReverseSaidaId;
	}

	public Long getMotivoId() {
		return motivoId;
	}

	public void setMotivoId(Long motivoId) {
		this.motivoId = motivoId;
	}

	public String getViewmotivoId() {
		return viewmotivoId;
	}

	public void setViewmotivoId(String viewmotivoId) {
		this.viewmotivoId = viewmotivoId;
	}

	public String getViewgrupoMercadoria() {
		return viewgrupoMercadoria;
	}

	public void setViewgrupoMercadoria(String viewgrupoMercadoria) {
		this.viewgrupoMercadoria = viewgrupoMercadoria;
	}

	public String getViewtipoEstorno() {
		return viewtipoEstorno;
	}

	public void setViewtipoEstorno(String viewtipoEstorno) {
		this.viewtipoEstorno = viewtipoEstorno;
	}

	public String getViewnavioMovimentoId() {
		return viewnavioMovimentoId;
	}

	public void setViewnavioMovimentoId(String viewnavioMovimentoId) {
		this.viewnavioMovimentoId = viewnavioMovimentoId;
	}

	public String getViewaprovadorId() {
		return viewaprovadorId;
	}

	public void setViewaprovadorId(String viewaprovadorId) {
		this.viewaprovadorId = viewaprovadorId;
	}

	public String getCancelado() {
		return cancelado;
	}

	public void setCancelado(String cancelado) {
		this.cancelado = cancelado;
	}

	public Long getCoreverseEntIdDel() {
		return coreverseEntIdDel;
	}

	public void setCoreverseEntIdDel(Long coreverseEntIdDel) {
		this.coreverseEntIdDel = coreverseEntIdDel;
	}

	public Long getCoreverseSaiIdDel() {
		return coreverseSaiIdDel;
	}

	public void setCoreverseSaiIdDel(Long coreverseSaiIdDel) {
		this.coreverseSaiIdDel = coreverseSaiIdDel;
	}

	public boolean isProcessado() {
		return this.estado.equals(KDEstado.kdProcessado);
	}

	public boolean isProposto() {
		return this.estado.equals(KDEstado.kdProposto);
	}

	public void trocarFluxos() {
		long temp = fluxoMercadoriaEntradaId;
		fluxoMercadoriaEntradaId = fluxoMercadoriaSaidaId;
		fluxoMercadoriaSaidaId = temp;
	}

}