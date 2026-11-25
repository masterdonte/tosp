package tosp.plugin.comun.generic.empresa.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.cohesivemechanism.coutil.CoUtil;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo;

public class EmpresaResourceDTO extends CoResourceDTO {

    public EmpresaResourceDTO(EmpresaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        CoEnumWord<KDTipo> lCoEnumWord = new CoEnumWord<KDTipo>(KDTipo.kdPratico, KDTipo.values().length);
        EmpresaDTO lDTO = (EmpresaDTO) prCoEntityDTO;
        lCoEnumWord.setInteger(lDTO.getTipo());
        lDTO.setKdPratico(lCoEnumWord.isEnumEnabled(KDTipo.kdPratico));
        lDTO.setKdRebocador(lCoEnumWord.isEnumEnabled(KDTipo.kdRebocador));
        lDTO.setKdAmarracao(lCoEnumWord.isEnumEnabled(KDTipo.kdAmarracao));
        lDTO.setViewkdPratico(lDTO.getKdPratico() ? "SIM" : "NAO");
        lDTO.setViewkdRebocador(lDTO.getKdRebocador() ? "SIM" : "NAO");
        lDTO.setViewkdAmarracao(lDTO.getKdAmarracao() ? "SIM" : "NAO");

        lDTO.setCnpj(CoUtil.getFormattedCNPJ(lDTO.getCnpj()));
    };

}
