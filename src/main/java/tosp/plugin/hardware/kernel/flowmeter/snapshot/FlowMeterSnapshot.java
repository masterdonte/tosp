package tosp.plugin.hardware.kernel.flowmeter.snapshot;

import java.io.Serializable;
import java.util.List;

import tosp.product.alm.nucleus.kernel.fluxoagregado.model.ItemFluxoAgregado;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnalise;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoes.model.FluxoES;

public class FlowMeterSnapshot implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long flowMeterId;

    private ExFluxoAnaliseDTO fluxoAnaliseEnt;
    private ExFluxoAnaliseDTO fluxoAnaliseSai;

    private ExFluxoEsDTO fluxoEsEnt;
    private ExFluxoEsDTO fluxoEsSai;

    private ExFluxoMercadoriaDTO fluxoMercadoriaEnt;
    private ExFluxoMercadoriaDTO fluxoMercadoriaSai;

    private ExItemFluxoAgregadoDTO itemFluxoAgregadoEnt;
    private ExItemFluxoAgregadoDTO itemFluxoAgregadoSai;

    public FlowMeterSnapshot() {
	}
    
    public FlowMeterSnapshot(Long flowMeterId) {
		this.flowMeterId = flowMeterId;
	}

	public Long getFlowMeterId() {
        return flowMeterId;
    }

    public void setFlowMeterId(Long flowMeterId) {
        this.flowMeterId = flowMeterId;
    }

	public ExFluxoAnaliseDTO getFluxoAnaliseEnt() {
		return fluxoAnaliseEnt;
	}

	public void setFluxoAnaliseEnt(ExFluxoAnaliseDTO fluxoAnaliseEnt) {
		this.fluxoAnaliseEnt = fluxoAnaliseEnt;
	}

	public ExFluxoAnaliseDTO getFluxoAnaliseSai() {
		return fluxoAnaliseSai;
	}

	public void setFluxoAnaliseSai(ExFluxoAnaliseDTO fluxoAnaliseSai) {
		this.fluxoAnaliseSai = fluxoAnaliseSai;
	}

	public ExFluxoEsDTO getFluxoEsEnt() {
		return fluxoEsEnt;
	}

	public void setFluxoEsEnt(ExFluxoEsDTO fluxoEsEnt) {
		this.fluxoEsEnt = fluxoEsEnt;
	}

	public ExFluxoEsDTO getFluxoEsSai() {
		return fluxoEsSai;
	}

	public void setFluxoEsSai(ExFluxoEsDTO fluxoEsSai) {
		this.fluxoEsSai = fluxoEsSai;
	}

	public ExFluxoMercadoriaDTO getFluxoMercadoriaEnt() {
		return fluxoMercadoriaEnt;
	}

	public void setFluxoMercadoriaEnt(ExFluxoMercadoriaDTO fluxoMercadoriaEnt) {
		this.fluxoMercadoriaEnt = fluxoMercadoriaEnt;
	}

	public ExFluxoMercadoriaDTO getFluxoMercadoriaSai() {
		return fluxoMercadoriaSai;
	}

	public void setFluxoMercadoriaSai(ExFluxoMercadoriaDTO fluxoMercadoriaSai) {
		this.fluxoMercadoriaSai = fluxoMercadoriaSai;
	}

	public ExItemFluxoAgregadoDTO getItemFluxoAgregadoEnt() {
		return itemFluxoAgregadoEnt;
	}

	public void setItemFluxoAgregadoEnt(ExItemFluxoAgregadoDTO itemFluxoAgregadoEnt) {
		this.itemFluxoAgregadoEnt = itemFluxoAgregadoEnt;
	}

	public ExItemFluxoAgregadoDTO getItemFluxoAgregadoSai() {
		return itemFluxoAgregadoSai;
	}

	public void setItemFluxoAgregadoSai(ExItemFluxoAgregadoDTO itemFluxoAgregadoSai) {
		this.itemFluxoAgregadoSai = itemFluxoAgregadoSai;
	}

	public void setFluxoAnaliseEnt(FluxoAnalise fan) {
		this.fluxoAnaliseEnt = ExFluxoAnaliseDTO.fluxoAnaliseToDTO(fan);
	}

	public void setFluxoAnaliseSai(FluxoAnalise fan) {
		this.fluxoAnaliseSai = ExFluxoAnaliseDTO.fluxoAnaliseToDTO(fan);
	}

	public void setFluxoEsEnt(FluxoES fes) {
		this.fluxoEsEnt = ExFluxoEsDTO.fluxoEsToDTO(fes);
	}
	
	public void setFluxoEsSai(FluxoES fes) {
		this.fluxoEsSai = ExFluxoEsDTO.fluxoEsToDTO(fes);
	}

	public void setFluxoMercadoriaEnt(FluxoMercadoria fme, List<Long> documentais) {
		this.fluxoMercadoriaEnt = ExFluxoMercadoriaDTO.fluxoMercadoriaToDTO(fme, documentais);
	}

	public void setFluxoMercadoriaSai(FluxoMercadoria fme, List<Long> documentais) {
		this.fluxoMercadoriaSai = ExFluxoMercadoriaDTO.fluxoMercadoriaToDTO(fme, documentais);
	}

	public void setItemFluxoAgregadoEnt(ItemFluxoAgregado ifa) {
		this.itemFluxoAgregadoEnt = ExItemFluxoAgregadoDTO.itemFluxoAgregadoToDTO(ifa);
	}

	public void setItemFluxoAgregadoSai(ItemFluxoAgregado ifa) {
		this.itemFluxoAgregadoSai = ExItemFluxoAgregadoDTO.itemFluxoAgregadoToDTO(ifa);
	}

}