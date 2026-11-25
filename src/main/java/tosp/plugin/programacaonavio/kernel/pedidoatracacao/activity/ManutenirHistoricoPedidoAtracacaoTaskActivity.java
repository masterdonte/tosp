package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacaoSpecification;

public class ManutenirHistoricoPedidoAtracacaoTaskActivity extends
        CoMaintainTaskActivity<HistoricoPedidoAtracacao, HistoricoPedidoAtracacaoDTO, HistoricoPedidoAtracacaoSpecification, CoResource, HistoricoPedidoAtracacaoResourceDTO> {

    public ManutenirHistoricoPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, HistoricoPedidoAtracacao.class, HistoricoPedidoAtracacaoDTO.class,
                HistoricoPedidoAtracacaoSpecification.class, CoResource.class, HistoricoPedidoAtracacaoResourceDTO.class);
    }

}
