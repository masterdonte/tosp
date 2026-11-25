package tosp.plugin.comun.generic.tarifaportuaria.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;

public class ItemTarifaPortuariaResourceDTO extends CoResourceDTO {

    private CoLocalizationManager aColocalization = null;

    public ItemTarifaPortuariaResourceDTO(ItemTarifaPortuariaDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aColocalization = new CoLocalizationManager(getClass(), getCulture());
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        ItemTarifaPortuariaDTO lDTO = (ItemTarifaPortuariaDTO) prCoEntityDTO;

        if (lDTO.getEmbarcacao() != null) {
            lDTO.setViewembarcacao(aColocalization.getMessage(lDTO.getEmbarcacao().name()).astMessage.toUpperCase());
        }

        if (lDTO.getObjetivoAtracacao() != null) {
            lDTO.setViewobjetivoAtracacao(aColocalization.getMessage(lDTO.getObjetivoAtracacao().name()).astMessage.toUpperCase());
        }

        if (lDTO.getCarga() != null) {
            lDTO.setViewcarga(aColocalization.getMessage(lDTO.getCarga().name()).astMessage.toUpperCase());
        }

    }
}
