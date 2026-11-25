package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class PlanoAtracacaoDTO {
		
	private BigDecimal operacaoId;
	private BigDecimal acordo;
	private BigDecimal planejadas;
	private BigDecimal excludentes;
	
	public BigDecimal getOperacaoId() {
		return operacaoId;
	}
	
	public void setOperacaoId(BigDecimal operacaoId) {
		this.operacaoId = operacaoId;
	}
	
	public BigDecimal getAcordo() {
		return acordo;
	}
	
	public void setAcordo(BigDecimal acordo) {
		this.acordo = acordo;
	}
	
	public BigDecimal getPlanejadas() {
		return planejadas;
	}
	
	public void setPlanejadas(BigDecimal planejadas) {
		this.planejadas = planejadas;
	}
	
	public BigDecimal getExcludentes() {
		return excludentes;
	}
	
	public void setExcludentes(BigDecimal excludentes) {
		this.excludentes = excludentes;
	}

	@Override
	public String toString() {
		return "PlanoAtracacaoDTO [operacaoId=" + operacaoId + ", acordo=" + acordo + ", planejadas=" + planejadas + ", excludentes=" + excludentes + "]";
	}
	
}
