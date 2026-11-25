package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;

@SuppressWarnings("rawtypes")
public class PlanoMovimentacaoServiceActivity extends CoMaintainServiceActivity<ManutenirPlanoMovimentacaoTaskActivity> {

    private ManutenirPlanoMovimentacaoTaskActivity alTaskPlanoMovimentacao;

    public PlanoMovimentacaoServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution, ManutenirPlanoMovimentacaoTaskActivity.class);

    }

    private boolean manutenirPlanoMovimentacao(KDPersistence prKDPersistence, Long prPedidoAtracacaoId) {
        alTaskPlanoMovimentacao = new ManutenirPlanoMovimentacaoTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);
        PlanoMovimentacao lPlanoMovimentacao = new PlanoMovimentacao();
        lPlanoMovimentacao.setPedidoAtracacaoId(prPedidoAtracacaoId);

        boolean lhaveError = false;
        if (!KDPersistence.kdSelect.equals(prKDPersistence)) {
            lhaveError = alTaskPlanoMovimentacao.Do(lPlanoMovimentacao, KDPersistence.kdUpdate);
        }
        this.aCoMessageList.addAll(alTaskPlanoMovimentacao.aCoMessageList);
        return lhaveError;
    }
    // region ItemPlanoMovimentacaoGranelSolido

    public String doIPMGranelSolido(CoQueryObject prCoQueryObject, KDPersistence prKDPersistence) {

        ManutenirIPMGranelSolidoTaskActivity lTask = new ManutenirIPMGranelSolidoTaskActivity(aCoContextExecution,
                CoConstant.TRANSACTION_DEFAULT);
        lTask.aCoMessageList.clear();

        List<IPMGranelSolidoDTO> lCoPMDTO = prCoQueryObject.fromType(IPMGranelSolidoDTO.class);
        if (lCoPMDTO.isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        } else {
            Long lPedidoAtracacaoId = ((IPMGranelSolidoDTO) lCoPMDTO.get(0)).getPedidoAtracacaoId();
            if (!manutenirPlanoMovimentacao(KDPersistence.kdUpdate, lPedidoAtracacaoId)) {
                return alTaskPlanoMovimentacao.getResult();
            }
        }

        if (!withError())
            lTask.Do(prCoQueryObject, prKDPersistence);
        this.aCoMessageList.addAll(lTask.aCoMessageList);

        return lTask.getResult();
    }

    public String doIPMGranelSolido(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        ManutenirIPMGranelSolidoTaskActivity lTask = new ManutenirIPMGranelSolidoTaskActivity(aCoContextExecution,
                CoConstant.TRANSACTION_DEFAULT);
        this.aCoMessageList.clear();
        lTask.Do(prCoQueryObjectDynamic);
        this.aCoMessageList.addAll(lTask.aCoMessageList);
        return lTask.getResult();

    }

    // endregion

    // region Sequenciamento IPMGS

    public String DoIPMGSSequenciamento(CoQueryObject prCoQueryObject, KDPersistence prKDPersistence) {

        ManutenirIPMGSSequenciamentoTaskActivity lTask = new ManutenirIPMGSSequenciamentoTaskActivity(aCoContextExecution,
                CoConstant.TRANSACTION_DEFAULT);
        lTask.aCoMessageList.clear();
        List<IPMGSSequenciamentoDTO> lCoPMDTO = prCoQueryObject.fromType(IPMGSSequenciamentoDTO.class);
        if (lCoPMDTO.isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        } else {

            if (KDPersistence.kdInsert.equals(prKDPersistence) || KDPersistence.kdDelete.equals(prKDPersistence)) {
                Long lPedidoAtracacaoId = ((IPMGSSequenciamentoDTO) lCoPMDTO.get(0)).getPedidoAtracacaoId();
                if (!manutenirPlanoMovimentacao(KDPersistence.kdUpdate, lPedidoAtracacaoId)) {
                    return alTaskPlanoMovimentacao.getResult();
                }
            }

        }
        if (!withError()) {
            lTask.Do(prCoQueryObject, prKDPersistence);
            this.aCoMessageList.addAll(lTask.aCoMessageList);
        }

        return lTask.getResult();
    }

    public String DoIPMGSSequenciamento(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        ManutenirIPMGSSequenciamentoTaskActivity lTask = new ManutenirIPMGSSequenciamentoTaskActivity(aCoContextExecution,
                CoConstant.TRANSACTION_DEFAULT);
        this.aCoMessageList.clear();
        lTask.Do(prCoQueryObjectDynamic);
        this.aCoMessageList.addAll(lTask.aCoMessageList);
        return lTask.getResult();

    }

    // endregion

    // region Sequenciamento Cliente PMGS

    public String doIPGMSSequenciamentoCliente(CoQueryObject prCoQueryObject, KDPersistence prKDPersistence) {

        ManutenirIPMGSSequenciamentoClienteTaskActivity lTask = new ManutenirIPMGSSequenciamentoClienteTaskActivity(aCoContextExecution,
                CoConstant.TRANSACTION_DEFAULT);
        lTask.aCoMessageList.clear();
        lTask.Do(prCoQueryObject, prKDPersistence);
        this.aCoMessageList.addAll(lTask.aCoMessageList);

        return lTask.getResult();
    }

    public String doIPGMSSequenciamentoCliente(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        ManutenirIPMGSSequenciamentoClienteTaskActivity lTask = new ManutenirIPMGSSequenciamentoClienteTaskActivity(aCoContextExecution,
                CoConstant.TRANSACTION_DEFAULT);
        this.aCoMessageList.clear();
        lTask.Do(prCoQueryObjectDynamic);
        this.aCoMessageList.addAll(lTask.aCoMessageList);
        return lTask.getResult();

    }

    // endregion

    // region Tratar Plano Movimentação
    public String DoTratarPlanoMovimentacao(CoQueryObject lCoQueryObject, KDEstado prKDEstado) {
        TratarIPMGranelSolidoTaskActivity lTask = new TratarIPMGranelSolidoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObject, prKDEstado);
        return lTask.getResult();
    }

    public String DoProcessarPlanoMovimentacao(CoQueryObject lCoQueryObject, KDEstado prKDEstado) {
        ProcessarPlanoMovimentacaoTaskActivity lTask = new ProcessarPlanoMovimentacaoTaskActivity(aCoContextExecution, aTransactionName);
        lTask.Do(lCoQueryObject);
        return lTask.getResult();
    }

    // endregion
}
