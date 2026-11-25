package tosp.plugin.comun.generic.empresa.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class ManutenirEmpresaServiceActivity extends CoMaintainServiceActivity<ManutenirEmpresaTaskActivity> {

	public ManutenirEmpresaServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirEmpresaTaskActivity.class);		
	}
	
	public String doEmpresaObjeto(CoQueryObject prCoQueryObject, KDPersistence kdPersistence){
		ManutenirEmpresaObjetoTaskActivity lEmpresaObjetoTA = new ManutenirEmpresaObjetoTaskActivity(aCoContextExecution, aTransactionName);
		lEmpresaObjetoTA.Do(prCoQueryObject, kdPersistence);
		return lEmpresaObjetoTA.getResult();
	}
	
	public String doEmpresaObjeto(CoQueryObjectDynamic prCoQueryObjectDynamic){
		ManutenirEmpresaObjetoTaskActivity lEmpresaObjetoTA = new ManutenirEmpresaObjetoTaskActivity(aCoContextExecution, aTransactionName);
		lEmpresaObjetoTA.Do(prCoQueryObjectDynamic);
		return lEmpresaObjetoTA.getResult();
	}

}
