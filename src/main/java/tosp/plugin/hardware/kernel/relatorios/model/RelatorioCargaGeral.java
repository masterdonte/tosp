package tosp.plugin.hardware.kernel.relatorios.model;

import java.math.BigDecimal;

import tosp.foundation.core.kernel.coentity.CoEntity;

@SuppressWarnings("serial")
public class RelatorioCargaGeral extends CoEntity {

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
	private String modalidade;
	private String categoria;
	private String nroGrupo;
	private String detalhe;
	private String cliente;
	private String clienteFinanceiro;
	private Long pbm;
	private String cemercante;
	private String marca;
	private Long qtdEntrado;
	private Long qtdSaido;
	private Long qtdPrevisto;
	private Long saldo;
	private String estado;
	private String regime;
	private String dataEntradaInicio;
	private String dataEntradaFim;
	private String dataSaidaInicio;
	private String dataSaidaFim;
	
	
	public RelatorioCargaGeral() {
		super();
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

	public static void setSerialVersionUID(long serialVersionUID) {
		RelatorioCargaGeral.serialVersionUID = serialVersionUID;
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

	public String getModalidade() {
		return modalidade;
	}

	public void setModalidade(String modalidade) {
		this.modalidade = modalidade;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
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

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String client) {
		this.cliente = client;
	}

	public String getClienteFinanceiro() {
		return clienteFinanceiro;
	}

	public void setClienteFinanceiro(String clienteFinanceiro) {
		this.clienteFinanceiro = clienteFinanceiro;
	}
	
	public Long getPbm() {
		return pbm;
	}

	public void setPbm(BigDecimal pbm) {
		if (pbm != null) {
			this.pbm = pbm.longValue();
		}
	}

	public String getCemercante() {
		return cemercante;
	}

	public void setCemercante(String cemercante) {
		this.cemercante = cemercante;
	}

	public Long getQtdEntrado() {
		return qtdEntrado;
	}

	public void setQtdEntrado(BigDecimal qtdEntrado) {
		if (qtdEntrado != null) {
			this.qtdEntrado = qtdEntrado.longValue();
		}	
	}

	public Long getQtdSaido() {
		return qtdSaido;
	}

	public void setQtdSaido(BigDecimal qtdSaido) {
		if (qtdSaido != null) {
			this.qtdSaido = qtdSaido.longValue();
		}
	}

	public Long getQtdPrevisto() {
		return qtdPrevisto;
	}

	public void setQtdPrevisto(BigDecimal qtdPrevisto) {
		if (qtdPrevisto != null) {
			this.qtdPrevisto = qtdPrevisto.longValue();
		}	
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getRegime() {
		return regime;
	}

	public void setRegime(String regime) {
		this.regime = regime;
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
	
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Long getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		if (saldo != null) {
			this.saldo = saldo.longValue();
		}
	}
}
