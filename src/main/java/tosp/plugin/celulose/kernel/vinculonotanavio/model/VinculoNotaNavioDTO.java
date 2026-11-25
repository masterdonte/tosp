package tosp.plugin.celulose.kernel.vinculonotanavio.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class VinculoNotaNavioDTO extends CoEntityDTO {
	
	private Long id;
	private Long navioMovimentoId;
	private Long transporteMovimentoId;
	private Long notaFiscalId;
	private String viewnavioMovimentoId;
	private String viewtransporteMovimentoId;
	private String nroNotaFiscal;
	private String ocorrencia;
	
	public VinculoNotaNavioDTO() {
        super();
    }

    public VinculoNotaNavioDTO(String prCulture) {
        this(new VinculoNotaNavio(), prCulture);
    }

    public VinculoNotaNavioDTO(VinculoNotaNavio prVinculoNotaNavio, String prCulture) {
        super(prVinculoNotaNavio, prCulture);
    }
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	public Long getNavioMovimentoId() {
		return navioMovimentoId;
	}

	public void setNavioMovimentoId(Long navioMovimentoId) {
		this.navioMovimentoId = navioMovimentoId;
	}

	public Long getTransporteMovimentoId() {
		return transporteMovimentoId;
	}

	public void setTransporteMovimentoId(Long transporteMovimentoId) {
		this.transporteMovimentoId = transporteMovimentoId;
	}

	public Long getNotaFiscalId() {
		return notaFiscalId;
	}

	public void setNotaFiscalId(Long notaFiscalId) {
		this.notaFiscalId = notaFiscalId;
	}

	public String getNroNotaFiscal() {
		return nroNotaFiscal;
	}

	public void setNroNotaFiscal(String nroNotaFiscal) {
		this.nroNotaFiscal = nroNotaFiscal;
	}

	public String getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(String ocorrencia) {
		this.ocorrencia = ocorrencia;
	}

	public String getViewnavioMovimentoId() {
		return viewnavioMovimentoId;
	}

	public void setViewnavioMovimentoId(String viewnavioMovimentoId) {
		this.viewnavioMovimentoId = viewnavioMovimentoId;
	}

	public String getViewtransporteMovimentoId() {
		return viewtransporteMovimentoId;
	}

	public void setViewtransporteMovimentoId(String viewtransporteMovimentoId) {
		this.viewtransporteMovimentoId = viewtransporteMovimentoId;
	}

}
