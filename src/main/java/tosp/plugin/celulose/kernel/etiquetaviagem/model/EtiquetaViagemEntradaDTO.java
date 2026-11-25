package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntrada.KDTurno;

@SuppressWarnings("serial")
public class EtiquetaViagemEntradaDTO extends CoEntityDTO {

    private Long tremMovimentoId;
    private Long etiquetaViagemId;
    private Long notaFiscalId;
    private KDTurno turno;

    private String viewtremMovimentoId;
    private String viewturno;
    private String viewnotaFiscalId;
    private String viewusuarioCreatedId;

    private Long[] listaNotasIds;

    public Long getEtiquetaViagemId() {
        return etiquetaViagemId;
    }

    public void setEtiquetaViagemId(Long etiquetaViagemId) {
        this.etiquetaViagemId = etiquetaViagemId;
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

    public Long getTremMovimentoId() {
        return tremMovimentoId;
    }

    public String getViewtremMovimentoId() {
        return viewtremMovimentoId;
    }

    public void setTremMovimentoId(Long tremMovimentoId) {
        this.tremMovimentoId = tremMovimentoId;
    }

    public void setViewtremMovimentoId(String viewtremMovimentoId) {
        this.viewtremMovimentoId = viewtremMovimentoId;
    }

    public Long[] getListaNotasIds() {
        return listaNotasIds;
    }

    public void setListaNotasIds(Long[] listaNotasIds) {
        this.listaNotasIds = listaNotasIds;
    }

    public String getViewturno() {
        return viewturno;
    }

    public void setViewturno(String viewturno) {
        this.viewturno = viewturno;
    }

    public String getViewnotaFiscalId() {
        return viewnotaFiscalId;
    }

    public void setViewnotaFiscalId(String viewnotaFiscalId) {
        this.viewnotaFiscalId = viewnotaFiscalId;
    }

    public String getViewusuarioCreatedId() {
        return viewusuarioCreatedId;
    }

    public void setViewusuarioCreatedId(String viewusuarioCreatedId) {
        this.viewusuarioCreatedId = viewusuarioCreatedId;
    }

    public EtiquetaViagemEntradaDTO() {
        super();
    }

    public EtiquetaViagemEntradaDTO(String prCulture) {
        this(new EtiquetaViagemEntrada(), prCulture);
    }

    public EtiquetaViagemEntradaDTO(EtiquetaViagemEntrada prEtiquetaViagemEntrada, String prCulture) {
        super(prEtiquetaViagemEntrada, prCulture);
    }

    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {

        EtiquetaViagemEntrada lEntity = (EtiquetaViagemEntrada) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);

        return lEntity;
    }

}
