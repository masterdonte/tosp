package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".IPMGRANELSOLIDO")
@PrimaryKeyJoinColumn
@Table(schema = ConstantEmap.SCHEMA)
public class IPMGranelSolido extends ItemPlanoMovimentacao {

    @NotNull(message = "ncmid.notnull") // msg criada no banco
    private Long ncmId;

    private String marca;

    @NotNull(message = "peso.notnull") // msg já havia sido criada no banco
    private Long peso;

    @NotNull(message = "porao.notnull") // msg criada no banco
    private String porao;

    public Long getNcmId() {
        return ncmId;
    }

    public void setNcmId(Long ncmId) {
        this.ncmId = ncmId;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public String getPorao() {
        return porao;
    }

    public void setPorao(String porao) {
        this.porao = porao;
    }

}
