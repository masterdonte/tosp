package tosp.plugin.comun.generic.tarifaportuaria.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;

public class TarifaPortuariaResourceDTO extends CoResourceDTO {

    public TarifaPortuariaResourceDTO(TarifaPortuariaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        TarifaPortuariaDTO lDTO = (TarifaPortuariaDTO) prCoEntityDTO;

        CoEnumWord<kdPerfilOO> lCoEnumWord = new CoEnumWord<kdPerfilOO>(kdPerfilOO.CLIENTE, kdPerfilOO.values().length);
        lCoEnumWord.setInteger(lDTO.getResponsaveis());
        lDTO.setKdTipoCliente(lCoEnumWord.isEnumEnabled(kdPerfilOO.CLIENTE));
        lDTO.setKdTipoAgencia(lCoEnumWord.isEnumEnabled(kdPerfilOO.AGENCIA));
        lDTO.setKdTipoIportador(lCoEnumWord.isEnumEnabled(kdPerfilOO.IMPORTADOR));
        lDTO.setKdTipoExportador(lCoEnumWord.isEnumEnabled(kdPerfilOO.EXPORTADOR));
        lDTO.setKdTipoCarrier(lCoEnumWord.isEnumEnabled(kdPerfilOO.CARRIER));
        lDTO.setKdTipoTerminal(lCoEnumWord.isEnumEnabled(kdPerfilOO.TERMINAL));
        lDTO.setKdTipoCondutor(lCoEnumWord.isEnumEnabled(kdPerfilOO.CONDUTOR));
        lDTO.setKdTipoComissaria(lCoEnumWord.isEnumEnabled(kdPerfilOO.COMISSARIA));
        lDTO.setKdTipoDespachante(lCoEnumWord.isEnumEnabled(kdPerfilOO.DESPACHANTE));
        lDTO.setKdTipoNvocc(lCoEnumWord.isEnumEnabled(kdPerfilOO.NVOCC));
        lDTO.setKdTipoMotorista(lCoEnumWord.isEnumEnabled(kdPerfilOO.MOTORISTA));
        lDTO.setKdTipoFornecedor(lCoEnumWord.isEnumEnabled(kdPerfilOO.FORNECEDOR));
        lDTO.setKdTipoFiscal(lCoEnumWord.isEnumEnabled(kdPerfilOO.FISCAL));
        lDTO.setKdTipoVisitante(lCoEnumWord.isEnumEnabled(kdPerfilOO.VISITANTE));
        lDTO.setKdTipoProfissional(lCoEnumWord.isEnumEnabled(kdPerfilOO.PROFISSIONAL));
        lDTO.setKdTipoOperadorModal(lCoEnumWord.isEnumEnabled(kdPerfilOO.OPERADORMODAL));
        
        if (lDTO.getResponsavelDefault() != null) {
            CoLocalizationManager lCoLocalization = new CoLocalizationManager(kdPerfilOO.class, getCulture());
            String lResponsavel = lCoLocalization.getMessage(lDTO.getResponsavelDefault().name()).astMessage.toUpperCase();
            lDTO.setViewresponsaveldefault(lResponsavel);        	
        }
    }
}
