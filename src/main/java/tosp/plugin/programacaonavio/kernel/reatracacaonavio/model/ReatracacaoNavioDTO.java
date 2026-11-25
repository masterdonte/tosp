package tosp.plugin.programacaonavio.kernel.reatracacaonavio.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio.KDSituacao;

@SuppressWarnings("serial")
public class ReatracacaoNavioDTO extends CoEntityDTO {

    private Long id;    
    private Long viagemId;
    private Long operacaoId;
    private Integer estadoViagem;          
    private Integer estadoOperacao;
    private String saida;
    private String termino;
    private String desatracacao;
    private String encerrado;
    private String motivo;
    private KDSituacao situacao;
    
    private String viewnavio;
    private String viewsituacao;

    public ReatracacaoNavioDTO() {
        super();
    }

    public ReatracacaoNavioDTO(String prCulture) {
        this(new ReatracacaoNavio(), prCulture);
    }

    public ReatracacaoNavioDTO(ReatracacaoNavio prPedidoAtracacao, String prCulture) {
        super(prPedidoAtracacao, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

	public Long getViagemId() {
		return viagemId;
	}

	public void setViagemId(Long viagemId) {
		this.viagemId = viagemId;
	}

	public Long getOperacaoId() {
		return operacaoId;
	}

	public void setOperacaoId(Long operacaoId) {
		this.operacaoId = operacaoId;
	}

	public Integer getEstadoViagem() {
		return estadoViagem;
	}

	public void setEstadoViagem(Integer estadoViagem) {
		this.estadoViagem = estadoViagem;
	}

	public Integer getEstadoOperacao() {
		return estadoOperacao;
	}

	public void setEstadoOperacao(Integer estadoOperacao) {
		this.estadoOperacao = estadoOperacao;
	}

	public String getSaida() {
		return saida;
	}

	public void setSaida(String saida) {
		this.saida = saida;
	}

	public String getTermino() {
		return termino;
	}

	public void setTermino(String termino) {
		this.termino = termino;
	}

	public String getDesatracacao() {
		return desatracacao;
	}

	public void setDesatracacao(String desatracacao) {
		this.desatracacao = desatracacao;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public KDSituacao getSituacao() {
		return situacao;
	}

	public void setSituacao(KDSituacao situacao) {
		this.situacao = situacao;
	}

	public String getEncerrado() {
		return encerrado;
	}

	public void setEncerrado(String encerrado) {
		this.encerrado = encerrado;
	}

	public String getViewnavio() {
		return viewnavio;
	}

	public void setViewnavio(String viewnavio) {
		this.viewnavio = viewnavio;
	}

	public String getViewsituacao() {
		return viewsituacao;
	}

	public void setViewsituacao(String viewsituacao) {
		this.viewsituacao = viewsituacao;
	}

}
