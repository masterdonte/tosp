package tosp.plugin.hardware.kernel.fluxos.model;

import java.util.Date;

import org.apache.commons.lang.StringUtils;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.nucleus.generic.colaboradores.visitante.model.ExFluxoVisitanteDTO;

@SuppressWarnings("serial")
public class FluxoPainelDTO extends CoEntityDTO{
	
	private Long id;
    private Long dispositivoId;
    private String ocorrencia;
    
	private String placa;
    private String cpf; 
    private String peso;   
    private String container1;
    private String container2;
    
    private String cliente;
    private String produto;
    private String urlPlaca;
    private String encodedImage;
    
    private int  tipoES;
    private Long fluxoId;
    private Long condutorId;
    
    private String mensagem;
    private String msgPlaca;
    private String msgCpf;
    private String msgPeso;
    
    private String codigoBio;
    private String codigoBal;
    private String codigoOcr;
    private String codigoPmv;
    private String codigoCan;
    
    private String classSistema;
    private String classOrc;
    private String classBio;
    private String classPeso;
    
	private String circleStatus;    
	private String columnClass;
	private int status;
	private Date occurrence;
	
	private String marcaVeiculo;
	private String modeloVeiculo;
	private String corVeiculo;
	
    public FluxoPainelDTO() {
        super();
    	this.setMensagem("");
    }
    
