package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".TARIFAPEDIDOATRACACAO")
@Table(schema = ConstantEmap.SCHEMA)
public class TarifaPedidoAtracacao extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "tarifapedidoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "tarifaportuariaid.notnull")
    private Long tarifaPortuariaId;

    @NotNull(message = "clienteid.notnull")
    @Column(name = "clienteid")
    private Long clienteTarifaId;
    
    @NotNull(message = "clientefatid.notnull")    
    private Long clienteFaturamentoId;
    
    @NotNull(message = "pedidoatracacaoid.notnull")
    private Long pedidoAtracacaoId;
    
    private Long itemPedidoAtracacaoId;
    
    private String observacao;

    public TarifaPedidoAtracacao() {
    }

    public TarifaPedidoAtracacao(Long tarifaPortuariaId, Long clienteTarifaId, Long pedidoAtracacaoId, Long itemPedidoAtracacaoId) {
		this.tarifaPortuariaId = tarifaPortuariaId;
		this.pedidoAtracacaoId = pedidoAtracacaoId;
		this.itemPedidoAtracacaoId = itemPedidoAtracacaoId;
		this.clienteFaturamentoId = this.clienteTarifaId = clienteTarifaId;
	}

	@Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Long getTarifaPortuariaId() {
        return tarifaPortuariaId;
    }

    public void setTarifaPortuariaId(Long tarifaPortuariaId) {
        this.tarifaPortuariaId = tarifaPortuariaId;
    }

    public Long getClienteTarifaId() {
        return clienteTarifaId;
    }

    public void setClienteTarifaId(Long clienteTarifaId) {
        this.clienteTarifaId = clienteTarifaId;
    }

    public Long getItemPedidoAtracacaoId() {
        return itemPedidoAtracacaoId;
    }

    public void setItemPedidoAtracacaoId(Long itemPedidoAtracacaoId) {
        this.itemPedidoAtracacaoId = itemPedidoAtracacaoId;
    }

	public Long getClienteFaturamentoId() {
		return clienteFaturamentoId;
	}

	public void setClienteFaturamentoId(Long clienteFaturamentoId) {
		this.clienteFaturamentoId = clienteFaturamentoId;
	}

	public Long getPedidoAtracacaoId() {
		return pedidoAtracacaoId;
	}

	public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
		this.pedidoAtracacaoId = pedidoAtracacaoId;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
    
}
