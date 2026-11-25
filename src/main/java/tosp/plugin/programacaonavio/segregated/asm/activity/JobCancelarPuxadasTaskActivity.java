package tosp.plugin.programacaonavio.segregated.asm.activity;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;
import tosp.plugin.programacaonavio.segregated.asm.model.JobsEmapSpecification;
import tosp.product.alm.management.age.kernel.transportebuffer.activity.CancelarTransporteBufferTaskActivity;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBuffer;

public class JobCancelarPuxadasTaskActivity extends CoTaskActivity {

    public List<TransporteBuffer> aCoTransporteBuffer;
    public JobsEmapSpecification aJobsEmapSpecification;
    public CoSettingSpecification aCoSettingSpecification;
    public CancelarTransporteBufferTaskActivity aCancelarTBufferTask;
    public Long aMinutosCancelarPuxada;
    
    private Logger aLoggerCancPuxada;
    
    public JobCancelarPuxadasTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
        aJobsEmapSpecification = new JobsEmapSpecification(prCoContextExecution, prTransactionName);
        aCoSettingSpecification = new CoSettingSpecification(prCoContextExecution, prTransactionName);
        aCancelarTBufferTask = new CancelarTransporteBufferTaskActivity(aCoContextExecution, aTransactionName);
        aLoggerCancPuxada = LogManager.getLogger("manutenirApontamento");
    }

    @Override
    protected boolean preConditional() {
        CoSetting lCoSetting = aCoSettingSpecification.findByUniqueField("key", "MINUTOS_CANCELAR_PUXADA");        
        aMinutosCancelarPuxada = lCoSetting != null ? Long.parseLong(lCoSetting.getValue()) : 90L;
        aCoTransporteBuffer = aJobsEmapSpecification.findTransporteBufferParaCancelar(null);
        return !withError();
    }
    
    @Override
    protected boolean semantic() {
	    for (TransporteBuffer lTBuffer : aCoTransporteBuffer) {  	
	    	long diffMinutos = Duration.between( lTBuffer.getPuxada().toInstant(), Instant.now() ).toMinutes();
	    	if (diffMinutos > aMinutosCancelarPuxada  ) {
	    		aLoggerCancPuxada.info("VEICULO COM PUXADA CANCELADA: " + lTBuffer.getNomeTransporte());
		    	aCancelarTBufferTask.aCoMessageList.clear();
	            if (!aCancelarTBufferTask.Do(lTBuffer))
	                this.aCoMessageList.addAll(aCancelarTBufferTask.aCoMessageList.errorAsWarning()); 
	    	}
        }
        return super.semantic();
    }
    
    @SuppressWarnings("unused")
	private boolean isVeiculoBloqueado(Long prTransporteId) {
    	// || isVeiculoBloqueado(lTBuffer.getTransporteId())
    	boolean flag = aJobsEmapSpecification.isVeiculoBloqueado(prTransporteId);
    	if(flag)
    		aLoggerCancPuxada.info("ID VEICULO BLOQUEADO PROCESSADO: " + prTransporteId);
    	return flag;
	}
    
    @Override
    protected boolean posConditional() {
    	//error("msgGenericDetail", "Adicionando Erro para o processo ser rollbackeado");
    	// this.aCoMessageList.add("Erro cadastrar operação navio do Pedido: " + aEntity.getId() ,KDType.kdError, "");
    	return super.posConditional();
    }

    public boolean Do() {
        return action(aTransactionName);
    }
}
