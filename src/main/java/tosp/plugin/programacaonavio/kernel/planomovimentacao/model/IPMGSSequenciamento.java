package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".IPMGSSEQUENCIAMENTO")
@Table(schema = ConstantEmap.SCHEMA)
@SequenceGenerator(name = "default_gen", sequenceName = "ipmgssequenciamento_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
public class IPMGSSequenciamento extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "ipmgranelsolidoid.notnull") // msg criada no banco
    private Long ipmGranelSolidoId;

    private Long operadorModalId;

    @NotNull(message = "peso.notnull") // já havia sido criado no banco
    private Long peso;

    @NotNull(message = "sequencia.notnull") // já havia sido criado no banco
    private Long sequencia;

    private Long fila;

    private double tempo;

    private Double deslocamento;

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

    public double getTempo() {
        return tempo;
    }

    public void setTempo(double tempo) {
        this.tempo = tempo;
    }

    public Long getFila() {
        return fila;
    }

    public void setFila(Long fila) {
        this.fila = fila;
    }

    public Double getDeslocamento() {
        return deslocamento;
    }

    public void setDeslocamento(Double deslocamento) {
        this.deslocamento = deslocamento;
    }

}
