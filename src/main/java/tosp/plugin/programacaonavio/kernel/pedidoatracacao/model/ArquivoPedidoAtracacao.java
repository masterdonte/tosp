package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoArquivoPA;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ArquivoPedidoAtracacao")
@Table(schema = ConstantEmap.SCHEMA)
public class ArquivoPedidoAtracacao extends CoEntity {
	
    public enum KDSigilo {
    	kdPublico (0, "PUBLICO"),
        kdPrivado (1, "PRIVADO");
    	
    	KDSigilo(Integer codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }
    	
        Integer codigo;
        String  descricao;
        
        @Override
        public String toString() {
        	return this.descricao;
        }
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    @SequenceGenerator(name = "default_gen", sequenceName = "arquivopedidoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    private Long id;

    @NotNull(message = "descricao.notnull")
    @Size(min = 1, max = 60, message = "nome.size.60")
    private String descricao;

    @NotNull(message = "pedidoatracacao.notnull")
    private Long pedidoAtracacaoId;

    private Long arquivoId;
    private KDSigilo sigilo;
    private KDTipoArquivoPA tipo;
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Long getArquivoId() {
        return arquivoId;
    }

    public void setArquivoId(Long arquivoId) {
        this.arquivoId = arquivoId;
    }

	public KDTipoArquivoPA getTipo() {
		return tipo;
	}

	public void setTipo(KDTipoArquivoPA tipo) {
		this.tipo = tipo;
	}

	public KDSigilo getSigilo() {
		return sigilo;
	}

	public void setSigilo(KDSigilo sigilo) {
		this.sigilo = sigilo;
	}

}