package tosp.plugin.hardware.kernel.pesagemdiversos.model;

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
@Entity(name = ConstantEmap.SCHEMA + ".PesagemDiversos")
@Table(schema = ConstantEmap.SCHEMA)
public class PesagemDiversos extends CoEntity {

	@Id
    @Column(name = "id", nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "pesagemdiversos_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    
    @NotNull(message = "kdVeiculoObrigatorio")
    private Long veiculoId;
        
    private Long clienteId;
    
    private Long pagadorId;
    
    private Long produtoId;
        
    private Long eixosId;
    
    private Double pesoTara;
    
    private Double pesoBruto;
    
    private Double pesoLiquido;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataTara;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataPeso;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date cancelado;
    
    private String placa;
    
    private String balanca;
    
    private String observacao;
    
    @Column(name = "tmanual", nullable = false)
    private Integer taraManual;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }
  
	public Long getVeiculoId() {
		return veiculoId;
	}

	public void setVeiculoId(Long veiculoId) {
		this.veiculoId = veiculoId;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}

	public Long getPagadorId() {
		return pagadorId;
	}

	public void setPagadorId(Long pagadorId) {
		this.pagadorId = pagadorId;
	}

	public Long getProdutoId() {
		return produtoId;
	}

	public void setProdutoId(Long produtoId) {
		this.produtoId = produtoId;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public Double getPesoTara() {
		return pesoTara;
	}

	public void setPesoTara(Double pesoTara) {
		this.pesoTara = pesoTara;
	}

	public Double getPesoBruto() {
		return pesoBruto;
	}

	public void setPesoBruto(Double pesoBruto) {
		this.pesoBruto = pesoBruto;
	}

	public Double getPesoLiquido() {
		return pesoLiquido;
	}

	public void setPesoLiquido(Double pesoLiquido) {
		this.pesoLiquido = pesoLiquido;
	}

	public Integer getTaraManual() {
		return taraManual;
	}

	public void setTaraManual(Integer taraManual) {
		this.taraManual = taraManual;
	}

	public Date getDataTara() {
		return dataTara;
	}

	public void setDataTara(Date dataTara) {
		this.dataTara = dataTara;
	}

	public Date getDataPeso() {
		return dataPeso;
	}

	public void setDataPeso(Date dataPeso) {
		this.dataPeso = dataPeso;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}
	
	public Long getEixosId() {
		return eixosId;
	}

	public void setEixosId(Long eixosId) {
		this.eixosId = eixosId;
	}

	public Date getCancelado() {
		return cancelado;
	}

	public void setCancelado(Date cancelado) {
		this.cancelado = cancelado;
	}

	public String getBalanca() {
		return balanca;
	}

	public void setBalanca(String balanca) {
		this.balanca = balanca;
	}

	@Override
	public String toString() {
		return "PesagemDiversos [id=" + id + ", veiculoId="	+ veiculoId + ", clienteId=" + clienteId + ", produtoId=" + produtoId + ", pesoTara=" + pesoTara
				+ ", pesoBruto=" + pesoBruto + ", pesoLiquido=" + pesoLiquido + ", dataTara=" + dataTara + ", dataPeso="
				+ dataPeso + ", placa=" + placa + ", observacao=" + observacao 
				+ ", couseridcre=" + couseridcre + ", couseridupd=" + couseridupd + "]";
	}


}
