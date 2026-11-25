package tosp.plugin.celulose.kernel.viagemtrem.model;

import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoDTO;

public class ViagemTremDTO extends TremMovimentoDTO {

	private static final long serialVersionUID = 1L;
	
	private Long composicaoId;
	private Long tipoComposicaoId;
	private String viewtipoComposicaoId;
	private String viewcomposicaoId;
	
    public ViagemTremDTO() {
        super();
    }

    public ViagemTremDTO(String prCulture) {
        this(new TremMovimento(), prCulture);
    }

    public ViagemTremDTO(TremMovimento prViagemTrem, String prCulture) {
        super(prViagemTrem, prCulture);
    }
    
	public Long getComposicaoId() {
		return composicaoId;
	}

	public void setComposicaoId(Long composicaoId) {
		this.composicaoId = composicaoId;
	}

	public Long getTipoComposicaoId() {
		return tipoComposicaoId;
	}

	public void setTipoComposicaoId(Long tipoComposicaoId) {
		this.tipoComposicaoId = tipoComposicaoId;
	}

	public String getViewtipoComposicaoId() {
		return viewtipoComposicaoId;
	}

	public void setViewtipoComposicaoId(String viewtipoComposicaoId) {
		this.viewtipoComposicaoId = viewtipoComposicaoId;
	}

	public String getViewcomposicaoId() {
		return viewcomposicaoId;
	}

	public void setViewcomposicaoId(String viewcomposicaoId) {
		this.viewcomposicaoId = viewcomposicaoId;
	}
}
