package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".HistoricoPedidoAtracacao")
@Table(schema = ConstantEmap.SCHEMA)
public class HistoricoPedidoAtracacao extends CoEntity {

    public enum KDField {ETA, CALADOIN, CALADOOUT};

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "bloqueiopedidoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "ocorrencia.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ocorrencia;

    @NotNull(message = "tipo.notnull")
    @Enumerated(EnumType.STRING)
    private KDField tipo;

    @NotNull(message = "valor.notnull")
    @Size(min = 1, max = 256, message = "HistoricoPedidoAtracacaoValor.size")
    private String valor;

    @NotNull(message = "pedidoatracacaoid.notnull")
    private Long pedidoAtracacaoId;
    
    @NotNull(message = "usuarioId.notnull")
    private Long usuarioId;
    
    public HistoricoPedidoAtracacao() {
	}
    
    public HistoricoPedidoAtracacao(Date occur, KDField tipo, String valor, Long pedidoId, Long usuarioId) {
		this.ocorrencia = occur;
		this.tipo = tipo;
		this.valor = valor;
		this.pedidoAtracacaoId = pedidoId;
		this.usuarioId = usuarioId;
	}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getOcorrencia() {
        return ocorrencia;
    }

    public void setOcorrencia(Date ocorrencia) {
        this.ocorrencia = ocorrencia;
    }

    public KDField getTipo() {
        return tipo;
    }

    public void setTipo(KDField tipo) {
        this.tipo = tipo;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

}
