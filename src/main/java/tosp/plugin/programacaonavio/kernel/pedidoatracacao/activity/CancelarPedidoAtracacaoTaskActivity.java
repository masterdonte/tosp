package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;

public class CancelarPedidoAtracacaoTaskActivity extends CoTaskActivity {

    private PedidoAtracacao aPedidoAtracacao;
    private CoQueryObject aCoQueryObject;
    private ManutenirPedidoAtracacaoTaskActivity aPedidoTaskActivity;
    private PedidoAtracacaoSpecification aPedidoSpecification;

    public CancelarPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
        aPedidoTaskActivity = new ManutenirPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
        aPedidoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean prepareTask() {
        List<PedidoAtracacaoDTO> lCoPedidoAtracacaoDTO = aCoQueryObject.fromType(PedidoAtracacaoDTO.class);
        if (lCoPedidoAtracacaoDTO.isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        } else {
            PedidoAtracacaoDTO lPedidoAtracacaoDTO = lCoPedidoAtracacaoDTO.get(0);
            aPedidoAtracacao = aPedidoSpecification.findById(lPedidoAtracacaoDTO.getId());
            aPedidoAtracacao.setCancelamento(lPedidoAtracacaoDTO.getCancelamento());
        }

        if (!withError() && aPedidoAtracacao == null) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        }
        
        if (!withError() && aPedidoAtracacao.getAtracacao() != null) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorPedidoComNavioAtracado", KDType.kdError));
        }

        if (!withError()) {
            if (KDEstado.kdCancelado.equals(aPedidoAtracacao.getEstado()) || KDEstado.kdEncerrado.equals(aPedidoAtracacao.getEstado())) {
                aCoMessageList.add(aCoLocalization.getMessage("erroAtracacaoEstadoImutavel", KDType.kdError));
            }
        }

        return !this.aCoMessageList.withError();
    }

    @Override
    protected boolean semantic() {
        aCoContextExecution.put(ConstantEmap.TASK_CANCELAR_PEDIDO, true);
        aPedidoAtracacao.setCancelado(new Date());
        aPedidoAtracacao.setUsuarioIdCan(getCoSession().getCoUserId());
        aPedidoAtracacao.setEstado(PedidoAtracacao.KDEstado.kdCancelado);
        if (!aPedidoTaskActivity.Do(aPedidoAtracacao, KDPersistence.kdUpdate))
            this.aCoMessageList.addList(aPedidoTaskActivity.aCoMessageList);
        return !this.aCoMessageList.withError();
    }

    public boolean Do(PedidoAtracacao prPedidoAtracacao) {
        aPedidoAtracacao = prPedidoAtracacao;
        return action(aTransactionName);
    }

    public boolean Do(CoQueryObject prCoQueryObject) {
        aCoQueryObject = prCoQueryObject;
        return action(aTransactionName);
    }

    public String getResultWithEntity() {
        String lResult = super.getResult();

        if (!this.aCoMessageList.withError() && aPedidoTaskActivity != null) {
            lResult = aPedidoTaskActivity.getResult();
        }

        return lResult;
    }

    // @Override
    // protected boolean preConditional() {
    // PedidoAtracacao lPedidoAtracacao = aPedidoSpecification.findById(aPedidoAtracacao.getId());
    // aPedidoAtracacao.setEstado(PedidoAtracacao.KDEstado.kdCancelado);
    // if(!aPedidoAtracacao.isValidState(lPedidoAtracacao, KDPersistence.kdState)) {
    // this.aCoMessageList.add(aCoLocalization.getMessage("errorCancelarPedido", KDType.kdError));
    // }
    // return !withError();
    // }

}
