package tosp.plugin.comun.generic.piclub.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.piclub.model.PIClub;
import tosp.plugin.comun.generic.piclub.model.PIClubDTO;
import tosp.plugin.comun.generic.piclub.model.PIClubResourceDTO;
import tosp.plugin.comun.generic.piclub.model.PIClubSpecification;

public class PIClubTaskActivity extends CoMaintainTaskActivity<PIClub, PIClubDTO, PIClubSpecification, CoResource, PIClubResourceDTO> {

    public PIClubTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {

        super(prCoContextExecution, prTransactionName, PIClub.class, PIClubDTO.class, PIClubSpecification.class, CoResource.class,
                PIClubResourceDTO.class);

    }

}
