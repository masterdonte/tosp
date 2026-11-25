package tosp.plugin.hardware.kernel.produtodiversos.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class ProdutoDiversosDTO extends CoEntityDTO {
	
    private Long id;       
    private String descricao;
    
    public ProdutoDiversosDTO() {
		super();
	}

	public ProdutoDiversosDTO(String prCulture) {
		this(new ProdutoDiversos(), prCulture);
	}

	public ProdutoDiversosDTO(ProdutoDiversos prProduto, String prCulture) {
		super(prProduto, prCulture);
	}
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

}
