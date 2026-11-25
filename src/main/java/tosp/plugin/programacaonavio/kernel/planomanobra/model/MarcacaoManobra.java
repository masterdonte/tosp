package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import java.util.ArrayList;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.conode.CoNode;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDMotivoDesatracacao;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento.KDDirecao;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio.KDBordo;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".MarcacaoManobra")
@Table(schema = ConstantEmap.SCHEMA)
public class MarcacaoManobra extends CoEntity {
	
    public enum KDTipoManobra {
        kdAtracacao, kdDesatracacao, kdPermutacao, kdAtracacaoFundeio, kdDesatracacaoFundeio;
    }

    public enum KDEstado {
        kdProposto, kdValidado, kdReprovado, kdAprovado, kdABordo, kdEfetivado, kdCancelado
    }
    
    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "marcacaomanobra_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @Column(name = "empresaobjetoid")
    private Long praticoId;

    @NotNull(message = "pedidoatracacao.notnull")
    private Long pedidoAtracacaoId;

    @Temporal(TemporalType.TIMESTAMP)
    private Date efetivacaoManobra;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date estadoData;
    
    @NotNull(message = "previsaopob.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date previsaoPOB;
    
    @Size(max = 30, message = "tipoamarracao.size")
    private String tipoAmarracao;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date abordoPOB;
    
    @Size(max = 256, message = "observacao.size")
    private String observacao;
    
    @NotNull(message = "bordo.notnull")
    private KDBordo bordo;
        
    private Long fluxoGrupoDestinoId;
    private Double caladoEntrada;
    private Double caladoSaida;
    private KDEstado estado;
    private Long tipoCancelamento;
      
    private KDTipoManobra tipoManobra;
    
    @Column(name = "motivocanrep")
    private String motivo; //motivo cancelamento ou reprovacao
    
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
    private KDDirecao posicaoDirecaoProa;    
    private Double posicaoCabecoIdPopa;
    private Double posicaoDistanciaPopa;
    private KDDirecao posicaoDirecaoPopa;
    
    @Column(name = "desatracimprodutiva")
    private Boolean improdutivo;// marcado se a manobra de desatracacao foi por improdutividade 
    private KDMotivoDesatracacao motivoDesatracacao;
           
    private Long empresaAmarracaoId;
    private Long operacaoNavioId;
    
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

    public Date getEfetivacaoManobra() {
        return efetivacaoManobra;
    }

    public void setEfetivacaoManobra(Date efetivacaoManobra) {
        this.efetivacaoManobra = efetivacaoManobra;
    }

    public KDEstado getEstado() {
        return estado;
    }

    public void setEstado(KDEstado estado) {
        this.estado = estado;
        this.setEstadoData(new Date());
    }
    
    public void setTipoCancelamento(Long tipoCancelamento) {
    	this.tipoCancelamento = tipoCancelamento;    	
    }
    
    public Long getTipoCancelamento() {
    	return tipoCancelamento;
    }

    public Date getEstadoData() {
        return estadoData;
    }

    public void setEstadoData(Date estadoData) {
        this.estadoData = estadoData;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Date getPrevisaoPOB() {
        return previsaoPOB;
    }

    public void setPrevisaoPOB(Date previsaoPOB) {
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

    public Date getAbordoPOB() {
        return abordoPOB;
    }

    public void setAbordoPOB(Date abordoPOB) {
        this.abordoPOB = abordoPOB;
    }

    public KDBordo getBordo() {
        return bordo;
    }

    public void setBordo(KDBordo bordo) {
        this.bordo = bordo;
    }

    public boolean isAtracacao() {
        return KDTipoManobra.kdAtracacao.equals(tipoManobra) || KDTipoManobra.kdAtracacaoFundeio.equals(tipoManobra);
    }

    public boolean isDesatracacao() {
        return KDTipoManobra.kdDesatracacao.equals(tipoManobra)|| KDTipoManobra.kdDesatracacaoFundeio.equals(tipoManobra);
    }
    
    public boolean isDesatracacaoDefinitiva() {
        return KDTipoManobra.kdDesatracacao.equals(tipoManobra);
    }
    
    public boolean isDesatracacaoFundeio() {
        return KDTipoManobra.kdDesatracacaoFundeio.equals(tipoManobra);
    }
    
    public boolean isShift() {
        return KDTipoManobra.kdPermutacao.equals(tipoManobra);
    }

    public boolean isEfetivado() {
        return KDEstado.kdEfetivado.equals(estado);
    }

    public boolean isABordo() {
        return KDEstado.kdABordo.equals(estado);
    }
    
    public boolean isCancelado() {
        return KDEstado.kdCancelado.equals(estado);
    }

    public boolean isAtracaoOuDesatracao() {
        return isAtracacao() || isDesatracacao();
    }
    
    public boolean isMudancaEstado(MarcacaoManobra prMarcacaoOld) {
        return !this.getEstado().equals(prMarcacaoOld.getEstado());
    }
    
    public boolean isMudancaManobra(MarcacaoManobra prMarcacaoOld) {
        return !this.getTipoManobra().equals(prMarcacaoOld.getTipoManobra());
    }
    
    public boolean isStateBeforePOB() {
        return this.getEstado().ordinal() < KDEstado.kdABordo.ordinal();
    }
    
    public boolean isManobraFundeio() {
    	return KDTipoManobra.kdAtracacaoFundeio.equals(tipoManobra)|| KDTipoManobra.kdDesatracacaoFundeio.equals(tipoManobra);
    }
    
    public Long getEmpresaAmarracaoId() {
		return empresaAmarracaoId;
	}

	public void setEmpresaAmarracaoId(Long empresaAmarracaoId) {
		this.empresaAmarracaoId = empresaAmarracaoId;
	}	

	public Long getFluxoGrupoDestinoId() {
		return fluxoGrupoDestinoId;
	}

	public void setFluxoGrupoDestinoId(Long fluxoGrupoDestinoId) {
		this.fluxoGrupoDestinoId = fluxoGrupoDestinoId;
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

	public KDDirecao getPosicaoDirecaoProa() {
		return posicaoDirecaoProa;
	}

	public void setPosicaoDirecaoProa(KDDirecao posicaoDirecaoProa) {
		this.posicaoDirecaoProa = posicaoDirecaoProa;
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

	public KDDirecao getPosicaoDirecaoPopa() {
		return posicaoDirecaoPopa;
	}

	public void setPosicaoDirecaoPopa(KDDirecao posicaoDirecaoPopa) {
		this.posicaoDirecaoPopa = posicaoDirecaoPopa;
	}

	public Boolean getImprodutivo() {
		return improdutivo;
	}

	public void setImprodutivo(Boolean improdutivo) {
		this.improdutivo = improdutivo;
	}

	public KDMotivoDesatracacao getMotivoDesatracacao() {
		return motivoDesatracacao;
	}

	public void setMotivoDesatracacao(KDMotivoDesatracacao motivoDesatracacao) {
		this.motivoDesatracacao = motivoDesatracacao;
	}

	public Long getOperacaoNavioId() {
		return operacaoNavioId;
	}

	public void setOperacaoNavioId(Long operacaoNavioId) {
		this.operacaoNavioId = operacaoNavioId;
	}

	public boolean isValidState(CoEntity prCoEntityOld, KDPersistence prkdPersistence) {

        if (!super.isValidState(prCoEntityOld, prkdPersistence)) {
            return false;
        }

        MarcacaoManobra lMarcacaoManobraOld = (MarcacaoManobra) prCoEntityOld;
        boolean lEstadoValido = Boolean.FALSE;

        if (prkdPersistence.equals(KDPersistence.kdState) || prkdPersistence.equals(KDPersistence.kdUpdate)) {
            if (lMarcacaoManobraOld.getEstado() == null && this.getEstado() == null) {
                lEstadoValido = Boolean.TRUE;
            } else {

                if (lMarcacaoManobraOld.getEstado() == this.getEstado()) {
                    lEstadoValido = Boolean.TRUE;
                } else {

                    KDEstado lAnterior = lMarcacaoManobraOld.getEstado() != null ? KDEstado.values()[lMarcacaoManobraOld.getEstado().ordinal()] : null;
                    KDEstado lProximo = this.getEstado() != null ? KDEstado.values()[this.getEstado().ordinal()] : null;
                    CoNode<KDEstado> lNode = new CoNode<KDEstado>(lAnterior, lProximo);
                    ArrayList<CoNode<KDEstado>> lAnteriorProximo = new ArrayList<CoNode<KDEstado>>();

                    // Null
                    lAnteriorProximo.add(new CoNode<KDEstado>(null, KDEstado.kdProposto));
                    // Proposto
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdProposto, KDEstado.kdValidado));

                    // Validado
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdValidado, KDEstado.kdProposto));
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdValidado, KDEstado.kdAprovado));
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdValidado, KDEstado.kdReprovado));

                    // Aprovado
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdAprovado, KDEstado.kdProposto));
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdAprovado, KDEstado.kdABordo));
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdAprovado, KDEstado.kdCancelado));

                    // Reprovado
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdReprovado, KDEstado.kdProposto));

                    // Efetivado
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdABordo, KDEstado.kdEfetivado));

                    lEstadoValido = lAnteriorProximo.contains(lNode);
                }
            }
        }

        return lEstadoValido;
    }
	
	/*
	private String posicaoPopa;
    private String posicaoProa;    
    private Integer amarracaoPopa;
    private Integer amarracaoProa;  
    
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
    
    */

}
