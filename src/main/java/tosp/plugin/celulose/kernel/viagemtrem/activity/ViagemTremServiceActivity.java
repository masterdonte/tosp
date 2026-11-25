package tosp.plugin.celulose.kernel.viagemtrem.activity;

import org.springframework.web.multipart.MultipartFile;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class ViagemTremServiceActivity extends CoServiceActivity {
	
    public ViagemTremServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}
    
	public String Do(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		ViagemTremTaskAcitivity lTask = new ViagemTremTaskAcitivity(aCoContextExecution, aTransactionName);
		lTask.Do(lCoQueryObjectDynamic);
		return lTask.getResult();
	}
  
	public String Do(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence) {
		ViagemTremTaskAcitivity lTask = new ViagemTremTaskAcitivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObject, prKdPersistence);
		return lTask.getResult();
	}
	
	public String DoProcessarArquivo(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence) {
		ViagemTremTaskAcitivity lTask = new ViagemTremTaskAcitivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCoQueryObject, prKdPersistence);
		return lTask.getResult();
	}
	
	public String DoProcessarArquivo(MultipartFile prArquivoCsv, CoQueryObject lCoQueryObject) {
		ProcessarComposicaoTaskActivity lTask = new ProcessarComposicaoTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prArquivoCsv, lCoQueryObject);
		return lTask.getResult();
	}

	public String DoExcluirTransporte(CoQueryObject lCoQueryObject) {
		ExcluirTransporteTaskActivity lTask = new ExcluirTransporteTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(lCoQueryObject);
		return lTask.getResult();
	}

}
