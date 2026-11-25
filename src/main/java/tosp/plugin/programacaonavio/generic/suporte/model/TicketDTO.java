package tosp.plugin.programacaonavio.generic.suporte.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class TicketDTO extends CoEntityDTO{
	
	private Long id;
	private Long ticket;
	private String balanca; 
	private String placa;
	private Long pesoTara;
	private String dataTara;
	private Long pesoBruto;
	private String dataPeso;
	private Long pesoLiquido;
	private String fluxo;
	private String navio;
	private String cliente;
	private String produto;
	private Long tmvId;
	
	private Long janelaIdOri;
	private Long janelaIdDes;
	private String observacao;
	
	public TicketDTO() {
	}
	
	public TicketDTO(Long ticket, Long tara, Long peso, String observacao) {
		this.ticket = ticket;
		this.pesoTara = tara;
		this.pesoBruto = peso;
		this.observacao = observacao;
	}
	
	public TicketDTO(Long ticket, Long tara, Long peso, Long janelaIdOri, Long janelaIdDes) {
		this.ticket = ticket;
		this.pesoTara = tara;
		this.pesoBruto = peso;
		this.janelaIdOri = janelaIdOri;
		this.janelaIdDes = janelaIdDes;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTicket() {
		return ticket;
	}

	public void setTicket(Long ticket) {
		this.ticket = ticket;
	}

	public String getBalanca() {
		return balanca;
	}

	public void setBalanca(String balanca) {
		this.balanca = balanca;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public Long getPesoTara() {
		return pesoTara;
	}

	public void setPesoTara(Long pesoTara) {
		this.pesoTara = pesoTara;
	}

	public String getDataTara() {
		return dataTara;
	}

	public void setDataTara(String dataTara) {
		this.dataTara = dataTara;
	}

	public Long getPesoBruto() {
		return pesoBruto;
	}

	public void setPesoBruto(Long pesoBruto) {
		this.pesoBruto = pesoBruto;
	}

	public String getDataPeso() {
		return dataPeso;
	}

	public void setDataPeso(String dataPeso) {
		this.dataPeso = dataPeso;
	}

	public Long getPesoLiquido() {
		return pesoLiquido;
	}

	public void setPesoLiquido(Long pesoLiquido) {
		this.pesoLiquido = pesoLiquido;
	}

	public String getFluxo() {
		return fluxo;
	}

	public void setFluxo(String fluxo) {
		this.fluxo = fluxo;
	}

	public String getNavio() {
		return navio;
	}

	public void setNavio(String navio) {
		this.navio = navio;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getProduto() {
		return produto;
	}

	public void setProduto(String produto) {
		this.produto = produto;
	}

	public Long getTmvId() {
		return tmvId;
	}

	public void setTmvId(Long tmvId) {
		this.tmvId = tmvId;
	}

	public Long getJanelaIdOri() {
		return janelaIdOri;
	}

	public void setJanelaIdOri(Long janelaIdOri) {
		this.janelaIdOri = janelaIdOri;
	}

	public Long getJanelaIdDes() {
		return janelaIdDes;
	}

	public void setJanelaIdDes(Long janelaIdDes) {
		this.janelaIdDes = janelaIdDes;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String toJSON() {
		String json = "{ \"ticket\": " + ticket + ", \"tara\": " + pesoTara + ", \"peso\": " + pesoBruto
				+ ", \"janelaIdOri\": " + janelaIdOri + ", \"janelaIdDes\": " + janelaIdDes + "}";
        return json;
    }
	
	@Override
	public String toString() {
		return "TicketDTO [ticket=" + ticket + ", tara=" + pesoTara + ", peso=" + pesoBruto + ", produto=" + produto + ", janelaIdOri=" + janelaIdOri
				+ ", janelaIdDes=" + janelaIdDes + "]";
	}
	
	public String toString(String produto) {
		return "TicketDTO [ticket=" + ticket + ", tara=" + pesoTara + ", peso=" + pesoBruto + ", produto=" + produto + ", janelaIdOri=" + janelaIdOri
				+ ", janelaIdDes=" + janelaIdDes + "]";
	}
}
