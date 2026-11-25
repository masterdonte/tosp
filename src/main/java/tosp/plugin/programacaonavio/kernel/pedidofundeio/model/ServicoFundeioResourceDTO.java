package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class ServicoFundeioResourceDTO extends CoResourceDTO {

    private CoLocalizationManager aCoLocalization = null;

    public ServicoFundeioResourceDTO(ServicoFundeioDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());

    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        ServicoFundeioDTO lDTO = (ServicoFundeioDTO) prCoEntityDTO;

        /* ENUM */
        lDTO.setViewtipo(aCoLocalization.getMessage(lDTO.getTipo().name()).astMessage.toUpperCase());
    }

}
