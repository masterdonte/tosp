package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ExGrupoTarifa {


	private Long id;		// id da TarifaPedidoAtracação
    private Long tarifaId;  // id da TarifaPortuaria
    private Long pedidoId;
    private Long clienteId;
    private Long itemPedidoId;
    
	public ExGrupoTarifa(Long id, Long tarifaId, Long pedidoId, Long clienteId, Long itemPedidoId) {
		this.id = id; // Não é e nem pode ser utilizado para o calc de diferença nos conjuntos
		this.tarifaId = tarifaId;
		this.pedidoId = pedidoId;
		this.clienteId = clienteId;
		this.itemPedidoId = itemPedidoId;
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}

	public Long getTarifaId() {
		return tarifaId;
	}

	public void setTarifaId(Long tarifaId) {
		this.tarifaId = tarifaId;
	}

	public Long getPedidoId() {
		return pedidoId;
	}

	public void setPedidoId(Long pedidoId) {
		this.pedidoId = pedidoId;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
	
	public Long getItemPedidoId() {
		return itemPedidoId;
	}

	public void setItemPedidoId(Long itemPedidoId) {
		this.itemPedidoId = itemPedidoId;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((clienteId == null) ? 0 : clienteId.hashCode());
		result = prime * result + ((itemPedidoId == null) ? 0 : itemPedidoId.hashCode());
		result = prime * result + ((pedidoId == null) ? 0 : pedidoId.hashCode());
		result = prime * result + ((tarifaId == null) ? 0 : tarifaId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ExGrupoTarifa other = (ExGrupoTarifa) obj;
		if (clienteId == null) {
			if (other.clienteId != null)
				return false;
		} else if (!clienteId.equals(other.clienteId))
			return false;
		if (itemPedidoId == null) {
			if (other.itemPedidoId != null)
				return false;
		} else if (!itemPedidoId.equals(other.itemPedidoId))
			return false;
		if (pedidoId == null) {
			if (other.pedidoId != null)
				return false;
		} else if (!pedidoId.equals(other.pedidoId))
			return false;
		if (tarifaId == null) {
			if (other.tarifaId != null)
				return false;
		} else if (!tarifaId.equals(other.tarifaId))
			return false;
		return true;
	}
	
	public static List<ExGrupoTarifa> getListFromTarifaPedido(Collection<TarifaPedidoAtracacao> collection) {
		List<ExGrupoTarifa> resultado = new ArrayList<ExGrupoTarifa>();
		for(TarifaPedidoAtracacao tpa : collection) {
			resultado.add(new ExGrupoTarifa(tpa.getId(), tpa.getTarifaPortuariaId(), tpa.getPedidoAtracacaoId(), tpa.getClienteTarifaId(), tpa.getItemPedidoAtracacaoId()));
		}
		return resultado;
	}
	
	public static List<Long> getIdsFromList(Collection<ExGrupoTarifa> collection) {
		List<Long> resultado = new ArrayList<Long>();
		for(ExGrupoTarifa tpa : collection) {
			resultado.add(tpa.getId());
		}
		return resultado;
	}
	
}
