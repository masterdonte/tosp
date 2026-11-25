package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import java.math.BigDecimal;

public class ClassificacaoFila{
	
	private Long   id;
	private String nome;
	
	public ClassificacaoFila() {
		super();
	}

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
