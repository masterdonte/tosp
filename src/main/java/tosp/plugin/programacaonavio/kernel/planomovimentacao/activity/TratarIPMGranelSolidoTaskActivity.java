package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDCategoria;
import tosp.plugin.programacaonavio.generic.prancha.model.Prancha;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.ManutenirPedidoAtracacaoTaskActivity;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamento;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoCliente;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoClienteSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolido;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimento;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimentoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;

@SuppressWarnings({"rawtypes","unused"})
public class TratarIPMGranelSolidoTaskActivity<T extends IPMGranelSolido, S extends IPMGranelSolidoDTO, U extends CoSpecification<T>, V extends CoResource, W extends IPMGranelSolidoResourceDTO>
        extends TratarItemPlanoMovimentacaoTaskActivity<T, S, U, V, W> {

	private ManutenirPedidoAtracacaoTaskActivity aManutenirPedidoAtracacaoTaskActivity = null;
    private ManutenirIPMGSSequenciamentoTaskActivity aManutenirIPMGSSequenciamentoTaskActivity = null;
    private ManutenirIPMGSSequenciamentoClienteTaskActivity aManutenirIPMGSSequenciamentoClienteTaskActivity = null;
    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification = null;
    private ItemPedidoAtracacaoSpecification aItemPedidoAtracacaoSpecification;
    private IPMGranelSolidoSpecification aIPMGranelSolidoSpecification = null;
    private IPMGSSequenciamentoSpecification aIPMGSSequenciamentoSpecification = null;
    private IPMGSSequenciamentoClienteSpecification aIPMGSSequenciamentoClienteSpecification = null;
    private TipoMovimentoSpecification aTipoMovimentoSpecification = null;
    private PranchaSpecification aPranchaSpecification = null;

    private PedidoAtracacao aPedidoAtracacao = null;

    private HashMap<Long, ArrayList<IPMGSSequenciamento>> aHashMapFilaSequencia = null;

    public TratarIPMGranelSolidoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName, Class prEntityClass,
            Class prDTOClass, Class prSpecificationClass, Class prResourceClass, Class prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);

        aManutenirPedidoAtracacaoTaskActivity = new ManutenirPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
        // aManutenirIPMGranelSolidoTaskActivity = new ManutenirIPMGranelSolidoTaskActivity(prCoContextExecution, prTransactionName);
        aManutenirIPMGSSequenciamentoTaskActivity = new ManutenirIPMGSSequenciamentoTaskActivity(prCoContextExecution, prTransactionName);
        aManutenirIPMGSSequenciamentoClienteTaskActivity = new ManutenirIPMGSSequenciamentoClienteTaskActivity(prCoContextExecution,
                prTransactionName);

        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aItemPedidoAtracacaoSpecification = new ItemPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aIPMGranelSolidoSpecification = new IPMGranelSolidoSpecification(prCoContextExecution, prTransactionName);
        aIPMGSSequenciamentoSpecification = new IPMGSSequenciamentoSpecification(prCoContextExecution, prTransactionName);
        aIPMGSSequenciamentoClienteSpecification = new IPMGSSequenciamentoClienteSpecification(prCoContextExecution, prTransactionName);
        aTipoMovimentoSpecification = new TipoMovimentoSpecification(prCoContextExecution, prTransactionName);
        aPranchaSpecification = new PranchaSpecification(prCoContextExecution, prTransactionName);
    }

    public TratarIPMGranelSolidoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        this(prCoContextExecution, prTransactionName, IPMGranelSolido.class, IPMGranelSolidoDTO.class, IPMGranelSolidoSpecification.class,
                CoResource.class, IPMGranelSolidoResourceDTO.class);
    }

    @Override
    protected boolean preConditional() {

        if (super.preConditional()) {
            if (KDEstado.kdValidado.equals(aEstado)) {
                // if (!validacaoPesoNCM()) {this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosvalidacaoPesoNCM",
                // KDType.kdError));}
                if (!validarPorao()) {
                    this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosValidacaoPesoSequencia", KDType.kdError));
                }
            } else if (KDEstado.kdAprovado.equals(aEstado)) {
                if (verificarSequenciaSemOperadorEFila()) {
                    this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosValidacaoOperadorSequencia", KDType.kdError));
                }
            }

        }

        return !withError();
    }

    /*
     * private boolean validacaoPesoNCM() {
     * 
     * List<Object[]> lItemPedidoAtracacao = aItemPedidoAtracacaoSpecification.getPesoPorNCM(aPlanoMovimentacao.getPedidoAtracacaoId());
     * List<Object[]> lIPMGranelSolido = aIPMGranelSolidoSpecification.getPesoPMGSPorNcm(aPlanoMovimentacao.getId()); boolean
     * isEqualPedidoEPlanoMovimentacao = false;
     * 
     * for (Object[] itemPedidoAtracacao : lItemPedidoAtracacao) {
     * 
     * isEqualPedidoEPlanoMovimentacao = false;
     * 
     * BigDecimal ncmItem = new BigDecimal(itemPedidoAtracacao[0].toString()); BigDecimal pesoItem = new
     * BigDecimal(itemPedidoAtracacao[1].toString());
     * 
     * for (Object[] itemGMS : lIPMGranelSolido) { BigDecimal ncmItemGMS = new BigDecimal(itemGMS[0].toString()); BigDecimal pesoItemGMS =
     * new BigDecimal(itemGMS[1].toString());
     * 
     * if (ncmItem.equals(ncmItemGMS) && pesoItem.equals(pesoItemGMS)) { isEqualPedidoEPlanoMovimentacao = true; }
     * 
     * } }
     * 
     * return isEqualPedidoEPlanoMovimentacao; }
     */

    @SuppressWarnings("unchecked")
    private boolean validarPorao() {
        aHashMap.clear();
        aHashMap.put("planoMovimentacaoId", aPlanoMovimentacao.getId());
        List<IPMGranelSolido> lIPMGranelSolido = ((List<IPMGranelSolido>) aSpecification.findByFilter(aHashMap));
        BigDecimal pesoSequenciamento = null;
        for (IPMGranelSolido ipmgs : lIPMGranelSolido) {
            pesoSequenciamento = aIPMGSSequenciamentoSpecification.getPesoSequenciamento(ipmgs.getId());
            if (pesoSequenciamento.intValue() != ipmgs.getPeso().intValue()) {
                return false;
            }
        }
        return true;

    }

    private boolean verificarSequenciaSemOperadorEFila() {
        return aIPMGSSequenciamentoSpecification.existeSequenciaSemOperadorEFila(aPlanoMovimentacao.getId());
    }

    public boolean Do(CoQueryObject prCoQueryObject, KDEstado prEstado) {
        aKDPersistence = KDPersistence.kdState;
        aCoQueryObject = prCoQueryObject;
        aEstado = prEstado;
        return action(aTransactionName);
    }

    public String getResult() {
        return CoJSON.toJSON(this.aCoMessageList);
    }

    @Override
    public boolean posConditional() {
        if (KDEstado.kdAprovado.equals(aEstado)) {
            processarPlanoMovimentacaoAprovado(aPlanoMovimentacao.getId(), aPlanoMovimentacao.getPedidoAtracacaoId());
        }
        return !withError();
    }

    // region Processamento de Tempo de PlanoMovimentacao

    private void processarPlanoMovimentacaoAprovado(Long prPlano, Long prPedidoId) {
        List<IPMGranelSolido> lColIPMGS = aIPMGranelSolidoSpecification.findIPMGSByPlanoMovimentacao(prPlano);

        List<IPMGSSequenciamento> lColIPMGSSeq = aIPMGSSequenciamentoSpecification.findTodasFilas(prPlano);

        aHashMapFilaSequencia = new HashMap<Long, ArrayList<IPMGSSequenciamento>>();

        for (IPMGSSequenciamento ipmgsSeq : lColIPMGSSeq) {
            ArrayList<IPMGSSequenciamento> lSequenciasFila = new ArrayList<IPMGSSequenciamento>();
            if (aHashMapFilaSequencia.containsKey(ipmgsSeq.getFila())) {
                lSequenciasFila = (ArrayList<IPMGSSequenciamento>) aHashMapFilaSequencia.get(ipmgsSeq.getFila());
            }
            lSequenciasFila.add(ipmgsSeq);
            aHashMapFilaSequencia.put(ipmgsSeq.getFila(), lSequenciasFila);
        }

        Double[] lArrTemposCalculadosFilas = new Double[aHashMapFilaSequencia.size()];
        int i = 0;
        for (Entry<Long, ArrayList<IPMGSSequenciamento>> itemMap : aHashMapFilaSequencia.entrySet()) {
            ArrayList<IPMGSSequenciamento> lSequenciasFila = (ArrayList<IPMGSSequenciamento>) itemMap.getValue();
            lArrTemposCalculadosFilas[i] = processarTempoTotalFila(lSequenciasFila, prPedidoId, lColIPMGS);
            i++;
        }

        Double lMaiorTempoOperacao = 0.0;
        for (i = 0; i < lArrTemposCalculadosFilas.length; i++) {
            if (lMaiorTempoOperacao <= lArrTemposCalculadosFilas[i]) {
                lMaiorTempoOperacao = lArrTemposCalculadosFilas[i];
            }
        }
        atualizarPedidoAtracacao(lMaiorTempoOperacao);
    }

    private Double processarTempoTotalFila(ArrayList<IPMGSSequenciamento> prLstIPMGSSequenciamento, Long prPedidoId,
            List<IPMGranelSolido> prLstIPMGranelSolido) {
        boolean isAprovado = KDEstado.kdAprovado.equals(aPlanoMovimentacao.getEstado());
        double tempoTotalDaFila = 0.0;
        double tempoSequencia = 0.0;
        for (int i = 0; i < prLstIPMGSSequenciamento.size(); i++) {
            IPMGSSequenciamento ipmgsSeq = prLstIPMGSSequenciamento.get(i);
            Long lNCMId = getNCMId(ipmgsSeq.getIpmGranelSolidoId(), prLstIPMGranelSolido);
            if (isAprovado) {
                Prancha prancha = recuperarPrancha(null, ipmgsSeq.getOperadorModalId(), lNCMId, prPedidoId);
                if (existePoraoParalelo(ipmgsSeq)) {
                    tempoSequencia = (ipmgsSeq.getPeso() / (prancha.getTaxaParalelo() * 2)) * 60; // converte para minutos
                } else {
                    tempoSequencia = (ipmgsSeq.getPeso() / prancha.getTaxa()) * 60;
                }

            }
            // antes era verificado qual maior o tempo entre os clientes, mas o tempo da fila é o total da operação de tds juntos
            // else if (KDEstado.kdProcessado.equals(aPlanoMovimentacao.getEstado())) {
            // tempoSequencia = processarSequenciamentoCliente(ipmgsSeq, ipmgsSeq.getOperadorModalId(), lNCMId, prPedidoId);
            // }
            ipmgsSeq.setTempo(tempoSequencia);
            atualizarIpgmsSeq(ipmgsSeq);

            tempoTotalDaFila = tempoTotalDaFila + tempoSequencia;
        }

        return tempoTotalDaFila;
    }

    private boolean existePoraoParalelo(IPMGSSequenciamento ipmgsSeq) {
        for (Entry<Long, ArrayList<IPMGSSequenciamento>> itemMap : aHashMapFilaSequencia.entrySet()) {
            if (!itemMap.getKey().equals(ipmgsSeq.getFila())) {
                ArrayList<IPMGSSequenciamento> lColIPMGSSequenciamento = itemMap.getValue();
                for (int i = 0; i < lColIPMGSSequenciamento.size(); i++) {
                    if (ipmgsSeq.getSequencia() == lColIPMGSSequenciamento.get(i).getSequencia()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private Long getNCMId(Long prIPMGranelSolidoId, List<IPMGranelSolido> prLstIPMGranelSolido) {
        Long lNCMId = null;
        for (int j = 0; j < prLstIPMGranelSolido.size(); j++) {
            if (prIPMGranelSolidoId.equals(prLstIPMGranelSolido.get(j).getId())) {
                lNCMId = prLstIPMGranelSolido.get(j).getNcmId();
                break;
            }
        }
        return lNCMId;
    }

    private double processarSequenciamentoCliente(IPMGSSequenciamento prIpmgsSeq, Long prOperadorModalId, Long prNCMId, Long prPedidoId) {
        List<IPMGSSequenciamentoCliente> lColIPMGSSeqCliente = aIPMGSSequenciamentoClienteSpecification.findByField("ipmgsSequenciamentoId",
                prIpmgsSeq.getId());

        double tempoSequen = 0.0;
        double tempoSeqCli = 0.0;

        for (IPMGSSequenciamentoCliente ipmgsSeqCli : lColIPMGSSeqCliente) {
            Prancha prancha = recuperarPrancha(ipmgsSeqCli.getClienteId(), prOperadorModalId, prNCMId, prPedidoId);

            if (existePoraoParalelo(prIpmgsSeq)) {
                tempoSeqCli = (ipmgsSeqCli.getPeso() / prancha.getTaxaParalelo()) * 60;
            } else {
                tempoSeqCli = (ipmgsSeqCli.getPeso() / prancha.getTaxaParalelo() * 2) * 60;
            }

            tempoSequen = tempoSequen + tempoSeqCli;

            ipmgsSeqCli.setTempo(tempoSeqCli);
            atualizarIpgmsSeqCliente(ipmgsSeqCli);
        }

        return tempoSequen;
    }

    private Prancha recuperarPrancha(Long clienteId, Long prOperadorModalId, Long prNCMId, Long prPedidoId) {
        TipoMovimento lTipoMov = recuperarTipoMovimento(clienteId, prOperadorModalId, prNCMId, prPedidoId);
        List<Prancha> lColPrancha = null;
        if (lTipoMov != null) {
            lColPrancha = aPranchaSpecification.findByEspecializado(lTipoMov.getId(), prNCMId, prOperadorModalId);
        }
        Prancha lPrancha = new Prancha();
        if (lColPrancha == null || lColPrancha.isEmpty()) {
            Double lTaxaDefault = aPranchaSpecification.getLinepUpDeltaNaFila();
            lPrancha.setTaxa(lTaxaDefault);
            lPrancha.setTaxaParalelo(lTaxaDefault);
        } else {
            lPrancha = lColPrancha.get(0);
        }

        return lPrancha;
    }

    private TipoMovimento recuperarTipoMovimento(Long clienteId, Long prOperadorModalId, Long prNCMId, Long prPedidoId) {
        aHashMap.clear();
        aHashMap.put("pedidoAtracacaoId", prPedidoId);
        aHashMap.put("ncmId", prNCMId);
        // aHashMap.put("operadorModalId", prOperadorModalId);
        // aHashMap.put("clienteId", clienteId);

        List<ItemPedidoAtracacao> lColItens = aItemPedidoAtracacaoSpecification.findByFilter(aHashMap);

        if (lColItens.isEmpty()) {
            return null;
        }

        aPedidoAtracacao = aPedidoAtracacaoSpecification.findById(prPedidoId);
        KDCategoria lCategoria = aPedidoAtracacao.getCategoria();
        KDCarga lCarga = lColItens.get(0).getCarga();
        KDClasseCarga lClasseCarga = Configuracao.getClasseCarga(lCarga);

        aHashMap.clear();
        aHashMap.put("carga", lCarga.ordinal());
        aHashMap.put("classecarga", lClasseCarga.ordinal());
        aHashMap.put("categoria", lCategoria.ordinal());

        List<TipoMovimento> lColTM = aTipoMovimentoSpecification.findByFilter(aHashMap);

        if (lColTM.isEmpty()) {
            aHashMap.remove("carga");
            lColTM = aTipoMovimentoSpecification.findByFilter(aHashMap);
        }

        return lColTM.isEmpty() ? null : lColTM.get(0);
    }

    private void atualizarIpgmsSeqCliente(IPMGSSequenciamentoCliente ipmgsSeqCliente) {
        if (!aManutenirIPMGSSequenciamentoClienteTaskActivity.Do(ipmgsSeqCliente, KDPersistence.kdUpdate)) {
            this.aCoMessageList.addList(aManutenirIPMGSSequenciamentoClienteTaskActivity.aCoMessageList);
        }
    }

    private void atualizarIpgmsSeq(IPMGSSequenciamento ipmgsSeq) {
        if (!aManutenirIPMGSSequenciamentoTaskActivity.Do(ipmgsSeq, KDPersistence.kdUpdate)) {
            this.aCoMessageList.addList(aManutenirIPMGSSequenciamentoTaskActivity.aCoMessageList);
        }
    }

    private void atualizarPedidoAtracacao(double tempoPedido) {
        if (aPedidoAtracacao != null) {
            // Enquanto não estiver operando com o Plano de Descarga real, o plano movimentação estará calculando
            // erroneamente o tempo de operação
            // por isso está comentado
            // Paulo Vitor
            /*
             * aPedidoAtracacao.setTempo(tempoPedido); aCoContextExecution.put(ConstantEmap.TASK_ATUALIZAR_TEMPOOPERACAO, true);
             * 
             * if (!aManutenirPedidoAtracacaoTaskActivity.Do(aPedidoAtracacao, KDPersistence.kdUpdate))
             * this.aCoMessageList.addList(aManutenirPedidoAtracacaoTaskActivity.aCoMessageList);
             */
        }
    }

    // endregion
}
