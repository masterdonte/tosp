package tosp.plugin.celulose.kernel.passagemnivel.model;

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

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".TREMAUTORIZACAOACESSO")
@Table(schema = ConstantEmap.SCHEMA)
public class TremAutorizacaoAcesso extends CoEntity {
    
    public enum KDTipoESM {
        kdEntrada, kdSaida, kdMovInterna
    }
   
    public enum KDSituacao {
        kdVazio, kdCheio
    }
    
    public enum KDEstado {
        kdProposto, kdAprovado, kdReprovado, kdCancelado, kdEmExecucao, kdConcluido
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "tremautorizacaoacesso_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "ErroLocomotivaNaoDefinida")
    private Long tremMovimentoId;
    
    @NotNull(message = "ErrorInvalidDateIn")
    @Temporal(TemporalType.TIMESTAMP)
    private Date previsao;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date solicitacao;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date aprovacao;  			 
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date inicio;

    @Size(max = 500, message = "observacao.size")
    private String observacao;
    
    @Size(max = 256, message = "motivo.size")
    private String motivoEstado;//Guarda o motivo da alteracao do estado

    private Long interdicoes;
    private Long peso;
    private Long duracao;
    
    private Long iniciadorId; // Usuario que iniciar a operação
    private Long aprovadorId; // Usuario que aprovar a solicitacao
    
    //Para cancelamento e conclusão e reprovação usuario fica gravado no couseridupd
    private KDEstado estado;
    @NotNull(message = "Tipo nao foi definido")
    private KDTipoESM tipo;
    @NotNull(message = "Situacao nao foi definido")
    private KDSituacao situacaoVagao;
    
	//@NotNull(message = "numeroLocomotiva.notnull")
	private String numeroLocomotiva;

    //@NotNull(message = "qtdVagoes.notnull")
	private Integer qtdVagoes;
    
    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getTremMovimentoId() {
		return tremMovimentoId;
	}

	public void setTremMovimentoId(Long tremMovimentoId) {
		this.tremMovimentoId = tremMovimentoId;
	}

	public Date getPrevisao() {
		return previsao;
	}

	public void setPrevisao(Date previsao) {
		this.previsao = previsao;
	}

	public Date getSolicitacao() {
		return solicitacao;
	}

	public void setSolicitacao(Date solicitacao) {
		this.solicitacao = solicitacao;
	}

	public Date getAprovacao() {
		return aprovacao;
	}

	public void setAprovacao(Date aprovacao) {
		this.aprovacao = aprovacao;
	}

	public Date getInicio() {
		return inicio;
	}

	public void setInicio(Date inicio) {
		this.inicio = inicio;
	}

	public KDTipoESM getTipo() {
		return tipo;
	}

	public void setTipo(KDTipoESM tipo) {
		this.tipo = tipo;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String getMotivoEstado() {
		return motivoEstado;
	}

	public void setMotivoEstado(String motivoEstado) {
		this.motivoEstado = motivoEstado;
	}

	public Long getInterdicoes() {
		return interdicoes;
	}

	public void setInterdicoes(Long interdicoes) {
		this.interdicoes = interdicoes;
	}

	public Long getPeso() {
		return peso;
	}

	public void setPeso(Long peso) {
		this.peso = peso;
	}

	public Long getDuracao() {
		return duracao;
	}

	public void setDuracao(Long duracao) {
		this.duracao = duracao;
	}

	public Long getIniciadorId() {
		return iniciadorId;
	}

	public void setIniciadorId(Long iniciadorId) {
		this.iniciadorId = iniciadorId;
	}

	public Long getAprovadorId() {
		return aprovadorId;
	}

	public void setAprovadorId(Long aprovadorId) {
		this.aprovadorId = aprovadorId;
	}

	public KDEstado getEstado() {
		return estado;
	}

	public void setEstado(KDEstado estado) {
		this.estado = estado;
	}

	public KDSituacao getSituacaoVagao() {
		return situacaoVagao;
	}

	public void setSituacaoVagao(KDSituacao situacaoVagao) {
		this.situacaoVagao = situacaoVagao;
	}

	public Integer getQtdVagoes() {
		return qtdVagoes;
	}

	public void setQtdVagoes(Integer qtdVagoes) {
		this.qtdVagoes = qtdVagoes;
	}

	public boolean isNotAllowedUpdate() {
		return this.estado == KDEstado.kdConcluido || this.estado == KDEstado.kdReprovado || this.estado == KDEstado.kdCancelado;
	}
	
	public boolean isEmExecucao() {
		return this.estado == KDEstado.kdEmExecucao;
	}
	
	public boolean isConcluido() {
		return this.estado == KDEstado.kdConcluido;
	}

	public String getNumeroLocomotiva() {
		return numeroLocomotiva;
	}

	public void setNumeroLocomotiva(String numeroLocomotiva) {
		this.numeroLocomotiva = numeroLocomotiva;
	}

	@Override
    public boolean isValidState(CoEntity prCoEntityOld, KDPersistence prkdPersistence) {

        if (!super.isValidState(prCoEntityOld, prkdPersistence)) {
            return false;
        }

        TremAutorizacaoAcesso lObjectOld = (TremAutorizacaoAcesso) prCoEntityOld;
        boolean lEstadoValido = Boolean.FALSE;

        if (prkdPersistence.equals(KDPersistence.kdState) || prkdPersistence.equals(KDPersistence.kdUpdate)) {
            if (lObjectOld.getEstado() == null && this.getEstado() == null) {
                lEstadoValido = Boolean.TRUE;
            } else {

                if (lObjectOld.getEstado() == this.getEstado()) {
                    lEstadoValido = Boolean.TRUE;
                } else {

                    KDEstado lAnterior = lObjectOld.getEstado() != null ? KDEstado.values()[lObjectOld.getEstado().ordinal()] : null;
                    KDEstado lProximo = this.getEstado() != null ? KDEstado.values()[this.getEstado().ordinal()] : null;
                    CoNode<KDEstado> lNode = new CoNode<KDEstado>(lAnterior, lProximo);
                    ArrayList<CoNode<KDEstado>> lAnteriorProximo = new ArrayList<CoNode<KDEstado>>();
                    // Null
                    lAnteriorProximo.add(new CoNode<KDEstado>(null, KDEstado.kdProposto));
                    // Proposto
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdProposto, KDEstado.kdAprovado));
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdProposto, KDEstado.kdReprovado));
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdProposto, KDEstado.kdCancelado));
                    // Aprovado
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdAprovado, KDEstado.kdCancelado));
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdAprovado, KDEstado.kdEmExecucao));
                    // Em execução
                    lAnteriorProximo.add(new CoNode<KDEstado>(KDEstado.kdEmExecucao, KDEstado.kdConcluido));
                    lEstadoValido = lAnteriorProximo.contains(lNode);
                }
            }
        }

        return lEstadoValido;
    }


}
