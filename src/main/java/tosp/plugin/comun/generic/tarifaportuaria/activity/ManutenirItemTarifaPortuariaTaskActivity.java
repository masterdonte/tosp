package tosp.plugin.comun.generic.tarifaportuaria.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.tarifaportuaria.model.ItemTarifaPortuaria;
import tosp.plugin.comun.generic.tarifaportuaria.model.ItemTarifaPortuariaDTO;
import tosp.plugin.comun.generic.tarifaportuaria.model.ItemTarifaPortuariaResourceDTO;
import tosp.plugin.comun.generic.tarifaportuaria.model.ItemTarifaPortuariaSpecification;

public class ManutenirItemTarifaPortuariaTaskActivity extends CoMaintainTaskActivity<ItemTarifaPortuaria, ItemTarifaPortuariaDTO, ItemTarifaPortuariaSpecification, CoResource, ItemTarifaPortuariaResourceDTO> {

	public ManutenirItemTarifaPortuariaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, ItemTarifaPortuaria.class, ItemTarifaPortuariaDTO.class, ItemTarifaPortuariaSpecification.class, CoResource.class, ItemTarifaPortuariaResourceDTO.class);		
	}		
	
}
