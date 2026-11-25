package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import org.apache.commons.lang.StringUtils;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDMotivoDesatracacao;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra.KDEstado;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra.KDTipoManobra;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento.KDDirecao;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio.KDBordo;

@SuppressWarnings("serial")
public class MarcacaoManobraDTO extends CoEntityDTO {

    private Long id;
    private Long praticoId;
    private Long pedidoAtracacaoId;
    private Long fluxoGrupoDestinoId;
    private Integer amarracaoPopa;
    private Integer amarracaoProa;
    private Double caladoEntrada;
    private Double caladoSaida;
    private String efetivacaoManobra;
    private KDEstado estado;
    
    private String estadoData;
    private String observacao;
    private String posicaoPopa;
    private String posicaoProa;
    private String previsaoPOB;
    private String tipoAmarracao;
    private KDTipoManobra tipoManobra;
    private String abordoPOB;
    private KDBordo bordo;
    private Long empresaAmarracaoId;
    private Long operacaoNavioId;
    
    private String viewpraticoId;
    private String viewpedidoAtracacaoId;
    private String viewestado;
    private String viewtipoManobra;
    private String viewbordo;    
    private String viewfluxoGrupoId;
    private String viewfluxoGrupoDestinoId;
    
    private Long tipoCancelamento;
    private String motivo;
    private Long cabecoProaIdLan;
    private Long cabecoProaIdTra;
    private Long cabecoProaIdEsp;    
    private Long cabecoPopaIdLan;
    private Long cabecoPopaIdTra;
    private Long cabecoPopaIdEsp;    
    private Double cabecoProaQtdLan;
    private Double cabecoProaQtdTra;
    private Double cabecoProaQtdEsp;    
    private Double cabecoPopaQtdLan;
    private Double cabecoPopaQtdTra;
    private Double cabecoPopaQtdEsp;    
    private Double posicaoCabecoIdProa;
    private Double posicaoDistanciaProa;       
    private Double posicaoCabecoIdPopa;
    private Double posicaoDistanciaPopa;
    private KDDirecao posicaoDirecaoProa;
    private KDDirecao posicaoDirecaoPopa;    
    private String viewposicaoDirecaoProa;    
    private String viewposicaoDirecaoPopa;    
    private String viewtipoCancelamento;
    
    private Boolean improdutivo;
    private KDMotivoDesatracacao motivoDesatracacao;
    private String viewmotivoDesatracacao;
 
    private String viewempresaAmarracaoId;

    public MarcacaoManobraDTO() {
        super();
    }

    public MarcacaoManobraDTO(String prCulture) {
        this(new MarcacaoManobra(), prCulture);
    }

