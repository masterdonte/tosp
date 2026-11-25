package tosp.plugin.comun.generic.checklistvistoria.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.checklistvistoria.model.enums.KDTipoVeiculo;

@SuppressWarnings("serial")
public class ChecklistVistoriaDTO extends CoEntityDTO {
	
    private Long id;
    private Long bloqueioMotivoId;
    private String nome;
    private KDTipoVeiculo tipoVeiculo;
    private String viewbloqueioMotivoId;
    private String viewtipoVeiculo;
    
    public ChecklistVistoriaDTO() {
    }

    public ChecklistVistoriaDTO(String prCulture) {
        this(new ChecklistVistoria(), prCulture);
    }

    public ChecklistVistoriaDTO(ChecklistVistoria prVistoria, String prCulture) {
        super(prVistoria, prCulture);
    }
    
	@Override
	public Long getId() {	
		return id;
	}

	@Override
	public void setId(Long id) {
		this.id = id;		
	}
	
	public Long getBloqueioMotivoId() {
		return bloqueioMotivoId;
	}

	public void setBloqueioMotivoId(Long bloqueioMotivoId) {
		this.bloqueioMotivoId = bloqueioMotivoId;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public KDTipoVeiculo getTipoVeiculo() {
		return tipoVeiculo;
	}

	public void setTipoVeiculo(KDTipoVeiculo tipoVeiculo) {
		this.tipoVeiculo = tipoVeiculo;
	}

	public String getViewbloqueioMotivoId() {
		return viewbloqueioMotivoId;
	}

	public void setViewbloqueioMotivoId(String viewbloqueioMotivoId) {
		this.viewbloqueioMotivoId = viewbloqueioMotivoId;
	}

	public String getViewtipoVeiculo() {
		return viewtipoVeiculo;
	}

	public void setViewtipoVeiculo(String viewtipoVeiculo) {
		this.viewtipoVeiculo = viewtipoVeiculo;
	}

}
