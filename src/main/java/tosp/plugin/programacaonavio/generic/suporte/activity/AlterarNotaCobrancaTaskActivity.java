package tosp.plugin.programacaonavio.generic.suporte.activity;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tosp.common.abm.kernel.mensagem.model.Mensagem;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.cosession.model.CoSession;
import tosp.plugin.comun.generic.suportelog.activity.ManutenirSuporteLogTaskActivity;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.comun.generic.suportelog.model.SuporteLog;
import tosp.plugin.comun.generic.suportelog.model.SuporteLogResourceDTO;
import tosp.plugin.programacaonavio.generic.suporte.model.NotaEmapDTO;
import tosp.plugin.programacaonavio.generic.suporte.model.SuporteNotaSpecification;
import tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity.TEBillFaturamentoContainerTaskActivity;
import tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity.TEBillFecharOperacaoModalTaskActivity;
import tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity.TEBillValidarNotaTaskActivity;

public class AlterarNotaCobrancaTaskActivity extends CoTaskActivity{
	
	private ManutenirSuporteLogTaskActivity aSuporteLogTaskActivity;
	private SuporteNotaSpecification aNotaEmapSpecification;
	private CoQueryObject aCoQueryObject;
	private List<Object> aResultList = new ArrayList<>();
	private NotaEmapDTO aNotaEmapDTO;
	private CoSession aCoSession;
	private KDAcaoSuporte aAcao;
	private String aObservacao;
	
	public AlterarNotaCobrancaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aCoSession = (CoSession) aCoContextExecution.get(CoConstant.COSESSION);
		aNotaEmapSpecification = new SuporteNotaSpecification(prCoContextExecution, prTransactionName);
		aSuporteLogTaskActivity = new ManutenirSuporteLogTaskActivity(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {
		List<NotaEmapDTO> lNotas = aCoQueryObject.fromType(NotaEmapDTO.class);
		if (lNotas.isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
            return !withError();
        }
		aNotaEmapDTO = lNotas.get(0);
		aObservacao = aNotaEmapDTO.getObservacao();
		if(StringUtils.isBlank(aObservacao))
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "A Observação não deve ser vazia."));
		
