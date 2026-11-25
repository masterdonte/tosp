package tosp.plugin.programacaonavio.kernel.lineup.model;

import java.util.Date;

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


@Entity
@Table(schema = ConstantEmap.SCHEMA)
@SuppressWarnings("serial")
public class LineUpTemporary extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "lineuptemporary_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "default_gen")
    private Long id;

    @NotNull(message = "acumulado.notnull")
    private Double acumulado;
    @NotNull(message = "calado.notnull")
    private Double calado;
    @NotNull(message = "fluxoGrupoId.notnull")
    private Long fluxoGrupoId;
    @NotNull(message = "pedidoAtracacaoId.notnull")
    private Long pedidoAtracacaoId;

    private Integer prioridade;
    private Date referencia;
    private Integer dataManual;
    private Integer sequencia;
    private Integer liberado;

    @NotNull(message = "situacao.notnull")
    private Integer situacao;
    @NotNull(message = "tempo.notnull")
    private Double tempo;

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

    public Date getReferencia() {
        return referencia;
    }

    public void setReferencia(Date referencia) {
        this.referencia = referencia;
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

    public Double getTempo() {
        return tempo;
    }

    public void setTempo(Double tempo) {
        this.tempo = tempo;
    }

    public Long getFluxoGrupoId() {
        return fluxoGrupoId;
    }

    public void setFluxoGrupoId(Long fluxoGrupoId) {
        this.fluxoGrupoId = fluxoGrupoId;
    }

    public Integer getLiberado() {
        return liberado;
    }

    public void setLiberado(Integer liberado) {
        this.liberado = liberado;
    }

    public Integer getDataManual() {
        return dataManual;
    }

    public void setDataManual(Integer dataManual) {
        this.dataManual = dataManual;
    }

}
