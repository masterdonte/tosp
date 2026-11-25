package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeio.KDAreaFundeio;

@SuppressWarnings("serial")
public class PedidoFundeioDTO extends CoEntityDTO {

    private Long id;
    private String chegada;
    private String previsaoSaida;
    private String latitude;
    private String longitude;

    private Long navioId;
    private Long agenciaId;
    private Long portoIdDes;

    private KDAreaFundeio areaFundeio;

    private String viewareaFundeio;
    private String viewnavioId;
    private String viewagenciaId;
    private String viewportoIdDes;

    public PedidoFundeioDTO() {
        super();
    }

    public PedidoFundeioDTO(String prCulture) {
        this(new PedidoFundeio(), prCulture);
    }

    public PedidoFundeioDTO(PedidoFundeio prPedidoFundeio, String prCulture) {
        super(prPedidoFundeio, prCulture);
    }

    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {
        PedidoFundeio lEntity = (PedidoFundeio) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);
        return lEntity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChegada() {
        return chegada;
    }

    public String getPrevisaoSaida() {
        return previsaoSaida;
    }

    public String getLatitude() {
        return latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public Long getNavioId() {
        return navioId;
    }

    public Long getPortoIdDes() {
        return portoIdDes;
    }

    public String getViewnavioId() {
        return viewnavioId;
    }

    public void setChegada(String chegada) {
        this.chegada = chegada;
    }

    public void setPrevisaoSaida(String previsaoSaida) {
        this.previsaoSaida = previsaoSaida;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public void setNavioId(Long navioId) {
        this.navioId = navioId;
    }

    public void setPortoIdDes(Long portoIdDes) {
        this.portoIdDes = portoIdDes;
    }

    public void setViewnavioId(String viewnavioId) {
        this.viewnavioId = viewnavioId;
    }

    public KDAreaFundeio getAreaFundeio() {
        return areaFundeio;
    }

    public void setAreaFundeio(KDAreaFundeio areaFundeio) {
        this.areaFundeio = areaFundeio;
    }

    public String getViewportoIdDes() {
        return viewportoIdDes;
    }

    public void setViewportoIdDes(String viewportoIdDes) {
        this.viewportoIdDes = viewportoIdDes;
    }

    public Long getAgenciaId() {
        return agenciaId;
    }

    public void setAgenciaId(Long agenciaId) {
        this.agenciaId = agenciaId;
    }

    public String getViewagenciaId() {
        return viewagenciaId;
    }

    public void setViewagenciaId(String viewagenciaId) {
        this.viewagenciaId = viewagenciaId;
    }

    public String getViewareaFundeio() {
        return viewareaFundeio;
    }

    public void setViewareaFundeio(String viewareaFundeio) {
        this.viewareaFundeio = viewareaFundeio;
    }

}
