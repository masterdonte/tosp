package tosp.plugin.programacaonavio.generic.suporte.activity;

import java.util.ArrayList;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.suportelog.activity.ManutenirSuporteLogTaskActivity;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.comun.generic.suportelog.model.SuporteLog;
import tosp.plugin.comun.generic.suportelog.model.SuporteLogResourceDTO;
import tosp.plugin.programacaonavio.generic.suporte.model.CoplaDTO;
import tosp.plugin.programacaonavio.generic.suporte.model.SuporteCoplaSpecification;

public class SuporteCoplaTaskActivity extends CoTaskActivity {
	
	private ManutenirSuporteLogTaskActivity aSuporteLogTaskActivity = null;
	private SuporteCoplaSpecification aSuporteCoplaSpecification = null;
	private List<Object> aResultList = new ArrayList<>();
	private KDAcaoSuporte aAcao;
	private CoQueryObject aCoQueryObject;
	private List<CoplaDTO> aListCoplaDTO;
	
	public SuporteCoplaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aSuporteLogTaskActivity = new ManutenirSuporteLogTaskActivity(prCoContextExecution, prTransactionName);
		aSuporteCoplaSpecification = new SuporteCoplaSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {
		return !withError();
	}
	
	@Override
	protected boolean preConditional() {
		aListCoplaDTO = aCoQueryObject.fromType(CoplaDTO.class);
	    if (aListCoplaDTO.isEmpty()) {
	    	this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		}
	    
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		if (aAcao == KDAcaoSuporte.kdExcluirDocumental) {
			tratarExcluirDocumental();
		}
		
		if(aAcao == KDAcaoSuporte.kdAlterarDocumental) {
			tratarAlteracaoDocumental();
		}
		
		if(aAcao == KDAcaoSuporte.kdAlterarGrupoMerc) {
			tratarAlteracaoGM();
		}
		return !withError();
	}
	
	private void tratarExcluirDocumental() {
		CoplaDTO lCoplaDTO = aListCoplaDTO.get(0);
		int retorno = aSuporteCoplaSpecification.excluirDocumental(lCoplaDTO.getDocumentalId());
		if(retorno == -1)
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Parâmetros inválidos"));
		else
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, "Procedimento executado com sucesso"));    	
			salvarLog(aAcao.toString(), lCoplaDTO.toStringDocumental(), "[]", lCoplaDTO.getObservacao());
		
	}
	
	private void tratarAlteracaoDocumental() {
		CoplaDTO lOldObject = aListCoplaDTO.get(0);
		CoplaDTO lNewObject = aListCoplaDTO.get(1);
		aSuporteCoplaSpecification.alterarDocumental(lNewObject);
		salvarLog(aAcao.toString(), lOldObject.toStringDocumental(), lNewObject.toStringDocumental(), lNewObject.getObservacao());
	}
	
	private void tratarAlteracaoGM() {
		CoplaDTO lOldObject = aListCoplaDTO.get(0);
		CoplaDTO lNewObject = aListCoplaDTO.get(1);
		aSuporteCoplaSpecification.alterarGrupoMercadoria(lNewObject);
		salvarLog(aAcao.toString(), lOldObject.toStringGrupoMerc(), lNewObject.toStringGrupoMerc(), lNewObject.getObservacao());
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
	
	public boolean Do(CoQueryObject coQueryObject, KDAcaoSuporte prAcao) {
    	aCoQueryObject = coQueryObject;
    	aAcao = prAcao;
        return action(aTransactionName);
    }
	
	@Override
	public String getResult() {	
		String lResult = withError() ? super.getResult() : CoJSON.toJSON(this.aResultList);
		return lResult;
	}
}
