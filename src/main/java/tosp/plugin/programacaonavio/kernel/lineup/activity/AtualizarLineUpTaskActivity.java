package tosp.plugin.programacaonavio.kernel.lineup.activity;

import java.util.Date;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp.KDTipo;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;

public class AtualizarLineUpTaskActivity extends CoTaskActivity {

    private LineUp aLineUp;
    private String aFilterName;
    private CoQueryObjectDynamic aCoQueryObjectDynamic;
    private LineUpSpecification aLineUpSpecification;
    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification;
    private ManutenirLineUpTaskActivity aManutenirLineUpTaskActivity;
    private PedidoAtracacao aPedidoAtracacao = null;

    public AtualizarLineUpTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);

        aLineUpSpecification = new LineUpSpecification(prCoContextExecution, prTransactionName);
        aManutenirLineUpTaskActivity = new ManutenirLineUpTaskActivity(prCoContextExecution, prTransactionName);
        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aFilterName = LineUp.class.getSimpleName();
    }

    @Override
    protected boolean prepareTask() {

        String lFilterName = LineUp.class.getSimpleName();
        if (!aCoQueryObjectDynamic.containsKey(lFilterName)) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        }

        if (!withError()) {
            aLineUp = aLineUpSpecification.findById(aCoQueryObjectDynamic.getAsLong(lFilterName, "lineUpId"));
            if (aLineUp == null)
                this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        }

        return !withError();
    }

    @Override
    protected boolean preConditional() {

        LineUp lLineUp = aLineUpSpecification.findByUltimo(aLineUp.getPedidoAtracacaoId());
        aPedidoAtracacao = aPedidoAtracacaoSpecification.findById(lLineUp.getPedidoAtracacaoId());

        if (!lLineUp.getId().equals(aLineUp.getId()))
            this.aCoMessageList.add(aCoLocalization.getMessage("SomentePodeAtualizarUltimoLineUp", KDType.kdError));

        else if (aPedidoAtracacao == null)
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));

        else if (!lLineUp.getSituacao().equals(KDSituacao.kdAtracado)
                && aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoAtracacao", getLocale()) == null
                && aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoSaida", getLocale()) != null)
            this.aCoMessageList.add(aCoLocalization.getMessage("PrevisaoSaidaSemPrevisaoAtracacao", KDType.kdError));

        else if (aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoAtracacao", getLocale()) != null) {
            if (aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoAtracacao", getLocale()).before(new Date())) {
                this.aCoMessageList.add(aCoLocalization.getMessage("PrevisaoAtracacaoInferiorAAgora", KDType.kdError));
            } else {

                if (aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoAtracacao", getLocale()).before(aPedidoAtracacao.getEta())) {
                    this.aCoMessageList.add(aCoLocalization.getMessage("PrevisaoAtracacaoInferiorETANavio", KDType.kdError));
                } else if (lLineUp.getABordoPOB() != null) {
                    this.aCoMessageList.add(aCoLocalization.getMessage("MarcacaoManobraJaExiste", KDType.kdError));
                }
            }
        } else if (aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoSaida", getLocale()) != null) {
            if (aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoSaida", getLocale()).before(aPedidoAtracacao.getAtracacao())) {
                this.aCoMessageList.add(aCoLocalization.getMessage("PrevisaoSaidaInferiorAtracacaoNavio", KDType.kdError));
            }
        }

        return !withError();
    }

    @Override
    protected boolean semantic() {

        aLineUp.setObservacao(aCoQueryObjectDynamic.getAsString(aFilterName, "observacao"));

        if (aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoAtracacao", getLocale()) != null) {
            aLineUp.setMAtracacao(aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoAtracacao", getLocale()));
            aLineUp.setAAtracacao(aLineUp.getMAtracacao());
        } else {
            aLineUp.setMAtracacao(null);
        }

        if (aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoSaida", getLocale()) != null) {
            aLineUp.setMSaida(aCoQueryObjectDynamic.getAsDateTime(aFilterName, "previsaoSaida", getLocale()));
            Long tempo;
            if (aLineUp.getMAtracacao() != null) {
                tempo = Long.valueOf((aLineUp.getMSaida().getTime() - aLineUp.getMAtracacao().getTime()));
            } else {
                tempo = Long.valueOf((aLineUp.getMSaida().getTime() - new Date().getTime()));
            }

            tempo = (tempo / 1000) / 60;
            aLineUp.setSaida(tempo.intValue());
        } else {
            aLineUp.setMSaida(null);
        }

        if (aCoQueryObjectDynamic.getAsLong(aFilterName, "fluxoGrupoId") != null) {
            aLineUp.setFluxoGrupoIdMan(aCoQueryObjectDynamic.getAsLong(aFilterName, "fluxoGrupoId"));
            aLineUp.setFluxoGrupoIdAut(aLineUp.getFluxoGrupoIdMan());
        } else {
            aLineUp.setFluxoGrupoIdMan(null);
        }

        if (aLineUp.getMAtracacao() != null || aLineUp.getFluxoGrupoIdMan() != null) {
            // if (aLineUp.getManual() == null)
            aLineUp.setManual(new Date());

            aLineUp.setTipo(KDTipo.kdManual);
            aLineUp.setUsuarioId(getCoSession().getCoUserId().longValue());
        } else {
            aLineUp.setManual(null);
            aLineUp.setTipo(KDTipo.kdAutomatico);
            aLineUp.setUsuarioId(getCoSession().getCoUserId().longValue());
        }

        if (!aManutenirLineUpTaskActivity.Do(aLineUp, KDPersistence.kdUpdate))
            aCoMessageList.addList(aManutenirLineUpTaskActivity.aCoMessageList);

        return !withError();
    }

    public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;

        return action(aTransactionName);
    }

}