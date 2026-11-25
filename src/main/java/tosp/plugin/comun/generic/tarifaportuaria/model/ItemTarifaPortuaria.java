package tosp.plugin.comun.generic.tarifaportuaria.model;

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
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte.KDClasse;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ItemTarifaPortuaria")
@Table(schema = ConstantEmap.SCHEMA)
public class ItemTarifaPortuaria extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    @SequenceGenerator(name = "default_gen", sequenceName = "itemtarifaportuaria_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    private Long id;

    @NotNull(message = "embarcacao.NotNull")
    @Enumerated(EnumType.ORDINAL)
    private KDClasse embarcacao;

    @Enumerated(EnumType.ORDINAL)
    private KDFinalidade objetivoAtracacao;

    @Enumerated(EnumType.ORDINAL)
    private KDCarga carga;
    
    @NotNull
    private Long tarifaPortuariaId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public KDFinalidade getObjetivoAtracacao() {
        return objetivoAtracacao;
    }

    public void setObjetivoAtracacao(KDFinalidade objetivoAtracacao) {
        this.objetivoAtracacao = objetivoAtracacao;
    }

    public KDClasse getEmbarcacao() {
        return embarcacao;
    }

    public void setEmbarcacao(KDClasse embarcacao) {
        this.embarcacao = embarcacao;
    }

    public KDCarga getCarga() {
        return carga;
    }

    public void setCarga(KDCarga carga) {
        this.carga = carga;
    }

    public Long getTarifaPortuariaId() {
        return tarifaPortuariaId;
    }

    public void setTarifaPortuariaId(Long tarifaPortuariaId) {
        this.tarifaPortuariaId = tarifaPortuariaId;
    }

}
