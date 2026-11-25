package tosp.plugin.programacaonavio.kernel.planomanobra.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".REBOCADORMANOBRA")
@Table(schema = ConstantEmap.SCHEMA)

public class RebocadorManobra extends CoEntity {

    @Id
    @SequenceGenerator(name = "default_gen", sequenceName = "rebocadormanobra_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "marcacaomanobraid.notnull")
    private Long marcacaoManobraId;

    @Column(name = "EMPRESAOBJETOID")
    @NotNull(message = "rebocador.notnull")
    private Long rebocadorId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMarcacaoManobraId() {
        return marcacaoManobraId;
    }

    public void setMarcacaoManobraId(Long marcacaoManobraId) {
        this.marcacaoManobraId = marcacaoManobraId;
    }

    public Long getRebocadorId() {
        return rebocadorId;
    }

    public void setRebocadorId(Long rebocadorId) {
        this.rebocadorId = rebocadorId;
    }

}
