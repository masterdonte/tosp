package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDBercosPA;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDBordoPA;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDCategoria;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDEquipamento;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDNivelSeguranca;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDShipType;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoEquipamento;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeio.KDAreaFundeio;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModalidade;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;

@SuppressWarnings("serial")
public class PedidoAtracacaoDTO extends CoEntityDTO {

	private Long id;
	private String eta;
	private String nor;
	private String saida;
	private String atracacao;
	private String bloqueado;
	private String cancelado;
	private String liberado;
	private String duv;
	private String escala;
	private String cancelamento;
	private Double caladoIn;
	private Double caladoOut;
	private String observacao;

	private String nroImportacao;
	private String nroExportacao;

	private Double tempo;
	private String chegadaBarra;
	private String previsaoSaida;
	private String previsaoAtracacao;
	private String previsaoSaidaInterno;

	private Long usuarioIdCan;
	private Long usuarioIdFlu;
	private Long fluxoGrupoId;
	private Long navioMovimentoId;
	private Long pedidoAtracacaoId;
	private Long portoIdOri;
	private Long portoIdDes;
	private Long portoIdPro;
	private Long piClubId;
	private Long armadorId;
	private Long afretadorId;
	private Long agenciaId;
	private Long navioId;
	private Long linhaServicoId;
	private Long agenciaProtId;

	private String imo;
	private String viewnavioId;
	private String viewportoIdOri;
	private String viewportoIdDes;
	private String viewportoIdPro;
	private String viewarmadorId;
	private String viewagenciaId;
	private String viewagenciaProtId;
	private String viewpiClubId;
	private String viewafretadorId;
	private String viewfluxoGrupoId;
	private String viewlinhaServicoId;

	private String viewdescricao;
	private String viewsiscargaArmador;

	private KDBordoPA bordoPreferencial;
	private KDBordoPA bordoEquip;
	private KDEstado estado;
	private KDCategoria categoria;
	private KDModalidade modalidade;
    private KDFinalidade objetivoAtracacao;
    private KDAreaFundeio areaFundeio;
    private KDSituacao situacao;
    private KDNivelSeguranca nivelSeguranca;
    private KDTipoEquipamento tipoEquipamento;
    private KDShipType shipType;

    private String viewbordo;
    private String viewestado;
    private String viewcategoria;
    private String viewmodalidade;
    private String viewobjetivoAtracacao;
    private String viewareaFundeio;
    private String viewsituacao;
    private String viewnivelSeguranca;
    
    private Integer equipamentos;// Bitmap
    private Boolean kdEquipamento1;
    private Boolean kdEquipamento2;
    private Boolean kdEquipamento3;
    private Boolean kdEquipamento4;
    private Boolean kdEquipamento5;
    private Boolean kdEquipamento6;
    private String viewusuarioCreatedId;
    
    private Integer atracacoes;
    private Integer abastecimento;
    private Integer atracacaoParcial;
    private Integer horasPreparativas;
    
    private Integer bercos;// Bitmap
    private Boolean kdB099A;
    private Boolean kdB100A;
    private Boolean kdB101A;
    private Boolean kdB102A;
    private Boolean kdB103A;
    private Boolean kdB104A;
    private Boolean kdB105A;
    private Boolean kdB106A;
    private Boolean kdB108A;
    private Boolean kdB106B;
    
    public PedidoAtracacaoDTO() {
    	super();
    }

    public PedidoAtracacaoDTO(String prCulture) {
    	this(new PedidoAtracacao(), prCulture);
    }

