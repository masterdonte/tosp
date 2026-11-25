package tosp.plugin.comun.generic.tarifaportuaria.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte.KDClasse;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;

@SuppressWarnings("serial")
public class ItemTarifaPortuariaDTO extends CoEntityDTO {

    private Long id;
    private KDClasse embarcacao;
    private KDFinalidade objetivoAtracacao;
    private KDCarga carga;
    private Long tarifaPortuariaId;
    private String viewembarcacao;
    private String viewobjetivoAtracacao;
    private String viewcarga;

    public ItemTarifaPortuariaDTO() {
        super();
    }

    public ItemTarifaPortuariaDTO(String prCulture) {
        this(new ItemTarifaPortuaria(), prCulture);
    }

    public ItemTarifaPortuariaDTO(ItemTarifaPortuaria prItemTarifaPortuaria, String prCulture) {
        super(prItemTarifaPortuaria, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public KDClasse getEmbarcacao() {
        return embarcacao;
    }

    public void setEmbarcacao(KDClasse embarcacao) {
        this.embarcacao = embarcacao;
    }

    public KDFinalidade getObjetivoAtracacao() {
        return objetivoAtracacao;
    }

    public void setObjetivoAtracacao(KDFinalidade objetivoAtracacao) {
        this.objetivoAtracacao = objetivoAtracacao;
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

    public String getViewembarcacao() {
        return viewembarcacao;
    }

    public void setViewembarcacao(String viewembarcacao) {
        this.viewembarcacao = viewembarcacao;
    }

    public String getViewobjetivoAtracacao() {
        return viewobjetivoAtracacao;
    }

    public void setViewobjetivoAtracacao(String viewobjetivoAtracacao) {
        this.viewobjetivoAtracacao = viewobjetivoAtracacao;
    }

    public String getViewcarga() {
        return viewcarga;
    }

    public void setViewcarga(String viewcarga) {
        this.viewcarga = viewcarga;
    }

}
