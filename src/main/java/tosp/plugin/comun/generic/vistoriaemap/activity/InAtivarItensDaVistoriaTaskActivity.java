package tosp.plugin.comun.generic.vistoriaemap.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItemDTO;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItemSpecification;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmapSpecification;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap.KDEstado;

public class InAtivarItensDaVistoriaTaskActivity extends CoTaskActivity {
	
	private CoQueryObject aCoQueryObject;
	private VistoriaItemDTO aVistoriaItemDTO;
    private VistoriaItemSpecification aVistoriaItemSpecification;
    private VistoriaEmapSpecification aVistoriaSpecification;

	public InAtivarItensDaVistoriaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aVistoriaItemSpecification = new VistoriaItemSpecification(prCoContextExecution, prTransactionName);
		aVistoriaSpecification = new VistoriaEmapSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
    protected boolean prepareTask() {
        if (aCoQueryObject.containtsType(VistoriaItemDTO.class)) {
        	aVistoriaItemDTO = aCoQueryObject.fromType(VistoriaItemDTO.class).get(0);        	
        } else {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        }
        return !withError();
    }
	
	@Override
	protected boolean preConditional() {
		VistoriaEmap lVistoria = aVistoriaSpecification.findById(aVistoriaItemDTO.getVistoriaId());
		if(!lVistoria.getEstado().equals(KDEstado.kdEmAnalise))  			
			aCoMessageList.add(aCoLocalization.getMessage("estadoProibidoAlterar", KDType.kdError));
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		aVistoriaItemSpecification.updateAll(aVistoriaItemDTO.getVistoriaId(), aVistoriaItemDTO.getEstado());
		return !withError();
	}

	public boolean Do(CoQueryObject prCoQueryObject) {
        aCoQueryObject = prCoQueryObject;
        return action(aTransactionName);
    }

}
