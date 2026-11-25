package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.text.SimpleDateFormat;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;

public class ItemPlanoMovimentacaoResourceDTO extends CoResourceDTO {

    protected PlanoMovimentacaoSpecification aPlanoMovimentacaoSpecification = null;
    protected PedidoAtracacaoSpecification aPedidoAtracacaoSpecification = null;
    protected NavioSpecification aNavioSpecification = null;

    public ItemPlanoMovimentacaoResourceDTO(ItemPlanoMovimentacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);

        aPlanoMovimentacaoSpecification = new PlanoMovimentacaoSpecification(prCoContextExecution, prTransactionName);
        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {

        super.updateDTO(prCoEntityDTO, prView);

        CoLocalizationManager aCoLocalization = new CoLocalizationManager(getClass(), getCulture());

        ItemPlanoMovimentacaoDTO lDTO = (ItemPlanoMovimentacaoDTO) prCoEntityDTO;

        if (lDTO != null && lDTO.getPlanoMovimentacaoId() != null) {

            PlanoMovimentacao lPlanoMovimentacao = aPlanoMovimentacaoSpecification.findById(lDTO.getPlanoMovimentacaoId());
            PedidoAtracacao lPedidoAtracacao = aPedidoAtracacaoSpecification.findById(lPlanoMovimentacao.getPedidoAtracacaoId());
            Navio lNavio = aNavioSpecification.findById(lPedidoAtracacao.getNavioId());

            String data = new SimpleDateFormat("dd/MM/yyyy").format(lPedidoAtracacao.getEta());
            lDTO.setViewestado(aCoLocalization.getMessage(lPlanoMovimentacao.getEstado().name()).astMessage.toUpperCase());

            lDTO.setPedidoAtracacaoId(lPlanoMovimentacao.getPedidoAtracacaoId());
            lDTO.setViewpedidoAtracacaoId(data + " - " + lNavio.getNome());
            lDTO.setViewoperacaoModal(aCoLocalization.getMessage(lDTO.getOperacaoModal().name()).astMessage.toUpperCase());
            lDTO.setViewTransporteMovimentoId(lPedidoAtracacao.getNavioMovimentoId());
        }

    }
}
