package tosp.plugin.celulose.kernel.vinculonotanavio.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavio;
import tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavioDTO;
import tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavioResourceDTO;
import tosp.plugin.celulose.kernel.vinculonotanavio.model.VinculoNotaNavioSpecification;

public class ManutenirVinculoNotaNavioTaskActivity extends CoMaintainTaskActivity
		<VinculoNotaNavio, VinculoNotaNavioDTO, VinculoNotaNavioSpecification, CoResource, VinculoNotaNavioResourceDTO> {


	public ManutenirVinculoNotaNavioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, VinculoNotaNavio.class, VinculoNotaNavioDTO.class, VinculoNotaNavioSpecification.class, CoResource.class, VinculoNotaNavioResourceDTO.class);		
	}
	
	@Override
	protected boolean prepareTask() {
		if( !(aKDPersistence.equals(KDPersistence.kdInsert) || aKDPersistence.equals(KDPersistence.kdSelect)) ) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorOperacaoNaoPermitida", KDType.kdError));
		}
		return super.prepareTask();
	}
}
