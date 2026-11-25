package tosp.plugin.hardware.kernel.pesagemdiversos.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class PesagemDiversosDTO extends CoEntityDTO {

	private Long id;
	private Long veiculoId;
	private Long clienteId;
	private Long pagadorId;
	private Long produtoId;
	private Long eixosId;
	private Double pesoTara;
	private Double pesoBruto;
	private Double pesoLiquido;
    private Integer taraManual;
	private String dataTara;
	private String dataPeso;
	private String cancelado;
	private String observacao;
	private String balanca;
	private String placa;
	private String viewveiculoId;
	private String viewclienteId;
	private String viewpagadorId;
	private String viewprodutoId;
	private String viewoperador;
	private String vieweixosId;

	public PesagemDiversosDTO() {
		super();
	}

	public PesagemDiversosDTO(String prCulture) {
		this(new PesagemDiversos(), prCulture);
	}

	public PesagemDiversosDTO(PesagemDiversos prPesagemDiversos, String prCulture) {
		super(prPesagemDiversos, prCulture);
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

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public Long getPagadorId() {
		return pagadorId;
	}

	public void setPagadorId(Long pagadorId) {
		this.pagadorId = pagadorId;
	}

	public Long getProdutoId() {
		return produtoId;
	}

	public void setProdutoId(Long produtoId) {
		this.produtoId = produtoId;
	}

	public Double getPesoTara() {
		return pesoTara;
	}

	public void setPesoTara(Double pesoTara) {
		this.pesoTara = pesoTara;
	}

	public Double getPesoBruto() {
		return pesoBruto;
	}

	public void setPesoBruto(Double pesoBruto) {
		this.pesoBruto = pesoBruto;
	}

	public Double getPesoLiquido() {
		return pesoLiquido;
	}

	public void setPesoLiquido(Double pesoLiquido) {
		this.pesoLiquido = pesoLiquido;
	}

	public Integer getTaraManual() {
		return taraManual;
	}

	public void setTaraManual(Integer taraManual) {
		this.taraManual = taraManual;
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

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getViewclienteId() {
		return viewclienteId;
	}

	public void setViewclienteId(String viewclienteId) {
		this.viewclienteId = viewclienteId;
	}

	public String getViewpagadorId() {
		return viewpagadorId;
	}

	public void setViewpagadorId(String viewpagadorId) {
		this.viewpagadorId = viewpagadorId;
	}

	public String getViewprodutoId() {
		return viewprodutoId;
	}

	public void setViewprodutoId(String viewprodutoId) {
		this.viewprodutoId = viewprodutoId;
	}

	public String getViewveiculoId() {
		return viewveiculoId;
	}

	public void setViewveiculoId(String viewveiculoId) {
		this.viewveiculoId = viewveiculoId;
	}

	public String getViewoperador() {
		return viewoperador;
	}

	public void setViewoperador(String viewoperador) {
		this.viewoperador = viewoperador;
	}

	public String getVieweixosId() {
		return vieweixosId;
	}

	public void setVieweixosId(String vieweixosId) {
		this.vieweixosId = vieweixosId;
	}

	public Long getEixosId() {
		return eixosId;
	}

	public void setEixosId(Long eixosId) {
		this.eixosId = eixosId;
	}

	public String getCancelado() {
		return cancelado;
	}

	public void setCancelado(String cancelado) {
		this.cancelado = cancelado;
	}

	public String getBalanca() {
		return balanca;
	}

	public void setBalanca(String balanca) {
		this.balanca = balanca;
	}

}