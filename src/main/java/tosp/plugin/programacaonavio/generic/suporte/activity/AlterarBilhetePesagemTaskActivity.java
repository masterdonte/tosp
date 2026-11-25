package tosp.plugin.programacaonavio.generic.suporte.activity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.suportelog.activity.ManutenirSuporteLogTaskActivity;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.comun.generic.suportelog.model.SuporteLog;
import tosp.plugin.comun.generic.suportelog.model.SuporteLogResourceDTO;
import tosp.plugin.programacaonavio.generic.suporte.model.SuporteBilheteSpecification;
import tosp.plugin.programacaonavio.generic.suporte.model.TicketDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaResourceDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class AlterarBilhetePesagemTaskActivity extends CoTaskActivity{
	
	private OperacaoJanelaSpecification aOperacaoJanelaSpecification;
	private ManutenirSuporteLogTaskActivity aSuporteLogTaskActivity;
	private OperacaoJanelaResourceDTO aOperJanelaResourceDTO;
	private SuporteBilheteSpecification aBilheteSpecification;
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private List<TicketDTO> aListTicketDTO;
	private CoQueryObject aCoQueryObject;
	private List<Object> aResultList = new ArrayList<>();
	private TicketDTO aTicketDTO;
	private KDAcaoSuporte aAcao;
	
	public AlterarBilhetePesagemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aOperJanelaResourceDTO = new OperacaoJanelaResourceDTO(new OperacaoJanelaDTO(), aCoContextExecution, aTransactionName);
		aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
		aSuporteLogTaskActivity = new ManutenirSuporteLogTaskActivity(prCoContextExecution, prTransactionName);
		aBilheteSpecification = new SuporteBilheteSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean preConditional() {
		if(aAcao.equals(KDAcaoSuporte.kdConsultaBilhete)) {
			aTicketDTO = aBilheteSpecification.findBilhetePesagem(aCoQueryObjectDynamic);
			if(aTicketDTO == null)
				aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Ticket inválido."));
		}
		
		if(!aAcao.equals(KDAcaoSuporte.kdConsultaBilhete)) {
			aListTicketDTO = aCoQueryObject.fromType(TicketDTO.class);
			
	        if (aListTicketDTO.isEmpty()) {
	            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
	        }
		}
		
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		if(aAcao.equals(KDAcaoSuporte.kdConsultaBilhete)) {
			aResultList = Arrays.asList(aTicketDTO);
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdAlterarPesagem)) {
			processarAlteracaoBilhete();
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdExcluirPesagem)) {
			processarExclusaoBilhete();	
		}
		
		if(aAcao.equals(KDAcaoSuporte.kdAlterarProduto)) {
			processarAlteracaoProduto();		
		}

		return !withError();
	}
	
	private void processarAlteracaoBilhete() {
		TicketDTO lOldTicket = aListTicketDTO.get(0);
		TicketDTO lNewTicket = aListTicketDTO.get(1);
		aBilheteSpecification.alterarPesagemBilhete(lNewTicket);
		salvarLog(aAcao.toString(), lOldTicket.toString(), lNewTicket.toString(), lOldTicket.getObservacao());
	}
	
	private void processarExclusaoBilhete() {
		TicketDTO lTicket = aListTicketDTO.get(0);
		aTicketDTO = aBilheteSpecification.findBilhetePesagem(lTicket.getTicket());
		aBilheteSpecification.excluirPesagemBilhete(lTicket);
		salvarLog(aAcao.toString(), aTicketDTO.toString(), "[]", lTicket.getObservacao());
	}
	
	private void processarAlteracaoProduto() {
		for(TicketDTO lDTO: aListTicketDTO) {
			aBilheteSpecification.alterarProdutoBilhete(lDTO);
			OperacaoJanela lEntity = aOperacaoJanelaSpecification.findById(lDTO.getJanelaIdDes());
			OperacaoJanelaDTO lOperJanelaDTO = (OperacaoJanelaDTO) aOperJanelaResourceDTO.getDTO(lEntity);
			String lNewBl = lOperJanelaDTO.getViewgrupoMercadoriaId();
			salvarLog(aAcao.toString(), lDTO.toString(), lDTO.toString(lNewBl), lDTO.getObservacao());
		}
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
	
	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic, KDAcaoSuporte prAcao) {
    	aCoQueryObjectDynamic = prCoQueryObjectDynamic;
    	aAcao = prAcao;
        return action(aTransactionName);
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
