package tosp.plugin.programacaonavio.kernel.servicobordo.model;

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

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoFornecimento;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModalidade;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ServicoBordo")
@Table(schema = ConstantEmap.SCHEMA)
public class ServicoBordo extends CoEntity {
    
    public enum KDEstadoServicoBordo {
    	kdProposto,
    	kdAutorizado,
    	kdReprovado,
    	kdAprovadoRestricao,
    	kdCancelado,
    	kdServicoEmExecucao,
    	kdServicoExecutado,
    }
	
	@Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "servicobordo_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
	
	private Long pedidoAtracacaoId;
	
	private Long clienteId;
	
	private Long clienteFinId;
	
	@NotNull(message = "empresaexecutante.notnull")
	private Long empresaExecutanteId;
	
	@NotNull(message = "atracadoPorto.notnull")
	private Integer atracadoPorto;
		
	@NotNull(message = "estado.notnull")
	private KDEstadoServicoBordo estado;
	
	private Long navioId;
	
	@NotNull(message = "tipoAtividadeServicoBordo.notnull")
	private Long tipoAtividade;
	
	private KDTipoFornecimento tipoFornecimento;
	
	@NotNull(message = "peso.notnull")
	private Double peso;
	
	private String observacao;
	
	@NotNull(message = "fundeado.notnull")
	private Integer fundeado;
	
	@NotNull(message = "data.notnull")
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;
	
	private KDModalidade modalidade;
	
	@Override
	public Long getId() {
		return this.id;
	}

	@Override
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
	
	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public Long getNavioId() {
		return navioId;
	}

	public void setNavioId(Long navioId) {
		this.navioId = navioId;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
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

	public Integer getFundeado() {
		return fundeado;
	}

	public void setFundeado(Integer fundeado) {
		this.fundeado = fundeado;
	}

	public KDModalidade getModalidade() {
		return modalidade;
	}

	public void setModalidade(KDModalidade modalidade) {
		this.modalidade = modalidade;
	}

	public boolean podeEfetivarEntrada() {
		return this.estado.equals(KDEstadoServicoBordo.kdAutorizado) || this.estado.equals(KDEstadoServicoBordo.kdServicoEmExecucao);
	}

	public KDTipoFornecimento getTipoFornecimento() {
		return tipoFornecimento;
	}

	public void setTipoFornecimento(KDTipoFornecimento tipoFornecimento) {
		this.tipoFornecimento = tipoFornecimento;
	}

	/*@Override
    public boolean isValidState(CoEntity prCoEntityOld, KDPersistence prkdPersistence) {

        if (!super.isValidState(prCoEntityOld, prkdPersistence)) {
            return false;
        }

        ServicoBordo lServicoBordoOld = (ServicoBordo) prCoEntityOld;
        boolean lEstadoValido = Boolean.FALSE;

        if (prkdPersistence.equals(KDPersistence.kdState) || prkdPersistence.equals(KDPersistence.kdUpdate)) {
            if (lServicoBordoOld.getEstado() == null && this.getEstado() == null) {
                lEstadoValido = Boolean.TRUE;

            } else {

                if (lServicoBordoOld.getEstado() == this.getEstado()) {
                    lEstadoValido = Boolean.TRUE;

                } else {

                    ServicoBordo.KDEstadoServicoBordo lAnterior = lServicoBordoOld.getEstado() != null
                            ? ServicoBordo.KDEstadoServicoBordo.values()[lServicoBordoOld.getEstado().ordinal()] : null;
                    ServicoBordo.KDEstadoServicoBordo lProximo = this.getEstado() != null
                            ? ServicoBordo.KDEstadoServicoBordo.values()[this.getEstado().ordinal()] : null;

                    CoNode<ServicoBordo.KDEstadoServicoBordo> lNode = new CoNode<ServicoBordo.KDEstadoServicoBordo>(lAnterior, lProximo);

                    ArrayList<CoNode<ServicoBordo.KDEstadoServicoBordo>> lAnteriorProximo = new ArrayList<CoNode<ServicoBordo.KDEstadoServicoBordo>>();

                    // Proposto
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(null, ServicoBordo.KDEstadoServicoBordo.kdProposto));
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(ServicoBordo.KDEstadoServicoBordo.kdProposto, ServicoBordo.KDEstadoServicoBordo.kdAutorizado));
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(ServicoBordo.KDEstadoServicoBordo.kdProposto, ServicoBordo.KDEstadoServicoBordo.kdAprovadoRestricao));
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(ServicoBordo.KDEstadoServicoBordo.kdProposto, ServicoBordo.KDEstadoServicoBordo.kdReprovado));
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(ServicoBordo.KDEstadoServicoBordo.kdProposto, ServicoBordo.KDEstadoServicoBordo.kdCancelado));
                    
                    // Aprovado
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(ServicoBordo.KDEstadoServicoBordo.kdAutorizado, ServicoBordo.KDEstadoServicoBordo.kdCancelado));

                    // Aprovado com restrição
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(ServicoBordo.KDEstadoServicoBordo.kdAprovadoRestricao, ServicoBordo.KDEstadoServicoBordo.kdCancelado));

                    
                    //Cancelado
                    lAnteriorProximo.add(new CoNode<ServicoBordo.KDEstadoServicoBordo>(null, ServicoBordo.KDEstadoServicoBordo.kdCancelado));
                    
                    lEstadoValido = lAnteriorProximo.contains(lNode);
                }
            }
        }

        return lEstadoValido;
    }*/
}
