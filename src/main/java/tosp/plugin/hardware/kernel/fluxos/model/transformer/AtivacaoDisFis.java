package tosp.plugin.hardware.kernel.fluxos.model.transformer;

import java.math.BigDecimal;
import java.util.Date;

public class AtivacaoDisFis {
	
	private Long id;
	private Long dispositivoId;
	private Date ocorrencia;
	private String mensagem;
	private String erro;
	private int estado;

	public AtivacaoDisFis(Object[] lResult){
		this.setId((BigDecimal) lResult[0]);
		this.setDispositivoId((BigDecimal) lResult[1]);	
		this.ocorrencia = (Date)    lResult[2]; 
		this.mensagem 	= (String)  lResult[3];
		this.erro 		= (String)  lResult[4];
		this.setEstado((BigDecimal) lResult[5]);	
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	private void setId(BigDecimal prId) {
		this.id = prId.longValue();		
	}

	public Long getDispositivoId() {
		return dispositivoId;
	}

	public void setDispositivoId(Long dispositivoId) {
		this.dispositivoId = dispositivoId;
	}
	
	public void setDispositivoId(BigDecimal prDispositivoId) {
		this.dispositivoId = prDispositivoId.longValue();
	}

	public Date getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(Date ocorrencia) {
		this.ocorrencia = ocorrencia;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	public String getErro() {
		return erro;
	}

	public void setErro(String erro) {
		this.erro = erro;
	}

	public int getEstado() {
		return estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}
	
	private void setEstado(BigDecimal prEstado) {
		this.estado = prEstado.intValue();		
	}

}
