package tosp.plugin.hardware.kernel.ajustemov.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;

@SuppressWarnings("serial")
public class FluxoMercadoriaAjusteMovDTO extends CoEntityDTO {


    public FluxoMercadoriaAjusteMovDTO() {
        super();
    }
    
    public FluxoMercadoriaAjusteMovDTO(FluxoMercadoria prFluxo) {
        super(prFluxo, "pt_BR");
    }

    public FluxoMercadoriaAjusteMovDTO(FluxoMercadoria prFluxo, String prCulture) {
        super(prFluxo, prCulture);
    }

    public FluxoMercadoriaAjusteMovDTO(String prCulture) {
        this(new FluxoMercadoria(), prCulture);
    }

    private Integer qtd;
    private String viewtransporteMovimentoId;
    private String realizado;
    private KDTipoES tipoES;
    private String viewtipoES;
    private String viewembarqueDescarga;
    private KDModal modal;
    private String viewmodal;
    private Long transporteMovimentoId;
    private Long itemFluxoCargaId;
    private String viewitemFluxoCargaId;
    
    private Long grupoMercadoriaId;
    public Long getGrupoMercadoriaId() {
		return grupoMercadoriaId;
	}

	public void setGrupoMercadoriaId(Long grupoMercadoriaId) {
		this.grupoMercadoriaId = grupoMercadoriaId;
	}

	private Long mercadoriaId;
    private String viewmercadoriaId;
    private Long dispositivoFisicoId;
    private String viewdispositivoFisicoId;
    private Long fluxoId;
    private String viewfluxoId;
    private Long fluxoGrupoId;
    private String viewfluxoGrupoId;
    
    private String viewFluxoGrupoIdPortuario;
    private String viewOperadorModalId;
    
    private Long liberacaoESId;
    private String viewliberacaoESId;
    private String exviewmotoristaId;
    private String exviewgrupoMercadoriaId;
    private Long exClienteId;
    private String viewexClienteId;
    private String viewVeiculoPlaca;
    
    

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public String getRealizado() {
        return realizado;
    }

    public void setRealizado(String realizado) {
        this.realizado = realizado;
    }

    public KDTipoES getTipoES() {
        return tipoES;
    }

    public void setTipoES(KDTipoES tipoES) {
        this.tipoES = tipoES;
    }

    public String getViewtipoES() {
        return viewtipoES;
    }

    public void setViewtipoES(String viewtipoES) {
        this.viewtipoES = viewtipoES;
    }

    public KDModal getModal() {
        return modal;
    }

    public void setModal(KDModal modal) {
        this.modal = modal;
    }

    public String getViewmodal() {
        return viewmodal;
    }

    public void setViewmodal(String viewmodal) {
        this.viewmodal = viewmodal;
    }

    public Long getTransporteMovimentoId() {
        return transporteMovimentoId;
    }

    public void setTransporteMovimentoId(Long transporteMovimentoId) {
        this.transporteMovimentoId = transporteMovimentoId;
    }

    public String getViewtransporteMovimentoId() {
        return viewtransporteMovimentoId;
    }

    public void setViewtransporteMovimentoId(String viewtransporteMovimentoId) {
        this.viewtransporteMovimentoId = viewtransporteMovimentoId;
    }

    public Long getItemFluxoCargaId() {
        return itemFluxoCargaId;
    }

    public void setItemFluxoCargaId(Long itemFluxoCargaId) {
        this.itemFluxoCargaId = itemFluxoCargaId;
    }

    public String getViewitemFluxoCargaId() {
        return viewitemFluxoCargaId;
    }

    public void setViewitemFluxoCargaId(String viewitemFluxoCargaId) {
        this.viewitemFluxoCargaId = viewitemFluxoCargaId;
    }

    public Long getMercadoriaId() {
        return mercadoriaId;
    }

    public void setMercadoriaId(Long mercadoriaId) {
        this.mercadoriaId = mercadoriaId;
    }

