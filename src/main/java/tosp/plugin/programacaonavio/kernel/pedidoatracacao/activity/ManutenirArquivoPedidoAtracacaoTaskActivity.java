package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import tosp.common.aft.kernel.arquivo.activity.ManutenirArquivoTaskActivity;
import tosp.common.aft.kernel.arquivo.model.Arquivo;
import tosp.common.aft.kernel.arquivo.model.ArquivoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacaoSpecification;

public class ManutenirArquivoPedidoAtracacaoTaskActivity extends
        CoMaintainTaskActivity<ArquivoPedidoAtracacao, ArquivoPedidoAtracacaoDTO, ArquivoPedidoAtracacaoSpecification, CoResource, ArquivoPedidoAtracacaoResourceDTO> {

    private Arquivo aArquivo;
    private ArquivoSpecification aArquivoSpeficication;
    private ManutenirArquivoTaskActivity aManutenirArquivoTaskActivity;

    public ManutenirArquivoPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, ArquivoPedidoAtracacao.class, ArquivoPedidoAtracacaoDTO.class,
                ArquivoPedidoAtracacaoSpecification.class, CoResource.class, ArquivoPedidoAtracacaoResourceDTO.class);

        aArquivoSpeficication = new ArquivoSpecification(prCoContextExecution, prTransactionName);

        aManutenirArquivoTaskActivity = new ManutenirArquivoTaskActivity(aCoContextExecution, aTransactionName);
    }

    @Override
    protected boolean semantic() {
        if (KDPersistence.kdDelete.equals(aKDPersistence)) {

            aArquivo = aArquivoSpeficication.findById(aEntity.getArquivoId());
            aManutenirArquivoTaskActivity.Do(aArquivo, KDPersistence.kdDelete);
        }

        return super.semantic();
    }

}
