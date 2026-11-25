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
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".TarifaPortuaria")
@Table(schema = ConstantEmap.SCHEMA)
public class TarifaPortuaria extends CoEntity {
	
    public enum KDParametroTarifa {
        kdNavio, kdCliente, kdMercadoria
    }
    
    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    @SequenceGenerator(name = "default_gen", sequenceName = "tarifaportuaria_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    private Long id;

    @NotNull(message = "codigotarifa.notnull")
    @Size(min = 1, max = 5, message = "codigotarifa.size")
    private String codigo;

    private String descricao;
    
    @NotNull(message = "responsaveis.notnull") // Bitmap
    private Integer responsaveis;
    
    @NotNull(message = "responsavelDefault.notnull")
    @Enumerated(EnumType.ORDINAL)
    private kdPerfilOO responsavelDefault;
    
    @NotNull(message = "parametroTarifa.notnull")
    private KDParametroTarifa parametroTarifa;
    
    private String constante;

    @Transient
    private CoEnumWord<kdPerfilOO> coEnumWordTipo;
    
    public TarifaPortuaria() {
    	getCoEnumWordTipo();
	}
    
    public CoEnumWord<kdPerfilOO> getCoEnumWordTipo() {
        if (coEnumWordTipo == null) {
        	coEnumWordTipo = new CoEnumWord<kdPerfilOO>(kdPerfilOO.AGENCIA, kdPerfilOO.values().length);
        	coEnumWordTipo.setInteger(responsaveis != null ? responsaveis : 0);
        }
        return coEnumWordTipo;
    }
    
    public void setCoEnumWordTipo(CoEnumWord<kdPerfilOO> coEnumWordTipo) {
        this.coEnumWordTipo = coEnumWordTipo;
    }
    
    public void habilitaResponsavel(kdPerfilOO prResponsavel) {
    	getCoEnumWordTipo().setEnumEnabled(prResponsavel);
        this.responsaveis = getCoEnumWordTipo().getInteger();
    }

    public void desabilitaResponsavel(kdPerfilOO prResponsavel) {
    	getCoEnumWordTipo().setEnumDisabled(prResponsavel);
        this.responsaveis = getCoEnumWordTipo().getInteger();
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

	public String getConstante() {
		return constante;
	}

	public void setConstante(String constante) {
		this.constante = constante;
	}

	public Integer getResponsaveis() {
		return responsaveis;
	}

	public void setResponsaveis(Integer responsaveis) {
		this.responsaveis = responsaveis;
	}

	public kdPerfilOO getResponsavelDefault() {
		return responsavelDefault;
	}

	public void setResponsavelDefault(kdPerfilOO responsavelDefault) {
		this.responsavelDefault = responsavelDefault;
	}

	public KDParametroTarifa getParametroTarifa() {
		return parametroTarifa;
	}

	public void setParametroTarifa(KDParametroTarifa parametroTarifa) {
		this.parametroTarifa = parametroTarifa;
	}
	
}
