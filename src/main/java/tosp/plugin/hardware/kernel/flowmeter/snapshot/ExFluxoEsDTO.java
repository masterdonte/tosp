package tosp.plugin.hardware.kernel.flowmeter.snapshot;

import java.io.Serializable;

import tosp.product.alm.nucleus.segregated.fluxoes.fluxoes.model.FluxoES;

public class ExFluxoEsDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	private Long id;
    private Integer modal;
    private Integer tipoEs;
    private Integer qtd;
    private Long transporteMovimentoIdMod;
    private Long transporteMovimentoIdTra;
    private Long fluxoId;
    private Long mercadoriaId;
    private Long dispositivoFisicoId;
    private Long operacaoJanelaId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getModal() {
        return modal;
    }

    public void setModal(int modal) {
        this.modal = modal;
    }

    public int getTipoEs() {
        return tipoEs;
    }

    public void setTipoEs(int tipoEs) {
        this.tipoEs = tipoEs;
    }

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public Long getTransporteMovimentoIdMod() {
        return transporteMovimentoIdMod;
    }

    public void setTransporteMovimentoIdMod(Long transporteMovimentoIdMod) {
        this.transporteMovimentoIdMod = transporteMovimentoIdMod;
    }

    public Long getTransporteMovimentoIdTra() {
        return transporteMovimentoIdTra;
    }

    public void setTransporteMovimentoIdTra(Long transporteMovimentoIdTra) {
        this.transporteMovimentoIdTra = transporteMovimentoIdTra;
    }

    public Long getFluxoId() {
        return fluxoId;
    }

    public void setFluxoId(Long fluxoId) {
        this.fluxoId = fluxoId;
    }

    public Long getMercadoriaId() {
        return mercadoriaId;
    }

    public void setMercadoriaId(Long mercadoriaId) {
        this.mercadoriaId = mercadoriaId;
    }

    public Long getDispositivoFisicoId() {
        return dispositivoFisicoId;
    }

    public void setDispositivoFisicoId(Long dispositivoFisicoId) {
        this.dispositivoFisicoId = dispositivoFisicoId;
    }

    public Long getOperacaoJanelaId() {
        return operacaoJanelaId;
    }

    public void setOperacaoJanelaId(Long operacaoJanelaId) {
        this.operacaoJanelaId = operacaoJanelaId;
    }

	public static ExFluxoEsDTO fluxoEsToDTO(FluxoES fes) {
		ExFluxoEsDTO dto = new ExFluxoEsDTO();
		dto.setId(fes.getId());
		dto.setModal(fes.getModal().ordinal());
		dto.setTipoEs(fes.getTipoES().ordinal());
		dto.setQtd(fes.getQtd());
		dto.setTransporteMovimentoIdMod(fes.getTransporteMovimentoIdMod());
		dto.setTransporteMovimentoIdTra(fes.getTransporteMovimentoIdTra());
		dto.setFluxoId(fes.getFluxoId());
		dto.setMercadoriaId(fes.getMercadoriaId());
		dto.setDispositivoFisicoId(fes.getDispositivoFisicoId());
		dto.setOperacaoJanelaId(fes.getOperacaoJanelaId());
		return dto;
	}
}