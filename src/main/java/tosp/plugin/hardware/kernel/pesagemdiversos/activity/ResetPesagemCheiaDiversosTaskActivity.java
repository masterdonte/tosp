package tosp.plugin.hardware.kernel.pesagemdiversos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.cosession.model.CoSession;
import tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversos;
import tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosDTO;
import tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosSpecification;

public class ResetPesagemCheiaDiversosTaskActivity extends CoTaskActivity{
	
	private PesagemDiversosSpecification aPesagemDiversosSpecification = null;
	private PesagemDiversosDTO aPesagemDiversosDTO;
	private CoQueryObject aCoQueryObject;

    public ResetPesagemCheiaDiversosTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {   
    	super(prCoContextExecution, prTransactionName);
    	aPesagemDiversosSpecification = new PesagemDiversosSpecification(prCoContextExecution, prTransactionName);
    }
    
    @Override
    protected boolean prepareTask() {
        if (aCoQueryObject.containtsType(PesagemDiversosDTO.class)) {
        	aPesagemDiversosDTO = aCoQueryObject.fromType(PesagemDiversosDTO.class).get(0);        	
        } else {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        }
        return !withError();
    }
    
    @Override
    protected boolean preConditional() {
		PesagemDiversos lPrevious = aPesagemDiversosSpecification.findById(aPesagemDiversosDTO.getId());
		if(lPrevious.getCancelado() != null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Este registro j&aacute est&aacute cancelado!"));
    	}   		
		return !withError();
    }
    
    @Override
    protected boolean semantic() {
    	CoSession lCoSession = (CoSession) aCoContextExecution.get(CoConstant.COSESSION);
    	aPesagemDiversosSpecification.resetarPesagem(aPesagemDiversosDTO.getId(), lCoSession.getCoUserId());
    	return !withError();
    }
   
    
    public boolean Do(CoQueryObject prCoQueryObject) {
        aCoQueryObject = prCoQueryObject;
        return action(aTransactionName);
    }
}