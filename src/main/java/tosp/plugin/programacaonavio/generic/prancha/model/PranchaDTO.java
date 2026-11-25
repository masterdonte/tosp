package tosp.plugin.programacaonavio.generic.prancha.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

public class PranchaDTO extends CoEntityDTO {

    private static final long serialVersionUID = -1727896013999510297L;

    private Long id;
    private Long operadorModalId;
    private Long tipoMovimentoId;
    private Long ncmId;

    private Long prioridade;
    private Double rapido;
    private Double taxa;
    private Double taxaParalelo;

    private String viewoperadorModalId;
    private String viewtipoMovimentoId;
    private String viewncmId;

    public PranchaDTO() {
        super();
    }

    public PranchaDTO(String prCulture) {
        this(new Prancha(), prCulture);
    }

    public PranchaDTO(Prancha prPrancha, String prCulture) {
        super(prPrancha, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOperadorModalId() {
        return operadorModalId;
    }

    public void setOperadorModalId(Long operadorModalId) {
        this.operadorModalId = operadorModalId;
    }

    public Long getNcmId() {
        return ncmId;
    }

    public void setNcmId(Long ncmId) {
        this.ncmId = ncmId;
    }

    public Long getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Long prioridade) {
        this.prioridade = prioridade;
    }

    public Double getRapido() {
        return rapido;
    }

    public void setRapido(Double rapido) {
        this.rapido = rapido;
    }

    public Double getTaxa() {
        return taxa;
    }

    public void setTaxa(Double taxa) {
        this.taxa = taxa;
    }

    public String getViewoperadorModalId() {
        return viewoperadorModalId;
    }

    public void setViewoperadorModalId(String viewoperadorModalId) {
        this.viewoperadorModalId = viewoperadorModalId;
    }

    public String getViewncmId() {
        return viewncmId;
    }

    public void setViewncmId(String viewncmId) {
        this.viewncmId = viewncmId;
    }

    public Long getTipoMovimentoId() {
        return tipoMovimentoId;
    }

    public void setTipoMovimentoId(Long tipoMovimentoId) {
        this.tipoMovimentoId = tipoMovimentoId;
    }

    public String getViewtipoMovimentoId() {
        return viewtipoMovimentoId;
    }

    public void setViewtipoMovimentoId(String viewtipoMovimentoId) {
        this.viewtipoMovimentoId = viewtipoMovimentoId;
    }

    public Double getTaxaParalelo() {
        return taxaParalelo;
    }

    public void setTaxaParalelo(Double taxaParalelo) {
        this.taxaParalelo = taxaParalelo;
    }

}
