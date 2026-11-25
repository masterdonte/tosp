package tosp.plugin.celulose.kernel.etiquetaviagem.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".EtiquetaViagem")
@Table(schema = ConstantEmap.SCHEMA)
public class EtiquetaViagem extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "etiquetaviagem_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    // Chaves estrangeiras

    @NotNull(message = "tremsportemovimentoid.notnull")
    private Long tremMovimentoId;

    @NotNull(message = "dispositivofisicoid.notnull")
    private Long dispositivoFisicoId;

    @NotNull(message = "fluxoid.notnull")
    private Long fluxoId;

    @NotNull(message = "operacao.notnull")
    private Long operacao;

    @NotNull(message = "fluxoCarga.notnull")
    private Integer fluxoCarga;

    @NotNull(message = "avaria.notnull")
    private Long avaria;

    @NotNull(message = "quantidadeAvaria.notnull")
    private Integer quantidadeAvaria;

    public EtiquetaViagem() {

    }

    public Long getId() {
        return id;
    }

    public Long getTremMovimentoId() {
        return tremMovimentoId;
    }

    public Long getDispositivoFisicoId() {
        return dispositivoFisicoId;
    }

    public Long getFluxoId() {
        return fluxoId;
    }

    public Long getOperacao() {
        return operacao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTremMovimentoId(Long tremMovimentoId) {
        this.tremMovimentoId = tremMovimentoId;
    }

    public void setDispositivoFisicoId(Long dispositivoFisicoId) {
        this.dispositivoFisicoId = dispositivoFisicoId;
    }

    public void setFluxoId(Long fluxoId) {
        this.fluxoId = fluxoId;
    }

    public void setOperacao(Long operacao) {
        this.operacao = operacao;
    }

    public Integer getFluxoCarga() {
        return fluxoCarga;
    }

    public void setFluxoCarga(Integer fluxoCarga) {
        this.fluxoCarga = fluxoCarga;
    }

    public Long getAvaria() {
        return avaria;
    }

    public Integer getQuantidadeAvaria() {
        return quantidadeAvaria;
    }

    public void setAvaria(Long avaria) {
        this.avaria = avaria;
    }

    public void setQuantidadeAvaria(Integer quantidadeAvaria) {
        this.quantidadeAvaria = quantidadeAvaria;
    }

}
