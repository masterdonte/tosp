package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".PedidoFundeio")
@Table(schema = ConstantEmap.SCHEMA)
public class PedidoFundeio extends CoEntity {

    public enum KDAreaFundeio {
        kdAreaFundeio1, kdAreaFundeio2, kdAreaFundeio3, kdAreaFundeio4, kdAreaFundeio5, kdAreaFundeio6, kdAreaFundeio7, kdAreaFundeio8, kdSemFundeio
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "pedidofundeio_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "chegada.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date chegada;

    @NotNull(message = "previsaoSaida.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date previsaoSaida;

    private String latitude;

    private String longitude;

    // Chaves estrangeiras

    @NotNull(message = "portoIdDes.notnull")
    private Long portoIdDes;

    @NotNull(message = "navioId.notnull")
    private Long navioId;

    @NotNull(message = "agenciaId.notnull")
    private Long agenciaId;

    @NotNull(message = "areaFundeio.notnull")
    private KDAreaFundeio areaFundeio;

    public PedidoFundeio() {

    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public Date getChegada() {
        return chegada;
    }

    public Date getPrevisaoSaida() {
        return previsaoSaida;
    }

    public String getLatitude() {
        return latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public Long getPortoIdDes() {
        return portoIdDes;
    }

    public Long getNavioId() {
        return navioId;
    }

    public void setChegada(Date chegada) {
        this.chegada = chegada;
    }

    public void setPrevisaoSaida(Date previsaoSaida) {
        this.previsaoSaida = previsaoSaida;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public void setPortoIdDes(Long portoIdDes) {
        this.portoIdDes = portoIdDes;
    }

    public void setNavioId(Long navioId) {
        this.navioId = navioId;
    }

    public Long getAgenciaId() {
        return agenciaId;
    }

    public void setAgenciaId(Long agenciaId) {
        this.agenciaId = agenciaId;
    }

    public KDAreaFundeio getAreaFundeio() {
        return areaFundeio;
    }

    public void setAreaFundeio(KDAreaFundeio areaFundeio) {
        this.areaFundeio = areaFundeio;
    }

}
