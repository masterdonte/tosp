package tosp.plugin.migracaojanela.kernel.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".MigracaoJanela")
@Table(schema = ConstantEmap.SCHEMA)
public class MigracaoJanela extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "MIGRACAOJANELA_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "transporteMovimentoId.notnull")
    private Long transporteMovimentoId;

    @NotNull(message = "tipoMovimentoId.notnull")
    private Long operacaoJanelaOrigemId;

    @NotNull(message = "tipoMovimentoId.notnull")
    private Long operacaoJanelaDestinoId;

    private String observacao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOperacaoJanelaOrigemId() {
        return operacaoJanelaOrigemId;
    }

    public void setOperacaoJanelaOrigemId(Long operacaoJanelaOrigemId) {
        this.operacaoJanelaOrigemId = operacaoJanelaOrigemId;
    }

    public Long getOperacaoJanelaDestinoId() {
        return operacaoJanelaDestinoId;
    }

    public void setOperacaoJanelaDestinoId(Long operacaoJanelaDestinoId) {
        this.operacaoJanelaDestinoId = operacaoJanelaDestinoId;
    }

    public Long getTransporteMovimentoId() {
        return transporteMovimentoId;
    }

    public void setTransporteMovimentoId(Long transporteMovimentoId) {
        this.transporteMovimentoId = transporteMovimentoId;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

}