    public String getViewmercadoriaId() {
        return viewmercadoriaId;
    }

    public void setViewmercadoriaId(String viewmercadoriaId) {
        this.viewmercadoriaId = viewmercadoriaId;
    }

    public Long getDispositivoFisicoId() {
        return dispositivoFisicoId;
    }

    public void setDispositivoFisicoId(Long dispositivoFisicoId) {
        this.dispositivoFisicoId = dispositivoFisicoId;
    }

    public String getViewdispositivoFisicoId() {
        return viewdispositivoFisicoId;
    }

    public void setViewdispositivoFisicoId(String viewdispositivoFisicoId) {
        this.viewdispositivoFisicoId = viewdispositivoFisicoId;
    }

    public Long getFluxoId() {
        return fluxoId;
    }

    public void setFluxoId(Long fluxoId) {
        this.fluxoId = fluxoId;
    }

    public String getViewfluxoId() {
        return viewfluxoId;
    }

    public void setViewfluxoId(String viewfluxoId) {
        this.viewfluxoId = viewfluxoId;
    }

    public Long getLiberacaoESId() {
        return liberacaoESId;
    }

    public void setLiberacaoESId(Long liberacaoESId) {
        this.liberacaoESId = liberacaoESId;
    }

    public String getViewliberacaoESId() {
        return viewliberacaoESId;
    }

    public void setViewliberacaoESId(String viewliberacaoESId) {
        this.viewliberacaoESId = viewliberacaoESId;
    }

    public String getExviewmotoristaId() {
        return exviewmotoristaId;
    }

    public void setExviewmotoristaId(String exviewmotoristaId) {
        this.exviewmotoristaId = exviewmotoristaId;
    }

    public Long getFluxoGrupoId() {
        return fluxoGrupoId;
    }

    public void setFluxoGrupoId(Long fluxoGrupoId) {
        this.fluxoGrupoId = fluxoGrupoId;
    }

    public String getViewfluxoGrupoId() {
        return viewfluxoGrupoId;
    }

    public void setViewfluxoGrupoId(String viewfluxoGrupoId) {
        this.viewfluxoGrupoId = viewfluxoGrupoId;
    }

    public String getViewembarqueDescarga() {
        return viewembarqueDescarga;
    }

    public void setViewembarqueDescarga(String viewembarqueDescarga) {
        this.viewembarqueDescarga = viewembarqueDescarga;
    }

    public String getExviewgrupoMercadoriaId() {
        return exviewgrupoMercadoriaId;
    }

    public void setExviewgrupoMercadoriaId(String exviewgrupoMercadoriaId) {
        this.exviewgrupoMercadoriaId = exviewgrupoMercadoriaId;
    }

    public Long getExClienteId() {
        return exClienteId;
    }

    public void setExClienteId(Long exClienteId) {
        this.exClienteId = exClienteId;
    }

    public String getViewexClienteId() {
        return viewexClienteId;
    }

    public void setViewexClienteId(String viewexClienteId) {
        this.viewexClienteId = viewexClienteId;
    }

    public String getViewVeiculoPlaca() {
        return viewVeiculoPlaca;
    }

    public void setViewVeiculoPlaca(String viewVeiculoPlaca) {
        this.viewVeiculoPlaca = viewVeiculoPlaca;
    }

	public String getViewFluxoGrupoIdPortuario() {
		return viewFluxoGrupoIdPortuario;
	}

	public void setViewFluxoGrupoIdPortuario(String viewFluxoGrupoIdPortuario) {
		this.viewFluxoGrupoIdPortuario = viewFluxoGrupoIdPortuario;
	}

	public String getViewOperadorModalId() {
		return viewOperadorModalId;
	}

	public void setViewOperadorModalId(String viewOperadorModalId) {
		this.viewOperadorModalId = viewOperadorModalId;
	}

	
}