package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class EtiquetaViagemDTO extends CoEntityDTO {

    private Long tremMovimentoId;
    private Long dispositivoFisicoId;
    private Long fluxoId;
    private Long operacao;
    private Integer fluxoCarga;
    private Long avaria;
    private Integer quantidadeAvaria;

    private String viewtremMovimentoId;
    private String viewdispositivoFisicoId;
    private String viewfluxoId;
    private String viewoperacaoId;

    public EtiquetaViagemDTO() {
        super();
    }

    public EtiquetaViagemDTO(String prCulture) {
        this(new EtiquetaViagem(), prCulture);
    }

    public EtiquetaViagemDTO(EtiquetaViagem prEtiquetaViagem, String prCulture) {
        super(prEtiquetaViagem, prCulture);
    }

    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {

        EtiquetaViagem lEntity = (EtiquetaViagem) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);

        return lEntity;
    }

    public Long getTremMovimentoId() {
        return tremMovimentoId;
    }

    public Long getDispositivoFisicoId() {
        return dispositivoFisicoId;
    }

    public Long getFluxoId() {
        return fluxoId;
    }

    public String getViewtremMovimentoId() {
        return viewtremMovimentoId;
    }

    public String getViewdispositivoFisicoId() {
        return viewdispositivoFisicoId;
    }

    public String getViewfluxoId() {
        return viewfluxoId;
    }

    public String getViewoperacaoId() {
        return viewoperacaoId;
    }

    public void setTremMovimentoId(Long tremMovimentoId) {
        this.tremMovimentoId = tremMovimentoId;
    }

    public void setDispositivoFisicoId(Long dispositivoFisicoId) {
        this.dispositivoFisicoId = dispositivoFisicoId;
    }

    public void setFluxoId(Long fluxoId) {
        this.fluxoId = fluxoId;
    }

    public void setViewtremMovimentoId(String viewtremMovimentoId) {
        this.viewtremMovimentoId = viewtremMovimentoId;
    }

    public void setViewdispositivoFisicoId(String viewdispositivoFisicoId) {
        this.viewdispositivoFisicoId = viewdispositivoFisicoId;
    }

    public void setViewfluxoId(String viewfluxoId) {
        this.viewfluxoId = viewfluxoId;
    }

    public void setViewoperacaoId(String viewoperacaoId) {
        this.viewoperacaoId = viewoperacaoId;
    }

    public Long getOperacao() {
        return operacao;
    }

    public void setOperacao(Long operacao) {
        this.operacao = operacao;
    }

    public Integer getFluxoCarga() {
        return fluxoCarga;
    }

    public void setFluxoCarga(Integer fluxoCarga) {
        this.fluxoCarga = fluxoCarga;
    }

    public Long getAvaria() {
        return avaria;
    }

    public Integer getQuantidadeAvaria() {
        return quantidadeAvaria;
    }

    public void setAvaria(Long avaria) {
        this.avaria = avaria;
    }

    public void setQuantidadeAvaria(Integer quantidadeAvaria) {
        this.quantidadeAvaria = quantidadeAvaria;
    }

}
