package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.cohesivemechanism.conode.CoNode;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDBercosPA;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDBordoPA;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDCategoria;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDEquipamento;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDNivelSeguranca;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDShipType;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoEquipamento;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeio.KDAreaFundeio;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModalidade;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".PedidoAtracacao")
@Table(schema = ConstantEmap.SCHEMA)
public class PedidoAtracacao extends CoEntity {

    public enum KDEstado {
        kdProposto, kdEmLiberacao, kdLiberado, kdBloqueado, kdCancelado, kdEncerrado
    }

    public enum KDSituacao {
        kdAtracado, kdAncorado, kdEsperado, kdSemProntidao
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "pedidoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "eta.notnull")@Temporal(TemporalType.TIMESTAMP)
    private Date eta; // Informa data e hora de previsão de chegada do navio

    @Temporal(TemporalType.TIMESTAMP)
    private Date nor; // quando o navio está pronto

    @Temporal(TemporalType.TIMESTAMP)
    private Date bloqueado;

    @Temporal(TemporalType.TIMESTAMP)
    private Date cancelado;

    @Temporal(TemporalType.TIMESTAMP)
    private Date liberado;

    @Size(max = 20, message = "nroMovImp.size")
    private String nroImportacao;

    @Size(max = 20, message = "nroMovExp.size")
    private String nroExportacao;

    private String duv;

    @Size(max = 11, message = "escala.size")
    private String escala;

    private String cancelamento;

    @NotNull(message = "caladoin.notnull")@Min(value = 1, message = "erroCaladoInInvalido")
    private Double caladoIn;

    @NotNull(message = "caladoout.notnull")@Min(value = 1, message = "erroCaladoOutInvalido")
    private Double caladoOut;
    
    private KDEstado estado;

    @NotNull(message = "categoria.notnull")
    private KDCategoria categoria;

    @NotNull(message = "nivelseguranca.notnull")
    private KDNivelSeguranca nivelSeguranca;
    private KDModalidade modalidade;
    private KDFinalidade objetivoAtracacao;
    private KDAreaFundeio areaFundeio;   
    private KDShipType shipType;

    private Long usuarioIdCan;
    private Long usuarioIdFlu;
    private Long fluxoGrupoId;
    private Long navioMovimentoId;
    private Long pedidoAtracacaoId;
    private Long linhaServicoId;
    private Long portoIdDes;
    private Long afretadorId;
    private Long agenciaProtId;
    
    @NotNull(message = "portoidori.notnull")
    private Long portoIdOri;
    
    @NotNull(message = "msgPortoProximoNaoDefinido")
    private Long portoIdPro;

    @NotNull(message = "piclubid.notnull")
    private Long piClubId;

    @NotNull(message = "armadorid.notnull")
    private Long armadorId;

    @NotNull(message = "agenciaid.notnull")
    private Long agenciaId;
    
    @NotNull(message = "navioid.notnull")
    private Long navioId;

    private Double tempo;
    private KDSituacao situacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date chegadaBarra;

    @Temporal(TemporalType.TIMESTAMP)
    private Date previsaoSaida; // ETS

    @Temporal(TemporalType.TIMESTAMP)
    private Date previsaoSaidaInterno; // ETS - Interno

    @Temporal(TemporalType.TIMESTAMP)
    private Date previsaoAtracacao; // ETB

    @Temporal(TemporalType.TIMESTAMP)
    private Date atracacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date saida;
    
    @Size(max = 512, message = "observacao.size")
    private String observacao;
        
    private KDTipoEquipamento tipoEquipamento;
    private KDBordoPA bordoEquip;
    private KDBordoPA bordoPreferencial;
    
    private Integer atracacoes;
    private Integer abastecimento;
    private Integer atracacaoParcial;
    private Integer horasPreparativas;
    private Integer bercos;// Bitmap
    private Integer equipamentos;// Bitmap
    
