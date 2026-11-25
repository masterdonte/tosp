package tosp.plugin.hardware.kernel.relatorios.model;

import tosp.foundation.core.kernel.coentity.CoEntity;

@SuppressWarnings("serial")
public class RelatorioPesagemContainer extends CoEntity {

	private static long serialVersionUID = 6453377675290928145L;
	
    public enum KDCheioVazio {
    	kdCheio, kdVazio;
    }
    
	private Long id;
	private String navio;
	private String nroContainer;
	private String categoria;
	private String modalidade;
	private String detalhe;
	private String docClienteCarga;
	private String clienteCarga;
	private String docClienteFinanceiro;
	private String clienteFinanceiro;
	private String placa;
	private Double taraContainer;
	private String dataTara;
	private Double tara;
	private Double pesoTara;
	private String dataPesoCheio;
	private Double pesoCheio;
	private String dataPesoLiquido;
	private Double pesoLiquido;
	private Long pesagemConjuntoId;
	
	public RelatorioPesagemContainer() {
		super();
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNroContainer() {
		return nroContainer;
	}

	public void setNroContainer(String nroContainer) {
		this.nroContainer = nroContainer;
	}

	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

	public static void setSerialVersionUID(long serialVersionUID) {
		RelatorioPesagemContainer.serialVersionUID = serialVersionUID;
	}

	public String getNavio() {
		return navio;
	}

	public void setNavio(String navio) {
		this.navio = navio;
	}

	public String getDetalhe() {
		return detalhe;
	}

	public void setDetalhe(String detalhe) {
		this.detalhe = detalhe;
	}

	public String getDocClienteCarga() {
		return docClienteCarga;
	}

	public void setDocClienteCarga(String docClienteCarga) {
		this.docClienteCarga = docClienteCarga;
	}

	public String getClienteCarga() {
		return clienteCarga;
	}

	public void setClienteCarga(String clienteCarga) {
		this.clienteCarga = clienteCarga;
	}

	public String getDocClienteFinanceiro() {
		return docClienteFinanceiro;
	}

	public void setDocClienteFinanceiro(String docClienteFinanceiro) {
		this.docClienteFinanceiro = docClienteFinanceiro;
	}

	public String getClienteFinanceiro() {
		return clienteFinanceiro;
	}

	public void setClienteFinanceiro(String clienteFinanceiro) {
		this.clienteFinanceiro = clienteFinanceiro;
	}

	public Double getTaraContainer() {
		return taraContainer;
	}

	public void setTaraContainer(Double taraContainer) {
		this.taraContainer = taraContainer;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getDataTara() {
		return dataTara;
	}

	public void setDataTara(String dataTara) {
		this.dataTara = dataTara;
	}

	public Double getPesoTara() {
		return pesoTara;
	}

	public void setPesoTara(Double pesoTara) {
		this.pesoTara = pesoTara;
	}

	public String getDataPesoCheio() {
		return dataPesoCheio;
	}

	public void setDataPesoCheio(String dataPesoCheio) {
		this.dataPesoCheio = dataPesoCheio;
	}

	public Double getPesoCheio() {
		return pesoCheio;
	}

	public void setPesoCheio(Double pesoCheio) {
		this.pesoCheio = pesoCheio;
	}

	public String getDataPesoLiquido() {
		return dataPesoLiquido;
	}

	public void setDataPesoLiquido(String dataPesoLiquido) {
		this.dataPesoLiquido = dataPesoLiquido;
	}

	public Double getPesoLiquido() {
		return pesoLiquido;
	}

	public void setPesoLiquido(Double pesoLiquido) {
		this.pesoLiquido = pesoLiquido;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public Double getTara() {
		return tara;
	}

	public void setTara(Double tara) {
		this.tara = tara;
	}

	public String getModalidade() {
		return modalidade;
	}

	public void setModalidade(String modalidade) {
		this.modalidade = modalidade;
	}

	public Long getPesagemConjuntoId() {
		return pesagemConjuntoId;
	}

	public void setPesagemConjuntoId(Long pesagemConjuntoId) {
		this.pesagemConjuntoId = pesagemConjuntoId;
	}
	
}