    public PedidoAtracacaoDTO(PedidoAtracacao prPedidoAtracacao, String prCulture) {
    	super(prPedidoAtracacao, prCulture);
    }

    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {
    	PedidoAtracacao lEntity = (PedidoAtracacao) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);
    	PedidoAtracacaoDTO lDTO = (PedidoAtracacaoDTO) prCoEntityDTO;
    	atualizaEquipamento(lEntity, KDEquipamento.kdEquipamento1, lDTO.getKdEquipamento1());
    	atualizaEquipamento(lEntity, KDEquipamento.kdEquipamento2, lDTO.getKdEquipamento2());
    	atualizaEquipamento(lEntity, KDEquipamento.kdEquipamento3, lDTO.getKdEquipamento3());
    	atualizaEquipamento(lEntity, KDEquipamento.kdEquipamento4, lDTO.getKdEquipamento4());
    	atualizaEquipamento(lEntity, KDEquipamento.kdEquipamento5, lDTO.getKdEquipamento5());
    	atualizaEquipamento(lEntity, KDEquipamento.kdEquipamento6, lDTO.getKdEquipamento6());
    	
    	updateBerco(lEntity, KDBercosPA.kdB099A, lDTO.getKdB099A());
    	updateBerco(lEntity, KDBercosPA.kdB100A, lDTO.getKdB100A());
    	updateBerco(lEntity, KDBercosPA.kdB101A, lDTO.getKdB101A());
    	updateBerco(lEntity, KDBercosPA.kdB102A, lDTO.getKdB102A());
    	updateBerco(lEntity, KDBercosPA.kdB103A, lDTO.getKdB103A());
    	updateBerco(lEntity, KDBercosPA.kdB104A, lDTO.getKdB104A());
    	updateBerco(lEntity, KDBercosPA.kdB105A, lDTO.getKdB105A());
    	updateBerco(lEntity, KDBercosPA.kdB106A, lDTO.getKdB106A());
    	updateBerco(lEntity, KDBercosPA.kdB108A, lDTO.getKdB108A());
    	updateBerco(lEntity, KDBercosPA.kdB106B, lDTO.getKdB106B());
    	
