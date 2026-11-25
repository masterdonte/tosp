package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class ClientesBillDTO {
	
	private Long clienteId;
	private Long clienteFinId;
	private String clienteFinIdoo;
	private String clienteFinNome;
	
	public Long getClienteId() {
		return clienteId;
	}
	
	public void setClienteId(BigDecimal clienteId) {
		this.clienteId = clienteId.longValue();
	}
	
	public Long getClienteFinId() {
		return clienteFinId;
	}
	
	public void setClienteFinId(BigDecimal clienteFinId) {
		this.clienteFinId = clienteFinId.longValue();
	}
	
	public String getClienteFinIdoo() {
		return clienteFinIdoo;
	}
	
	public void setClienteFinIdoo(String clienteFinIdoo) {
		this.clienteFinIdoo = clienteFinIdoo;
	}
	
	public String getClienteFinNome() {
		return clienteFinNome;
	}
	
	public void setClienteFinNome(String clienteFinNome) {
		this.clienteFinNome = clienteFinNome;
	}
	
}