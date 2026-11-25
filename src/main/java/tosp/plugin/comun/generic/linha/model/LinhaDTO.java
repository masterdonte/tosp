package tosp.plugin.comun.generic.linha.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class LinhaDTO extends CoEntityDTO {

    private Long id;
    private Long fluxoGrupoId;
    private String nome;
    private String sigla;
    private Integer polegada;
    private String viewfluxoGrupoId;

    public LinhaDTO() {
        super();
    }

    public LinhaDTO(String prCulture) {
        this(new Linha(), prCulture);
    }

    public LinhaDTO(Linha prContainer, String prCulture) {
        super(prContainer, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

	public Long getFluxoGrupoId() {
		return fluxoGrupoId;
	}

	public void setFluxoGrupoId(Long fluxoGrupoId) {
		this.fluxoGrupoId = fluxoGrupoId;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}
	
	public Integer getPolegada() {
		return polegada;
	}

	public void setPolegada(Integer polegada) {
		this.polegada = polegada;
	}

	public String getViewfluxoGrupoId() {
		return viewfluxoGrupoId;
	}

	public void setViewfluxoGrupoId(String viewfluxoGrupoId) {
		this.viewfluxoGrupoId = viewfluxoGrupoId;
	}

}