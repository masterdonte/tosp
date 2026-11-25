package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import java.math.BigDecimal;

public class TipoCancelamento {

	private Long id;
	private String nome;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setId(BigDecimal id) {
		this.id = id.longValue();
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
}