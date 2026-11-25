package tosp.plugin.programacaonavio.generic.suporte.model;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;

@SuppressWarnings("serial")
public class NotaEmapDTO extends CoEntityDTO{

	private Long id;
	private Long operacaoId;
	private Long notaEspelhoId;
	private String numeroNF;
	private Integer estado;
	private String observacao;
	private String erroErp;
	
	private Boolean tabela01;
	private Boolean tabela02;
	private Boolean tabela03;
	private Boolean tabela7p;
	private Boolean tabela7a;
	
	private String referencia;
	
	public NotaEmapDTO(){
	}

	public Long getOperacaoId() {
		return operacaoId;
	}

	public void setOperacaoId(Long operacaoId) {
		this.operacaoId = operacaoId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getNotaEspelhoId() {
		return notaEspelhoId;
	}

	public void setNotaEspelhoId(Long notaEspelhoId) {
		this.notaEspelhoId = notaEspelhoId;
	}

	public String getNumeroNF() {
		return numeroNF;
	}

	public void setNumeroNF(String numeroNF) {
		this.numeroNF = numeroNF;
	}

	public Integer getEstado() {
		return estado;
	}

	public void setEstado(Integer estado) {
		this.estado = estado;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	

	public String getErroErp() {
		return erroErp;
	}

	public void setErroErp(String erroErp) {
		this.erroErp = erroErp;
	}

	public Boolean getTabela01() {
		return tabela01;
	}

	public void setTabela01(Boolean tabela01) {
		this.tabela01 = tabela01;
	}

	public Boolean getTabela02() {
		return tabela02;
	}

	public void setTabela02(Boolean tabela02) {
		this.tabela02 = tabela02;
	}

	public Boolean getTabela03() {
		return tabela03;
	}

	public void setTabela03(Boolean tabela03) {
		this.tabela03 = tabela03;
	}

	public Boolean getTabela7p() {
		return tabela7p;
	}

	public void setTabela7p(Boolean tabela7p) {
		this.tabela7p = tabela7p;
	}

	public Boolean getTabela7a() {
		return tabela7a;
	}

	public void setTabela7a(Boolean tabela7a) {
		this.tabela7a = tabela7a;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	@Override
	public String toString() {
		return "NotaEmapDTO [id=" + id + ", notaEspelhoId=" + notaEspelhoId	+ ", numeroNF=" + numeroNF + ", estado=" + estado + ", erroErp=" + erroErp +"]";
	}

	public String getParametrosFecharOperacao() {
		CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
		lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "id", operacaoId);
		lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "tabela01", tabela01 == null ? false : tabela01);
		lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "tabela02", tabela02 == null ? false : tabela02);
		lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "tabela03", tabela03 == null ? false : tabela03);
		lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "tabela7p", tabela7p == null ? false : tabela7p);
		lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "tabela7a", tabela7a == null ? false : tabela7a);
		return lCQOD.toJSON();
	}
	
	public String getParametrosValidarNF() {
		return "{\"entityId\":" + notaEspelhoId.longValue() + "}" ;
	}
	
	public String getParametrosFatContainer() {
		CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
		lCQOD.addFilterField(Object.class.getSimpleName(), "dataFaturamento", referencia);
		return lCQOD.toJSON();
	}

	public String toStringGerarApts() {
		return "NotaEmapDTO [operacaoId=" + operacaoId + ", tabela01=" + (tabela01 == null ? false : tabela01) + ", tabela02=" + (tabela02 == null ? false : tabela02)
				+ ", tabela03=" + (tabela03 == null ? false : tabela03)	+ ", tabela7p=" + (tabela7p == null ? false : tabela7p)
				+ ", tabela7a=" + (tabela7a == null ? false : tabela7a) + "]";
	}
	
	public String toStringFatContainer() {
		CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
		lCQOD.addFilterField(Object.class.getSimpleName(), "dataFaturamento", referencia);
		return lCQOD.toString();
	}

	public boolean isCriticada() {
		return estado != null && estado.intValue() == 5;
	}
	
	public boolean isIntegrada() {//kdEmConstrucao(0), kdLiberada(1), kdEmIntegracao(2), kdIntegrada(3), kdCancelada(4), kdCriticada(5), kdSimulacao(6)
		return estado != null && estado.intValue() == 3;
	}
	
	public boolean podeCancelar() {
		return estado != null && (estado.intValue() == 3 || estado.intValue() == 5);
	}

	public boolean isDataFaturamentoValido() {
		DateFormat aFormatter = new SimpleDateFormat("dd/MM/yyyy");
		Date lDataFaturamento = null;
		
		try {
			lDataFaturamento = aFormatter.parse(referencia);			
		} catch (Exception e) {
			lDataFaturamento = null;			
		}
		
		return lDataFaturamento != null;
	}
}
