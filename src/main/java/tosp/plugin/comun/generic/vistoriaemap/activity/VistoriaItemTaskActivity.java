package tosp.plugin.comun.generic.vistoriaemap.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItem;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItemDTO;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItemResourceDTO;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItemSpecification;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmapSpecification;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap.KDEstado;

public class VistoriaItemTaskActivity extends CoMaintainTaskActivity<VistoriaItem, VistoriaItemDTO, VistoriaItemSpecification, CoResource, VistoriaItemResourceDTO> {
	
	private VistoriaEmapSpecification aVistoriaSpecification;
	
    public VistoriaItemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, VistoriaItem.class, VistoriaItemDTO.class, VistoriaItemSpecification.class,
                CoResource.class, VistoriaItemResourceDTO.class);
        aVistoriaSpecification = new VistoriaEmapSpecification(prCoContextExecution, prTransactionName);
    }
    
    @Override
    protected boolean preConditional() {    	
    	if(KDPersistence.kdUpdate.equals(aKDPersistence)){
    		VistoriaEmap lVistoria = aVistoriaSpecification.findById(aEntity.getVistoriaId());
    		if(!lVistoria.getEstado().equals(KDEstado.kdEmAnalise))  			
    			aCoMessageList.add(aCoLocalization.getMessage("estadoProibidoAlterar", KDType.kdError));
    	}    	
    	return !withError();
    }

}