    public MarcacaoManobraDTO(MarcacaoManobra prMarcacaoManobra, String prCulture) {
        super(prMarcacaoManobra, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPraticoId() {
        return praticoId;
    }

    public void setPraticoId(Long praticoId) {
        this.praticoId = praticoId;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Integer getAmarracaoPopa() {
        return amarracaoPopa;
    }

    public void setAmarracaoPopa(Integer amarracaoPopa) {
        this.amarracaoPopa = amarracaoPopa;
    }

    public Integer getAmarracaoProa() {
        return amarracaoProa;
    }

    public void setAmarracaoProa(Integer amarracaoProa) {
        this.amarracaoProa = amarracaoProa;
    }

    public Double getCaladoEntrada() {
        return caladoEntrada;
    }

    public void setCaladoEntrada(Double caladoEntrada) {
        this.caladoEntrada = caladoEntrada;
    }

    public Double getCaladoSaida() {
        return caladoSaida;
    }

    public void setCaladoSaida(Double caladoSaida) {
        this.caladoSaida = caladoSaida;
    }

    public String getEfetivacaoManobra() {
        return efetivacaoManobra;
    }

    public void setEfetivacaoManobra(String efetivacaoManobra) {
        this.efetivacaoManobra = efetivacaoManobra;
    }

    public KDEstado getEstado() {
        return estado;
    }

    public void setEstado(KDEstado estado) {
        this.estado = estado;
    }

    public void setTipoCancelamento(Long tipoCancelamento) {
        this.tipoCancelamento = tipoCancelamento;
    }

    public Long getTipoCancelamento() {
        return tipoCancelamento;
    }
    
    public String getEstadoData() {
        return estadoData;
    }
    
    public void setEstadoData(String estadoData) {
        this.estadoData = estadoData;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getAbordoPOB() {
        return abordoPOB;
    }

    public void setAbordoPOB(String abordoPOB) {
        this.abordoPOB = abordoPOB;
    }

    public String getPosicaoPopa() {
        return posicaoPopa;
    }

    public void setPosicaoPopa(String posicaoPopa) {
        this.posicaoPopa = posicaoPopa;
    }

    public String getPosicaoProa() {
        return posicaoProa;
    }

    public void setPosicaoProa(String posicaoProa) {
        this.posicaoProa = posicaoProa;
    }

    public String getPrevisaoPOB() {
        return previsaoPOB;
    }

    public void setPrevisaoPOB(String previsaoPOB) {
        this.previsaoPOB = previsaoPOB;
    }

    public String getTipoAmarracao() {
        return tipoAmarracao;
    }

    public void setTipoAmarracao(String tipoAmarracao) {
        this.tipoAmarracao = tipoAmarracao;
    }

    public KDTipoManobra getTipoManobra() {
        return tipoManobra;
    }

    public void setTipoManobra(KDTipoManobra tipoManobra) {
        this.tipoManobra = tipoManobra;
    }

    public String getViewpraticoId() {
        return viewpraticoId;
    }

    public void setViewpraticoId(String viewpraticoId) {
        this.viewpraticoId = viewpraticoId;
    }

    public String getViewpedidoAtracacaoId() {
        return viewpedidoAtracacaoId;
    }

    public void setViewpedidoAtracacaoId(String viewpedidoAtracacaoId) {
        this.viewpedidoAtracacaoId = viewpedidoAtracacaoId;
    }

    public String getViewestado() {
        return viewestado;
    }

    public void setViewestado(String viewestado) {
        this.viewestado = viewestado;
    }

    public String getViewtipoManobra() {
        return viewtipoManobra;
    }

    public void setViewtipoManobra(String viewtipoManobra) {
        this.viewtipoManobra = viewtipoManobra;
    }

    public KDBordo getBordo() {
        return bordo;
    }

    public void setBordo(KDBordo bordo) {
        this.bordo = bordo;
    }

    public Long getEmpresaAmarracaoId() {
		return empresaAmarracaoId;
	}

	public void setEmpresaAmarracaoId(Long empresaAmarracaoId) {
		this.empresaAmarracaoId = empresaAmarracaoId;
	}

	public String getViewbordo() {
        return viewbordo;
    }

    public void setViewbordo(String viewbordo) {
        this.viewbordo = viewbordo;
    }

	public String getViewfluxoGrupoId() {
		return viewfluxoGrupoId;
	}

	public void setViewfluxoGrupoId(String viewfluxoGrupoId) {
		this.viewfluxoGrupoId = viewfluxoGrupoId;
	}
	
	 	    
	public boolean isAtracacao(){
		return KDTipoManobra.kdAtracacao.equals(tipoManobra) || KDTipoManobra.kdAtracacaoFundeio.equals(tipoManobra);
    }
    
    public boolean isDesatracacao(){
    	return KDTipoManobra.kdDesatracacao.equals(tipoManobra)|| KDTipoManobra.kdDesatracacaoFundeio.equals(tipoManobra);
    }
    
    public boolean isShift(){
    	return KDTipoManobra.kdPermutacao.equals(tipoManobra);
    }
    
    public boolean isValidado(){
    	return this.getEstado().equals(KDEstado.kdValidado);
    }
    
    public boolean isAprovado(){
    	return this.getEstado().equals(KDEstado.kdAprovado);
    }
    
    public boolean isReprovado(){
    	return this.getEstado().equals(KDEstado.kdReprovado);
    }
    
    public boolean isEfetivado(){
    	return this.getEstado().equals(KDEstado.kdEfetivado);
    }

	public Long getFluxoGrupoDestinoId() {
		return fluxoGrupoDestinoId;
	}

	public void setFluxoGrupoDestinoId(Long fluxoGrupoDestinoId) {
		this.fluxoGrupoDestinoId = fluxoGrupoDestinoId;
	}

	public String getViewfluxoGrupoDestinoId() {
		return viewfluxoGrupoDestinoId;
	}

	public void setViewfluxoGrupoDestinoId(String viewfluxoGrupoDestinoId) {
		this.viewfluxoGrupoDestinoId = viewfluxoGrupoDestinoId;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public Long getCabecoProaIdLan() {
		return cabecoProaIdLan;
	}

	public void setCabecoProaIdLan(Long cabecoProaIdLan) {
		this.cabecoProaIdLan = cabecoProaIdLan;
	}

	public Long getCabecoProaIdTra() {
		return cabecoProaIdTra;
	}

	public void setCabecoProaIdTra(Long cabecoProaIdTra) {
		this.cabecoProaIdTra = cabecoProaIdTra;
	}

	public Long getCabecoProaIdEsp() {
		return cabecoProaIdEsp;
	}

	public void setCabecoProaIdEsp(Long cabecoProaIdEsp) {
		this.cabecoProaIdEsp = cabecoProaIdEsp;
	}

	public Long getCabecoPopaIdLan() {
		return cabecoPopaIdLan;
	}

	public void setCabecoPopaIdLan(Long cabecoPopaIdLan) {
		this.cabecoPopaIdLan = cabecoPopaIdLan;
	}

	public Long getCabecoPopaIdTra() {
		return cabecoPopaIdTra;
	}

	public void setCabecoPopaIdTra(Long cabecoPopaIdTra) {
		this.cabecoPopaIdTra = cabecoPopaIdTra;
	}

	public Long getCabecoPopaIdEsp() {
		return cabecoPopaIdEsp;
	}

	public void setCabecoPopaIdEsp(Long cabecoPopaIdEsp) {
		this.cabecoPopaIdEsp = cabecoPopaIdEsp;
	}

	public Double getCabecoProaQtdLan() {
		return cabecoProaQtdLan;
	}

	public void setCabecoProaQtdLan(Double cabecoProaQtdLan) {
		this.cabecoProaQtdLan = cabecoProaQtdLan;
	}

	public Double getCabecoProaQtdTra() {
		return cabecoProaQtdTra;
	}

	public void setCabecoProaQtdTra(Double cabecoProaQtdTra) {
		this.cabecoProaQtdTra = cabecoProaQtdTra;
	}

	public Double getCabecoProaQtdEsp() {
		return cabecoProaQtdEsp;
	}

	public void setCabecoProaQtdEsp(Double cabecoProaQtdEsp) {
		this.cabecoProaQtdEsp = cabecoProaQtdEsp;
	}

	public Double getCabecoPopaQtdLan() {
		return cabecoPopaQtdLan;
	}

	public void setCabecoPopaQtdLan(Double cabecoPopaQtdLan) {
		this.cabecoPopaQtdLan = cabecoPopaQtdLan;
	}

	public Double getCabecoPopaQtdTra() {
		return cabecoPopaQtdTra;
	}

	public void setCabecoPopaQtdTra(Double cabecoPopaQtdTra) {
		this.cabecoPopaQtdTra = cabecoPopaQtdTra;
	}

	public Double getCabecoPopaQtdEsp() {
		return cabecoPopaQtdEsp;
	}

	public void setCabecoPopaQtdEsp(Double cabecoPopaQtdEsp) {
		this.cabecoPopaQtdEsp = cabecoPopaQtdEsp;
	}

	public Double getPosicaoCabecoIdProa() {
		return posicaoCabecoIdProa;
	}

	public void setPosicaoCabecoIdProa(Double posicaoCabecoIdProa) {
		this.posicaoCabecoIdProa = posicaoCabecoIdProa;
	}

	public Double getPosicaoDistanciaProa() {
		return posicaoDistanciaProa;
	}

	public void setPosicaoDistanciaProa(Double posicaoDistanciaProa) {
		this.posicaoDistanciaProa = posicaoDistanciaProa;
	}

	public Double getPosicaoCabecoIdPopa() {
		return posicaoCabecoIdPopa;
	}

	public void setPosicaoCabecoIdPopa(Double posicaoCabecoIdPopa) {
		this.posicaoCabecoIdPopa = posicaoCabecoIdPopa;
	}

	public Double getPosicaoDistanciaPopa() {
		return posicaoDistanciaPopa;
	}

	public void setPosicaoDistanciaPopa(Double posicaoDistanciaPopa) {
		this.posicaoDistanciaPopa = posicaoDistanciaPopa;
	}

	public KDDirecao getPosicaoDirecaoProa() {
		return posicaoDirecaoProa;
	}

	public void setPosicaoDirecaoProa(KDDirecao posicaoDirecaoProa) {
		this.posicaoDirecaoProa = posicaoDirecaoProa;
	}

	public KDDirecao getPosicaoDirecaoPopa() {
		return posicaoDirecaoPopa;
	}

	public void setPosicaoDirecaoPopa(KDDirecao posicaoDirecaoPopa) {
		this.posicaoDirecaoPopa = posicaoDirecaoPopa;
	}

	public String getViewposicaoDirecaoProa() {
		return viewposicaoDirecaoProa;
	}

	public void setViewposicaoDirecaoProa(String viewposicaoDirecaoProa) {
		this.viewposicaoDirecaoProa = viewposicaoDirecaoProa;
	}

	public String getViewposicaoDirecaoPopa() {
		return viewposicaoDirecaoPopa;
	}

	public void setViewposicaoDirecaoPopa(String viewposicaoDirecaoPopa) {
		this.viewposicaoDirecaoPopa = viewposicaoDirecaoPopa;
	}
	
	public String getViewtipoCancelamento() {
		return viewtipoCancelamento;
	}

	public void setViewtipoCancelamento(String viewtipoCancelamento) {
		this.viewtipoCancelamento = viewtipoCancelamento;
	}

	public boolean checarCamposObrigatorios(){
		if(this.getCabecoPopaIdLan() == null       || this.getCabecoPopaIdTra() == null     || this.getCabecoPopaIdEsp() == null 
		 || this.getCabecoProaIdLan() == null      || this.getCabecoProaIdTra() == null     || this.getCabecoProaIdEsp() == null
		 || this.getCabecoPopaQtdLan() == null     || this.getCabecoPopaQtdTra() == null    || this.getCabecoPopaQtdEsp() == null
		 || this.getCabecoProaQtdLan() == null     || this.getCabecoProaQtdTra() == null    || this.getCabecoProaQtdEsp() == null
		 || this.getPosicaoCabecoIdProa() == null  || this.getPosicaoCabecoIdPopa() == null || this.getPosicaoDistanciaProa() == null
		 || this.getPosicaoDistanciaPopa() == null || this.getPosicaoDirecaoProa() == null  || this.getPosicaoDirecaoPopa() == null	
		 || this.getPraticoId() == null 		   || StringUtils.isBlank(this.getEfetivacaoManobra()))
			return false;
		else 
			return true;
	}

	public KDMotivoDesatracacao getMotivoDesatracacao() {
		return motivoDesatracacao;
	}

	public void setMotivoDesatracacao(KDMotivoDesatracacao motivoDesatracacao) {
		this.motivoDesatracacao = motivoDesatracacao;
	}

	public Boolean getImprodutivo() {
		return improdutivo;
	}

	public void setImprodutivo(Boolean improdutivo) {
		this.improdutivo = improdutivo;
	}

	public String getViewmotivoDesatracacao() {
		return viewmotivoDesatracacao;
	}

	public void setViewmotivoDesatracacao(String viewmotivoDesatracacao) {
		this.viewmotivoDesatracacao = viewmotivoDesatracacao;
	}

	public String getViewempresaAmarracaoId() {
		return viewempresaAmarracaoId;
	}

	public void setViewempresaAmarracaoId(String viewempresaAmarracaoId) {
		this.viewempresaAmarracaoId = viewempresaAmarracaoId;
	}

	public Long getOperacaoNavioId() {
		return operacaoNavioId;
	}

	public void setOperacaoNavioId(Long operacaoNavioId) {
		this.operacaoNavioId = operacaoNavioId;
	}
}
