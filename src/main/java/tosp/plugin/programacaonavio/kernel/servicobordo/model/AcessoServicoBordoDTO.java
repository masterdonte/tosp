package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

public class AcessoServicoBordoDTO extends CoEntityDTO {

	public enum KdAcessoTipoAcao {
		kdRegistrarEntrada,
		kdRegistrarSaida,
	}
	
	private static final long serialVersionUID = 1L;

	private Long id;
	
	private Long motoristaId;
	
	private Long veiculoId;
	
	private Long servicoBordoId;
	
	private String entrada;
	
	private String saida;
	
	private String viewmotoristaId;
	
	private String viewveiculoId;
	
	private KdAcessoTipoAcao tipoAcao;
	
	public AcessoServicoBordoDTO() {
		super();
	}
	
	public AcessoServicoBordoDTO(AcessoServicoBordo prAcessoServicoBordo, String prCulture) {
		super(prAcessoServicoBordo, prCulture);
	}
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getMotoristaId() {
		return motoristaId;
	}

	public void setMotoristaId(Long motoristaId) {
		this.motoristaId = motoristaId;
	}

	public Long getVeiculoId() {
		return veiculoId;
	}

	public void setVeiculoId(Long veiculoId) {
		this.veiculoId = veiculoId;
	}

	public String getEntrada() {
		return entrada;
	}

	public void setEntrada(String entrada) {
		this.entrada = entrada;
	}

	public String getSaida() {
		return saida;
	}

	public void setSaida(String saida) {
		this.saida = saida;
	}

	public Long getServicoBordoId() {
		return servicoBordoId;
	}

	public void setServicoBordoId(Long servicoBordoId) {
		this.servicoBordoId = servicoBordoId;
	}

	public String getViewmotoristaId() {
		return viewmotoristaId;
	}

	public void setViewmotoristaId(String viewmotoristaId) {
		this.viewmotoristaId = viewmotoristaId;
	}

	public String getViewveiculoId() {
		return viewveiculoId;
	}

	public void setViewveiculoId(String viewveiculoId) {
		this.viewveiculoId = viewveiculoId;
	}

	public KdAcessoTipoAcao getTipoAcao() {
		return tipoAcao;
	}

	public void setTipoAcao(KdAcessoTipoAcao tipoAcao) {
		this.tipoAcao = tipoAcao;
	}
	 
}
