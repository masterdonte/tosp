package tosp.plugin.comun.generic.autorizacaoemap.model;

import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoDTO;

@SuppressWarnings("serial")
public class AutorizacaoEmapDTO extends AutorizacaoDTO {	
	private Long clienteId;

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
	
}