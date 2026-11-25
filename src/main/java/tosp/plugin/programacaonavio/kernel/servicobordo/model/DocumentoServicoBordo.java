package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".DocumentoServicoBordo")
@Table(schema = ConstantEmap.SCHEMA)
public class DocumentoServicoBordo extends CoEntity {

	@Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "documentoservicobordo_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
	private Long id;
	
	private String nome;
	
	private Long servicoBordoId;
	
	private Long arquivoId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Long getServicoBordoId() {
		return servicoBordoId;
	}

	public void setServicoBordoId(Long servicoBordoId) {
		this.servicoBordoId = servicoBordoId;
	}

	public Long getArquivoId() {
		return arquivoId;
	}

	public void setArquivoId(Long arquivoId) {
		this.arquivoId = arquivoId;
	}

}
