package tosp.plugin.hardware.kernel.flowmeter.snapshot;

import java.io.Serializable;

import tosp.product.alm.nucleus.kernel.fluxoagregado.model.ItemFluxoAgregado;

public class ExItemFluxoAgregadoDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long id;
    private Integer plr;
    private Integer qtd;
    private Long fluxoAgregadoId;
    private Long fluxoAgregadoMercadoriaId;
    private Long mercadoriaId;
    private Long dispositivoFisicoId;
    private Long transporteMovimentoId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getPlr() {
        return plr;
    }

    public void setPlr(Integer plr) {
        this.plr = plr;
    }

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public Long getFluxoAgregadoId() {
        return fluxoAgregadoId;
    }

    public void setFluxoAgregadoId(Long fluxoAgregadoId) {
        this.fluxoAgregadoId = fluxoAgregadoId;
    }

    public Long getMercadoriaId() {
        return mercadoriaId;
    }

    public void setMercadoriaId(Long mercadoriaId) {
        this.mercadoriaId = mercadoriaId;
    }

    public Long getFluxoAgregadoMercadoriaId() {
        return fluxoAgregadoMercadoriaId;
    }

    public void setFluxoAgregadoMercadoriaId(Long fluxoAgregadoMercadoriaId) {
        this.fluxoAgregadoMercadoriaId = fluxoAgregadoMercadoriaId;
    }

    public Long getDispositivoFisicoId() {
        return dispositivoFisicoId;
    }

    public void setDispositivoFisicoId(Long dispositivoFisicoId) {
        this.dispositivoFisicoId = dispositivoFisicoId;
    }

    public Long getTransporteMovimentoId() {
        return transporteMovimentoId;
    }

    public void setTransporteMovimentoId(Long transporteMovimentoId) {
        this.transporteMovimentoId = transporteMovimentoId;
    }

	public static ExItemFluxoAgregadoDTO itemFluxoAgregadoToDTO(ItemFluxoAgregado ifa) {
		ExItemFluxoAgregadoDTO dto = new ExItemFluxoAgregadoDTO();
		dto.setId(ifa.getId());
		dto.setQtd(ifa.getQtd());
		dto.setPlr(ifa.getPlr().intValue());
		dto.setFluxoAgregadoId(ifa.getFluxoAgregadoId());
		dto.setFluxoAgregadoMercadoriaId(ifa.getFluxoAgregadoMercadoriaId());
		dto.setMercadoriaId(ifa.getMercadoriaId());
		dto.setDispositivoFisicoId(ifa.getDispositivoFisicoId());
		dto.setTransporteMovimentoId(ifa.getTransporteMovimentoId());
		return dto;
	}
}