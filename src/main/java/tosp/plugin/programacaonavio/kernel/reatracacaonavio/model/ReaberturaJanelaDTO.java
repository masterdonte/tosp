package tosp.plugin.programacaonavio.kernel.reatracacaonavio.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio.KDSituacao;

@SuppressWarnings("serial")
public class ReaberturaJanelaDTO extends CoEntityDTO {

    private Long id;
    private String termino;
    private Long reatracacaoNavioId;
    private Long operacaoJanelaId;
    private Integer estado;             
    private KDSituacao situacao;
    
    private Integer fila;
    private Integer sequencia;
    private Integer posicao;
    
    private String viewfluxoId;
    private String viewsituacao;

    public ReaberturaJanelaDTO() {
        super();
    }

    public ReaberturaJanelaDTO(String prCulture) {
        this(new ReaberturaJanela(), prCulture);
    }

    public ReaberturaJanelaDTO(ReaberturaJanela pReaberturaJanela, String prCulture) {
        super(pReaberturaJanela, prCulture);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getReatracacaoNavioId() {
		return reatracacaoNavioId;
	}

	public void setReatracacaoNavioId(Long reatracacaoNavioId) {
		this.reatracacaoNavioId = reatracacaoNavioId;
	}

	public Long getOperacaoJanelaId() {
		return operacaoJanelaId;
	}

	public void setOperacaoJanelaId(Long operacaoJanelaId) {
		this.operacaoJanelaId = operacaoJanelaId;
	}

	public Integer getEstado() {
		return estado;
	}

	public void setEstado(Integer estado) {
		this.estado = estado;
	}

	public String getTermino() {
		return termino;
	}

	public void setTermino(String termino) {
		this.termino = termino;
	}

	public KDSituacao getSituacao() {
		return situacao;
	}

	public void setSituacao(KDSituacao situacao) {
		this.situacao = situacao;
	}

	public Integer getFila() {
		return fila;
	}

	public void setFila(Integer fila) {
		this.fila = fila;
	}

	public Integer getSequencia() {
		return sequencia;
	}

	public void setSequencia(Integer sequencia) {
		this.sequencia = sequencia;
	}

	public Integer getPosicao() {
		return posicao;
	}

	public void setPosicao(Integer posicao) {
		this.posicao = posicao;
	}

	public String getViewfluxoId() {
		return viewfluxoId;
	}

	public void setViewfluxoId(String viewfluxoId) {
		this.viewfluxoId = viewfluxoId;
	}

	public String getViewsituacao() {
		return viewsituacao;
	}

	public void setViewsituacao(String viewsituacao) {
		this.viewsituacao = viewsituacao;
	}

}
