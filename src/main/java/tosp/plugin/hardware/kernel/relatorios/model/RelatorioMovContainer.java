package tosp.plugin.hardware.kernel.relatorios.model;

import tosp.foundation.core.kernel.coentity.CoEntity;

@SuppressWarnings("serial")
public class RelatorioMovContainer extends CoEntity {

	private static long serialVersionUID = 6453377675290928145L;
	
    public enum KDCheioVazio {
    	kdCheio, kdVazio;
    }
    
	private Long id;
	private Long transporeMovimentoId;
	private Long modalidadeNavioId;
	private Long modalidadeGmId;
	private String grupoMercadoriaId;
	private String codigoIso;
	

	private String navio;
	private String modalidadeNavio;
	private String nroContainer;
	private String categoriaGm;
	private String modalidadeGm;
	private String nroGrupo;
	private String detalhe;
	private String cnpj;
	private String cliente;
	private String clienteFin;
	private Double taraContainer;
	private Double pesoManifestadoMercadoria;
	private Double pesoLiquidoMercadoria;
	private String dataEntrada;
	private String dataSaida;
	private String dataEntradaInicio;
	private String dataEntradaFim;
	private String dataSaidaInicio;
	private String dataSaidaFim;
	private String chave;
	
	public RelatorioMovContainer() {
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

	public Long getTransporeMovimentoId() {
		return transporeMovimentoId;
	}

	public void setTransporeMovimentoId(Long transporeMovimentoId) {
		this.transporeMovimentoId = transporeMovimentoId;
	}

	public Long getModalidadeNavioId() {
		return modalidadeNavioId;
	}

	public void setModalidadeNavioId(Long modalidadeNavioId) {
		this.modalidadeNavioId = modalidadeNavioId;
	}

	public Long getModalidadeGmId() {
		return modalidadeGmId;
	}

	public void setModalidadeGmId(Long modalidadeGmId) {
		this.modalidadeGmId = modalidadeGmId;
	}

	public String getGrupoMercadoriaId() {
		return grupoMercadoriaId;
	}

	public void setGrupoMercadoriaId(String grupoMercadoriaId) {
		this.grupoMercadoriaId = grupoMercadoriaId;
	}

	public String getCodigoIso() {
		return codigoIso;
	}

	public void setCodigoIso(String codigoIso) {
		this.codigoIso = codigoIso;
	}
	
	public String getNavio() {
		return navio;
	}

	public void setNavio(String navio) {
		this.navio = navio;
	}

	public String getModalidadeNavio() {
		return modalidadeNavio;
	}

	public void setModalidadeNavio(String modalidadeNavio) {
		this.modalidadeNavio = modalidadeNavio;
	}

	public String getNroContainer() {
		return nroContainer;
	}

	public void setNroContainer(String nroContainer) {
		this.nroContainer = nroContainer;
	}

	public String getModalidadeGm() {
		return modalidadeGm;
	}

	public void setModalidadeGm(String modalidadeGm) {
		this.modalidadeGm = modalidadeGm;
	}

	public String getNroGrupo() {
		return nroGrupo;
	}

	public void setNroGrupo(String nroGrupo) {
		this.nroGrupo = nroGrupo;
	}

	public String getDetalhe() {
		return detalhe;
	}

	public void setDetalhe(String detalhe) {
		this.detalhe = detalhe;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getClienteFin() {
		return clienteFin;
	}

	public void setClienteFin(String clienteFin) {
		this.clienteFin = clienteFin;
	}

	public Double getTaraContainer() {
		return taraContainer;
	}

	public void setTaraContainer(Double taraContainer) {
		this.taraContainer = taraContainer;
	}

	public Double getPesoManifestadoMercadoria() {
		return pesoManifestadoMercadoria;
	}

	public void setPesoManifestadoMercadoria(Double pesoManifestadoMercadoria) {
		this.pesoManifestadoMercadoria = pesoManifestadoMercadoria;
	}

	public Double getPesoLiquidoMercadoria() {
		return pesoLiquidoMercadoria;
	}

	public void setPesoLiquidoMercadoria(Double pesoLiquidoMercadoria) {
		this.pesoLiquidoMercadoria = pesoLiquidoMercadoria;
	}

	public String getDataEntrada() {
		return dataEntrada;
	}

	public void setDataEntrada(String dataEntrada) {
		this.dataEntrada = dataEntrada;
	}

	public String getDataSaida() {
		return dataSaida;
	}

	public void setDataSaida(String dataSaida) {
		this.dataSaida = dataSaida;
	}

	public String getDataEntradaInicio() {
		return dataEntradaInicio;
	}

	public void setDataEntradaInicio(String dataEntradaInicio) {
		this.dataEntradaInicio = dataEntradaInicio;
	}

	public String getDataEntradaFim() {
		return dataEntradaFim;
	}

	public void setDataEntradaFim(String dataEntradaFim) {
		this.dataEntradaFim = dataEntradaFim;
	}

	public String getDataSaidaInicio() {
		return dataSaidaInicio;
	}

	public void setDataSaidaInicio(String dataSaidaInicio) {
		this.dataSaidaInicio = dataSaidaInicio;
	}

	public String getDataSaidaFim() {
		return dataSaidaFim;
	}

	public void setDataSaidaFim(String dataSaidaFim) {
		this.dataSaidaFim = dataSaidaFim;
	}

	public String getCategoriaGm() {
		return categoriaGm;
	}

	public void setCategoriaGm(String categoriaGm) {
		this.categoriaGm = categoriaGm;
	}

	public String getChave() {
		return chave;
	}

	public void setChave(String chave) {
		this.chave = chave;
	}
	
}
