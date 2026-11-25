package tosp.plugin.migracaojanela.kernel.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".MigracaoJanelaTransporte")
@Table(schema = ConstantEmap.SCHEMA)
public class MigracaoJanelaTransporte extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "MIGRACAOJANELATRANSPORTE_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    
    @NotNull(message = "TransporteNaoDefinido")
    private Long transporteId;
    
    @NotNull(message = "tipoMovimentoId.notnull")
    private Long transporteMovimentoId;
    
    @NotNull(message = "migracaoJanelaId.notnull")
    private Long migracaoJanelaId;   
    
    @Transient
    private Long transporteBufferId;
    
    @Transient
    private Long janelaDestinoId;
    
    private Long agendamentoId;

    private Long motoristaId;

    public MigracaoJanelaTransporte() {    	
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTransporteId() {
        return transporteId;
    }

    public void setTransporteId(Long transporteId) {
        this.transporteId = transporteId;
    }

    public Long getMotoristaId() {
        return motoristaId;
    }

    public void setMotoristaId(Long motoristaId) {
        this.motoristaId = motoristaId;
    }

    public Long getTransporteMovimentoId() {
        return transporteMovimentoId;
    }

    public void setTransporteMovimentoId(Long transporteMovimentoId) {
        this.transporteMovimentoId = transporteMovimentoId;
    }

    public Long getAgendamentoId() {
        return agendamentoId;
    }

    public void setAgendamentoId(Long agendamentoId) {
        this.agendamentoId = agendamentoId;
    }

    public Long getMigracaoJanelaId() {
        return migracaoJanelaId;
    }

    public void setMigracaoJanelaId(Long migracaoJanelaId) {
        this.migracaoJanelaId = migracaoJanelaId;
    }

	public Long getTransporteBufferId() {
		return transporteBufferId;
	}

	public void setTransporteBufferId(Long transporteBufferId) {
		this.transporteBufferId = transporteBufferId;
	}

	public Long getJanelaDestinoId() {
		return janelaDestinoId;
	}

	public void setJanelaDestinoId(Long janelaDestinoId) {
		this.janelaDestinoId = janelaDestinoId;
	}

}
