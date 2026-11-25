package tosp.plugin.programacaonavio.kernel.lineup.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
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
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".LineUp")
@Table(schema = ConstantEmap.SCHEMA)
public class LineUp extends CoEntity {

    public enum KDTipo {
        kdManual, kdAutomatico
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "lineup_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "pedidoatracacaoid.notnull")
    private Long pedidoAtracacaoId;

    private Long fluxoGrupoIdMan;

    @NotNull(message = "fluxoGrupoIdAut.notnull")
    private Long fluxoGrupoIdAut;

    private Long usuarioId;

    @NotNull(message = "atracacaoauto.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date aAtracacao;

    @NotNull(message = "geracao.notnull")
    @Temporal(TemporalType.TIMESTAMP)
    private Date geracao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date manual;

    @NotNull(message = "tipo.notnull")
    @Enumerated(EnumType.ORDINAL)
    private KDTipo tipo;

    @NotNull(message = "desatracacao.notnull")
    private Integer saida; // em horas a partir da atracação

    private Date aBordoPOB;
    private Date mAtracacao;
    private Date mSaida;

    private String observacao;

    @Enumerated(EnumType.ORDINAL)
    @NotNull(message = "situacao.notnull")
    private KDSituacao situacao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Long getFluxoGrupoIdMan() {
        return fluxoGrupoIdMan;
    }

    public void setFluxoGrupoIdMan(Long fluxoGrupoIdMan) {
        this.fluxoGrupoIdMan = fluxoGrupoIdMan;
    }

    public Long getFluxoGrupoIdAut() {
        return fluxoGrupoIdAut;
    }

    public void setFluxoGrupoIdAut(Long fluxoGrupoIdAut) {
        this.fluxoGrupoIdAut = fluxoGrupoIdAut;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Date getGeracao() {
        return geracao;
    }

    public void setGeracao(Date geracao) {
        this.geracao = geracao;
    }

    public Date getManual() {
        return manual;
    }

    public void setManual(Date manual) {
        this.manual = manual;
    }

    public KDTipo getTipo() {
        return tipo;
    }

    public void setTipo(KDTipo tipo) {
        this.tipo = tipo;
    }

    public Integer getSaida() {
        return saida;
    }

    public void setSaida(Integer saida) {
        this.saida = saida;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public KDSituacao getSituacao() {
        return situacao;
    }

    public void setSituacao(KDSituacao situacao) {
        this.situacao = situacao;
    }

    public Date getAAtracacao() {
        return aAtracacao;
    }

    public void setAAtracacao(Date aAtracacao) {
        this.aAtracacao = aAtracacao;
    }

    public Date getABordoPOB() {
        return aBordoPOB;
    }

    public void setABordoPOB(Date aBordoPOB) {
        this.aBordoPOB = aBordoPOB;
    }

    public Date getMAtracacao() {
        return mAtracacao;
    }

    public void setMAtracacao(Date mAtracacao) {
        this.mAtracacao = mAtracacao;
    }

    public Date getMSaida() {
        return mSaida;
    }

    public void setMSaida(Date mSaida) {
        this.mSaida = mSaida;
    }

}
