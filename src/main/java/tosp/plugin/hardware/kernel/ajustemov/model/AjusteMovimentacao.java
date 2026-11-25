package tosp.plugin.hardware.kernel.ajustemov.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".AjusteMovimentacao")
@Table(schema = ConstantEmap.SCHEMA)
public class AjusteMovimentacao extends CoEntity {

    public enum KDEstorno {kdAcrescimo, kdDecrescimo}

    public enum KDEstado {kdProposto, kdProcessado}

    @Id
    @Column(name = "id", nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "ajustmov_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "naviomovimento.notnull")
    private Long navioMovimentoId;

    @NotNull(message = "ErroFluxoNaoDefinido")
    private Long fluxoMercadoriaEntradaId;

    @NotNull(message = "qtdEstorno.notNull")
    private Double qtdEstorno;

    @NotNull(message = "erroTipoEstornoIndefinido")
    @Enumerated(EnumType.ORDINAL)
    private KDEstorno tipoEstorno;

    @Enumerated(EnumType.ORDINAL)
    private KDEstado estado;

    @NotNull(message = "qtdAjustada.notNull")
    private Double qtdEntradaAjustada;
    private Double qtdEntradaAnterior;    
    private Double qtdSaidaAjustada;
    private Double qtdSaidaAnterior;
    private Long coReverseEntradaId;
    private Long coReverseSaidaId;
    private Long fluxoMercadoriaSaidaId;
    
    @NotNull(message = "erroMercadoriaNaoDefinido")
    private Long mercadoriaId;

    @NotNull(message = "motivo.notnull")
    private Long motivoId;
    
    @Column(name = "usuarioAprovadorId")
    private Long aprovadorId;
    
	@Transient
    private String senhaAprovador;
	
	@Temporal(TemporalType.TIMESTAMP)
    private Date cancelado;
	private Long coreverseEntIdDel;
	private Long coreverseSaiIdDel;	

   /* @Transient
    @NotNull(message = "errorCoReverseType")
    private Long coReverseTypeId; */   
    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Long getFluxoMercadoriaEntradaId() {
        return fluxoMercadoriaEntradaId;
    }

    public void setFluxoMercadoriaEntradaId(Long fluxoMercadoriaEntradaId) {
        this.fluxoMercadoriaEntradaId = fluxoMercadoriaEntradaId;
    }

    public Long getFluxoMercadoriaSaidaId() {
        return fluxoMercadoriaSaidaId;
    }

    public void setFluxoMercadoriaSaidaId(Long fluxoMercadoriaSaidaId) {
        this.fluxoMercadoriaSaidaId = fluxoMercadoriaSaidaId;
    }

    public Double getQtdEntradaAjustada() {
        return qtdEntradaAjustada;
    }

    public void setQtdEntradaAjustada(Double qtdEntradaAjustada) {
        this.qtdEntradaAjustada = qtdEntradaAjustada;
    }

    public Double getQtdEntradaAnterior() {
        return qtdEntradaAnterior;
    }

    public void setQtdEntradaAnterior(Double qtdEntradaAnterior) {
        this.qtdEntradaAnterior = qtdEntradaAnterior;
    }

    public Double getQtdSaidaAjustada() {
        return qtdSaidaAjustada;
    }

    public void setQtdSaidaAjustada(Double qtdSaidaAjustada) {
        this.qtdSaidaAjustada = qtdSaidaAjustada;
    }

    public Double getQtdSaidaAnterior() {
        return qtdSaidaAnterior;
    }

    public void setQtdSaidaAnterior(Double qtdSaidaAnterior) {
        this.qtdSaidaAnterior = qtdSaidaAnterior;
    }    

    public Long getNavioMovimentoId() {
        return navioMovimentoId;
    }

    public void setNavioMovimentoId(Long navioMovimentoId) {
        this.navioMovimentoId = navioMovimentoId;
    }

    public Long getCoReverseEntradaId() {
        return coReverseEntradaId;
    }

    public void setCoReverseEntradaId(Long coReverseEntradaId) {
        this.coReverseEntradaId = coReverseEntradaId;
    }

    public Long getCoReverseSaidaId() {
        return coReverseSaidaId;
    }

    public void setCoReverseSaidaId(Long coReverseSaidaId) {
        this.coReverseSaidaId = coReverseSaidaId;
    }

    public Double getQtdEstorno() {
        return qtdEstorno;
    }

    public void setQtdEstorno(Double qtdEstorno) {
        this.qtdEstorno = qtdEstorno;
    }

    public KDEstorno getTipoEstorno() {
        return tipoEstorno;
    }

    public void setTipoEstorno(KDEstorno tipoEstorno) {
        this.tipoEstorno = tipoEstorno;
    }

    public KDEstado getEstado() {
        return estado;
    }

    public void setEstado(KDEstado estado) {
        this.estado = estado;
    }
    
    public Long getMercadoriaId() {
		return mercadoriaId;
	}

	public void setMercadoriaId(Long mercadoriaId) {
		this.mercadoriaId = mercadoriaId;
	}

	public Long getMotivoId() {
		return motivoId;
	}

	public void setMotivoId(Long motivoId) {
		this.motivoId = motivoId;
	}

	public Long getAprovadorId() {
		return aprovadorId;
	}

	public void setAprovadorId(Long aprovadorId) {
		this.aprovadorId = aprovadorId;
	}

	public String getSenhaAprovador() {
		return senhaAprovador;
	}

	public void setSenhaAprovador(String senhaAprovador) {
		this.senhaAprovador = senhaAprovador;
	}
	
	public boolean isEstornoPossivel() {
		if(tipoEstorno == KDEstorno.kdDecrescimo && qtdEstorno.intValue() >= qtdEntradaAnterior.intValue())
			return false;		
		return true;
	}	
	//XXX Remover esses metodos	
	public String getFluxoMercEntIdStr() {
        if (fluxoMercadoriaEntradaId == null) {
            return null;
        }
        return fluxoMercadoriaEntradaId.toString();
    }

    public String getFluxoMercSaiIdStr() {
        if (fluxoMercadoriaSaidaId == null) {
            return null;
        }
        return fluxoMercadoriaSaidaId.toString();
    }

    public String getQtdEntAjustadaStr() {
        if (qtdEntradaAjustada == null) {
            return null;
        }
        return qtdEntradaAjustada.intValue() + "";
    }

    public String getQtdSaidAjustadaStr() {
        if (qtdSaidaAjustada == null) {
            return null;
        }
        return qtdSaidaAjustada.intValue() + "";
    }
    
    public String getQtdEntAjustadaStr1() {
        if (qtdEntradaAjustada == null) {
            return null;
        }
        return qtdEntradaAjustada.intValue() + "";
    }

    public String getQtdSaidAjustadaStr1() {
        if (qtdSaidaAjustada == null) {
            return null;
        }
        return qtdSaidaAjustada.intValue() + "";
    }

    
	public Long getCoreverseEntIdDel() {
		return coreverseEntIdDel;
	}

	public void setCoreverseEntIdDel(Long coreverseEntIdDel) {
		this.coreverseEntIdDel = coreverseEntIdDel;
	}

	public Long getCoreverseSaiIdDel() {
		return coreverseSaiIdDel;
	}

	public void setCoreverseSaiIdDel(Long coreverseSaiIdDel) {
		this.coreverseSaiIdDel = coreverseSaiIdDel;
	}

	public Date getCancelado() {
		return cancelado;
	}

	public void setCancelado(Date cancelado) {
		this.cancelado = cancelado;
	}
	
	public String getQtdEntradaAnteriorStr() {
		if (qtdEntradaAnterior == null) {
            return null;
        }
        return qtdEntradaAnterior.intValue() + "";     
    }
	
	public String getQtdSaidaAnteriorStr() {
		if (qtdSaidaAnterior == null) {
            return null;
        }
        return qtdSaidaAnterior.intValue() + "";
    }
	
	public boolean isProcessado() {
		return this.estado.equals(KDEstado.kdProcessado);
	}

	public boolean isProposto() {
		return this.estado.equals(KDEstado.kdProposto);
	}
	
}
