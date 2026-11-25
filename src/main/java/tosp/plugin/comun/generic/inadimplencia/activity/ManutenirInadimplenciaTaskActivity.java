package tosp.plugin.comun.generic.inadimplencia.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.inadimplencia.model.Inadimplencia;
import tosp.plugin.comun.generic.inadimplencia.model.Inadimplencia.KDStatusNFInadimplente;
import tosp.plugin.comun.generic.inadimplencia.model.InadimplenciaDTO;
import tosp.plugin.comun.generic.inadimplencia.model.InadimplenciaResourceDTO;
import tosp.plugin.comun.generic.inadimplencia.model.InadimplenciaSpecification;

public class ManutenirInadimplenciaTaskActivity extends CoMaintainTaskActivity<Inadimplencia, InadimplenciaDTO, InadimplenciaSpecification, CoResource, InadimplenciaResourceDTO>{
	
	InadimplenciaSpecification aInadimplenciaSpecification;
	
	public ManutenirInadimplenciaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, Inadimplencia.class, InadimplenciaDTO.class, InadimplenciaSpecification.class, CoResource.class,
				InadimplenciaResourceDTO.class);
		aInadimplenciaSpecification = new InadimplenciaSpecification(prCoContextExecution, prTransactionName);
	}
	
    
    @Override
    protected boolean preConditional() {    	
    	Inadimplencia lInadimplencia = null;
    	
    	if(KDPersistence.kdInsert.equals(aKDPersistence)){
    			aEntity.setStatus(KDStatusNFInadimplente.kdAberto);
    	}
    
    	if(KDPersistence.kdUpdate.equals(aKDPersistence)){
    		lInadimplencia = aInadimplenciaSpecification.findById(aEntity.getId());
    		if (lInadimplencia.getStatus().equals(KDStatusNFInadimplente.kdQuitado)) {
				aCoMessageList.add(aCoLocalization.getMessage("erroAtualizarNFAnadimplenteQuitado", KDType.kdError));
			}
    	}
    	
    	if(KDPersistence.kdDelete.equals(aKDPersistence)){
    		lInadimplencia = aInadimplenciaSpecification.findById(aEntity.getId());
    		
			if (!lInadimplencia.getStatus().equals(KDStatusNFInadimplente.kdAberto)) {
				aCoMessageList.add(aCoLocalization.getMessage("erroExcluirNFInadimplenteDiferenteStatusAberto", KDType.kdError));
			}
    	}
    	
    	return !withError();
    }

}
