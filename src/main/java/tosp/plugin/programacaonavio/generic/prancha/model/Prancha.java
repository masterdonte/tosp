package tosp.plugin.programacaonavio.generic.prancha.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".Prancha")
@Table(schema = ConstantEmap.SCHEMA)
public class Prancha extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "PRANCHA_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    private Long operadorModalId;
    private Long ncmId;
    @NotNull(message = "tipoMovimentoId.notnull")
    private Long tipoMovimentoId;

    private Long prioridade;
    private Double rapido;

    @NotNull(message = "taxa.notnull")
    private Double taxa;

    private Double taxaParalelo;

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

    public Double getTaxaParalelo() {
        return taxaParalelo;
    }

    public void setTaxaParalelo(Double taxaParalelo) {
        this.taxaParalelo = taxaParalelo;
    }

    public Long getTipoMovimentoId() {
        return tipoMovimentoId;
    }

    public void setTipoMovimentoId(Long tipoMovimentoId) {
        this.tipoMovimentoId = tipoMovimentoId;
    }

}
