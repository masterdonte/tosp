package tosp.plugin.programacaonavio.generic.prancha.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".PranchaFluxoGrupo")
@Table(schema = ConstantEmap.SCHEMA)
public class PranchaFluxoGrupo extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "PRANCHAFLUXOGRUPO_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    @NotNull(message = "pranchaid.notnull")
    private Long pranchaId;
    @NotNull(message = "fluxoGrupoId.notnull")
    private Long fluxoGrupoId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFluxoGrupoId() {
        return fluxoGrupoId;
    }

    public void setFluxoGrupoId(Long fluxoGrupoId) {
        this.fluxoGrupoId = fluxoGrupoId;
    }

    public Long getPranchaId() {
        return pranchaId;
    }

    public void setPranchaId(Long pranchaId) {
        this.pranchaId = pranchaId;
    }

}
