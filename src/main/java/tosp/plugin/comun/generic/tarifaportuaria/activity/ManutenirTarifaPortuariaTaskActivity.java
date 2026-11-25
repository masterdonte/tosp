package tosp.plugin.comun.generic.tarifaportuaria.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuariaDTO;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuariaResourceDTO;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuariaSpecification;

public class ManutenirTarifaPortuariaTaskActivity extends CoMaintainTaskActivity<TarifaPortuaria, TarifaPortuariaDTO, TarifaPortuariaSpecification, CoResource, TarifaPortuariaResourceDTO> {
	
	public ManutenirTarifaPortuariaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, TarifaPortuaria.class, TarifaPortuariaDTO.class, TarifaPortuariaSpecification.class, CoResource.class, TarifaPortuariaResourceDTO.class);
	}

    @Override
    protected boolean preConditional() {

        if ((KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence))) {
        	
            if (!aEntity.getCoEnumWordTipo().isEnumEnabled(aEntity.getResponsavelDefault())) {
            	 aCoMessageList.add(aCoLocalization.getMessage("erroResponsavelDefault", KDType.kdError));
            }

        }

        return !withError();
    }
}
