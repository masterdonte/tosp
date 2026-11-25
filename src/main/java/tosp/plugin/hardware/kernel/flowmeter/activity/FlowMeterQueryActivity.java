package tosp.plugin.hardware.kernel.flowmeter.activity;

import java.util.List;

import tosp.common.aam.generic.dispositivo.model.DispositivoFisico;
import tosp.common.aam.generic.dispositivo.model.DispositivoFisicoDTO;
import tosp.common.aam.generic.dispositivo.model.DispositivoFisicoResourceDTO;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoQueryActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeter;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterDTO;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterResourceDTO;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterSpecification;

public class FlowMeterQueryActivity extends CoQueryActivity<FlowMeter, FlowMeterDTO, FlowMeterSpecification, FlowMeterResourceDTO> {

    private KDQuery aQuery;   
    public enum KDQuery { findDevicesByFLuxo, totalMecanoviario }
	private String aResult;

    public FlowMeterQueryActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, FlowMeter.class, FlowMeterDTO.class, FlowMeterSpecification.class, FlowMeterResourceDTO.class);
    }

    protected boolean semantic() {
        if (aQuery.equals(KDQuery.findDevicesByFLuxo)) 
        	aResult = getResultDevices();
        if (aQuery.equals(KDQuery.totalMecanoviario)) 
        	aResult = aSpecification.getTotalMovimentadoMecanoviario(aCoQueryObjectDynamic).toString();
        
        return !aCoMessageList.withError();
    }

    public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic, KDQuery prKDQuery) {
        this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;
        this.aQuery = prKDQuery;
        return action(aTransactionName);
    }

    @Override
    public String getResult() {        
        return this.aCoMessageList.withError() ? super.getResult(): aResult;
    }

	private String getResultDevices() {
    	List<DispositivoFisico> lDevicesList = aSpecification.findDispositivosByFluxo(aCoQueryObjectDynamic);		
		CoAggregate<DispositivoFisico> lCoAggregate = new CoAggregate<DispositivoFisico>(lDevicesList);
    	DispositivoFisicoResourceDTO lCoResourceDTO = new DispositivoFisicoResourceDTO(new DispositivoFisicoDTO(), aCoContextExecution, aTransactionName);
		return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
	}

}