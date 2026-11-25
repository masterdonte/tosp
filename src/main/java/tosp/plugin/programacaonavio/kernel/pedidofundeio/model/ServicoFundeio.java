package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ServicoFundeio")
@Table(schema = ConstantEmap.SCHEMA)
public class ServicoFundeio extends CoEntity {

    public enum KDTipo {
        kdAbastecimento, kdManutencao, kdEmbarque, kdDesembarque, kdOutros
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "servicofundeio_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "tipo.notnull")
    private KDTipo tipo;

    @NotNull(message = "inicio.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date inicio;

    @NotNull(message = "fim.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fim;

    @NotNull(message = "descricao.notnull")
    private String descricao;

    // Chaves estrangeiras

    @NotNull(message = "pedidofundeio.notnull")
    private Long pedidoFundeioId;

    public ServicoFundeio() {

    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Date getInicio() {
        return inicio;
    }

    public Date getFim() {
        return fim;
    }

    public String getDescricao() {
        return descricao;
    }

    public Long getPedidoFundeioId() {
        return pedidoFundeioId;
    }

    public void setInicio(Date inicio) {
        this.inicio = inicio;
    }

    public void setFim(Date fim) {
        this.fim = fim;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPedidoFundeioId(Long pedidoFundeioId) {
        this.pedidoFundeioId = pedidoFundeioId;
    }

    public KDTipo getTipo() {
        return tipo;
    }

    public void setTipo(KDTipo tipo) {
        this.tipo = tipo;
    }

}