    public FluxoPainelDTO(CoQueryObjectDynamic prCQOD){ 
    	Long dispositivoId = prCQOD.getAsLong  (FluxoPainelDTO.class.getSimpleName(), "dispositivoId");    	
		String placa 	   = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "placa");
		String cpf   	   = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "cpf");
		String peso   	   = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "peso");
		String urlPlaca    = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "urlPlaca");
		String container1  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "container1");
		String container2  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "container2");
		
		String codigoBio  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "codigoBio");
		String codigoBal  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "codigoBal");
		String codigoOcr  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "codigoOcr");
		String codigoPmv  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "codigoPmv");
		String codigoCan  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "codigoCan");
		
		String marcaVeic  = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "marcaVeiculo");
		String modeloVeic = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "modeloVeiculo");
		String corVeic    = prCQOD.getAsString(FluxoPainelDTO.class.getSimpleName(), "corVeiculo");
		
		this.setDispositivoId(dispositivoId);
		this.setPlaca(placa);
		this.setCpf(cpf);
		this.setPeso(peso);		
		this.setUrlPlaca(urlPlaca);		
		this.setContainer1(container1);
		this.setContainer2(container2);
		
		this.setCodigoBal(codigoBal);
		this.setCodigoBio(codigoBio);
		this.setCodigoOcr(codigoOcr);
		this.setCodigoPmv(codigoPmv);
		this.setCodigoCan(codigoCan);
		
		this.setMarcaVeiculo(marcaVeic);
		this.setModeloVeiculo(modeloVeic);
		this.setCorVeiculo(corVeic);
		
		this.setMensagem(""); 
    }
	
    public FluxoPainelDTO(String prCulture) {
        this(new FluxoPainel(), prCulture);
    }

    public FluxoPainelDTO(FluxoPainel prPainelFluxo, String prCulture) {
        super(prPainelFluxo, prCulture);
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getDispositivoId() {
		return dispositivoId;
	}

	public void setDispositivoId(Long dispositivoId) {
		this.dispositivoId = dispositivoId;
	}

	public String getOcorrencia() {
		return ocorrencia;
	}

	public void setOcorrencia(String ocorrencia) {
		this.ocorrencia = ocorrencia;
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

	public String getPeso() {
		return peso;
	}

	public void setPeso(String peso) {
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

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getProduto() {
		return produto;
	}

	public void setProduto(String produto) {
		this.produto = produto;
	}

	public String getUrlPlaca(){
		return urlPlaca;
	}

	public void setUrlPlaca(String urlPlaca) {
		this.urlPlaca = urlPlaca;
	}

	public String getEncodedImage() {
		return encodedImage;
	}

	public void setEncodedImage(String encodedImage) {
		this.encodedImage = encodedImage;
	}

	public int getTipoES() {
		return tipoES;
	}

	public void setTipoES(int tipoES) {
		this.tipoES = tipoES;
	}
	
	public Long getFluxoId() {
		return fluxoId;
	}

	public void setFluxoId(Long fluxoId) {
		this.fluxoId = fluxoId;
	}

	public Long getCondutorId() {
		return condutorId;
	}

	public void setCondutorId(Long condutorId) {
		this.condutorId = condutorId;
	}

	public String getMensagem() {
		return mensagem;
	}

	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}
	
	public void setMensagem(String mensagem, int status) {
		this.mensagem = mensagem;
		this.status = status;
		setClassSistema("msg-dv-" + status);
	}

	public String getMsgPlaca() {
		return msgPlaca;
	}

	public void setMsgPlaca(String msgPlaca) {
		this.msgPlaca = msgPlaca;
	}

	public String getMsgCpf() {
		return msgCpf;
	}

	public void setMsgCpf(String msgCpf) {
		this.msgCpf = msgCpf;
	}

	public String getMsgPeso() {
		return msgPeso;
	}

	public void setMsgPeso(String msgPeso) {
		this.msgPeso = msgPeso;
	}

	public String getCodigoBio() {
		return codigoBio;
	}

	public void setCodigoBio(String codigoBio) {
		this.codigoBio = codigoBio;
	}

	public String getCodigoBal() {
		return codigoBal;
	}

	public void setCodigoBal(String codigoBal) {
		this.codigoBal = codigoBal;
	}

	public String getCodigoOcr() {
		return codigoOcr;
	}

	public void setCodigoOcr(String codigoOcr) {
		this.codigoOcr = codigoOcr;
	}

	public String getClassSistema() {
		return classSistema;
	}

	public void setClassSistema(String classSistema) {
		this.classSistema = classSistema;
	}

	public String getClassOrc() {
		return classOrc;
	}

	public void setClassOrc(String classOrc) {
		this.classOrc = classOrc;
	}

	public String getClassBio() {
		return classBio;
	}

	public void setClassBio(String classBio) {
		this.classBio = classBio;
	}

	public String getClassPeso() {
		return classPeso;
	}

	public void setClassPeso(String classPeso) {
		this.classPeso = classPeso;
	}

	public String getCircleStatus() {
		return circleStatus;
	}

	public void setCircleStatus(String circleStatus) {
		this.circleStatus = circleStatus;
	}

	public String getColumnClass() {
		return columnClass;
	}

	public void setColumnClass(String columnClass) {
		this.columnClass = columnClass;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}
	
	public void adicionaErro(String erro) {
		this.mensagem += erro + "\n";
	}
    
	public void preparaMensagemDV(String erroDV, int status){		
		if(this.mensagem.equals(""))
			this.mensagem = erroDV;
		setStatus(status);
		setClassSistema("msg-dv-" + status);
		setCircleStatus("circle circle-dv-" + status);		
		setColumnClass("valign" + (status == 1 ? " sucesso" : ""));
	}
	
	public void preparaMensagemDFOCR(String msg, int status) {		
		setMsgPlaca(msg);
		setClassOrc("msg-df-" + status);		
	}
	
	public void preparaMensagemDFBiometria(String msg, int status) {		
		setMsgCpf(msg);
		setClassBio("msg-df-" + status);		
	}
	
	public void preparaMensagemDFBalanca(String msg, int status) {		
		setMsgPeso(msg);
		setClassPeso("msg-df-" + status);		
	}
	
	public boolean isBalanca() {
		return StringUtils.isNotBlank(codigoBal);
	}
	
	public boolean isBiometria() {
		return StringUtils.isNotBlank(codigoBio);
	}
	
	public boolean isBalancaPan() {
		return isBalanca() && !codigoBal.equals(ConstantEmap.BALANCA_PRC_DF);
	}
	
	public ExFluxoVisitanteDTO recuperarFluxoVisitante() {
		ExFluxoVisitanteDTO lFluxo = new ExFluxoVisitanteDTO();
		lFluxo.setFluxoId(this.getFluxoId());
		lFluxo.setPlaca(this.getPlaca());
		lFluxo.setTipoES(this.getTipoES());
		lFluxo.setVisitanteId(this.getCondutorId());
		return lFluxo;
	}
	
	@Override
	public String toString() {
		return "FluxoPainelDTO [placa=" + placa + ", cpf=" + cpf + ", peso=" + peso + ", container1=" + container1
				+ ", container2=" + container2 + ", tipoES=" + tipoES + ", condutorId=" + condutorId + ", mensagem="
				+ mensagem + ", codigoBio=" + codigoBio + ", codigoBal=" + codigoBal + ", codigoOcr=" + codigoOcr
				+ ", status=" + status + "]";
	}

	public Date getOccurrence() {
		return occurrence;
	}

	public void setOccurrence(Date occurrence) {
		this.occurrence = occurrence;
	}

	public String getCodigoPmv() {
		return codigoPmv;
	}

	public void setCodigoPmv(String codigoPmv) {
		this.codigoPmv = codigoPmv;
	}

	public String getCodigoCan() {
		return codigoCan;
	}

	public void setCodigoCan(String codigoCan) {
		this.codigoCan = codigoCan;
	}

	public String getMarcaVeiculo() {
		return marcaVeiculo;
	}

	public void setMarcaVeiculo(String marcaVeiculo) {
		this.marcaVeiculo = marcaVeiculo;
	}

	public String getModeloVeiculo() {
		return modeloVeiculo;
	}

	public void setModeloVeiculo(String modeloVeiculo) {
		this.modeloVeiculo = modeloVeiculo;
	}

	public String getCorVeiculo() {
		return corVeiculo;
	}

	public void setCorVeiculo(String corVeiculo) {
		this.corVeiculo = corVeiculo;
	}
	
}
