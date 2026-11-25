package tosp.plugin.comun.generic.checklistvistoria.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class ItemChecklistVistoriaDTO extends CoEntityDTO {
	
    private Long id;
    private Long checklistVistoriaId;
    private String descricao;   
    private Boolean estado;    
    private Integer ordem;
    private String viewchecklistVistoriaId;
    private String viewestado;
    
	public ItemChecklistVistoriaDTO() {
    }

    public ItemChecklistVistoriaDTO(String prCulture) {
        this(new ItemChecklistVistoria(), prCulture);
    }

    public ItemChecklistVistoriaDTO(ItemChecklistVistoria prChecklistVistoria, String prCulture) {
        super(prChecklistVistoria, prCulture);
    }
    
	@Override
	public Long getId() {	
		return id;
	}

	@Override
	public void setId(Long id) {
		this.id = id;		
	}

	public Long getChecklistVistoriaId() {
		return checklistVistoriaId;
	}

	public void setChecklistVistoriaId(Long checklistVistoriaId) {
		this.checklistVistoriaId = checklistVistoriaId;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Boolean getEstado() {
		return estado;
	}

	public void setEstado(Boolean estado) {
		this.estado = estado;
	}

	public Integer getOrdem() {
		return ordem;
	}

	public void setOrdem(Integer ordem) {
		this.ordem = ordem;
	}
	
	public String getViewchecklistVistoriaId() {
		return viewchecklistVistoriaId;
	}

	public void setViewchecklistVistoriaId(String viewchecklistVistoriaId) {
		this.viewchecklistVistoriaId = viewchecklistVistoriaId;
	}

	public String getViewestado() {
		return viewestado;
	}

	public void setViewestado(String viewestado) {
		this.viewestado = viewestado;
	}

}
