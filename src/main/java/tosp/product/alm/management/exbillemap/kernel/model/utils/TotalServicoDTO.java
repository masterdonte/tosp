package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class TotalServicoDTO {
	
	private Long servicoId;
	private BigDecimal total;
		
	public Long getServicoId() {
		return servicoId;
	}

	public void setServicoId(BigDecimal servicoId) {
		this.servicoId = servicoId.longValue();
	}

	public BigDecimal getTotal() {
		return total;
	}
	
	public void setTotal(BigDecimal total) {
		this.total = total;
	}	
	
}
