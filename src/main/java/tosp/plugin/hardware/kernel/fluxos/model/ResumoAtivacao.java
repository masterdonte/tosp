package tosp.plugin.hardware.kernel.fluxos.model;

import java.math.BigDecimal;
import java.util.Date;

public class ResumoAtivacao {
	
	private Long id;
	private Long dispositivoId;
	private Long userIdCre;
	private Integer estado;
	private String ocorrencia;
	private String erro;
	private String jsonPlaca;
	private String jsonCpf;
	private String jsonPeso;
	private Date occurrence;
		
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getDispositivoId() {
		return dispositivoId;
	}
	public void setDispositivoId(Long dispositivoId) {
		this.dispositivoId = dispositivoId;
	}
	public Integer getEstado() {
		return estado;
	}
	public void setEstado(Integer estado) {
		this.estado = estado;
	}
	public String getOcorrencia() {
		return ocorrencia;
	}
	public void setOcorrencia(String ocorrencia) {
		this.ocorrencia = ocorrencia;
	}
	public String getErro() {
		return erro;
	}
	public void setErro(String erro) {
		this.erro = erro;
	}	
	public String getJsonPlaca() {
		return jsonPlaca;
	}
	public void setJsonPlaca(String jsonPlaca) {
		this.jsonPlaca = jsonPlaca;
	}
	public String getJsonCpf() {
		return jsonCpf;
	}
	public void setJsonCpf(String jsonCpf) {
		this.jsonCpf = jsonCpf;
	}
	public String getJsonPeso() {
		return jsonPeso;
	}
	public void setJsonPeso(String jsonPeso) {
		this.jsonPeso = jsonPeso;
	}
	public void setId(BigDecimal codigo) {
		this.id = codigo.longValue();		
	}
	public void setDispositivoId(BigDecimal codigo) {
		this.dispositivoId = codigo.longValue();		
	}
	public Date getOccurrence() {
		return occurrence;
	}
	public void setOccurrence(Date occurrence) {
		this.occurrence = occurrence;
	}
	public Long getUserIdCre() {
		return userIdCre;
	}
	public void setUserIdCre(Long userIdCre) {
		this.userIdCre = userIdCre;
	}
	public void setUserIdCre(BigDecimal userIdCre) {
		this.userIdCre = userIdCre.longValue();
	}

}
