package tosp.plugin.comun.generic.empresa.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo;

@SuppressWarnings("serial")
public class EmpresaObjetoDTO extends CoEntityDTO {

	private Long id;
	private String nome;	
	private KDTipo tipo;
	private Long empresaId;	
	private String viewtipo;
	
	public EmpresaObjetoDTO() {
		super();
	}

	public EmpresaObjetoDTO(String prCulture) {
		this(new EmpresaObjeto(),  prCulture );
	}

	public EmpresaObjetoDTO(EmpresaObjeto prContainer, String prCulture) {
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

	public KDTipo getTipo() {
		return tipo;
	}

	public void setTipo(KDTipo tipo) {
		this.tipo = tipo;
	}
	
	public Long getEmpresaId() {
		return empresaId;
	}

	public void setEmpresaId(Long empresaId) {
		this.empresaId = empresaId;
	}

	public String getViewtipo() {
		return viewtipo;
	}

	public void setViewtipo(String viewtipo) {
		this.viewtipo = viewtipo;
	}

}
