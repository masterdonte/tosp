package tosp.plugin.celulose.kernel.fluxoferrovia.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoESO;

@SuppressWarnings("serial")
public class FluxoFerroviaDTO extends CoEntityDTO{
		
	private String documento;	
	private Long fluxoId;			
	private Long tremMovimentoId;
	private Long transporteId;  // transporteId da locomotiva
	private KDClasseCarga classeCarga;
	private Integer tipoES;
	private Long[] listaTransporte;
	
	private Boolean entrada;

	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public Long getFluxoId() {
		return fluxoId;
	}
	public void setFluxoId(Long fluxoId) {
		this.fluxoId = fluxoId;
	}
	public KDClasseCarga getClasseCarga() {
		return classeCarga;
	}
	public void setClasseCarga(KDClasseCarga classeCarga) {
		this.classeCarga = classeCarga;
	}
	public Integer getTipoES() {
		return tipoES;
	}
	public void setTipoES(Integer tipoES) {
		this.tipoES = tipoES;
	}
	public Long getTremMovimentoId() {
		return tremMovimentoId;
	}
	public void setTremMovimentoId(Long tremMovimentoId) {
		this.tremMovimentoId = tremMovimentoId;
	}
	public Long getTransporteId() {
		return transporteId;
	}
	public void setTransporteId(Long transporteId) {
		this.transporteId = transporteId;
	}
	public Boolean getEntrada() {
		return entrada;
	}
	public Long[] getListaTransporte() {
		return listaTransporte;
	}
	public void setListaTransporte(Long[] listaTransporte) {
		this.listaTransporte = listaTransporte;
	}
	public Boolean isEntrada() {
		return entrada;
	}
	public void setEntrada(Boolean entrada){
		this.entrada = entrada;
		this.tipoES = (this.entrada) ? KDTipoESO.kdEntrada.ordinal() : KDTipoESO.kdSaida.ordinal();
	}

}