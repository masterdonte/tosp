package tosp.plugin.hardware.kernel.fluxocargageral.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao.KDEstado;

@SuppressWarnings("serial")
public class FluxoCargaGeralDTO extends CoEntityDTO {
    
	private Long id;
	private Long composicaoId;
    private Long transporteMovimentoId;    
    private Long tipoComposicaoId;
    private Long carrierId;
    private Integer nroEixos;
    private String inicio;
    private String termino; 
    private KDModal modal;
    private KDEstado estado;
    private String viewtransporteMovimentoId;
    private String viewtipoComposicaoId;
    private String viewcarrierId;    
    private String viewmodal;    
    private String viewestado;
    
    public FluxoCargaGeralDTO() {
        super();
    }

    public FluxoCargaGeralDTO(String prCulture) {
        this(new FluxoCargaGeral(), prCulture);
    }

    public FluxoCargaGeralDTO(FluxoCargaGeral prFluxoCargaGeral, String prCulture) {
        super(prFluxoCargaGeral, prCulture);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getComposicaoId() {
		return composicaoId;
	}

	public void setComposicaoId(Long composicaoId) {
		this.composicaoId = composicaoId;
	}

	public Long getTransporteMovimentoId() {
		return transporteMovimentoId;
	}

	public void setTransporteMovimentoId(Long transporteMovimentoId) {
		this.transporteMovimentoId = transporteMovimentoId;
	}

	public Long getTipoComposicaoId() {
		return tipoComposicaoId;
	}

	public void setTipoComposicaoId(Long tipoComposicaoId) {
		this.tipoComposicaoId = tipoComposicaoId;
	}

	public Long getCarrierId() {
		return carrierId;
	}

	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	public Integer getNroEixos() {
		return nroEixos;
	}

	public void setNroEixos(Integer nroEixos) {
		this.nroEixos = nroEixos;
	}

	public String getInicio() {
		return inicio;
	}

	public void setInicio(String inicio) {
		this.inicio = inicio;
	}

	public String getTermino() {
		return termino;
	}

	public void setTermino(String termino) {
		this.termino = termino;
	}

	public KDModal getModal() {
		return modal;
	}

	public void setModal(KDModal modal) {
		this.modal = modal;
	}

	public KDEstado getEstado() {
		return estado;
	}

	public void setEstado(KDEstado estado) {
		this.estado = estado;
	}

	public String getViewtransporteMovimentoId() {
		return viewtransporteMovimentoId;
	}

	public void setViewtransporteMovimentoId(String viewtransporteMovimentoId) {
		this.viewtransporteMovimentoId = viewtransporteMovimentoId;
	}

	public String getViewtipoComposicaoId() {
		return viewtipoComposicaoId;
	}

	public void setViewtipoComposicaoId(String viewtipoComposicaoId) {
		this.viewtipoComposicaoId = viewtipoComposicaoId;
	}

	public String getViewcarrierId() {
		return viewcarrierId;
	}

	public void setViewcarrierId(String viewcarrierId) {
		this.viewcarrierId = viewcarrierId;
	}

	public String getViewmodal() {
		return viewmodal;
	}

	public void setViewmodal(String viewmodal) {
		this.viewmodal = viewmodal;
	}

	public String getViewestado() {
		return viewestado;
	}

	public void setViewestado(String viewestado) {
		this.viewestado = viewestado;
	}


}