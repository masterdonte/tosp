package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".BloqueioPedidoAtracacao")
@Table(schema = ConstantEmap.SCHEMA)
public class BloqueioPedidoAtracacao extends CoEntity{
	
    public enum KDTipoBloqueioPA {
        kdManual, kdAutomatico
    }
    
	@Id
	@Column(name = "id", unique = true, nullable = false)
	@SequenceGenerator(name = "default_gen", sequenceName = "bloqueiopedidoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")	
	private Long id;

	@NotNull(message = "pedidoatracacaoid.notnull")
	private Long pedidoAtracacaoId;

	private Long usuarioIdBlo;
	
	private Long usuarioIdDes;
	
	@NotNull(message = "bloqueio.notnull")
	@Temporal(TemporalType.TIMESTAMP)
	private Date bloqueio;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date desbloqueio;

	@NotNull(message = "observacao.notnull")
    @Size(min = 1, max = 256, message = "observacao.size")
	private String observacao;
	
	private Long clienteId;
	
	@Enumerated(EnumType.ORDINAL)
	private KDTipoBloqueioPA tipoBloqueio;
	
	private String obsDesbloqueio;
	
	@Override
	public Long getId() {
		return id;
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

	public Long getUsuarioIdBlo() {
		return usuarioIdBlo;
	}

	public void setUsuarioIdBlo(Long usuarioIdBlo) {
		this.usuarioIdBlo = usuarioIdBlo;
	}

	public Long getUsuarioIdDes() {
		return usuarioIdDes;
	}

	public void setUsuarioIdDes(Long usuarioIdDes) {
		this.usuarioIdDes = usuarioIdDes;
	}

	public Date getBloqueio() {
		return bloqueio;
	}

	public void setBloqueio(Date bloqueio) {
		this.bloqueio = bloqueio;
	}

	public Date getDesbloqueio() {
		return desbloqueio;
	}

	public void setDesbloqueio(Date desbloqueio) {
		this.desbloqueio = desbloqueio;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public KDTipoBloqueioPA getTipoBloqueio() {
		return tipoBloqueio;
	}

	public void setTipoBloqueio(KDTipoBloqueioPA tipoBloqueio) {
		this.tipoBloqueio = tipoBloqueio;
	}

	public String getObsDesbloqueio() {
		return obsDesbloqueio;
	}

	public void setObsDesbloqueio(String obsDesbloqueio) {
		this.obsDesbloqueio = obsDesbloqueio;
	}

}
