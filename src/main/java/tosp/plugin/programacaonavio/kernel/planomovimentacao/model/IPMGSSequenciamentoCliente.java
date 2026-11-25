package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".IPMGSSequenciamentoCliente")
@SequenceGenerator(name = "default_gen", sequenceName = "IPMGSSEQUENCIAMENTOCLIENTE_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
@Table(schema = ConstantEmap.SCHEMA)
public class IPMGSSequenciamentoCliente extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "ipmgssequenciamentoid.notnull") // msg criada no banco
    private Long ipmgsSequenciamentoId;

    @NotNull(message = "clienteid.notnull") // msg já havia sido criada no banco
    private Long clienteId;

    @NotNull(message = "grupomercadoriaid.notnull") // msg criada no banco
    private Long grupoMercadoriaId;

    @NotNull(message = "mercadoriaid.notnull")
    private Long mercadoriaId;

    @NotNull(message = "peso.notnull") // msg já havia sido criada no banco
    private Long peso;

    private double tempo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIpmgsSequenciamentoId() {
        return ipmgsSequenciamentoId;
    }

    public void setIpmgsSequenciamentoId(Long ipmgsSequenciamentoId) {
        this.ipmgsSequenciamentoId = ipmgsSequenciamentoId;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public Long getGrupoMercadoriaId() {
        return grupoMercadoriaId;
    }

    public void setGrupoMercadoriaId(Long grupoMercadoriaId) {
        this.grupoMercadoriaId = grupoMercadoriaId;
    }

    public double getTempo() {
        return tempo;
    }

    public void setTempo(double tempo) {
        this.tempo = tempo;
    }

	public Long getMercadoriaId() {
		return mercadoriaId;
	}

	public void setMercadoriaId(Long mercadoriaId) {
		this.mercadoriaId = mercadoriaId;
	}
    
}
