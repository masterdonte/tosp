package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class TotalClienteDTO {
	
	private Long clienteId;
	private BigDecimal total;
		
	public Long getClienteId() {
		return clienteId;
	}
	
	public void setClienteId(BigDecimal clienteId) {
		this.clienteId = clienteId.longValue();
	}
	
	public BigDecimal getTotal() {
		return total;
	}
	
	public void setTotal(BigDecimal total) {
		this.total = total;
	}	
	
}
