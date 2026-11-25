package tosp.plugin.programacaonavio.generic.suporte.activity;

import java.util.ArrayList;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.suportelog.activity.ManutenirSuporteLogTaskActivity;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.comun.generic.suportelog.model.SuporteLog;
import tosp.plugin.comun.generic.suportelog.model.SuporteLogResourceDTO;
import tosp.plugin.programacaonavio.generic.suporte.model.SuporteBilheteSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.model.Trem;

public class GenericSuporteQueriesTaskActivity extends CoTaskActivity{
	
	private ManutenirSuporteLogTaskActivity aSuporteLogTaskActivity;
	private SuporteBilheteSpecification aSuporteSpecification;
	private CoQueryObjectDynamic aCoQueryOD;
	private List<Object> aResultList = new ArrayList<>();
	private KDAcaoSuporte aAcao;
	
	public GenericSuporteQueriesTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aSuporteSpecification = new SuporteBilheteSpecification(prCoContextExecution, prTransactionName);
		aSuporteLogTaskActivity = new ManutenirSuporteLogTaskActivity(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {		
		return !withError();
	}
	
	@Override
	protected boolean preConditional() {		
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		if(aAcao.equals(KDAcaoSuporte.kdConsultarMotorista))
			warn("msgGenericDetail", aSuporteSpecification.consultarMotorista(aCoQueryOD));
		
		if(aAcao.equals(KDAcaoSuporte.kdReabrirComposicao)) {
			info("msgGenericDetail", aSuporteSpecification.reabrirComposicao(aCoQueryOD));
			String lObservacao = aCoQueryOD.getAsString(Trem.class.getSimpleName(), "observacao");
			salvarLog(aAcao.toString(), aCoQueryOD.toString(), "[]", lObservacao);
		}

		return !withError();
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
	
	public boolean Do(CoQueryObjectDynamic prCQOD, KDAcaoSuporte prAcao) {
    	aCoQueryOD = prCQOD;
    	aAcao = prAcao;
        return action(aTransactionName);
    }

	@Override
	public String getResult() {	
		//String lResult = aResultList.isEmpty() ? super.getResult() : CoJSON.toJSON(this.aResultList);
		return super.getResult();
	}
	
}
