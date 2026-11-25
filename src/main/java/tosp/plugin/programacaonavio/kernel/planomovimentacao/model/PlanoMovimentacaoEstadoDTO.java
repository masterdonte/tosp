package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.util.Date;

import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class PlanoMovimentacaoEstadoDTO extends CoEntityDTO {
	
	/*OK */
	private Long id;
	private Long usuarioId; 
	private KDEstado estadoA;
	private KDEstado estadoN;
	private String motivo;
	private Date ocorrencia;
	
	
	 public PlanoMovimentacaoEstadoDTO() {
		 super();
	 }

	 public PlanoMovimentacaoEstadoDTO(String prCulture) {
		 this(new PlanoMovimentacaoEstado(), prCulture);
	 }

	 public PlanoMovimentacaoEstadoDTO(PlanoMovimentacaoEstado prPlanoMovimentacaoEstado, String prCulture) {
		 super(prPlanoMovimentacaoEstado, prCulture);
	 }
	 
	
	
	
	public Long getUsuarioId() {
		return usuarioId;
	}
	public void setUsuarioId(Long usuarioId) {
		this.usuarioId = usuarioId;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public KDEstado getEstadoA() {
		return estadoA;
	}
	public void setEstadoA(KDEstado estadoA) {
		this.estadoA = estadoA;
	}
	public KDEstado getEstadoN() {
		return estadoN;
	}
	public void setEstadoN(KDEstado estadoN) {
		this.estadoN = estadoN;
	}
	public String getMotivo() {
		return motivo;
	}
	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
	public Date getOcorrencia() {
		return ocorrencia;
	}
	public void setOcorrencia(Date ocorrencia) {
		this.ocorrencia = ocorrencia;
	}
	

}
