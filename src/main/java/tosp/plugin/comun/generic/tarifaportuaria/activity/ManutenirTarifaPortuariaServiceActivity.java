package tosp.plugin.comun.generic.tarifaportuaria.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;

public class ManutenirTarifaPortuariaServiceActivity extends CoMaintainServiceActivity<ManutenirTarifaPortuariaTaskActivity> {

	public ManutenirTarifaPortuariaServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution, ManutenirTarifaPortuariaTaskActivity.class);		
	}
	
	public String doItemTarifaPortuaria(CoQueryObject prCoQueryObject, KDPersistence prKdPersistence){
		ManutenirItemTarifaPortuariaTaskActivity lItemTarifaPortuariaTaskActivity = new ManutenirItemTarifaPortuariaTaskActivity(aCoContextExecution, aTransactionName);
		lItemTarifaPortuariaTaskActivity.Do(prCoQueryObject, prKdPersistence);

		return lItemTarifaPortuariaTaskActivity.getResult();
	}


	public String doItemTarifaPortuaria(CoQueryObjectDynamic prCoQueryObjectDynamic){
		ManutenirItemTarifaPortuariaTaskActivity lItemTarifaPortuariaTaskActivity = new ManutenirItemTarifaPortuariaTaskActivity(aCoContextExecution, aTransactionName);
		lItemTarifaPortuariaTaskActivity.Do(prCoQueryObjectDynamic);

		return lItemTarifaPortuariaTaskActivity.getResult();
	}
}



