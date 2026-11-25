package tosp.plugin.comun.generic.vistoriaemap.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".VistoriaItem")
@Table(schema = ConstantEmap.SCHEMA)
public class VistoriaItem extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    @SequenceGenerator(name = "default_gen", sequenceName = "vistoriaitem_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    private Long id;

    @NotNull
    private Long vistoriaId;

    @NotNull
    private Long itemVistoriaId;

    private Integer estado;

    public Long getId() {
        return id;
    }

    public Long getVistoriaId() {
        return vistoriaId;
    }

    public Long getItemVistoriaId() {
        return itemVistoriaId;
    }

    public Integer getEstado() {
        return estado;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setVistoriaId(Long vistoriaId) {
        this.vistoriaId = vistoriaId;
    }

    public void setItemVistoriaId(Long itemVistoriaId) {
        this.itemVistoriaId = itemVistoriaId;
    }

    public void setEstado(Integer estado) {
        this.estado = estado;
    }

}