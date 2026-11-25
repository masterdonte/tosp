package tosp.plugin.programacaonavio.kernel.lineup.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

public class LineUpTemporaryDTO extends CoEntityDTO {

	private static final long serialVersionUID = 3813511507120255580L;
	
	private Long id;
    private Double acumulado;
    private Double calado;
    private Double fluxoGrupoId;
    private Long pedidoAtracacaoId;
    private Integer prioridade;
    private String referencia;
    private Integer sequencia;
    private Integer situacao;
    private String tempo;
    private Integer liberado;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAcumulado() {
        return acumulado;
    }

    public void setAcumulado(Double acumulado) {
        this.acumulado = acumulado;
    }

    public Double getCalado() {
        return calado;
    }

    public void setCalado(Double calado) {
        this.calado = calado;
    }

    public Double getFluxoGrupoId() {
        return fluxoGrupoId;
    }

    public void setFluxoGrupoId(Double fluxoGrupoId) {
        this.fluxoGrupoId = fluxoGrupoId;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Integer getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Integer prioridade) {
        this.prioridade = prioridade;
    }

    public Integer getSequencia() {
        return sequencia;
    }

    public void setSequencia(Integer sequencia) {
        this.sequencia = sequencia;
    }

    public Integer getSituacao() {
        return situacao;
    }

    public void setSituacao(Integer situacao) {
        this.situacao = situacao;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getTempo() {
        return tempo;
    }

    public void setTempo(String tempo) {
        this.tempo = tempo;
    }

    public Integer getLiberado() {
        return liberado;
    }

    public void setLiberado(Integer liberado) {
        this.liberado = liberado;
    }

}
