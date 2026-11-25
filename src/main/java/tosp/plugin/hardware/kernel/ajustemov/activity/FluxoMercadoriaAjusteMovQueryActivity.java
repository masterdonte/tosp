package tosp.plugin.hardware.kernel.ajustemov.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoQueryActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoSpecification;
import tosp.plugin.hardware.kernel.ajustemov.model.FluxoMercadoriaAjusteMovDTO;
import tosp.plugin.hardware.kernel.ajustemov.model.FluxoMercadoriaAjusteMovResourceDTO;
import tosp.plugin.hardware.kernel.ajustemov.model.MotivoAjusteMov;
import tosp.plugin.hardware.kernel.ajustemov.model.MotivoAjusteMovDTO;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoriaSpecification;

public class FluxoMercadoriaAjusteMovQueryActivity extends CoQueryActivity<FluxoMercadoria, FluxoMercadoriaAjusteMovDTO, FluxoMercadoriaSpecification, FluxoMercadoriaAjusteMovResourceDTO> {

    private AjusteMovimentacaoSpecification aAjusteSpecification;

    public FluxoMercadoriaAjusteMovQueryActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, FluxoMercadoria.class, FluxoMercadoriaAjusteMovDTO.class, FluxoMercadoriaSpecification.class, FluxoMercadoriaAjusteMovResourceDTO.class);
        aAjusteSpecification = new AjusteMovimentacaoSpecification(prCoContextExecution, prTransactionName);
    }

    protected boolean semantic() {        
    	aEntityList = aAjusteSpecification.findFluxoMercadoriaMecanoviario(aCoQueryObjectDynamic);              
        return !aCoMessageList.withError();
    }

    public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;
        return action(aTransactionName);
    }

	public List<MotivoAjusteMovDTO> DoMotivos() {
		List<MotivoAjusteMov> lMotivos = aAjusteSpecification.findAllMotivos();
		return MotivoAjusteMovDTO.toListDTO(lMotivos);
	}
	
	/*
	 @Override
    public String getResult() { 
        if (this.aCoMessageList.withError()) {
        	return super.getResult();
        }
        private List<FluxoMercadoria> aListFluxo;
		CoAggregate<FluxoMercadoria> lCoAggregate = new CoAggregate<FluxoMercadoria>(aListFluxo);
		FluxoMercadoriaAjusteMovResourceDTO lCoResourceDTO = new FluxoMercadoriaAjusteMovResourceDTO(new FluxoMercadoriaAjusteMovDTO(), aCoContextExecution, aTransactionName);
		return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();       
    }
	*/
}