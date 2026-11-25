package tosp.plugin.celulose.kernel.vinculonotanavio.activity;

import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;

public class VinculoNotaNavioServiceActivity extends CoMaintainServiceActivity<ManutenirVinculoNotaNavioTaskActivity> {

    public VinculoNotaNavioServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirVinculoNotaNavioTaskActivity.class);
    }
        
    public String DoArquivoNotas(MultipartFile prArquivoCsv, CoQueryObject prCoQueryObject) {
        ProcessarVinculoNotasTaskActivity lTask = new ProcessarVinculoNotasTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(prArquivoCsv, prCoQueryObject);
		this.aCoMessageList.addAll(lTask.aCoMessageList);
	    return lTask.getResult();
	}

}


