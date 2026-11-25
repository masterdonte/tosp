package tosp.plugin.comun.generic.vistoriaemap.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class VistoriaItemDTO extends CoEntityDTO {

    private Long id;
    private Long vistoriaId;
    private Long itemVistoriaId;
    private Integer estado;   
    private String descricao;
    
    public VistoriaItemDTO() {
    }

    public VistoriaItemDTO(String prCulture) {
        this(new VistoriaItem(), prCulture);
    }

    public VistoriaItemDTO(VistoriaItem prVistoriaItem, String prCulture) {
        super(prVistoriaItem, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

    public Long getItemVistoriaId() {
        return itemVistoriaId;
    }

    public void setItemVistoriaId(Long itemVistoriaId) {
        this.itemVistoriaId = itemVistoriaId;
    }

    public Long getVistoriaId() {
        return vistoriaId;
    }

    public void setVistoriaId(Long vistoriaId) {
        this.vistoriaId = vistoriaId;
    }

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

}
