package tosp.plugin.programacaonavio.kernel.servicobordo.activity;

import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDAcaoArquivo;
import tosp.plugin.programacaonavio.kernel.servicobordo.activity.ServicoBordoQueryActivity.KDQuery;

public class ServicoBordoServiceActivity extends CoMaintainServiceActivity<ManutenirServicoBordoTaskActivity>{

	public ServicoBordoServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirServicoBordoTaskActivity.class);
	}
	
    public String doDocumentoServicoBordo(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        ManutenirDocumentoServicoBordoTaskActivity lManutenirDocumentoServicoBordoTaskActivity = new ManutenirDocumentoServicoBordoTaskActivity(aCoContextExecution,
                aTransactionName);
        lManutenirDocumentoServicoBordoTaskActivity.Do(prCoQueryObjectDynamic);
        return lManutenirDocumentoServicoBordoTaskActivity.getResult();
    }
    
    public String doDocumentoServicoBordo(CoQueryObject lCoQueryObject, KDPersistence prKDPersistence) {
    	ManutenirDocumentoServicoBordoTaskActivity lTaskActivity = new ManutenirDocumentoServicoBordoTaskActivity(aCoContextExecution, aTransactionName);
        lTaskActivity.Do(lCoQueryObject, prKDPersistence);
        return lTaskActivity.getResult();
    }
    
    public String doDocumento(MultipartFile arquivo, KDAcaoArquivo prAcao, CoQueryObject ICoQueryObject) {
        ArquivoServicoBordoTaskActivity lTask = new ArquivoServicoBordoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.aCoMessageList.clear();
        lTask.Do(arquivo, prAcao, ICoQueryObject);
        this.aCoMessageList.addAll(lTask.aCoMessageList);
        return lTask.getResult();
    }
    
    public String doExcluirdDocumento(MultipartFile arquivo, KDAcaoArquivo prAcao, CoQueryObject ICoQueryObject) {
        ArquivoServicoBordoTaskActivity lTask = new ArquivoServicoBordoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.aCoMessageList.clear();
        lTask.Do(arquivo, prAcao, ICoQueryObject);
        this.aCoMessageList.addAll(lTask.aCoMessageList);
        return lTask.getResult();
    }
    
    public String doAcesso(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence) {
        ManutenirAcessoServicoBordoTaskActivity lTaskActivity = new ManutenirAcessoServicoBordoTaskActivity(aCoContextExecution, aTransactionName);
        lTaskActivity.Do(prCoQueryObject, prKdPersistence);
        return lTaskActivity.getResult();
    }
    
    public String doAcesso(CoQueryObjectDynamic prCoQueryObjectDynamic) {
    	ManutenirAcessoServicoBordoTaskActivity lTaskActivity = new ManutenirAcessoServicoBordoTaskActivity(aCoContextExecution,
    			aTransactionName);
    	lTaskActivity.Do(prCoQueryObjectDynamic);
    	return lTaskActivity.getResult();
    }
    
    public String doFiltrarMotoristas(CoQueryObjectDynamic lCoQueryObjectDynamic) {
    	ServicoBordoQueryActivity lTaskActivity = new ServicoBordoQueryActivity(aCoContextExecution, aTransactionName);
    	lTaskActivity.Do(lCoQueryObjectDynamic, KDQuery.kdMotoristasServicoBordo);
    	return lTaskActivity.getResult();
    }

	public String DoGetAtividades() {
		ServicoBordoQueryActivity lTaskActivity = new ServicoBordoQueryActivity(aCoContextExecution, aTransactionName);
    	lTaskActivity.Do(KDQuery.kdAtividadeBordo);
    	return lTaskActivity.getResult();
	}
}