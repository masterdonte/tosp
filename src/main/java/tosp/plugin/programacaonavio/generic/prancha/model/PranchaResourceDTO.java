package tosp.plugin.programacaonavio.generic.prancha.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimento;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimentoSpecification;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;

public class PranchaResourceDTO extends CoResourceDTO {

    private NCMSpecification aNCMSpecification = null;
    private TipoMovimentoSpecification aTipoMovimentoSpecification = null;
    private OperadorModalSpecification aOperadorModalSpecification = null;

    public PranchaResourceDTO(PranchaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aNCMSpecification = new NCMSpecification(aCoContextExecution, aTransactionName);
        new FluxoGrupoSpecification(aCoContextExecution, aTransactionName);
        aTipoMovimentoSpecification = new TipoMovimentoSpecification(aCoContextExecution, aTransactionName);
        aOperadorModalSpecification = new OperadorModalSpecification(aCoContextExecution, aTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        PranchaDTO lDTO = (PranchaDTO) prCoEntityDTO;

        if (lDTO.getNcmId() != null) {

            NCM lNCM = aNCMSpecification.findById(lDTO.getNcmId());
            lDTO.setViewncmId(lNCM.getDescricao());

        }

        if (lDTO.getTipoMovimentoId() != null) {

            TipoMovimento lTipoMovimento = aTipoMovimentoSpecification.findById(lDTO.getTipoMovimentoId());
            lDTO.setViewtipoMovimentoId(lTipoMovimento.getNome());

        }

        if (lDTO.getOperadorModalId() != null) {

            OrganizacaoOperacional lOrganizacaoOperacional = aOperadorModalSpecification.findById(lDTO.getOperadorModalId());
            lDTO.setViewoperadorModalId(lOrganizacaoOperacional.getNome());

        }

    }

}
