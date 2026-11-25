package tosp.plugin.comun.generic.fluxo.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class FluxoManutencaoDTO extends CoEntityDTO {

	private Long id;

    private Long fluxoGrupoId;
	
    private String inicio;
    
    private String termino;
    
    private String terminoPrevisto;

    private String motivo;

    private String viewfluxoGrupoId;
    
    public FluxoManutencaoDTO() {
    }

    public FluxoManutencaoDTO(String prCulture) {
    	
    this( new FluxoManutencao(),  prCulture );

    }

    public FluxoManutencaoDTO(FluxoManutencao prFluxo, String prCulture) {
    super(prFluxo, prCulture);
    }

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getTerminoPrevisto() {
		return terminoPrevisto;
	}

	public void setTerminoPrevisto(String terminoPrevisto) {
		this.terminoPrevisto = terminoPrevisto;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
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
    
}
