package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class IPMGSSequenciamentoDTO extends CoEntityDTO {

    private Long id;
    private Long ipmGranelSolidoId;
    private Long operadorModalId;

    private Long peso;
    private Long sequencia;
    private Long fila;
    private String viewoperadorModalId;

    private Long pedidoAtracacaoId;

    private double tempo;
    private Double deslocamento;

    public IPMGSSequenciamentoDTO() {
        super();
    }

    public IPMGSSequenciamentoDTO(String prCulture) {
        this(new IPMGSSequenciamento(), prCulture);
    }

    public IPMGSSequenciamentoDTO(IPMGSSequenciamento prIPMGSSequenciamento, String prCulture) {
        super(prIPMGSSequenciamento, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIpmGranelSolidoId() {
        return ipmGranelSolidoId;
    }

    public void setIpmGranelSolidoId(Long ipmGranelSolidoId) {
        this.ipmGranelSolidoId = ipmGranelSolidoId;
    }

    public Long getOperadorModalId() {
        return operadorModalId;
    }

    public void setOperadorModalId(Long operadorModalId) {
        this.operadorModalId = operadorModalId;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public Long getSequencia() {
        return sequencia;
    }

    public void setSequencia(Long sequencia) {
        this.sequencia = sequencia;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Long getFila() {
        return fila;
    }

    public void setFila(Long fila) {
        this.fila = fila;
    }

    public double getTempo() {
        return tempo;
    }

    public void setTempo(double tempo) {
        this.tempo = tempo;
    }

    public Double getDeslocamento() {
        return deslocamento;
    }

    public void setDeslocamento(Double deslocamento) {
        this.deslocamento = deslocamento;
    }

	public String getViewoperadorModalId() {
		return viewoperadorModalId;
	}

	public void setViewoperadorModalId(String viewoperadorModalId) {
		this.viewoperadorModalId = viewoperadorModalId;
	}

}
