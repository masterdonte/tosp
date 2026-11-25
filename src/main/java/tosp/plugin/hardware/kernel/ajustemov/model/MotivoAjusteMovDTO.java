package tosp.plugin.hardware.kernel.ajustemov.model;

import java.util.List;
import java.util.stream.Collectors;

public class MotivoAjusteMovDTO {

    private Long id;
    private String categoria;
    private String descricao;
    private String referencia;
    
    public MotivoAjusteMovDTO() {
	}
    
    public MotivoAjusteMovDTO(MotivoAjusteMov prMotivoAjusteMov) {
    	this.id = prMotivoAjusteMov.getId();
    	this.categoria = prMotivoAjusteMov.getCategoria();
    	this.descricao = prMotivoAjusteMov.getDescricao();
    	this.referencia = prMotivoAjusteMov.getReferencia();
	}
  
    public static List<MotivoAjusteMovDTO> toListDTO(List<MotivoAjusteMov> entities) {
        return entities.stream().map(a -> new MotivoAjusteMovDTO(a)).collect(Collectors.toList());
    }
   
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public String getReferencia() {
		return referencia;
	}
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
}