    	return lEntity;
    }

    private void atualizaEquipamento(PedidoAtracacao prPedido, KDEquipamento prEquip, Boolean prHabilita) {
    	if (prHabilita != null && prHabilita)
    		prPedido.habilitaEquipamento(prEquip);
    	else
    		prPedido.desabilitaEquipamento(prEquip);
    }
    
    private void updateBerco(PedidoAtracacao prPedido, KDBercosPA prBerco, Boolean prHabilita) {
    	if (prHabilita != null && prHabilita)
    		prPedido.habilitaBerco(prBerco);
    	else
    		prPedido.desabilitaBerco(prBerco);
    }
    
    /*private void updateBercoOld(PedidoAtracacao prPedido, KDBercosPA prBerco, Boolean prHabilita) {
    	Boolean lFlag = (prHabilita != null && prHabilita) ? Boolean.TRUE : Boolean.FALSE;
    	prPedido.enableDisableBerco(prBerco, lFlag);
    }*/

    public Long getId() {
    	return id;
    }

    public void setId(Long id) {
    	this.id = id;
    }

    public String getEta() {
    	return eta;
    }

    public void setEta(String eta) {
    	this.eta = eta;
    }

    public String getNor() {
    	return nor;
    }

    public void setNor(String nor) {
    	this.nor = nor;
    }

    public String getSaida() {
    	return saida;
    }

    public void setSaida(String saida) {
    	this.saida = saida;
    }

    public String getAtracacao() {
    	return atracacao;
    }

    public void setAtracacao(String atracacao) {
    	this.atracacao = atracacao;
    }

    public String getBloqueado() {
    	return bloqueado;
    }

    public void setBloqueado(String bloqueado) {
    	this.bloqueado = bloqueado;
    }

    public String getCancelado() {
    	return cancelado;
    }

    public void setCancelado(String cancelado) {
    	this.cancelado = cancelado;
    }

    public String getLiberado() {
    	return liberado;
    }

    public void setLiberado(String liberado) {
    	this.liberado = liberado;
    }

    public String getDuv() {
    	return duv;
    }

    public void setDuv(String duv) {
    	this.duv = duv;
    }

    public String getEscala() {
    	return escala;
    }

    public void setEscala(String escala) {
    	this.escala = escala;
    }

    public String getCancelamento() {
    	return cancelamento;
    }

    public void setCancelamento(String cancelamento) {
    	this.cancelamento = cancelamento;
    }

    public Double getCaladoIn() {
    	return caladoIn;
    }

    public void setCaladoIn(Double caladoIn) {
    	this.caladoIn = caladoIn;
    }

    public Double getCaladoOut() {
    	return caladoOut;
    }

    public void setCaladoOut(Double caladoOut) {
    	this.caladoOut = caladoOut;
    }

    public String getNroImportacao() {
    	return nroImportacao;
    }

    public void setNroImportacao(String nroImportacao) {
    	this.nroImportacao = nroImportacao;
    }

    public String getNroExportacao() {
    	return nroExportacao;
    }

    public void setNroExportacao(String nroExportacao) {
    	this.nroExportacao = nroExportacao;
    }

    public Long getUsuarioIdCan() {
    	return usuarioIdCan;
    }

    public void setUsuarioIdCan(Long usuarioIdCan) {
    	this.usuarioIdCan = usuarioIdCan;
    }

    public Long getUsuarioIdFlu() {
    	return usuarioIdFlu;
    }

    public void setUsuarioIdFlu(Long usuarioIdFlu) {
    	this.usuarioIdFlu = usuarioIdFlu;
    }

    public Long getFluxoGrupoId() {
    	return fluxoGrupoId;
    }

    public void setFluxoGrupoId(Long fluxoGrupoId) {
    	this.fluxoGrupoId = fluxoGrupoId;
    }

    public Long getNavioMovimentoId() {
    	return navioMovimentoId;
    }

    public void setNavioMovimentoId(Long navioMovimentoId) {
    	this.navioMovimentoId = navioMovimentoId;
    }

    public Long getPedidoAtracacaoId() {
    	return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
    	this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Long getPortoIdOri() {
    	return portoIdOri;
    }

    public void setPortoIdOri(Long portoIdOri) {
    	this.portoIdOri = portoIdOri;
    }

    public Long getPortoIdDes() {
    	return portoIdDes;
    }

    public void setPortoIdDes(Long portoIdDes) {
    	this.portoIdDes = portoIdDes;
    }

    public Long getPortoIdPro() {
    	return portoIdPro;
    }

    public void setPortoIdPro(Long portoIdPro) {
    	this.portoIdPro = portoIdPro;
    }

    public Long getPiClubId() {
    	return piClubId;
    }

    public void setPiClubId(Long piClubId) {
    	this.piClubId = piClubId;
    }

    public Long getArmadorId() {
    	return armadorId;
    }

    public void setArmadorId(Long armadorId) {
    	this.armadorId = armadorId;
    }

    public Long getAfretadorId() {
    	return afretadorId;
    }

    public void setAfretadorId(Long afretadorId) {
    	this.afretadorId = afretadorId;
    }

    public Long getAgenciaId() {
    	return agenciaId;
    }

    public void setAgenciaId(Long agenciaId) {
    	this.agenciaId = agenciaId;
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

    public String getViewportoIdOri() {
    	return viewportoIdOri;
    }

    public void setViewportoIdOri(String viewportoIdOri) {
    	this.viewportoIdOri = viewportoIdOri;
    }

    public String getViewportoIdDes() {
    	return viewportoIdDes;
    }

    public void setViewportoIdDes(String viewportoIdDes) {
    	this.viewportoIdDes = viewportoIdDes;
    }

    public String getViewportoIdPro() {
    	return viewportoIdPro;
    }

    public void setViewportoIdPro(String viewportoIdPro) {
    	this.viewportoIdPro = viewportoIdPro;
    }

    public String getViewarmadorId() {
    	return viewarmadorId;
    }

    public void setViewarmadorId(String viewarmadorId) {
    	this.viewarmadorId = viewarmadorId;
    }

    public String getViewagenciaId() {
    	return viewagenciaId;
    }

    public void setViewagenciaId(String viewagenciaId) {
    	this.viewagenciaId = viewagenciaId;
    }

    public String getViewpiClubId() {
    	return viewpiClubId;
    }

    public void setViewpiClubId(String viewpiClubId) {
    	this.viewpiClubId = viewpiClubId;
    }

    public String getViewafretadorId() {
    	return viewafretadorId;
    }

    public void setViewafretadorId(String viewafretadorId) {
    	this.viewafretadorId = viewafretadorId;
    }

    public String getViewdescricao() {
    	return viewdescricao;
    }

    public void setViewdescricao(String viewdescricao) {
    	this.viewdescricao = viewdescricao;
    }

    public KDEstado getEstado() {
    	return estado;
    }

    public void setEstado(KDEstado estado) {
    	this.estado = estado;
    }

    public KDCategoria getCategoria() {
    	return categoria;
    }

    public void setCategoria(KDCategoria categoria) {
    	this.categoria = categoria;
    }

    public KDModalidade getModalidade() {
    	return modalidade;
    }

    public void setModalidade(KDModalidade modalidade) {
    	this.modalidade = modalidade;
    }

    public KDFinalidade getObjetivoAtracacao() {
    	return objetivoAtracacao;
    }

    public void setObjetivoAtracacao(KDFinalidade objetivoAtracacao) {
    	this.objetivoAtracacao = objetivoAtracacao;
    }

    public String getViewbordo() {
    	return viewbordo;
    }

    public void setViewbordo(String viewbordo) {
    	this.viewbordo = viewbordo;
    }

    public String getViewestado() {
    	return viewestado;
    }

    public void setViewestado(String viewestado) {
    	this.viewestado = viewestado;
    }

    public String getViewcategoria() {
    	return viewcategoria;
    }

    public void setViewcategoria(String viewcategoria) {
    	this.viewcategoria = viewcategoria;
    }

    public String getViewmodalidade() {
    	return viewmodalidade;
    }

    public void setViewmodalidade(String viewmodalidade) {
    	this.viewmodalidade = viewmodalidade;
    }

    public String getViewobjetivoAtracacao() {
    	return viewobjetivoAtracacao;
    }

    public void setViewobjetivoAtracacao(String viewobjetivoAtracacao) {
    	this.viewobjetivoAtracacao = viewobjetivoAtracacao;
    }

    public Integer getEquipamentos() {
    	return equipamentos;
    }

    public void setEquipamentos(Integer equipamentos) {
    	this.equipamentos = equipamentos;
    }

    public String getViewfluxoGrupoId() {
    	return viewfluxoGrupoId;
    }

    public void setViewfluxoGrupoId(String viewfluxoGrupoId) {
    	this.viewfluxoGrupoId = viewfluxoGrupoId;
    }

    public Double getTempo() {
    	return tempo;
    }

    public void setTempo(Double tempo) {
    	this.tempo = tempo;
    }

    public String getChegadaBarra() {
    	return chegadaBarra;
    }

    public void setChegadaBarra(String chegadaBarra) {
    	this.chegadaBarra = chegadaBarra;
    }

    public String getPrevisaoSaida() {
    	return previsaoSaida;
    }

    public void setPrevisaoSaida(String previsaoSaida) {
    	this.previsaoSaida = previsaoSaida;
    }

    public String getPrevisaoSaidaInterno() {
    	return previsaoSaidaInterno;
    }

    public void setPrevisaoSaidaInterno(String previsaoSaidaInterno) {
    	this.previsaoSaidaInterno = previsaoSaidaInterno;
    }

    public String getPrevisaoAtracacao() {
    	return previsaoAtracacao;
    }

    public void setPrevisaoAtracacao(String previsaoAtracacao) {
    	this.previsaoAtracacao = previsaoAtracacao;
    }

    public KDSituacao getSituacao() {
    	return situacao;
    }

    public void setSituacao(KDSituacao situacao) {
    	this.situacao = situacao;
    }

    public String getViewsituacao() {
    	return viewsituacao;
    }

    public void setViewsituacao(String viewsituacao) {
    	this.viewsituacao = viewsituacao;
    }

    public String getViewusuarioCreatedId() {
    	return viewusuarioCreatedId;
    }

    public void setViewusuarioCreatedId(String viewusuarioCreatedId) {
    	this.viewusuarioCreatedId = viewusuarioCreatedId;
    }

    public String getObservacao() {
    	return observacao;
    }

    public void setObservacao(String observacao) {
    	this.observacao = observacao;
    }

    public String getViewsiscargaArmador() {
    	return viewsiscargaArmador;
    }

    public void setViewsiscargaArmador(String viewsiscargaArmador) {
    	this.viewsiscargaArmador = viewsiscargaArmador;
    }

    public KDNivelSeguranca getNivelSeguranca() {
    	return nivelSeguranca;
    }

    public void setNivelSeguranca(KDNivelSeguranca nivelSeguranca) {
    	this.nivelSeguranca = nivelSeguranca;
    }

    public String getViewnivelSeguranca() {
    	return viewnivelSeguranca;
    }

    public void setViewnivelSeguranca(String viewnivelSeguranca) {
    	this.viewnivelSeguranca = viewnivelSeguranca;
    }

    public Long getLinhaServicoId() {
    	return linhaServicoId;
    }

    public void setLinhaServicoId(Long linhaServicoId) {
    	this.linhaServicoId = linhaServicoId;
    }

    public String getViewlinhaServicoId() {
    	return viewlinhaServicoId;
    }

    public void setViewlinhaServicoId(String viewlinhaServicoId) {
    	this.viewlinhaServicoId = viewlinhaServicoId;
    }

    public String getImo() {
    	return imo;
    }

    public void setImo(String imo) {
    	this.imo = imo;
    }

    public KDAreaFundeio getAreaFundeio() {
    	return areaFundeio;
    }

    public String getViewareaFundeio() {
    	return viewareaFundeio;
    }

    public void setAreaFundeio(KDAreaFundeio areaFundeio) {
    	this.areaFundeio = areaFundeio;
    }

    public void setViewareaFundeio(String viewareaFundeio) {
    	this.viewareaFundeio = viewareaFundeio;
    }

	public KDTipoEquipamento getTipoEquipamento() {
		return tipoEquipamento;
	}

	public void setTipoEquipamento(KDTipoEquipamento tipoEquipamento) {
		this.tipoEquipamento = tipoEquipamento;
	}

	public Boolean getKdEquipamento1() {
		return kdEquipamento1;
	}

	public void setKdEquipamento1(Boolean kdEquipamento1) {
		this.kdEquipamento1 = kdEquipamento1;
	}

	public Boolean getKdEquipamento2() {
		return kdEquipamento2;
	}

	public void setKdEquipamento2(Boolean kdEquipamento2) {
		this.kdEquipamento2 = kdEquipamento2;
	}

	public Boolean getKdEquipamento3() {
		return kdEquipamento3;
	}

	public void setKdEquipamento3(Boolean kdEquipamento3) {
		this.kdEquipamento3 = kdEquipamento3;
	}

	public Boolean getKdEquipamento4() {
		return kdEquipamento4;
	}

	public void setKdEquipamento4(Boolean kdEquipamento4) {
		this.kdEquipamento4 = kdEquipamento4;
	}

	public Boolean getKdEquipamento5() {
		return kdEquipamento5;
	}

	public void setKdEquipamento5(Boolean kdEquipamento5) {
		this.kdEquipamento5 = kdEquipamento5;
	}

	public Boolean getKdEquipamento6() {
		return kdEquipamento6;
	}

	public void setKdEquipamento6(Boolean kdEquipamento6) {
		this.kdEquipamento6 = kdEquipamento6;
	}

	public Long getAgenciaProtId() {
		return agenciaProtId;
	}

	public void setAgenciaProtId(Long agenciaProtId) {
		this.agenciaProtId = agenciaProtId;
	}

	public KDBordoPA getBordoEquip() {
		return bordoEquip;
	}

	public void setBordoEquip(KDBordoPA bordoEquip) {
		this.bordoEquip = bordoEquip;
	}

	public Integer getAtracacoes() {
		return atracacoes;
	}

	public void setAtracacoes(Integer atracacoes) {
		this.atracacoes = atracacoes;
	}

	public Integer getAbastecimento() {
		return abastecimento;
	}

	public void setAbastecimento(Integer abastecimento) {
		this.abastecimento = abastecimento;
	}

	public Integer getAtracacaoParcial() {
		return atracacaoParcial;
	}

	public void setAtracacaoParcial(Integer atracacaoParcial) {
		this.atracacaoParcial = atracacaoParcial;
	}

	public KDBordoPA getBordoPreferencial() {
		return bordoPreferencial;
	}

	public void setBordoPreferencial(KDBordoPA bordoPreferencial) {
		this.bordoPreferencial = bordoPreferencial;
	}

	public Integer getHorasPreparativas() {
		return horasPreparativas;
	}

	public void setHorasPreparativas(Integer horasPreparativas) {
		this.horasPreparativas = horasPreparativas;
	}

	public Integer getBercos() {
		return bercos;
	}

	public void setBercos(Integer bercos) {
		this.bercos = bercos;
	}

	public KDShipType getShipType() {
		return shipType;
	}

	public void setShipType(KDShipType shipType) {
		this.shipType = shipType;
	}

	public String getViewagenciaProtId() {
		return viewagenciaProtId;
	}

	public void setViewagenciaProtId(String viewagenciaProtId) {
		this.viewagenciaProtId = viewagenciaProtId;
	}

	public Boolean getKdB099A() {
		return kdB099A;
	}

	public void setKdB099A(Boolean kdB099A) {
		this.kdB099A = kdB099A;
	}

	public Boolean getKdB100A() {
		return kdB100A;
	}

	public void setKdB100A(Boolean kdB100A) {
		this.kdB100A = kdB100A;
	}

	public Boolean getKdB101A() {
		return kdB101A;
	}

	public void setKdB101A(Boolean kdB101A) {
		this.kdB101A = kdB101A;
	}

	public Boolean getKdB102A() {
		return kdB102A;
	}

	public void setKdB102A(Boolean kdB102A) {
		this.kdB102A = kdB102A;
	}

	public Boolean getKdB103A() {
		return kdB103A;
	}

	public void setKdB103A(Boolean kdB103A) {
		this.kdB103A = kdB103A;
	}

	public Boolean getKdB104A() {
		return kdB104A;
	}

	public void setKdB104A(Boolean kdB104A) {
		this.kdB104A = kdB104A;
	}

	public Boolean getKdB105A() {
		return kdB105A;
	}

	public void setKdB105A(Boolean kdB105A) {
		this.kdB105A = kdB105A;
	}

	public Boolean getKdB106A() {
		return kdB106A;
	}

	public void setKdB106A(Boolean kdB106A) {
		this.kdB106A = kdB106A;
	}

	public Boolean getKdB108A() {
		return kdB108A;
	}

	public void setKdB108A(Boolean kdB108A) {
		this.kdB108A = kdB108A;
	}

	public Boolean getKdB106B() {
		return kdB106B;
	}

	public void setKdB106B(Boolean kdB106B) {
		this.kdB106B = kdB106B;
	}

}