    @Transient
    private CoEnumWord<KDEquipamento> coEnumWordEquip;
    
    @Transient
    private CoEnumWord<KDBercosPA> coEnumWordBercos;

    public PedidoAtracacao() {
        getCoEnumWordEquip();
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Date getEta() {
        return eta;
    }

    public void setEta(Date eta) {
        this.eta = eta;
        if (this.nor == null && this.chegadaBarra == null && this.atracacao == null) {
            this.setSituacao(KDSituacao.kdEsperado);
        }
    }

    public Date getNor() {
        return nor;
    }

    public void setNor(Date nor) {
        this.nor = nor;
        // NOR com mesma data de CHEGADA NA BARRA -- BUG EMAP

        setChegadaBarra(nor);
        if (this.atracacao == null) {
            if (this.chegadaBarra != null && this.nor != null) {
                this.setSituacao(KDSituacao.kdAncorado);
            } else if (this.chegadaBarra != null && this.nor == null) {
                this.setSituacao(KDSituacao.kdSemProntidao);
            }
        }
    }

    public Date getAtracacao() {
        return atracacao;
    }

    public void setAtracacao(Date atracacao) {
        this.atracacao = atracacao;
        if (this.atracacao != null) {
            this.setSituacao(KDSituacao.kdAtracado);
        }
    }

    public Date getChegadaBarra() {
        // NOR com mesma data de CHEGADA NA BARRA -- BUG EMAP
        if (this.nor != null) {
            this.chegadaBarra = this.nor;
        }
        return chegadaBarra;
    }

    public void setChegadaBarra(Date chegadaBarra) {
        // NOR com mesma data de CHEGADA NA BARRA -- BUG EMAP
        if (this.nor != null && chegadaBarra == null) {
            chegadaBarra = this.nor;
        }
        this.chegadaBarra = chegadaBarra;
        if (this.atracacao == null) {
            if (this.chegadaBarra != null && this.nor != null) {
                this.setSituacao(KDSituacao.kdAncorado);
            } else if (this.chegadaBarra != null && this.nor == null) {
                this.setSituacao(KDSituacao.kdSemProntidao);
            }
        }
    }

    public KDSituacao getSituacao() {
        return situacao;
    }

    public void setSituacao(KDSituacao situacao) {
        this.situacao = situacao;
    }

    public void setSituacao() {
        if (atracacao != null) {
            situacao = KDSituacao.kdAtracado;
        } else if (chegadaBarra != null && nor != null) {
            situacao = KDSituacao.kdAncorado;
        } else if (chegadaBarra != null && nor == null) {
            situacao = KDSituacao.kdSemProntidao;
        } else if (chegadaBarra == null && nor == null) {
            situacao = KDSituacao.kdEsperado;
        }
    }

    public Date getBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(Date bloqueado) {
        this.bloqueado = bloqueado;
    }

    public Date getCancelado() {
        return cancelado;
    }

    public void setCancelado(Date cancelado) {
        this.cancelado = cancelado;
    }

    public Date getLiberado() {
        return liberado;
    }

    public void setLiberado(Date liberado) {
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

    public KDTipoEquipamento getTipoEquipamento() {
        return tipoEquipamento;
    }

    public void setTipoEquipamento(KDTipoEquipamento tipoEquipamento) {
        this.tipoEquipamento = tipoEquipamento;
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

    public Integer getEquipamentos() {
        return equipamentos;
    }

    public void setEquipamentos(Integer equipamentos) {
        this.equipamentos = equipamentos;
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

    public Date getPrevisaoSaida() {
        return previsaoSaida;
    }

    public void setPrevisaoSaida(Date previsaoSaida) {
        this.previsaoSaida = previsaoSaida;
    }

    public Date getPrevisaoSaidaInterno() {
        return previsaoSaidaInterno;
    }

    public void setPrevisaoSaidaInterno(Date previsaoSaidaInterno) {
        this.previsaoSaidaInterno = previsaoSaidaInterno;
    }

    public Date getPrevisaoAtracacao() {
        return previsaoAtracacao;
    }

    public void setPrevisaoAtracacao(Date previsaoAtracacao) {
        this.previsaoAtracacao = previsaoAtracacao;
    }

    public Double getTempo() {
        return tempo;
    }

    public void setTempo(Double tempo) {
        this.tempo = tempo;
    }

    public Date getSaida() {
        return saida;
    }

    public void setSaida(Date saida) {
        this.saida = saida;
    }

    public CoEnumWord<KDEquipamento> getCoEnumWordEquip() {
        if (coEnumWordEquip == null) {
            coEnumWordEquip = new CoEnumWord<KDEquipamento>(KDEquipamento.kdEquipamento1, KDEquipamento.values().length);
            coEnumWordEquip.setInteger(equipamentos != null ? equipamentos : 0);
        }
        return coEnumWordEquip;
    }

    public void setCoEnumWordEquip(CoEnumWord<KDEquipamento> coEnumWordEquip) {
        this.coEnumWordEquip = coEnumWordEquip;
    }
    
    public void habilitaEquipamento(KDEquipamento prEquip) {
        getCoEnumWordEquip().setEnumEnabled(prEquip);
        this.equipamentos = getCoEnumWordEquip().getInteger();
    }

    public void desabilitaEquipamento(KDEquipamento prEquip) {
    	getCoEnumWordEquip().setEnumDisabled(prEquip);
        this.equipamentos = getCoEnumWordEquip().getInteger();
    }

    /*
    public boolean isEquipamentoHabilitado(KDEquipamento prEquip) {
        return getCoEnumWordEquip().isEnumEnabled(prEquip);
    }*/

    public CoEnumWord<KDBercosPA> getCoEnumWordBercos() {
    	if (coEnumWordBercos == null) {
    		coEnumWordBercos = new CoEnumWord<KDBercosPA>(KDBercosPA.kdB099A, KDBercosPA.values().length);
    		coEnumWordBercos.setInteger(bercos != null ? bercos : 0);
        }
		return coEnumWordBercos;
	}

	public void setCoEnumWordBercos(CoEnumWord<KDBercosPA> coEnumWordBercos) {
		this.coEnumWordBercos = coEnumWordBercos;
	}

    public void habilitaBerco(KDBercosPA prBerco) {
        getCoEnumWordBercos().setEnumEnabled(prBerco);
        this.bercos = getCoEnumWordBercos().getInteger();
    }

    public void desabilitaBerco(KDBercosPA prBerco) {
    	getCoEnumWordBercos().setEnumDisabled(prBerco);
        this.bercos = getCoEnumWordBercos().getInteger();
    }
    
    /*
    public void enableDisableBercoOld(KDBercosPA prBerco, Boolean prFlag) {
    	if(prFlag)
    		getCoEnumWordBercos().setEnumEnabled(prBerco);           
    	else
    		getCoEnumWordBercos().setEnumDisabled(prBerco);
    	
        this.bercos = getCoEnumWordBercos().getInteger();
    }

    
    public boolean isBercoEnable(KDBercosPA prBerco) {
        return getCoEnumWordBercos().isEnumEnabled(prBerco);
    }*/

    @Override
    public boolean isValidState(CoEntity prCoEntityOld, KDPersistence prkdPersistence) {

        if (!super.isValidState(prCoEntityOld, prkdPersistence)) {
            return false;
        }

        PedidoAtracacao lPedidoAtracacaoOld = (PedidoAtracacao) prCoEntityOld;
        boolean lEstadoValido = Boolean.FALSE;

        if (prkdPersistence.equals(KDPersistence.kdState) || prkdPersistence.equals(KDPersistence.kdUpdate)) {
            if (lPedidoAtracacaoOld.getEstado() == null && this.getEstado() == null) {
                lEstadoValido = Boolean.TRUE;

            } else {

                if (lPedidoAtracacaoOld.getEstado() == this.getEstado()) {
                    lEstadoValido = Boolean.TRUE;

                } else {

                    PedidoAtracacao.KDEstado lAnterior = lPedidoAtracacaoOld.getEstado() != null
                            ? PedidoAtracacao.KDEstado.values()[lPedidoAtracacaoOld.getEstado().ordinal()] : null;
                    PedidoAtracacao.KDEstado lProximo = this.getEstado() != null
                            ? PedidoAtracacao.KDEstado.values()[this.getEstado().ordinal()] : null;

                    CoNode<PedidoAtracacao.KDEstado> lNode = new CoNode<PedidoAtracacao.KDEstado>(lAnterior, lProximo);

                    ArrayList<CoNode<PedidoAtracacao.KDEstado>> lAnteriorProximo = new ArrayList<CoNode<PedidoAtracacao.KDEstado>>();

                    // Proposto
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(null, PedidoAtracacao.KDEstado.kdProposto));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdProposto, PedidoAtracacao.KDEstado.kdCancelado));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdProposto, PedidoAtracacao.KDEstado.kdEmLiberacao));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdProposto, PedidoAtracacao.KDEstado.kdBloqueado));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdProposto, PedidoAtracacao.KDEstado.kdLiberado));
                    // Em liberação
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdEmLiberacao, PedidoAtracacao.KDEstado.kdProposto));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdEmLiberacao, PedidoAtracacao.KDEstado.kdLiberado));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdEmLiberacao, PedidoAtracacao.KDEstado.kdCancelado));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdEmLiberacao, PedidoAtracacao.KDEstado.kdBloqueado));

                    // Bloqueado
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdBloqueado, PedidoAtracacao.KDEstado.kdProposto));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdBloqueado, PedidoAtracacao.KDEstado.kdLiberado));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdBloqueado, PedidoAtracacao.KDEstado.kdCancelado));

                    // Liberado
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdLiberado, PedidoAtracacao.KDEstado.kdBloqueado));
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdLiberado, PedidoAtracacao.KDEstado.kdCancelado));

                    // Encerrado
                    lAnteriorProximo.add(new CoNode<PedidoAtracacao.KDEstado>(PedidoAtracacao.KDEstado.kdLiberado, PedidoAtracacao.KDEstado.kdEncerrado));
                    lEstadoValido = lAnteriorProximo.contains(lNode);
                }
            }
        }

        return lEstadoValido;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public KDAreaFundeio getAreaFundeio() {
        return areaFundeio;
    }

    public void setAreaFundeio(KDAreaFundeio areaFundeio) {
        this.areaFundeio = areaFundeio;
    }

    public KDNivelSeguranca getNivelSeguranca() {
        return nivelSeguranca;
    }

    public void setNivelSeguranca(KDNivelSeguranca nivelSeguranca) {
        this.nivelSeguranca = nivelSeguranca;
    }

	public Long getLinhaServicoId() {
		return linhaServicoId;
	}

	public void setLinhaServicoId(Long linhaServicoId) {
		this.linhaServicoId = linhaServicoId;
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

	public KDShipType getShipType() {
		return shipType;
	}

	public void setShipType(KDShipType shipType) {
		this.shipType = shipType;
	}

	public Integer getBercos() {
		return bercos;
	}

	public void setBercos(Integer bercos) {
		this.bercos = bercos;
	}
	
	public List<String> getFieldsPrimeiraAtracacao(){
		return Arrays.asList("atracacoes", "abastecimento", "equipamentos", "tipoEquipamento", "bordoEquip", "portoIdPro", "portoIdOri", "bercos");
	}
	
	public boolean isLiberadoEncerrado() {
		return estado.equals(KDEstado.kdLiberado) || estado.equals(KDEstado.kdEncerrado);
	}
	
	public boolean isCancelado() {
		return estado.equals(KDEstado.kdCancelado);
	}

}
