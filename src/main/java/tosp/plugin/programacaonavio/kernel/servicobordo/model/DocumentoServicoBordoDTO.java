package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

public class DocumentoServicoBordoDTO extends CoEntityDTO {

	private static final long serialVersionUID = 1L;

	private Long id;
	
	private String nome;
	
	private Long servicoBordoId;
	
	private Long arquivoId;
	
	public DocumentoServicoBordoDTO() {
		super();
	}
	
	public DocumentoServicoBordoDTO(String prCulture) {
		this(new DocumentoServicoBordo(), prCulture);
	}
	
	public DocumentoServicoBordoDTO(DocumentoServicoBordo prDocumentoServicoBordo, String prCulture) {
		super(prDocumentoServicoBordo, prCulture);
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

	public Long getServicoBordoId() {
		return servicoBordoId;
	}

	public void setServicoBordoId(Long servicoBordoId) {
		this.servicoBordoId = servicoBordoId;
	}

	public Long getArquivoId() {
		return arquivoId;
	}

	public void setArquivoId(Long arquivoId) {
		this.arquivoId = arquivoId;
	}
}
