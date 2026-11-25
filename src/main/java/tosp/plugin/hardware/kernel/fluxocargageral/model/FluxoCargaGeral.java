package tosp.plugin.hardware.kernel.fluxocargageral.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".FluxoCargaGeral")
@Table(schema = ConstantEmap.SCHEMA)
public class FluxoCargaGeral extends CoEntity {

    @Id
    @Column(name = "id", nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "fluxocargageral_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    private Long transporteMovimentoId;
    private Long composicaoId;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getTransporteMovimentoId() {
		return transporteMovimentoId;
	}

	public void setTransporteMovimentoId(Long transporteMovimentoId) {
		this.transporteMovimentoId = transporteMovimentoId;
	}

	public Long getComposicaoId() {
		return composicaoId;
	}

	public void setComposicaoId(Long composicaoId) {
		this.composicaoId = composicaoId;
	}	
}
