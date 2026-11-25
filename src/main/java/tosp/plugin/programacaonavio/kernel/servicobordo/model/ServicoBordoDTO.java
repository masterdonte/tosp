package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoFornecimento;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo.KDEstadoServicoBordo;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModalidade;

public class ServicoBordoDTO extends CoEntityDTO {
	
	private static final long serialVersionUID = 1L;
	
	private Long id;
	
	private Long pedidoAtracacaoId;
	
	private Long clienteId;

	private Long clienteFinId;
	
	private Long empresaExecutanteId;
	
	private Integer atracadoPorto;
		
	private KDEstadoServicoBordo estado;
	
	private String data;
	
	private String usuarioSolicitacao;
	
	private String emailUsuarioSolicitacao;
	
	private String empresaSolicitacao;
	
	private Long tipoAtividade;
	
	private Double peso;
	
	private String observacao;
	
	private Long navioId;
	
	private Integer fundeado;
	
	private String tipoAtivacao;
	
	private String viewnavioId;
	
	private String viewclienteFinId;
	
	private String viewempresaExecutanteId;
	
	private String viewestado;
	
	private String viewpedidoAtracacaoId;
	
	private String viewmotoristaId;
	
	private String viewtipoAtividade;
	
	private String viewfluxoGrupoId;
	
	private String viewmodalidade;
	
	private KDModalidade modalidade;
	
	private KDTipoFornecimento tipoFornecimento;
	
	private String viewtipoFornecimento;
	
	
	public ServicoBordoDTO() {
		super();
	}
	
	public ServicoBordoDTO(ServicoBordo prServicoBordo, String prCulture) {
		super(prServicoBordo, prCulture);
	}
	
    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {
    	ServicoBordo lEntity = (ServicoBordo) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);
        return lEntity;
    }
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}

	public Long getPedidoAtracacaoId() {
		return pedidoAtracacaoId;
	}

	public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
		this.pedidoAtracacaoId = pedidoAtracacaoId;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public Long getClienteFinId() {
		return clienteFinId;
	}

	public void setClienteFinId(Long clienteFinId) {
		this.clienteFinId = clienteFinId;
	}

	public Long getEmpresaExecutanteId() {
		return empresaExecutanteId;
	}

	public void setEmpresaExecutanteId(Long empresaExecutanteId) {
		this.empresaExecutanteId = empresaExecutanteId;
	}

	public Integer getAtracadoPorto() {
		return atracadoPorto;
	}

	public void setAtracadoPorto(Integer atracadoPorto) {
		this.atracadoPorto = atracadoPorto;
	}

	public KDEstadoServicoBordo getEstado() {
		return estado;
	}

	public void setEstado(KDEstadoServicoBordo estado) {
		this.estado = estado;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}
	
	public Long getTipoAtividade() {
		return tipoAtividade;
	}

	public void setTipoAtividade(Long tipoAtividade) {
		this.tipoAtividade = tipoAtividade;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Long getNavioId() {
		return navioId;
	}

	public void setNavioId(Long navioId) {
		this.navioId = navioId;
	}

	public String getViewnavioId() {
		return viewnavioId;
	}

	public void setViewnavioId(String viewnavioId) {
		this.viewnavioId = viewnavioId;
	}

	public String getViewclienteFinId() {
		return viewclienteFinId;
	}

	public void setViewclienteFinId(String viewclienteFinId) {
		this.viewclienteFinId = viewclienteFinId;
	}

	public String getViewempresaExecutanteId() {
		return viewempresaExecutanteId;
	}

	public void setViewempresaExecutanteId(String viewempresaExecutanteId) {
		this.viewempresaExecutanteId = viewempresaExecutanteId;
	}

	public String getViewestado() {
		return viewestado;
	}

	public void setViewestado(String viewestado) {
		this.viewestado = viewestado;
	}

	public String getTipoAtivacao() {
		return tipoAtivacao;
	}

	public void setTipoAtivacao(String tipoAtivacao) {
		this.tipoAtivacao = tipoAtivacao;
	}

	public String getViewpedidoAtracacaoId() {
		return viewpedidoAtracacaoId;
	}

	public void setViewpedidoAtracacaoId(String viewpedidoAtracacaoId) {
		this.viewpedidoAtracacaoId = viewpedidoAtracacaoId;
	}

	public String getViewmotoristaId() {
		return viewmotoristaId;
	}

	public void setViewmotoristaId(String viewmotoristaId) {
		this.viewmotoristaId = viewmotoristaId;
	}
	
	public String getViewtipoAtividade() {
		return viewtipoAtividade;
	}

	public void setViewtipoAtividade(String viewtipoAtividade) {
		this.viewtipoAtividade = viewtipoAtividade;
	}

	public Integer getFundeado() {
		return fundeado;
	}

	public void setFundeado(Integer fundeado) {
		this.fundeado = fundeado;
	}

	public String getUsuarioSolicitacao() {
		return usuarioSolicitacao;
	}

	public void setUsuarioSolicitacao(String usuarioSolicitacao) {
		this.usuarioSolicitacao = usuarioSolicitacao;
	}

	public String getEmailUsuarioSolicitacao() {
		return emailUsuarioSolicitacao;
	}

	public void setEmailUsuarioSolicitacao(String emailUsuarioSolicitacao) {
		this.emailUsuarioSolicitacao = emailUsuarioSolicitacao;
	}

	public String getEmpresaSolicitacao() {
		return empresaSolicitacao;
	}

	public void setEmpresaSolicitacao(String empresaSolicitacao) {
		this.empresaSolicitacao = empresaSolicitacao;
	}

	public String getViewfluxoGrupoId() {
		return viewfluxoGrupoId;
	}

	public void setViewfluxoGrupoId(String viewfluxoGrupoId) {
		this.viewfluxoGrupoId = viewfluxoGrupoId;
	}

	public String getViewmodalidade() {
		return viewmodalidade;
	}

	public void setViewmodalidade(String viewmodalidade) {
		this.viewmodalidade = viewmodalidade;
	}

	public KDModalidade getModalidade() {
		return modalidade;
	}

	public void setModalidade(KDModalidade modalidade) {
		this.modalidade = modalidade;
	}

	public KDTipoFornecimento getTipoFornecimento() {
		return tipoFornecimento;
	}

	public void setTipoFornecimento(KDTipoFornecimento tipoFornecimento) {
		this.tipoFornecimento = tipoFornecimento;
	}

	public String getViewtipoFornecimento() {
		return viewtipoFornecimento;
	}

	public void setViewtipoFornecimento(String viewtipoFornecimento) {
		this.viewtipoFornecimento = viewtipoFornecimento;
	}

}
