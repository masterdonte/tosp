package tosp.plugin.celulose.kernel.etiquetaviagem.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntradaDTO;

public class ProcessarEtiquetaViagemEntradaTaskActivity extends CoTaskActivity {

    private ManutenirEtiquetaViagemEntradaTaskActivity aManutenirEtiquetaViagemEntradaTaskActivity = null;

    private EtiquetaViagemEntradaDTO aEtiquetaViagemEntradaDTO;
    private CoQueryObject aCoQueryObject;

    public ProcessarEtiquetaViagemEntradaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
        aManutenirEtiquetaViagemEntradaTaskActivity = new ManutenirEtiquetaViagemEntradaTaskActivity(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean prepareTask() {
        List<EtiquetaViagemEntradaDTO> lColEtaViagemEntrada = aCoQueryObject.fromType(EtiquetaViagemEntradaDTO.class);
        if (lColEtaViagemEntrada.isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        } else {
            aEtiquetaViagemEntradaDTO = lColEtaViagemEntrada.get(0);
            if (aEtiquetaViagemEntradaDTO.getListaNotasIds() == null || aEtiquetaViagemEntradaDTO.getListaNotasIds().length == 0) {
                this.aCoMessageList.add(aCoLocalization.getMessage("erroNotaFiscalNaoSelecionada", KDType.kdError));
            }
        }

        return !withError();
    }

    @Override
    protected boolean semantic() {

        for (int i = 0; i < aEtiquetaViagemEntradaDTO.getListaNotasIds().length; i++) {
            Long lNotaFiscalId = aEtiquetaViagemEntradaDTO.getListaNotasIds()[i];
            aEtiquetaViagemEntradaDTO.setNotaFiscalId(lNotaFiscalId);
            if (!aManutenirEtiquetaViagemEntradaTaskActivity.Do(aEtiquetaViagemEntradaDTO, KDPersistence.kdInsert)) {
                this.aCoMessageList.addList(aManutenirEtiquetaViagemEntradaTaskActivity.aCoMessageList);
            }

        }
        return !withError();
    }

    public boolean Do(CoQueryObject prCoQueryObject, KDPersistence prKDPersistence) {

        aCoQueryObject = prCoQueryObject;
        aKDPersistence = prKDPersistence;
        return action(aTransactionName);
    }

}
