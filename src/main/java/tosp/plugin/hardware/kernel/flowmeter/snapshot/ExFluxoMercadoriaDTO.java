package tosp.plugin.hardware.kernel.flowmeter.snapshot;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;

public class ExFluxoMercadoriaDTO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long id;
    private Integer qtd;
    private Date realizado;
    private Integer tipoEs;
    private Long transporteMovimentoId;
    private Long mercadoriaId;
    private Integer modal;
    private Long dispositivoFisicoId;
    private Long fluxoId;
    private Long liberacaoEsId;
    private Long itemFluxoAgregadoId;
    private List<Long> documentais;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public Date getRealizado() {
        return realizado;
    }

    public void setRealizado(Date realizado) {
        this.realizado = realizado;
    }

    public int getTipoEs() {
        return tipoEs;
    }

    public void setTipoEs(int tipoEs) {
        this.tipoEs = tipoEs;
    }

    public Long getTransporteMovimentoId() {
        return transporteMovimentoId;
    }

    public void setTransporteMovimentoId(Long transporteMovimentoId) {
        this.transporteMovimentoId = transporteMovimentoId;
    }

    public Long getMercadoriaId() {
        return mercadoriaId;
    }

    public void setMercadoriaId(Long mercadoriaId) {
        this.mercadoriaId = mercadoriaId;
    }

    public int getModal() {
        return modal;
    }

    public void setModal(int modal) {
        this.modal = modal;
    }

    public Long getDispositivoFisicoId() {
        return dispositivoFisicoId;
    }

    public void setDispositivoFisicoId(Long dispositivoFisicoId) {
        this.dispositivoFisicoId = dispositivoFisicoId;
    }

    public Long getFluxoId() {
        return fluxoId;
    }

    public void setFluxoId(Long fluxoId) {
        this.fluxoId = fluxoId;
    }

    public Long getLiberacaoEsId() {
        return liberacaoEsId;
    }

    public void setLiberacaoEsId(Long liberacaoEsId) {
        this.liberacaoEsId = liberacaoEsId;
    }

    public Long getItemFluxoAgregadoId() {
        return itemFluxoAgregadoId;
    }

    public void setItemFluxoAgregadoId(Long itemFluxoAgregadoId) {
        this.itemFluxoAgregadoId = itemFluxoAgregadoId;
    }

    public List<Long> getDocumentais() {
        return documentais;
    }

    public void setDocumentais(List<Long> documentais) {
        this.documentais = documentais;
    }

	public static ExFluxoMercadoriaDTO fluxoMercadoriaToDTO(FluxoMercadoria fme, List<Long> documentais) {
		ExFluxoMercadoriaDTO dto = new ExFluxoMercadoriaDTO();
		dto.setId(fme.getId());
		dto.setQtd(fme.getQtd());
		dto.setRealizado(fme.getRealizado());
		dto.setTipoEs(fme.getTipoES().ordinal());
		dto.setTransporteMovimentoId(fme.getTransporteMovimentoId());
		dto.setMercadoriaId(fme.getMercadoriaId());
		dto.setModal(fme.getModal().ordinal());
		dto.setDispositivoFisicoId(fme.getDispositivoFisicoId());
		dto.setFluxoId(fme.getFluxoId());
		dto.setLiberacaoEsId(fme.getLiberacaoESId());
		dto.setItemFluxoAgregadoId(fme.getItemFluxoAgregadoId());
		dto.setDocumentais(documentais);
		return dto;
	}
}