package tosp.plugin.hardware.kernel.fluxos.model;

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
@Entity(name = ConstantEmap.SCHEMA +  ".FluxoPainel")
@Table(schema = ConstantEmap.SCHEMA)
public class FluxoPainel  extends CoEntity{

	@Id
	@Column(name = "id", nullable = false)
	@SequenceGenerator(name = "default_gen", sequenceName = "fluxopainel_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
	private Long id;
	private Long dispositivoId;
	private String placa;
	private String cpf;
	private Double peso;
	private String container1;
	private String container2;
	private String mensagem;
	private int status;

	@Override
	public Long getId() {
		return id;
	}

	@Override
	public void setId(Long id) {
		this.id = id;
	}

	public Long getDispositivoId() {
		return dispositivoId;
	}

	public void setDispositivoId(Long dispositivoId) {
		this.dispositivoId = dispositivoId;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public String getContainer1() {
		return container1;
	}

	public void setContainer1(String container1) {
		this.container1 = container1;
	}

	public String getContainer2() {
		return container2;
	}

	public void setContainer2(String container2) {
		this.container2 = container2;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
	
}
