package tosp.plugin.hardware.kernel.fluxos.model;

import java.math.BigDecimal;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class BilhetePesagem extends CoEntityDTO {
	
	private Long   id;
	private Long   veiculoId;
	private Long   navioMovimentoId;
	private Long   clienteId;
	private Long   motoristaId;
	private Long   produtoId;

	private String placa;
	private String navio;    
	private String cliente;
	private String produto;	
	private String motorista;

	private Double pesoTara; 
	private Double pesoLiquido;
	private Double pesoBruto;

	private String dataTara;
	private String dataPeso;

	private Double nroEixos;    
	private String operador; //Operador Balanca
	private String balanca;
	private String fluxo;
	private String coletor;
	private Double ticket;
	private Long   pesagemConjuntoId;
	private String documento;
	
	public BilhetePesagem() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getVeiculoId() {
		return veiculoId;
	}

	public void setVeiculoId(Long veiculoId) {
		this.veiculoId = veiculoId;
	}

	public Long getNavioMovimentoId() {
		return navioMovimentoId;
	}

	public void setNavioMovimentoId(Long navioMovimentoId) {
		this.navioMovimentoId = navioMovimentoId;
	}

	public Long getClientId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public Long getMotoristaId() {
		return motoristaId;
	}

	public void setMotoristaId(Long motoristaId) {
		this.motoristaId = motoristaId;
	}
	
	public Long getProdutoId() {
		return produtoId;
	}

	public void setProdutoId(Long produtoId) {
		this.produtoId = produtoId;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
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

	public String getMotorista() {
		return motorista;
	}

	public void setMotorista(String motorista) {
		this.motorista = motorista;
	}
	
	public String getDataTara() {
		return dataTara;
	}

	public void setDataTara(String dataTara) {
		this.dataTara = dataTara;
	}

	public String getDataPeso() {
		return dataPeso;
	}

	public void setDataPeso(String dataPeso) {
		this.dataPeso = dataPeso;
	}

	public Double getNroEixos() {
		return nroEixos;
	}

	public void setNroEixos(Double nroEixos) {
		this.nroEixos = nroEixos;
	}

	public String getOperador() {
		return operador;
	}

	public void setOperador(String operador) {
		this.operador = operador;
	}

	public String getBalanca() {
		return balanca;
	}

	public void setBalanca(String balanca) {
		this.balanca = balanca;
	}

	public String getFluxo() {
		return fluxo;
	}

	public void setFluxo(String fluxo) {
		this.fluxo = fluxo;
	}

	public void setId(BigDecimal codigo) {
		this.id = codigo.longValue();
	}

	public void setClienteId(BigDecimal codigo) {
		this.clienteId = codigo.longValue();
	}

	public void setMotoristaId(BigDecimal codigo) {
		this.motoristaId = codigo.longValue();
	}

	public void setNavioMovimentoId(BigDecimal codigo) {
		this.navioMovimentoId = codigo.longValue();
	}

	public void setVeiculoId(BigDecimal codigo) {
		this.veiculoId = codigo.longValue();
	}	
	
	public void setNroEixos(BigDecimal nroEixos) {
		this.nroEixos = nroEixos.doubleValue();		
	}

	public void setProdutoId(BigDecimal codigo) {
		this.produtoId = codigo.longValue();		
	}
	
	public Double getPesoTara() {
		return pesoTara;
	}
	
	public void setPesoTara(BigDecimal pesoTara) {
		this.pesoTara = pesoTara.doubleValue();
	}
	
	public Double getPesoLiquido() {
		return pesoLiquido;
	}
	
	public void setPesoLiquido(BigDecimal pesoLiquido) {
		this.pesoLiquido = pesoLiquido.doubleValue();		
	}

	public Double getPesoBruto() {
		return pesoBruto;
	}

	public void setPesoBruto(BigDecimal pesoBruto) {
		this.pesoBruto = pesoBruto.doubleValue();
	}
	
	public Double getTicket() {
		return ticket;
	}

	public void setTicket(BigDecimal ticket) {
		this.ticket = ticket.doubleValue();
	}

	public Long getPesagemConjuntoId() {
		return pesagemConjuntoId;
	}

	public void setPesagemConjuntoId(Long pesagemConjuntoId) {
		this.pesagemConjuntoId = pesagemConjuntoId;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}
	
	public String getColetor() {
		return coletor;		
	}

	public void setColetor(String coletor) {
		this.coletor = coletor;		
	}
	
}
