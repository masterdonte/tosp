package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class CabecosDTO extends CoEntityDTO {

    private Long id;
    private Double numero;
    private Double posicao;
    
    public CabecosDTO() {
        super();
    }

    public CabecosDTO(String prCulture) {
        this(new Cabecos(), prCulture);
    }

    public CabecosDTO(Cabecos prCabecos, String prCulture) {
        super(prCabecos, prCulture);
    }
    
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public Double getNumero() {
		return numero;
	}
	
	public void setNumero(Double numero) {
		this.numero = numero;
	}
	
	public Double getPosicao() {
		return posicao;
	}
	
	public void setPosicao(Double posicao) {
		this.posicao = posicao;
	}
}
