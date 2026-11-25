package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;

public class ClusterServicoRm {
	
	private BigDecimal valor;
	private BigDecimal preco;
	private BigDecimal qtde;
	private ServicoTospRm servico;

	public ClusterServicoRm(BigDecimal preco, ServicoTospRm servico) {
		this.valor = BigDecimal.ZERO;
		this.qtde = BigDecimal.ZERO;
		this.servico = servico;
		this.preco = preco; 
	}
	
	public void acumulaValores(BigDecimal valor, BigDecimal qtde) {
		this.valor = this.valor.add(valor);
		this.qtde =  this.qtde.add(qtde);
	}

	public BigDecimal getValor() {
		return valor;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public BigDecimal getQtde() {
		return qtde;
	}
	
	public ServicoTospRm getServico() {
		return servico;
	}

	@Override
	public String toString() {
		return "TempDTO [valor=" + valor + ", preco=" + preco + ", qtde=" + qtde + "]";
	}
	
	

}
