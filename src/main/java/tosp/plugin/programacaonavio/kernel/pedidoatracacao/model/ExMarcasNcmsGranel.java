package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.math.BigDecimal;

public class ExMarcasNcmsGranel {

	private Long ncmId;
	private String descricao;    
	private String codigo;
	private String marca;
	private String view;

	public Long getNcmId() {
		return ncmId;
	}
	public void setNcmId(Long ncmId) {
		this.ncmId = ncmId;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getView() {
		return view;
	}
	public void setView(String view) {
		this.view = view;
	}

	public void setNcmId(BigDecimal ncmId) {
		if(ncmId != null)
			this.ncmId = ncmId.longValue();
	}

}
