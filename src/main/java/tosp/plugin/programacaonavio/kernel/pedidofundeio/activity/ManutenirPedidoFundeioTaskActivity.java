package tosp.plugin.programacaonavio.kernel.pedidofundeio.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeio;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeioDTO;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeioResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.PedidoFundeioSpecification;

public class ManutenirPedidoFundeioTaskActivity
        extends CoMaintainTaskActivity<PedidoFundeio, PedidoFundeioDTO, PedidoFundeioSpecification, CoResource, PedidoFundeioResourceDTO> {

    // private NavioSpecification aNavioSpecification = null;
    // private LiberacaoPedidoAtracacaoSpecification aLiberacaoSpecification = null;
    // private OperacaoNavioSpecification aOperacaoNavioSpecification = null;
    //
    // private ManutenirNavioMovimentoTaskActivity aViagemTask = null;
    // private NavioMovimentoSpecification aViagemSpecification = null;
    // private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
    // private UsuarioSpecification aUsuarioSpecification = null;
    // private CoSettingSpecification aCoSettingSpecification = null;
    // private FluxoGrupoSpecification aFluxoGrupoSpecification = null;
    // private ItemPedidoAtracacaoSpecification aItemPedidoAtracacaoSpecification = null;

    // private PedidoAtracacao aPedidoOld = null;
    //
    // private boolean canDeleteTaxes;

    public ManutenirPedidoFundeioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, PedidoFundeio.class, PedidoFundeioDTO.class, PedidoFundeioSpecification.class,
                CoResource.class, PedidoFundeioResourceDTO.class);
        // aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
        // aOperacaoNavioSpecification = new OperacaoNavioSpecification(prCoContextExecution, prTransactionName);
        // aLiberacaoSpecification = new LiberacaoPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        // aViagemTask = new ManutenirNavioMovimentoTaskActivity(prCoContextExecution, prTransactionName);
        // aViagemSpecification = new NavioMovimentoSpecification(prCoContextExecution, prTransactionName);
        // aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        // aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
        // aCoSettingSpecification = new CoSettingSpecification(prCoContextExecution, prTransactionName);
        // aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
        // aItemPedidoAtracacaoSpecification = new ItemPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
    }
    // region prepareTask

    @Override
    protected boolean prepareTask() {

        return super.prepareTask();
    }

    // endregion

    // region preConditional

    @Override
    protected boolean preConditional() {

        return super.preConditional();
    }

    // region posConditional

    @Override
    protected boolean posConditional() {

        return !withError();
    }

}
