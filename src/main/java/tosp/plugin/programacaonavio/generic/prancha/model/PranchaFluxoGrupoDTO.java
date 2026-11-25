package tosp.plugin.programacaonavio.generic.prancha.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

public class PranchaFluxoGrupoDTO extends CoEntityDTO {

	private static final long serialVersionUID = 1L;
	
	private Long id;
    private Long pranchaId;
    private Long fluxoGrupoId;
    private String viewfluxoGrupoId;

    public PranchaFluxoGrupoDTO() {
        super();
    }

    public PranchaFluxoGrupoDTO(String prCulture) {
        this(new PranchaFluxoGrupo(), prCulture);
    }

    public PranchaFluxoGrupoDTO(PranchaFluxoGrupo prPranchaFluxoGrupo, String prCulture) {
        super(prPranchaFluxoGrupo, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getPranchaId() {
        return pranchaId;
    }

    public void setPranchaId(Long pranchaId) {
        this.pranchaId = pranchaId;
    }

}
