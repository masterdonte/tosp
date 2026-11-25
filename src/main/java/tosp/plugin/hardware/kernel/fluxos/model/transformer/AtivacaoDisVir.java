package tosp.plugin.hardware.kernel.fluxos.model.transformer;

import java.math.BigDecimal;
import java.util.Date;

public class AtivacaoDisVir {
	
	private Long id;
	private Date ocorrencia;
	private String erro;
	private int estado;
	private Long userIdCre;
	
	public AtivacaoDisVir(Long id, Date ocorrencia, String erro, int estado, Long userIdCre) {
		super();
		this.id = id;
		this.ocorrencia = ocorrencia;
		this.erro = erro;
		this.estado = estado;
		this.userIdCre = userIdCre;
	}
	
	public AtivacaoDisVir(Object[] lResult){
		this.setId((BigDecimal) lResult[0]);		
		this.ocorrencia = (Date)   lResult[1]; 
		this.erro 		= (String) lResult[2];
		this.setEstado((BigDecimal) lResult[3]);
		this.setUserIdCre((BigDecimal) lResult[4]);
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

	public Date getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(Date ocorrencia) {
		this.ocorrencia = ocorrencia;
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

	public Long getUserIdCre() {
		return userIdCre;
	}

	public void setUserIdCre(Long userIdCre) {
		this.userIdCre = userIdCre;
	}
	
	private void setUserIdCre(BigDecimal userIdCre) {
		this.userIdCre = userIdCre.longValue();
	}

}
