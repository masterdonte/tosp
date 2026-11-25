package tosp.plugin.hardware.kernel.flowmeter.snapshot;

import java.io.Serializable;

import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnalise;

public class ExFluxoAnaliseDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long id;
    private Integer tipo;
    private Integer tipoEs;
    private Long agendamentoId;
    private Long carrierId;
    private Long fluxoMercadoriaId;
    private Integer modal;
    private Long fluxoEsId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public int getTipoEs() {
        return tipoEs;
    }

    public void setTipoEs(int tipoEs) {
        this.tipoEs = tipoEs;
    }

    public Long getAgendamentoId() {
        return agendamentoId;
    }

    public void setAgendamentoId(Long agendamentoId) {
        this.agendamentoId = agendamentoId;
    }

    public Long getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(Long carrierId) {
        this.carrierId = carrierId;
    }

    public Long getFluxoMercadoriaId() {
        return fluxoMercadoriaId;
    }

    public void setFluxoMercadoriaId(Long fluxoMercadoriaId) {
        this.fluxoMercadoriaId = fluxoMercadoriaId;
    }

    public int getModal() {
        return modal;
    }

    public void setModal(int modal) {
        this.modal = modal;
    }

    public Long getFluxoEsId() {
        return fluxoEsId;
    }

    public void setFluxoEsId(Long fluxoEsId) {
        this.fluxoEsId = fluxoEsId;
    }
    
    public static ExFluxoAnaliseDTO fluxoAnaliseToDTO(FluxoAnalise fan) {
		ExFluxoAnaliseDTO dto = new ExFluxoAnaliseDTO();
		dto.setId(fan.getId());
		dto.setAgendamentoId(fan.getAgendamentoId());
		dto.setCarrierId(fan.getCarrierId());
		dto.setFluxoEsId(fan.getFluxoESId());
		dto.setFluxoMercadoriaId(fan.getFluxoMercadoriaId());
		dto.setModal(fan.getModal().ordinal());
		dto.setTipo(fan.getTipo().ordinal());
		dto.setTipoEs(fan.getTipoES().ordinal());
		return dto;
	}
}