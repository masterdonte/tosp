package tosp.plugin.comun.generic.empresa.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Email;

import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".Empresa")
@Table(schema = ConstantEmap.SCHEMA)
public class Empresa extends CoEntity {

    public enum KDTipo {
        kdPratico, kdRebocador, kdAmarracao
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "empresa_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "nome.notnull")
    @Size(min = 1, max = 60)
    private String nome;

    @NotNull(message = "cnpj.notnull")
    @Size(min = 14, max = 20, message = "cnpj.size")
    private String cnpj;

    @NotNull(message = "email.notnull")
    @Size(max = 60, message = "email.size")
    @Email(message = "email.invalido")
    private String email;

    @NotNull(message = "tipo.notnull") // Bitmap
    private Integer tipo;

    @Transient
    private CoEnumWord<KDTipo> coEnumWordTipo;

    public Empresa() {
        getCoEnumWordTipo();
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCoEnumWordTipo(CoEnumWord<KDTipo> coEnumWordTipo) {
        this.coEnumWordTipo = coEnumWordTipo;
    }

    public CoEnumWord<KDTipo> getCoEnumWordTipo() {
        if (coEnumWordTipo == null) {
            coEnumWordTipo = new CoEnumWord<KDTipo>(KDTipo.kdPratico, KDTipo.values().length);
            coEnumWordTipo.setInteger(tipo != null ? tipo : 0);
        }
        return coEnumWordTipo;
    }

    public void habilitaTipo(KDTipo prTipo) {
        getCoEnumWordTipo().setEnumEnabled(prTipo);
        this.tipo = getCoEnumWordTipo().getInteger();
    }

    public void desabilitaTipo(KDTipo prTipo) {
        getCoEnumWordTipo().setEnumDisabled(prTipo);
        this.tipo = getCoEnumWordTipo().getInteger();
    }

    public boolean isTipoHabilitado(KDTipo prTipo) {
        return getCoEnumWordTipo().isEnumEnabled(prTipo);
    }

}
