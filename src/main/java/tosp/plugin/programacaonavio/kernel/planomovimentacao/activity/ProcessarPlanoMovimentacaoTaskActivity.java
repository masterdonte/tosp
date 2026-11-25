package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamento;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoCliente;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoClienteSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolido;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacaoSpecification;
import tosp.product.alm.management.age.generic.agendamentobase.model.AgendamentoBase;
import tosp.product.alm.management.age.generic.agendamentobase.model.AgendamentoBaseSpecification;
import tosp.product.alm.management.age.kernel.agendamentomodal.activity.GerarAgendamentoModalTaskActivity;
import tosp.product.alm.management.age.kernel.agendamentomodal.model.AgendamentoModal;
import tosp.product.alm.management.age.kernel.agendamentomodal.model.AgendamentoModalDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GMM;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GMMSpecification;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimento;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimentoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.area.model.Area;
import tosp.product.alm.nucleus.generic.parametrizacao.area.model.AreaSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDOperacaoModal;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.activity.ManutenirOperacaoJanelaTaskActivity;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class ProcessarPlanoMovimentacaoTaskActivity extends CoTaskActivity {

    private PlanoMovimentacaoDTO aPlanoMovimentacaoDTO;
    private PlanoMovimentacao aPlanoMovimentacao;
    private PedidoAtracacao aPedidoAtracacao;
    private OperacaoModal aOperacaoModal;
    private TipoMovimento aTipoMovimento;
    private AreaSpecification aAreaSpecification;

    private PlanoMovimentacaoSpecification aPlanoMovimentacaoSpecification;
    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification;
    private ItemPedidoAtracacaoSpecification aItemPedidoAtracacaoSpecification;
    private OperacaoModalSpecification aOperacaoModalSpecification;
    private IPMGranelSolidoSpecification aIPMGranelSolidoSpecification;
    private IPMGSSequenciamentoSpecification aIPMGSSequenciamentoSpecification;
    private IPMGSSequenciamentoClienteSpecification aIPMGSSequenciamentoClienteSpecification;
    private FluxoSpecification aFluxoSpecification;
    private TipoMovimentoSpecification aTipoMovimentoSpecification;
    private AgendamentoBaseSpecification aAgendamentoBaseSpecification;
    private GMMSpecification aGMMSpecification;

    private ManutenirPlanoMovimentacaoTaskActivity aManutenirPlanoMovimentacaoTaskActivity;
    private ManutenirOperacaoJanelaTaskActivity aManutenirOperacaoJanela;

    private GerarAgendamentoModalTaskActivity aGerarAgendamentoModalTaskActivity;
    private HashMap<Long, ArrayList<IPMGSSequenciamento>> aHashMapFilaSequencia = null;

    public ProcessarPlanoMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);

        aPlanoMovimentacaoSpecification = new PlanoMovimentacaoSpecification(prCoContextExecution, prTransactionName);
        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aItemPedidoAtracacaoSpecification = new ItemPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
        aIPMGranelSolidoSpecification = new IPMGranelSolidoSpecification(prCoContextExecution, prTransactionName);
        aIPMGSSequenciamentoSpecification = new IPMGSSequenciamentoSpecification(prCoContextExecution, prTransactionName);
        aIPMGSSequenciamentoClienteSpecification = new IPMGSSequenciamentoClienteSpecification(prCoContextExecution, prTransactionName);
        aFluxoSpecification = new FluxoSpecification(prCoContextExecution, prTransactionName);
        aTipoMovimentoSpecification = new TipoMovimentoSpecification(prCoContextExecution, prTransactionName);
        aAgendamentoBaseSpecification = new AgendamentoBaseSpecification(prCoContextExecution, prTransactionName);
        aGerarAgendamentoModalTaskActivity = new GerarAgendamentoModalTaskActivity(prCoContextExecution, prTransactionName);
        aGMMSpecification = new GMMSpecification(prCoContextExecution, prTransactionName);

        aManutenirPlanoMovimentacaoTaskActivity = new ManutenirPlanoMovimentacaoTaskActivity(prCoContextExecution, prTransactionName);
        aManutenirOperacaoJanela = new ManutenirOperacaoJanelaTaskActivity(prCoContextExecution, prTransactionName);
        aAreaSpecification = new AreaSpecification(aCoContextExecution, aTransactionName);
    }

    @Override
    protected boolean prepareTask() {
        aPedidoAtracacao = aPedidoAtracacaoSpecification.findById(aPlanoMovimentacao.getPedidoAtracacaoId());

        Area lArea = null;
        if (aPlanoMovimentacao.getAreaId() != null)
            lArea = aAreaSpecification.findById(aPlanoMovimentacao.getAreaId());

        if (lArea == null)
            this.aCoMessageList.add(aCoLocalization.getMessage("kdAreaBufferIndefinida", KDType.kdError));
        else if (!lArea.getTipo().equals(Area.KDTipo.kdTransporte))
            this.aCoMessageList.add(aCoLocalization.getMessage("kdAreaTipoNaoEhBuffer", KDType.kdError));

        return !withError();
    }

    @Override
    protected boolean preConditional() {

        boolean isSequenciamentoClientePreenchido = aIPMGSSequenciamentoSpecification.isTodosPreenchidos(aPlanoMovimentacao.getId());
        if (!isSequenciamentoClientePreenchido) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorSequenciamentoSemSequenciamentoCliente", KDType.kdError));
        }

        if (!withError()) {
            if (!aPlanoMovimentacao.getEstado().equals(PlanoMovimentacao.KDEstado.kdAprovado))
                this.aCoMessageList.add(aCoLocalization.getMessage("kdPlanoMovimentacaoNaoEstaoAprovadoOuJaProcessado", KDType.kdError));
            else {
                aHashMap.clear();
                aHashMap.put("transporteMovimentoId", aPedidoAtracacao.getNavioMovimentoId());
                List<OperacaoModal> lcoOperacaoModal = aOperacaoModalSpecification.findByFilter(aHashMap);
                if (lcoOperacaoModal == null || lcoOperacaoModal.size() == 0)
                    this.aCoMessageList.add(aCoLocalization.getMessage("kdOperacaoModalNaoEncontradaNoTOS", KDType.kdError));
                else
                    aOperacaoModal = lcoOperacaoModal.get(0);
            }
        }

        if (!withError()) { // AgendamentoBase
            aHashMap.clear();
            aHashMap.put("pedidoAtracacaoId", aPedidoAtracacao.getId());
            List<ItemPedidoAtracacao> lcoItemPedidoAtracacao = aItemPedidoAtracacaoSpecification.findByFilter(aHashMap);
            aHashMap.clear();
            aHashMap.put("categoria", Configuracao.KDCategoria.kdOperador.ordinal());
            aHashMap.put("classecarga", Configuracao.getClasseCarga(lcoItemPedidoAtracacao.get(0).getCarga()).ordinal());
            aHashMap.put("carga", lcoItemPedidoAtracacao.get(0).getCarga().ordinal());
            List<TipoMovimento> lcoTipoMovimento = aTipoMovimentoSpecification.findByFilter(aHashMap);
            if (lcoTipoMovimento == null || lcoTipoMovimento.size() == 0) {
                aHashMap.remove("carga");
                lcoTipoMovimento = aTipoMovimentoSpecification.findByFilter(aHashMap);
            }
            if (lcoTipoMovimento == null || lcoTipoMovimento.size() == 0)
                this.aCoMessageList.add(aCoLocalization.getMessage("kdTipoMovimentoNaoEncontrado", KDType.kdError));
            else
                aTipoMovimento = lcoTipoMovimento.get(0);
        }

        return !withError();
    }

    @Override
    protected boolean semantic() {

        List<IPMGSSequenciamentoCliente> lcolIPMGSSequenciamentoCliente;
        List<Fluxo> lcoFluxo;
        List<AgendamentoBase> lcoAgendamentoBase;
        GMM lGMM;
        Fluxo lFluxo;
        AgendamentoBase lAgendamentoBase = null;
        OperacaoJanela lOperacaoJanela;
        Integer lPosicao;

        aHashMap.clear();
        List<IPMGSSequenciamento> lColIPMGSSeq = aIPMGSSequenciamentoSpecification.findTodasFilas(aPlanoMovimentacao.getId());

        aHashMapFilaSequencia = new HashMap<Long, ArrayList<IPMGSSequenciamento>>();

        for (IPMGSSequenciamento ipmgsSeq : lColIPMGSSeq) {
            ArrayList<IPMGSSequenciamento> lSequenciasFila = new ArrayList<IPMGSSequenciamento>();
            if (aHashMapFilaSequencia.containsKey(ipmgsSeq.getFila())) {
                lSequenciasFila = (ArrayList<IPMGSSequenciamento>) aHashMapFilaSequencia.get(ipmgsSeq.getFila());
            }
            lSequenciasFila.add(ipmgsSeq);
            aHashMapFilaSequencia.put(ipmgsSeq.getFila(), lSequenciasFila);
        }

        for (Entry<Long, ArrayList<IPMGSSequenciamento>> itemMap : aHashMapFilaSequencia.entrySet()) {
            ArrayList<IPMGSSequenciamento> lSequenciasFila = (ArrayList<IPMGSSequenciamento>) itemMap.getValue();

            int lSequenciaFilaOperacaoJanela = 1;
            for (int i = 0; i < lSequenciasFila.size(); i++) {
                IPMGSSequenciamento lIPMGSSeq = lSequenciasFila.get(i);
                IPMGranelSolido lIPMGranelSolido = aIPMGranelSolidoSpecification.findById(lIPMGSSeq.getIpmGranelSolidoId());

                aHashMap.clear();
                aHashMap.put("fluxogrupoId", aOperacaoModal.getFluxoGrupoId());
                aHashMap.put("codigo", lIPMGranelSolido.getPorao());
                lcoFluxo = aFluxoSpecification.findByFilter(aHashMap);
                if (lcoFluxo == null || lcoFluxo.size() == 0)
                    this.aCoMessageList.add(
                            aCoLocalization.getMessage("erroFluxoNaoEncontradoParaPorao", KDType.kdError, lIPMGranelSolido.getPorao()));

                if (lAgendamentoBase == null) {
                    aHashMap.clear();
                    aHashMap.put("tipoMovimentoId", aTipoMovimento.getId());
                    aHashMap.put("areaId", aPlanoMovimentacao.getAreaId());
                    if (lIPMGranelSolido.getOperacaoModal().equals(KDOperacaoModal.kdDescarga))
                        aHashMap.put("tipoES", KDTipoES.kdSaida.ordinal());
                    else
                        aHashMap.put("tipoES", KDTipoES.kdEntrada.ordinal());
                    lcoAgendamentoBase = aAgendamentoBaseSpecification.findByFilter(aHashMap);
                    if (lcoAgendamentoBase == null || lcoAgendamentoBase.size() == 0)
                        this.aCoMessageList.add(aCoLocalization.getMessage("kdAgendamentoBaseNaoEncontraParaArea", KDType.kdError));
                    else
                        lAgendamentoBase = lcoAgendamentoBase.get(0);
                }
                if (!withError()) {
                    lFluxo = lcoFluxo.get(0);

                    lPosicao = 1;
                    aHashMap.clear();
                    aHashMap.put("ipmgsSequenciamentoId", lIPMGSSeq.getId());
                    lcolIPMGSSequenciamentoCliente = aIPMGSSequenciamentoClienteSpecification.findByFilter(aHashMap);
                    Long pesoSomadoSeqCliente = 0L;
                    for (IPMGSSequenciamentoCliente iIPMGSSequenciamentoCliente : lcolIPMGSSequenciamentoCliente) {
                        pesoSomadoSeqCliente = pesoSomadoSeqCliente + iIPMGSSequenciamentoCliente.getPeso();
                    }
                    if (!pesoSomadoSeqCliente.equals(lIPMGSSeq.getPeso())) {
                        this.aCoMessageList.add(aCoLocalization.getMessage("kdPesoSomadoSequenciaClienteIncorreto", KDType.kdError));
                    }
                    if (!withError()) {
                        for (IPMGSSequenciamentoCliente iIPMGSSequenciamentoCliente : lcolIPMGSSequenciamentoCliente) {
                            lOperacaoJanela = new OperacaoJanela();
                            lOperacaoJanela.setOperacaoModalId(aOperacaoModal.getId());
                            lOperacaoJanela.setFluxoId(lFluxo.getId());
                            lOperacaoJanela.setOperadorModalId(lIPMGSSeq.getOperadorModalId());
                            lOperacaoJanela.setMercadoriaId(iIPMGSSequenciamentoCliente.getMercadoriaId());
                            lOperacaoJanela.setClienteId(iIPMGSSequenciamentoCliente.getClienteId());
                            lOperacaoJanela.setQtdPrevista(Double.valueOf(iIPMGSSequenciamentoCliente.getPeso()));
                            lGMM = aGMMSpecification.findByGrupoMercadoriaMercadoria(iIPMGSSequenciamentoCliente.getGrupoMercadoriaId(),
                                    iIPMGSSequenciamentoCliente.getMercadoriaId());

                            if (lGMM != null) {
                                lOperacaoJanela.setGrupoMercadoriaId(lGMM.getGrupoMercadoriaId());

                                if (lIPMGranelSolido.getOperacaoModal().equals(KDOperacaoModal.kdDescarga))
                                    lOperacaoJanela.setTipoES(KDTipoES.kdEntrada);
                                else
                                    lOperacaoJanela.setTipoES(KDTipoES.kdSaida);

                                // Variaveis Operacionais: Fila, Sequencia, Posicao, Tempo e Deslocamento
                                lOperacaoJanela.setFila(lIPMGSSeq.getFila().intValue());
                                lOperacaoJanela.setSequencia(lSequenciaFilaOperacaoJanela);
                                lOperacaoJanela.setPosicao(lPosicao);
                                lPosicao++;
                                // define a janela modal pelo tempo que a sequencia leva no total
                                // (que é o somátorio dos tempos de cada cliente individualmente)
                                lOperacaoJanela.setTempo(lIPMGSSeq.getTempo());
                                lOperacaoJanela.setDeslocamento(lIPMGSSeq.getDeslocamento());

                                if (!aManutenirOperacaoJanela.Do(lOperacaoJanela, KDPersistence.kdInsert))
                                    this.aCoMessageList.addList(aManutenirOperacaoJanela.aCoMessageList);
                            } else {
                                this.aCoMessageList.add(aCoLocalization.getMessage("GMMNaoEncontrado", KDType.kdError));
                            }

                            if (withError())
                                break;
                        }
                    }

                }

                lSequenciaFilaOperacaoJanela++;
                if (withError())
                    break;
            }

            if (withError())
                break;
        }

        if (!withError()) {
            AgendamentoModalDTO lAgendamentoModalDTO = new AgendamentoModalDTO(new AgendamentoModal(), getCulture());
            lAgendamentoModalDTO.setTransporteMovimentoId(aPedidoAtracacao.getNavioMovimentoId());
            lAgendamentoModalDTO.setAgendamentoBaseId(lAgendamentoBase.getId());
            lAgendamentoModalDTO.setQtdPuxadaInicial(aPlanoMovimentacao.getQtdPuxadaInicial());
            lAgendamentoModalDTO.setQtdPuxadaBloqueio(aPlanoMovimentacao.getQtdPuxadaBloqueio());
            CoQueryObject lCoQueryObject = new CoQueryObject();
            lCoQueryObject.add(lAgendamentoModalDTO);
            if (!aGerarAgendamentoModalTaskActivity.Do(lCoQueryObject))
                aCoMessageList.addList(aGerarAgendamentoModalTaskActivity.aCoMessageList);
        }

        if (!withError()) {
            aPlanoMovimentacao.setEstado(KDEstado.kdProcessado);
            aPlanoMovimentacao.setEstadoData(new Date());
            if (!aManutenirPlanoMovimentacaoTaskActivity.Do(aPlanoMovimentacao, KDPersistence.kdState))
                aCoMessageList.addList(aManutenirPlanoMovimentacaoTaskActivity.aCoMessageList);
        }
        return !withError();
    }

    // faz uma sobrecarga...pq vem da tela. Pega CoQueryObject e converte logo para PlanoMovimentacao e chama este Do aqui( Master )
    public boolean Do(PlanoMovimentacao prPlanoMovimentacao) {
        aPlanoMovimentacao = prPlanoMovimentacao;

        return action(aTransactionName);
    }

    public boolean Do(CoQueryObject prCoQueryObject) {
        List<PlanoMovimentacaoDTO> lCoMMDTO = prCoQueryObject.fromType(PlanoMovimentacaoDTO.class);
        PlanoMovimentacao lPlanoMovimentacao = null;
        if (lCoMMDTO.isEmpty()) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
        } else {
            aPlanoMovimentacaoDTO = lCoMMDTO.get(0);
            List<PlanoMovimentacao> lLstPlanoMovimentacao = aPlanoMovimentacaoSpecification.findByField("pedidoAtracacaoId",
                    aPlanoMovimentacaoDTO.getPedidoAtracacaoId());
            if (lLstPlanoMovimentacao.isEmpty()) {
                this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
            } else {
                lPlanoMovimentacao = lLstPlanoMovimentacao.get(0);
                // lPlanoMovimentacao.setEstado(KDEstado.kdProcessado);
                lPlanoMovimentacao.setAreaId(aPlanoMovimentacaoDTO.getAreaId());
                lPlanoMovimentacao.setQtdPuxadaBloqueio(aPlanoMovimentacaoDTO.getQtdPuxadaBloqueio());
                lPlanoMovimentacao.setQtdPuxadaInicial(aPlanoMovimentacaoDTO.getQtdPuxadaInicial());
            }
        }

        return Do(lPlanoMovimentacao);

    }
}