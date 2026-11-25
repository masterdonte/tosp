package tosp.plugin.hardware.kernel.fluxocargageral.model;

import java.util.Arrays;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTurno;

@SuppressWarnings("serial")
public class NotaFluxoCargaGeralDTO extends CoEntityDTO {

    private Long id;
    private Long fluxoCargaGeralId;
    private Long notaFiscalId;       
    private Long operacaoJanelaId;
    private Long transporteId;   
    private Long dispositivoId;    
    private KDTurno turno;
    
    private Long composicaoId;
    private String viewturno;
    private String viewnotaFiscalId;
    private String viewdispositivoId;
    private String viewtransporteId;
    private String viewfluxoId;
    private String viewoperacaoJanelaId;
    private String ocorrencia;
    
    private Long fluxoId;
    private Integer fila;
    
    private Long[] listaNotasIds;
    
    public NotaFluxoCargaGeralDTO() {
        super();
    }

    public NotaFluxoCargaGeralDTO(String prCulture) {
        this(new NotaFluxoCargaGeral(), prCulture);
    }

    public NotaFluxoCargaGeralDTO(NotaFluxoCargaGeral prFluxoCargaGeral, String prCulture) {
        super(prFluxoCargaGeral, prCulture);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getFluxoCargaGeralId() {
		return fluxoCargaGeralId;
	}

	public void setFluxoCargaGeralId(Long fluxoCargaGeralId) {
		this.fluxoCargaGeralId = fluxoCargaGeralId;
	}

	public Long getNotaFiscalId() {
		return notaFiscalId;
	}

	public void setNotaFiscalId(Long notaFiscalId) {
		this.notaFiscalId = notaFiscalId;
	}

	public Long getOperacaoJanelaId() {
		return operacaoJanelaId;
	}

	public void setOperacaoJanelaId(Long operacaoJanelaId) {
		this.operacaoJanelaId = operacaoJanelaId;
	}

	public Long getTransporteId() {
		return transporteId;
	}

	public void setTransporteId(Long transporteId) {
		this.transporteId = transporteId;
	}

	public Long getDispositivoId() {
		return dispositivoId;
	}

	public void setDispositivoId(Long dispositivoId) {
		this.dispositivoId = dispositivoId;
	}

	public KDTurno getTurno() {
		return turno;
	}

	public void setTurno(KDTurno turno) {
		this.turno = turno;
	}

	public Long getComposicaoId() {
		return composicaoId;
	}

	public void setComposicaoId(Long composicaoId) {
		this.composicaoId = composicaoId;
	}

	public String getViewturno() {
		return viewturno;
	}

	public void setViewturno(String viewturno) {
		this.viewturno = viewturno;
	}

	public String getViewdispositivoId() {
		return viewdispositivoId;
	}

	public void setViewdispositivoId(String viewdispositivoId) {
		this.viewdispositivoId = viewdispositivoId;
	}

	public String getViewtransporteId() {
		return viewtransporteId;
	}

	public void setViewtransporteId(String viewtransporteId) {
		this.viewtransporteId = viewtransporteId;
	}

	public String getViewfluxoId() {
		return viewfluxoId;
	}

	public void setViewfluxoId(String viewfluxoId) {
		this.viewfluxoId = viewfluxoId;
	}

	public String getViewoperacaoJanelaId() {
		return viewoperacaoJanelaId;
	}

	public void setViewoperacaoJanelaId(String viewoperacaoJanelaId) {
		this.viewoperacaoJanelaId = viewoperacaoJanelaId;
	}

	public String getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(String ocorrencia) {
		this.ocorrencia = ocorrencia;
	}

	public String getViewnotaFiscalId() {
		return viewnotaFiscalId;
	}

	public void setViewnotaFiscalId(String viewnotaFiscalId) {
		this.viewnotaFiscalId = viewnotaFiscalId;
	}

	public Long getFluxoId() {
		return fluxoId;
	}

	public void setFluxoId(Long fluxoId) {
		this.fluxoId = fluxoId;
	}

	public Integer getFila() {
		return fila;
	}

	public void setFila(Integer fila) {
		this.fila = fila;
	}

	public Long[] getListaNotasIds() {
		return listaNotasIds;
	}

	public void setListaNotasIds(Long[] listaNotasIds) {
		this.listaNotasIds = listaNotasIds;
	}
	
	@Override
	public String toString() {
		return "NotaFluxoCargaGeralDTO [id=" + id + ", fluxoCargaGeralId=" + fluxoCargaGeralId + ", notaFiscalId="
				+ notaFiscalId + ", operacaoJanelaId=" + operacaoJanelaId + ", transporteId=" + transporteId
				+ ", dispositivoId=" + dispositivoId + ", turno=" + turno + ", viewturno=" + viewturno
				+ ", viewnotaFiscalId=" + viewnotaFiscalId + ", viewdispositivoId=" + viewdispositivoId
				+ ", viewtransporteId=" + viewtransporteId + ", viewfluxoId=" + viewfluxoId + ", viewoperacaoJanelaId="
				+ viewoperacaoJanelaId + ", listaNotasIds=" + Arrays.toString(listaNotasIds) + "]";
	}

}