		return !withError();
	}
	
	@Override
	protected boolean preConditional() {
		if(aAcao.equals(KDAcaoSuporte.kdGerarApontamentos)) return !withError();
		
		if(aAcao.equals(KDAcaoSuporte.kdFaturarContainer)) {
			if(!aNotaEmapDTO.isDataFaturamentoValido())
				aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Valor da data referência inválida"));
			return !withError();
		}
		
		aNotaEmapDTO = aNotaEmapSpecification.findNotaCobrancaById(aNotaEmapDTO.getId());
		if(aNotaEmapDTO == null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nota cobrança não encontrada."));
			return !withError();
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdCancelarNota) && !aNotaEmapDTO.podeCancelar())
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nota não pode ser cancelada."));
	
		if(aAcao.equals(KDAcaoSuporte.kdADesfazerIntegracao) && !aNotaEmapDTO.isIntegrada())
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nota cobrança não foi integrada."));
		
		if(aAcao.equals(KDAcaoSuporte.kdIntegrarNotaEspelho) && !aNotaEmapDTO.isCriticada())
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nota cobrança não está criticada."));
		
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		if(aAcao.equals(KDAcaoSuporte.kdCancelarNota)) {
			processarCancelamentoNota();
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdGerarApontamentos)) {
			processarApontamentos();
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdADesfazerIntegracao)) {
			processarDesfazerIntegracao();
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdIntegrarNotaEspelho)) {
			processarIntegracaoNotaEspelho();
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdFaturarContainer)) {
			processarFaturamentoContainer();
		}

		return !withError();
	}
	
	private void processarCancelamentoNota() {
		aNotaEmapSpecification.cancelarNotaCobranca(aNotaEmapDTO.getId(), aObservacao, aCoSession.getCoUserId());
		NotaEmapDTO lNotaCanc = aNotaEmapSpecification.findNotaCobrancaById(aNotaEmapDTO.getId());
		salvarLog(aAcao.toString(), aNotaEmapDTO.toString(), lNotaCanc.toString(), aObservacao);
	}
	
	private void processarApontamentos() {
		Long lTipoMensagemId = 74L; // EV_FecharOperacaoModal
        Mensagem lMensagem = new Mensagem();
        lMensagem.setTipoMensagemId(lTipoMensagemId);
        lMensagem.setParametros(aNotaEmapDTO.getParametrosFecharOperacao());
        TEBillFecharOperacaoModalTaskActivity lFecharOperacaoTask = new TEBillFecharOperacaoModalTaskActivity(aCoContextExecution, aTransactionName);
        lFecharOperacaoTask.Do(lMensagem);
		this.aCoMessageList.addList(lFecharOperacaoTask.aCoMessageList);
		salvarLog(aAcao.toString(), aNotaEmapDTO.toStringGerarApts(), "[]", aObservacao);
	}
	
	private void processarDesfazerIntegracao() {
		aNotaEmapSpecification.desfazerIntegracaoNota(aNotaEmapDTO.getId(), aCoSession.getCoUserId());
		NotaEmapDTO lNotaUpd = aNotaEmapSpecification.findNotaCobrancaById(aNotaEmapDTO.getId());
		salvarLog(aAcao.toString(), aNotaEmapDTO.toString(), lNotaUpd.toString(), aObservacao);
	}
	
	private void processarIntegracaoNotaEspelho() {
		Long lTipoMensagemId = 82L; // EV_ERP_VALIDARNF
		Mensagem lMensagem = new Mensagem();
        lMensagem.setTipoMensagemId(lTipoMensagemId);
        lMensagem.setParametros(aNotaEmapDTO.getParametrosValidarNF());
        TEBillValidarNotaTaskActivity lValidarNotaTask = new TEBillValidarNotaTaskActivity(aCoContextExecution, aTransactionName);
        lValidarNotaTask.Do(lMensagem);
		this.aCoMessageList.addList(lValidarNotaTask.aCoMessageList);
		NotaEmapDTO lNotaUpd = aNotaEmapSpecification.findNotaCobrancaById(aNotaEmapDTO.getId());
		salvarLog(aAcao.toString(), aNotaEmapDTO.toString(), lNotaUpd.toString(), aObservacao);
	}
	
	private void processarFaturamentoContainer() {
		Long lTipoMensagemId = 233L; // EV_FaturamentoContainer
		Mensagem lMensagem = new Mensagem();
        lMensagem.setTipoMensagemId(lTipoMensagemId);
        lMensagem.setParametros(aNotaEmapDTO.getParametrosFatContainer());
        TEBillFaturamentoContainerTaskActivity lFaturamentoTask = new TEBillFaturamentoContainerTaskActivity(aCoContextExecution, aTransactionName);
        lFaturamentoTask.Do(lMensagem);
		this.aCoMessageList.addList(lFaturamentoTask.aCoMessageList);
		salvarLog(aAcao.toString(), aNotaEmapDTO.toStringFatContainer(), "[]", aObservacao);
	}
	
	private void salvarLog(String prDesc, String prPrevContent, String prPosContent, String prObs) {
		SuporteLog lSuporteLog = new SuporteLog();
		lSuporteLog.setDescricao(prDesc);
		lSuporteLog.setConteudoAnt(prPrevContent);
		lSuporteLog.setConteudoPos(prPosContent);
		lSuporteLog.setObservacao(prObs);
		aSuporteLogTaskActivity.Do(lSuporteLog, KDPersistence.kdInsert);
		this.aCoMessageList.addList(aSuporteLogTaskActivity.aCoMessageList);
		
		if(!withError()) {
			SuporteLogResourceDTO lCoResourceDTO = aSuporteLogTaskActivity.getCoResourceDTO();
			CoEntityDTO lSuporteLogDTO = lCoResourceDTO.getDTO(aSuporteLogTaskActivity.getEntity());
			aResultList.add(lSuporteLogDTO);
		}
	}
	
	public boolean Do(CoQueryObject prCoQueryObject, KDAcaoSuporte prAcao) {
    	aCoQueryObject = prCoQueryObject;
    	aAcao = prAcao;
        return action(aTransactionName);
    }

	@Override
	public String getResult() {	
		String lResult = withError() ? super.getResult() : CoJSON.toJSON(this.aResultList);
		return lResult;
	}
	
}
