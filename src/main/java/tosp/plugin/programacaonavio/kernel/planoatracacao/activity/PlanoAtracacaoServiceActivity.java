package tosp.plugin.programacaonavio.kernel.planoatracacao.activity;

import org.springframework.web.multipart.MultipartFile;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class PlanoAtracacaoServiceActivity extends CoMaintainServiceActivity<ManutenirPlanoAtracacaoTaskActivity> {

    public PlanoAtracacaoServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirPlanoAtracacaoTaskActivity.class);
    }
    
    public String DoItemPlanoAtracacao(CoQueryObject lCoQueryObject, KDPersistence prKDPersistence) {
        ManutenirItemPlanoAtracacaoTaskActivity lTask = new ManutenirItemPlanoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObject, prKDPersistence);
        return lTask.getResult();
    }

    public String DoItemPlanoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
    	ManutenirItemPlanoAtracacaoTaskActivity lTask = new ManutenirItemPlanoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObjectDynamic);
        return lTask.getResult();
    }

	public String DoProcessarCsvAtualizacao(MultipartFile prCsvAtualizacao, CoQueryObjectDynamic lCoQueryObjectDynamic) {
		ProcessarCsvAtualizacaoTaskActivity lTask = new ProcessarCsvAtualizacaoTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(prCsvAtualizacao);
		return lTask.getResult();
	}

	public String DoCalcularCobrancasNavio(CoQueryObject lCoQueryObject) {
		CalcularCobrancasNavioTaskActivity lTask = new CalcularCobrancasNavioTaskActivity(aCoContextExecution, aTransactionName);
		lTask.Do(lCoQueryObject);
		return lTask.getResult();
	}

	public String DoGerarPlanoFromPedidoAtracacao(CoQueryObjectDynamic lCoQueryObjectDynamic) {
		GerarPlanoAtracacaoTaskActivity lTask = new GerarPlanoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObjectDynamic);
        return lTask.getResult();
	}
	
	public String DoGetFilas() {
		ClassificacaoFilaTaskActivity lTask = new ClassificacaoFilaTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do();
        return lTask.getResult();
	}

}