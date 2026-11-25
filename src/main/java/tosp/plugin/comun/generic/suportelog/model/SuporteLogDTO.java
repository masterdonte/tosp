package tosp.plugin.comun.generic.suportelog.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class SuporteLogDTO extends CoEntityDTO {

    private Long id;
    private String descricao;
    private String conteudoAnt;
    private String conteudoPos;
    private String observacao;
    
    public SuporteLogDTO() {
		super();
	}

	public SuporteLogDTO(String prCulture) {
		this(new SuporteLog(), prCulture);
	}

	public SuporteLogDTO(SuporteLog prEntity, String prCulture) {
		super(prEntity, prCulture);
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

	public String getConteudoAnt() {
		return conteudoAnt;
	}

	public void setConteudoAnt(String conteudoAnt) {
		this.conteudoAnt = conteudoAnt;
	}

	public String getConteudoPos() {
		return conteudoPos;
	}

	public void setConteudoPos(String conteudoPos) {
		this.conteudoPos = conteudoPos;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

}
