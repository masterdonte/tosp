package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".EtiquetaViagemEntrada")
@Table(schema = ConstantEmap.SCHEMA)
public class EtiquetaViagemEntrada extends CoEntity {

    public enum KDTurno {
        kdTurno1, kdTurno2, kdTurno3, kdTurno4
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "etiquetaviagementrada_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    // Chaves estrangeiras

    @NotNull(message = "etiquetaviagemid.notnull")
    private Long etiquetaViagemId;

    @NotNull(message = "turno.notnull")
    @Enumerated(EnumType.ORDINAL)
    private KDTurno turno;

    @NotNull(message = "notaFiscalId.notnull")
    private Long notaFiscalId;

    public EtiquetaViagemEntrada() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEtiquetaViagemId() {
        return etiquetaViagemId;
    }

    public void setEtiquetaViagemId(Long etiquetaViagemid) {
        this.etiquetaViagemId = etiquetaViagemid;
    }

    public KDTurno getTurno() {
        return turno;
    }

    public void setTurno(KDTurno turno) {
        this.turno = turno;
    }

    public Long getNotaFiscalId() {
        return notaFiscalId;
    }

    public void setNotaFiscalId(Long notaFiscalId) {
        this.notaFiscalId = notaFiscalId;
    }

}
