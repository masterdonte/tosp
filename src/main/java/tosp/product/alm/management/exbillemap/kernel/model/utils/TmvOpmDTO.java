package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class TmvOpmDTO {
	
	private Long tmvId;
	private Long opmId;
	
	public Long getTmvId() {
		return tmvId;
	}
	
	public Long getOpmId() {
		return opmId;
	}

	public void setOpmId(BigDecimal bdOpmId) {
		this.opmId = bdOpmId.longValue();
	}
	
	public void setTmvId(BigDecimal bdTmvId) {
		this.tmvId = bdTmvId.longValue();
	}

	@Override
	public String toString() {
		return "TmvOpmDTO [tmvId=" + tmvId + ", opmId=" + opmId + "]";
	}

}
