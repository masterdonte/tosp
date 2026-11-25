package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class InfoDocumentalMercadoriaDTO {
	
	private String documental;
	private Long despachanteId;
	private String despachante;
	private String usuarioCreated;
	private String navioViagem;
	private String grupoMercadoria;
	
	public String getDocumental() {
		return documental;
	}
	public void setDocumental(String documental) {
		this.documental = documental;
	}
	public Long getDespachanteId() {
		return despachanteId;
	}
	public void setDespachanteId(BigDecimal despachanteId) {
		this.despachanteId = despachanteId == null ? null : despachanteId.longValue();
	}
	public String getDespachante() {
		return despachante;
	}
	public void setDespachante(String despachante) {
		this.despachante = despachante == null ? "" : despachante ;
	}
	public String getUsuarioCreated() {
		return usuarioCreated;
	}
	public void setUsuarioCreated(String usuarioCreated) {
		this.usuarioCreated = usuarioCreated;
	}
	public String getNavioViagem() {
		return navioViagem;
	}
	public void setNavioViagem(String navioViagem) {
		this.navioViagem = navioViagem;
	}
	public String getGrupoMercadoria() {
		return grupoMercadoria;
	}
	public void setGrupoMercadoria(String grupoMercadoria) {
		this.grupoMercadoria = grupoMercadoria;
	}
			
	public String[] getArray() {		
		return new String[] {this.getDocumental(), this.getDespachante(), this.getUsuarioCreated(), this.getNavioViagem(), this.getGrupoMercadoria()};
	}
}
