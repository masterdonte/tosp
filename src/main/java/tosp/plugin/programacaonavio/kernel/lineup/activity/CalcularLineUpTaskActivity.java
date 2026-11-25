package tosp.plugin.programacaonavio.kernel.lineup.activity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.PriorityQueue;

import org.joda.time.LocalDateTime;

import tosp.common.abm.generic.evento.model.TipoEvento;
import tosp.common.abm.generic.evento.model.TipoEventoSpecification;
import tosp.common.amm.generic.template.model.TemplateMensagem;
import tosp.common.amm.generic.template.model.TemplateMensagemSpecification;
import tosp.common.amm.kernel.mensagem.activity.GerarMensagemInstanciaTaskActivity;
import tosp.common.amm.kernel.mensagem.model.MensagemInstancia;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.segregated.cosetting.activity.MaintainCoSettingTaskActivity;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingDTO;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;
import tosp.plugin.programacaonavio.generic.prancha.model.Prancha;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupo;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaFluxoGrupoSpecification;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp.KDTipo;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpSpecification;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpTemporary;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpTemporarySpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra.KDTipoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.activity.RealocarFluxoGrupoTaskActivity;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.ExRealocarFluxoGrupoDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioSpecification;

public class CalcularLineUpTaskActivity extends CoTaskActivity {

    private HashMap<Long, PriorityQueue<LineUpItem>> aBercosFilas;

    public enum KDOrdemDataReferencia {
        kdAtracado, kdPOBaBordo, kdAncorado, kdEsperado
    }

    private class LineUpItem implements Cloneable {
        public PedidoAtracacao pedidoAtracacao;
        public Date referencia;
        public Date saidaAnteriorReferencia;
        public List<Prancha> pranchas;
        public Double calado; // Menor ( PA.CaladoIn, PA.CaladoOut )
        public Integer liberado;
        public boolean dataManual;
        public KDOrdemDataReferencia ordem;
        public Double acumulado;
        public int prioridade;
        public LineUp lineUpUltimo;
        public Double tempoOperacaoManual;

        public LineUpItem clone() throws CloneNotSupportedException {
            LineUpItem clonedObj = (LineUpItem) super.clone();
            clonedObj.pedidoAtracacao = this.pedidoAtracacao;
            return clonedObj;
        }
    }

    public class LineUpItemComparator implements Comparator<LineUpItem> {

        @Override
        public int compare(LineUpItem l1, LineUpItem l2) {
            int retorno = 0;

            if (l2.ordem.equals(KDOrdemDataReferencia.kdAtracado) || l2.ordem.equals(KDOrdemDataReferencia.kdPOBaBordo)) {
                retorno = +1;
            } else if (l1.ordem.equals(KDOrdemDataReferencia.kdAtracado) || l1.ordem.equals(KDOrdemDataReferencia.kdPOBaBordo)) {
                retorno = -1;
            } else {
                Date ultimaSaida;
                if ((l1.saidaAnteriorReferencia != null && l2.saidaAnteriorReferencia != null
                        && l1.saidaAnteriorReferencia.before(l2.saidaAnteriorReferencia))
                        || (l1.saidaAnteriorReferencia != null && l2.saidaAnteriorReferencia == null)) {
                    ultimaSaida = l1.saidaAnteriorReferencia;
                } else {
                    ultimaSaida = l2.saidaAnteriorReferencia;
                }

                Date dataReferenciaAjustadaL1, dataReferenciaAjustadaL2;
                if (ultimaSaida != null && l1.referencia != null && ultimaSaida.after(l1.referencia)) {
                    dataReferenciaAjustadaL1 = ultimaSaida;
                } else {
                    dataReferenciaAjustadaL1 = l1.referencia;
                }

                if (ultimaSaida != null && l2.referencia != null && ultimaSaida.after(l2.referencia)) {
                    dataReferenciaAjustadaL2 = ultimaSaida;
                } else {
                    dataReferenciaAjustadaL2 = l2.referencia;
                }
                /*
                 * if ((l1.pedidoAtracacao.getId().equals(2098L) || l2.pedidoAtracacao.getId().equals(2098L)) &&
                 * (l1.pedidoAtracacao.getId().equals(2085L) || l2.pedidoAtracacao.getId().equals(2085L))) { System.out.println("dsfd"); }
                 */

                if (l1.dataManual || l2.dataManual) {
                    // Date data1 = l1.referencia;
                    if (!l1.dataManual&& dataReferenciaAjustadaL1!=null && dataReferenciaAjustadaL1.before(new Date()))
                        dataReferenciaAjustadaL1 = new LocalDateTime(new Date()).plusMinutes(csLineUpDeltaEmOperacao).toDate();

                    if (!l1.dataManual && dataReferenciaAjustadaL1!=null && l1.acumulado != null)
                        dataReferenciaAjustadaL1 = new LocalDateTime(dataReferenciaAjustadaL1)
                                .plusMinutes(l1.pedidoAtracacao.getTempo().intValue()).toDate();

                    // Date data2 = l2.referencia;
                    if (!l2.dataManual && dataReferenciaAjustadaL2!=null && dataReferenciaAjustadaL2.before(new Date()))
                        dataReferenciaAjustadaL2 = new LocalDateTime(new Date()).plusMinutes(csLineUpDeltaEmOperacao).toDate();

                    if (!l2.dataManual && dataReferenciaAjustadaL2!=null && l2.acumulado != null)
                        dataReferenciaAjustadaL2 = new LocalDateTime(dataReferenciaAjustadaL2)
                                .plusMinutes(l2.pedidoAtracacao.getTempo().intValue()).toDate();

                    if (l2.prioridade < l1.prioridade) {
                        if (dataReferenciaAjustadaL1 !=null && l2.referencia !=null && dataReferenciaAjustadaL1.after(l2.referencia)) {
                            retorno = +1;
                        } else {
                            retorno = -1;
                        }
                    } else {
                        if (dataReferenciaAjustadaL2!=null && dataReferenciaAjustadaL1 !=null && !dataReferenciaAjustadaL2.equals(dataReferenciaAjustadaL1)) {
                            if (dataReferenciaAjustadaL2!=null && dataReferenciaAjustadaL1!=null) {                                
                                if(dataReferenciaAjustadaL2.before(dataReferenciaAjustadaL1)) {
                            		// se numero de prioridade menor, significa que ele tem é mais prioritario (pq 0 é a menor prioridade possivel)
                                    retorno = +1;
                            	}else {
                            		retorno = -1;
                            	}
                            } else {
                                retorno = -1;
                            }
                        } else {
                            if (l2.referencia!=null && l1.referencia !=null && l2.referencia.before(l1.referencia)) {
                                retorno = +1;
                            } else {
                                retorno = -1;
                            }
                        }

                    }
                    // se numero de prioridade menor, significa que ele tem é mais prioritario (pq 0 é a menor prioridade possivel)

                } else {
                    if (l2.prioridade < l1.prioridade) {
                        if (l1.acumulado != null)
                            dataReferenciaAjustadaL1 = new LocalDateTime(dataReferenciaAjustadaL1)
                                    .plusMinutes(l1.pedidoAtracacao.getTempo().intValue()).toDate();
                        if (dataReferenciaAjustadaL2!=null && dataReferenciaAjustadaL1!=null) {
                        	if(dataReferenciaAjustadaL2.before(dataReferenciaAjustadaL1)) {
                        		// se numero de prioridade menor, significa que ele tem é mais prioritario (pq 0 é a menor prioridade possivel)
                                retorno = +1;
                        	}else {
                        		retorno = -1;
                        	}
                            
                        } else {
                            retorno = -1;
                        }
                    } else if (l2.prioridade > l1.prioridade) {
                        if (l2.acumulado != null)
                            dataReferenciaAjustadaL2 = new LocalDateTime(dataReferenciaAjustadaL2)
                                    .plusMinutes(l2.pedidoAtracacao.getTempo().intValue()).toDate();
                        if (dataReferenciaAjustadaL2!=null && dataReferenciaAjustadaL2.before(dataReferenciaAjustadaL1)) {
                            // se numero de prioridade menor, significa que ele tem é mais prioritario (pq 0 é a menor prioridade possivel)
                            retorno = +1;
                        } else {
                            retorno = -1;
                        }
                    } else {
                        if (l2.referencia !=null && l1.referencia!=null && l2.referencia.before(l1.referencia)) {
                            retorno = +1;
                        } else {
                            retorno = -1;
                        }
                    }
                   
                }
            }
            return retorno;
        }
    };

    private List<PedidoAtracacao> aCoPedidoAtracacao;

    private List<LineUp> aCoLineUpGerado = new ArrayList<LineUp>();

    private Integer csLineUpDeltaEmOperacao;
    private Integer csLineUpDeltaBercoLivre;
    private Integer csLineUpMinutosMaximoOperacaoBercoRapido;

    private Date aGeracao;

    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification;
    //
    private PranchaFluxoGrupoSpecification aPranchaFluxoGrupoSpecification;
    private FluxoGrupoSpecification aFluxoGrupoSpecification;
    // private TransporteMovimentoSpecification aTransporteMovimentoSpecification;
    private OperacaoModalSpecification aOperacaoModalSpecification;
    private OperacaoNavioSpecification aOperacaoNavioSpecification;
    private MarcacaoManobraSpecification aMarcacaoManobraSpecification;
    // private FluxoManutencaoSpecification aFluxoManutencaoSpecification;

    private LineUpSpecification aLineUpSpecification;
    // private LiberacaoPedidoAtracacaoSpecification aLiberacaoPedidoAtracacaoSpecification;
    private LineUpTemporarySpecification aLineUpTemporarySpecification;
    private CoSettingSpecification aCoSettingSpecification;
    private CoSetting aCoSettingReentrancia;

    private ManutenirLineUpTemporaryTaskActivity aManutenirLineUpTemporaryTaskActivity;
    private ManutenirLineUpTaskActivity aManutenirLineUpTaskActivity;
    private ExFuncoesLineUp aExFuncoesLineup;

    public CalcularLineUpTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);

        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aPranchaFluxoGrupoSpecification = new PranchaFluxoGrupoSpecification(prCoContextExecution, prTransactionName);
        aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
        // aTransporteMovimentoSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
        // aFluxoManutencaoSpecification = new FluxoManutencaoSpecification(prCoContextExecution, prTransactionName);
        aLineUpSpecification = new LineUpSpecification(prCoContextExecution, prTransactionName);
        // aLiberacaoPedidoAtracacaoSpecification = new LiberacaoPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aLineUpTemporarySpecification = new LineUpTemporarySpecification(prCoContextExecution, prTransactionName);
        aCoSettingSpecification = new CoSettingSpecification(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
        aOperacaoNavioSpecification = new OperacaoNavioSpecification(prCoContextExecution, prTransactionName);
        aManutenirLineUpTemporaryTaskActivity = new ManutenirLineUpTemporaryTaskActivity(prCoContextExecution, prTransactionName);
        aMarcacaoManobraSpecification = new MarcacaoManobraSpecification(prCoContextExecution, prTransactionName);

        aManutenirLineUpTaskActivity = new ManutenirLineUpTaskActivity(prCoContextExecution, prTransactionName);
        aExFuncoesLineup = new ExFuncoesLineUp(prCoContextExecution, prTransactionName);

    }

    // region PreConditional
    @Override
    protected boolean preConditional() {

        CoSetting lCoSetting = aCoSettingSpecification.findByUniqueField("key", "LINEUP_DELTA_EMOPERACAO");
        if (lCoSetting == null)
            this.aCoMessageList.add(aCoLocalization.getMessage("SettingLineUpDeltaEmOperacaoNaoEncontrada", KDType.kdError));
        else
            csLineUpDeltaEmOperacao = Integer.parseInt(lCoSetting.getValue());

        lCoSetting = aCoSettingSpecification.findByUniqueField("key", "LINEUP_DELTA_BERCOLIVRE");
        if (lCoSetting == null)
            this.aCoMessageList.add(aCoLocalization.getMessage("SettingLineUpDeltaNaFilaNaoEncontrada").getAstMessage(),
                    CoMessage.KDType.kdError, "");
        else
            csLineUpDeltaBercoLivre = Integer.parseInt(lCoSetting.getValue());

        lCoSetting = aCoSettingSpecification.findByUniqueField("key", "LINEUP_MINUTOS_BERCO_RAPIDO");
        if (lCoSetting == null)
            this.aCoMessageList.add(aCoLocalization.getMessage("SettingLineUpDeltaMinutosBercoRapidoNaoEncontrada").getAstMessage(),
                    CoMessage.KDType.kdError, "");
        else
            csLineUpMinutosMaximoOperacaoBercoRapido = Integer.parseInt(lCoSetting.getValue());

        if (!withError()) {
            aCoSettingReentrancia = aCoSettingSpecification.findByUniqueField("key", "LINEUP_REENTRANCIA");
            if (aCoSettingReentrancia == null) {
                this.aCoMessageList.add(aCoLocalization.getMessage("lineupReentranciaCoSettingsNaoEncontrado", KDType.kdError));
            }
            // else if (Boolean.parseBoolean(aCoSettingReentrancia.getValue()))
            // this.aCoMessageList.add(aCoLocalization.getMessage("lineupEmProcessoDeGeracao", KDType.kdError));
        }

        return !withError();
    }

    // endregion

    // region Semantic

    @Override
    protected boolean semantic() {

        CoQueryObject lCoQueryObject = new CoQueryObject();
        aCoSettingReentrancia.setValue(Boolean.TRUE.toString());
        lCoQueryObject.add(new CoSettingDTO(aCoSettingReentrancia, getCulture()));

        MaintainCoSettingTaskActivity lMaintainCoSettingTaskActivity = new MaintainCoSettingTaskActivity(aCoContextExecution,
                CoConstant.TRANSACTION_INTERNAL);
        lMaintainCoSettingTaskActivity.Do(lCoQueryObject, KDPersistence.kdUpdate);
        this.aCoMessageList.addAll(lMaintainCoSettingTaskActivity.aCoMessageList);

        semanticCriarLineUp();
        // semGerarLineUpStruct();
        // semGerarLineUpTemporary();
        // semTransformarLineUpTemporary();

        lCoQueryObject.clear();
        aCoSettingReentrancia.setValue(Boolean.FALSE.toString());
        lCoQueryObject.add(new CoSettingDTO(aCoSettingReentrancia, getCulture()));
        lMaintainCoSettingTaskActivity.Do(lCoQueryObject, KDPersistence.kdUpdate);
        this.aCoMessageList.addAll(lMaintainCoSettingTaskActivity.aCoMessageList);

        return !withError();

    }

    private void semanticCriarLineUp() {
        semanticCriarFilasBercos();
        if (!aBercosFilas.isEmpty()) {
            semanticPreencherFilasBercos();
        }

        semanticExecutarLineUp();
        semanticPersistirLineUp();
    }

    // region SUB- Criar Filas Bercos

    private void semanticCriarFilasBercos() {
        aBercosFilas = new HashMap<Long, PriorityQueue<LineUpItem>>();
        aHashMap.clear();
        aHashMap.put("modal", Configuracao.KDModal.kdPortuario.ordinal());
        List<FluxoGrupo> lCoFluxoGrupo = aFluxoGrupoSpecification.findByFilter(aHashMap);
        if (lCoFluxoGrupo != null) {
            for (FluxoGrupo item : lCoFluxoGrupo) {
                aBercosFilas.put(item.getId(), new PriorityQueue<LineUpItem>(new LineUpItemComparator()));
            }
        }

    }
    // endregion

    // region SUB- Preencher Filas nos berços

    private void semanticPreencherFilasBercos() {
        // Obter todos os pedidos de Atracao Nao Saidos e PA nao esta cancelado
        aCoPedidoAtracacao = aPedidoAtracacaoSpecification.findByEmLineUp();
        for (PedidoAtracacao iPedidoAtracacao : aCoPedidoAtracacao) {
            aHashMap.clear();
            aHashMap.put("pedidoAtracacaoId", iPedidoAtracacao.getId());

            LineUpItem lLineUpItem = new LineUpItem();
            lLineUpItem.pedidoAtracacao = iPedidoAtracacao;
            lLineUpItem.liberado = iPedidoAtracacao.getEstado().equals(KDEstado.kdLiberado) ? 1 : 0;
            lLineUpItem.pranchas = aExFuncoesLineup.getPranchas(iPedidoAtracacao.getId(), iPedidoAtracacao.getCategoria().ordinal());
            if (lLineUpItem.pranchas == null) {
                this.aCoMessageList.add(aCoLocalization.getMessage("ErrorTipoMovimentoNotFound", KDType.kdError));
            }
            lLineUpItem.prioridade = aExFuncoesLineup.getMaiorPriodidade(lLineUpItem.pranchas);
            // define data de Referencia
            LineUp lLineUpUlt = aLineUpSpecification.findByUltimo(iPedidoAtracacao.getId());
            lLineUpItem.lineUpUltimo = lLineUpUlt;
            lLineUpItem = definirInfoLineUp(lLineUpItem, iPedidoAtracacao, lLineUpUlt);
            setarLineUpItemNasFilas(lLineUpItem, lLineUpUlt);
        }

    }

    // region SUB- definir dados do LineUpItem

    private LineUpItem definirInfoLineUp(LineUpItem prLineUpItem, PedidoAtracacao prPedidoAtracacao, LineUp prLineUpUltimo) {
        // define calado
        prLineUpItem.calado = prPedidoAtracacao.getCaladoIn() > prPedidoAtracacao.getCaladoOut() ? prPedidoAtracacao.getCaladoIn()
                : prPedidoAtracacao.getCaladoOut();

        prLineUpItem.dataManual = false;

        // define a data de referencia
        if (prPedidoAtracacao.getAtracacao() != null) {

            OperacaoModal lOperacaoNavio = aOperacaoNavioSpecification.findByViagem(prPedidoAtracacao.getNavioMovimentoId()); 
          
            if(lOperacaoNavio!=null && lOperacaoNavio.getAtracacao()==null) {
            	 prLineUpItem.ordem = KDOrdemDataReferencia.kdAncorado;
            	 prLineUpItem.dataManual=false;
            	 // caso esteja setado uma data manual no Lineup para um navio que está em Shift, deve ser levando em conta esta data
                 // caso contrário, será busca a data referência de acordo com a última manobra de SHIFT, programada ou executada             
            	 if (prLineUpUltimo != null && prLineUpUltimo.getTipo().equals(KDTipo.kdManual)
            			 && (prLineUpUltimo.getMAtracacao() != null)) {
                     prLineUpItem.referencia = prLineUpUltimo.getMAtracacao();                     
                     prLineUpItem.dataManual = true;

                 }else {
                	 //MarcacaoManobra lManobra = aMarcacaoManobraSpecification.findLastMarcacaoManobraDoPedido(prPedidoAtracacao.getId());
                	 MarcacaoManobra lManobra = aMarcacaoManobraSpecification.findLastManobraByPedido(prPedidoAtracacao.getId());
                     if (lManobra != null && lManobra.getTipoManobra().equals(KDTipoManobra.kdDesatracacaoFundeio)) {
                    	 if (lManobra.getEstado().equals(MarcacaoManobra.KDEstado.kdEfetivado)) {
                             prLineUpItem.referencia = lManobra.getEfetivacaoManobra();                             
                         } else if (lManobra.getAbordoPOB() != null) {
                             prLineUpItem.referencia = lManobra.getAbordoPOB();
                         } else {
                             prLineUpItem.referencia = lManobra.getPrevisaoPOB();
                         }
                     }else if (lManobra != null){
                    	prLineUpItem.referencia = lManobra.getPrevisaoPOB(); 
                     }else {
                    	 prLineUpItem.referencia= lOperacaoNavio.getPrevisaoAtracacao();
                     }
                 }
            }else {
            	prLineUpItem.referencia = lOperacaoNavio.getAtracacao();
            	prLineUpItem.ordem = KDOrdemDataReferencia.kdAtracado;
            }
        } else if (prLineUpUltimo != null && prLineUpUltimo.getABordoPOB() != null) {
            prLineUpItem.referencia = prLineUpUltimo.getABordoPOB();
            prLineUpItem.ordem = KDOrdemDataReferencia.kdPOBaBordo;
            if (prLineUpUltimo != null && prLineUpUltimo.getTipo().equals(KDTipo.kdManual) && prLineUpUltimo.getMSaida() != null) {
                prLineUpItem.dataManual = true;

            }
        } else if (prLineUpUltimo != null && prLineUpUltimo.getTipo().equals(KDTipo.kdManual) && prLineUpUltimo.getMAtracacao() != null) {
            prLineUpItem.referencia = prLineUpUltimo.getMAtracacao();
            prLineUpItem.dataManual = true;
            if (prPedidoAtracacao.getNor() != null) {
                prLineUpItem.ordem = KDOrdemDataReferencia.kdAncorado;
            } else {
                prLineUpItem.ordem = KDOrdemDataReferencia.kdEsperado;
            }
        } else {
            prLineUpItem.referencia = getDataReferencia(prPedidoAtracacao);
            if (prPedidoAtracacao.getNor() != null) {
                prLineUpItem.ordem = KDOrdemDataReferencia.kdAncorado;
            } else {
                prLineUpItem.ordem = KDOrdemDataReferencia.kdEsperado;
            }

        }

        prLineUpItem.tempoOperacaoManual = getTempoOperacaoDataSaidaManual(prLineUpItem, prLineUpUltimo);
        return prLineUpItem;
    }

    private Double getTempoOperacaoDataSaidaManual(LineUpItem prLineUpItem, LineUp prLineUpUltimo) {
        Double tempoOperacao = null;
        if (prLineUpItem.dataManual && prLineUpUltimo.getMSaida() != null) {
            if (prLineUpItem.referencia.after(new Date())) {
                tempoOperacao = CoDateUtils.diffInMinutes(prLineUpUltimo.getMSaida(), prLineUpItem.referencia);
            } else {
                tempoOperacao = CoDateUtils.diffInMinutes(prLineUpUltimo.getMSaida(), new Date());
            }

        }
        if (tempoOperacao == null || tempoOperacao < 0) {
            return null;
        } else {
            return tempoOperacao;
        }

    }

    private Date getDataReferencia(PedidoAtracacao prPedidoAtracacao) {
        Date dataReferencia = null;

        if (prPedidoAtracacao.getNor() != null)
            dataReferencia = prPedidoAtracacao.getNor();
        else if (prPedidoAtracacao.getChegadaBarra() != null)
            dataReferencia = prPedidoAtracacao.getChegadaBarra();
        else
            dataReferencia = prPedidoAtracacao.getEta();

        /*Date lDisponivel = null;

        aHashMap.clear();
        aHashMap.put("pedidoAtracacaoId", prPedidoAtracacao.getId());
        aHashMap.put("orderByDisponibilidade", true);
        aHashMap.put("naoCancelado", true);
        List<LiberacaoPedidoAtracacao> lcoLiberacaoPedidoAtracacao = aLiberacaoPedidoAtracacaoSpecification.findByFilter(aHashMap);

        if (lcoLiberacaoPedidoAtracacao != null && lcoLiberacaoPedidoAtracacao.size() > 0)
            lDisponivel = lcoLiberacaoPedidoAtracacao.get(lcoLiberacaoPedidoAtracacao.size() - 1).getDisponibilidade();

        if (lDisponivel != null && lDisponivel.after(dataReferencia))
            dataReferencia = lDisponivel;*/

        // if(dataReferencia)
        return dataReferencia;
    }

    // endregion

    // region SUB- definir lineup nas filas

    private void setarLineUpItemNasFilas(LineUpItem prLineUpItem, LineUp prLineUpUltimo) {
        PriorityQueue<LineUpItem> lFilaNavios;

        boolean bercoDefinido = false;
        // esta condição significa que o navio foi realocado para algum berço de FUNDEIO
        // isto ocorre quando ele não consegue terminar a operação e tem que sair
        // mas no TOS não tem como desatracar sem encerrar a viagem, por isto é mandando pra um berço virtual chamado FUNDEIO
        if (prLineUpItem.ordem == KDOrdemDataReferencia.kdAncorado && prLineUpItem.pedidoAtracacao.getAtracacao() != null) {
            bercoDefinido = false;
        } else if (prLineUpItem.pedidoAtracacao.getAtracacao() != null || prLineUpItem.ordem.equals(KDOrdemDataReferencia.kdPOBaBordo)) {
            bercoDefinido = true;
            aHashMap.clear();
            aHashMap.put("transporteMovimentoId", prLineUpItem.pedidoAtracacao.getNavioMovimentoId());
            List<OperacaoModal> lCoOperacaoModal = aOperacaoModalSpecification.findByFilter(aHashMap);

            if (lCoOperacaoModal != null && lCoOperacaoModal.size() > 0) {
                lFilaNavios = aBercosFilas.get(lCoOperacaoModal.get(0).getFluxoGrupoId());
                lFilaNavios.add(prLineUpItem);
                aBercosFilas.put(lCoOperacaoModal.get(0).getFluxoGrupoId(), lFilaNavios);
            } else {
                lFilaNavios = aBercosFilas.get(prLineUpUltimo.getFluxoGrupoIdAut());
                lFilaNavios.add(prLineUpItem);
                aBercosFilas.put(prLineUpUltimo.getFluxoGrupoIdAut(), lFilaNavios);
            }
        }

        if (!bercoDefinido) {

            if (prLineUpUltimo != null && prLineUpUltimo.getFluxoGrupoIdMan() != null) {
                lFilaNavios = aBercosFilas.get(prLineUpUltimo.getFluxoGrupoIdMan());
                lFilaNavios.add(prLineUpItem);
                aBercosFilas.put(prLineUpUltimo.getFluxoGrupoIdMan(), lFilaNavios);
            } else {
                HashSet<Long> hashPranchaFluxoGrupo = getBercosPelasPranchas(prLineUpItem);
                for (Long fluxoGrupoId : hashPranchaFluxoGrupo) {
                    FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findById(fluxoGrupoId);
                    Double calado = lFluxoGrupo.getVpProfundidade();

                    if (calado != null && calado >= prLineUpItem.calado) {
                        lFilaNavios = aBercosFilas.get(fluxoGrupoId);
                        LineUpItem lLineUpItem;
                        try {
                            lLineUpItem = prLineUpItem.clone();
                            lLineUpItem.calado = calado; // define o calado do berço no item pois através dele que vamos tentar escolher o
                                                         // menor
                            // calado na hora da geração do lineup

                            // caso seja o berço 102, verifica o tempo de operação do navio, se for maior que o Delta Máximo de Horas, não
                            // deve
                            // permitir
                            // colocar o berço 102 como candidato
                            // caso o berço 102 seja a única opção, permitir colocar no berço (CASO GLP)
                            // temporario: até colocar código via banco de dados - Paulo Vitor - 30/08/2018
                            if ((!(lFluxoGrupo.getNome().equals("B102"))
                                    || (lFluxoGrupo.getNome().equals("B102") && prLineUpItem.pedidoAtracacao.getTempo() != null
                                            && prLineUpItem.pedidoAtracacao.getTempo() <= csLineUpMinutosMaximoOperacaoBercoRapido))
                                    || hashPranchaFluxoGrupo.size() == 1) {
                                lFilaNavios.add(lLineUpItem);
                                aBercosFilas.put(fluxoGrupoId, lFilaNavios);
                            }
                        } catch (CloneNotSupportedException e) {
                            e.printStackTrace();
                        }

                    }
                }
            }
        }

    }

    private HashSet<Long> getBercosPelasPranchas(LineUpItem prLineUpItem) {
        List<PranchaFluxoGrupo> lcoPranchaFluxoGrupo;
        HashSet<Long> hashPranchaFluxoGrupo = new HashSet<Long>();

        for (Prancha itemPrancha : prLineUpItem.pranchas) {
            aHashMap.clear();
            aHashMap.put("pranchaId", itemPrancha.getId());
            lcoPranchaFluxoGrupo = aPranchaFluxoGrupoSpecification.findByFilter(aHashMap);
            if (lcoPranchaFluxoGrupo != null && lcoPranchaFluxoGrupo.size() > 0) {
                for (PranchaFluxoGrupo itemPranchaFluxoGrupo : lcoPranchaFluxoGrupo) {
                    if (!hashPranchaFluxoGrupo.contains(itemPranchaFluxoGrupo.getFluxoGrupoId())) {
                        hashPranchaFluxoGrupo.add(itemPranchaFluxoGrupo.getFluxoGrupoId());
                    }
                }
            }
        }

        return hashPranchaFluxoGrupo;

    }
    // endregion

    // endregion

    // region SUB- Executar LineUp

    private void semanticExecutarLineUp() {
        semanticAcumularEOrdenarFilasBercos();
        semanticInserirLineUpTemporary();

        List<LineUpTemporary> lcoLineUpTemporary = aLineUpTemporarySpecification.findByOrdenado();
        for (LineUpTemporary iLineUpTemporary : lcoLineUpTemporary) {

            if (aLineUpTemporarySpecification.minimizar(iLineUpTemporary.getPedidoAtracacaoId()) > 0) {

                List<LineUpTemporary> listaAtualizada = aLineUpTemporarySpecification.findByOrdenado();
                semanticTransformarTemporaryLineUpItems(listaAtualizada);
                semanticExecutarLineUp();

                break;
            }

        }

    }

    // region Ordenar e Acumular LineupItem

    private void semanticAcumularEOrdenarFilasBercos() {

        for (Entry<Long, PriorityQueue<LineUpItem>> item : aBercosFilas.entrySet()) {

            PriorityQueue<LineUpItem> lFilaNaviosTemp = new PriorityQueue<LineUpItem>(new LineUpItemComparator());
            Iterator<LineUpItem> lIterator = item.getValue().iterator();

            LineUpItem lLineUpItem;

            Date ultimaSaida = null;
            while (lIterator.hasNext()) {
                lLineUpItem = lIterator.next();

                Double acumuladorTempo = 0.0;

                /*
                 * if (lLineUpItem.pedidoAtracacao.getId().equals(2098L) || lLineUpItem.pedidoAtracacao.getId().equals(2085L)) {
                 * System.out.println("dsfd"); }
                 */

                if (!lLineUpItem.ordem.equals(KDOrdemDataReferencia.kdAtracado)) {
                    if (lLineUpItem.pedidoAtracacao.getTempo() != null)
                        acumuladorTempo = getAcumulado(item.getValue(), lLineUpItem);
                }
                lLineUpItem.acumulado = acumuladorTempo;

                if (ultimaSaida != null) {
                    lLineUpItem.saidaAnteriorReferencia = ultimaSaida;
                }

                if (ultimaSaida != null && lLineUpItem.referencia.before(ultimaSaida))
                    // Pegar do CoSetting II.2
                    ultimaSaida = CoDateUtils.addMinutes(ultimaSaida, csLineUpDeltaEmOperacao);
                else
                    ultimaSaida = CoDateUtils.addMinutes(lLineUpItem.referencia, csLineUpDeltaBercoLivre);

                if (lLineUpItem.dataManual && lLineUpItem.tempoOperacaoManual != null) {
                    ultimaSaida = CoDateUtils.addMinutes(ultimaSaida, lLineUpItem.tempoOperacaoManual.intValue());
                    acumuladorTempo = acumuladorTempo + lLineUpItem.tempoOperacaoManual.intValue();
                } else {
                    ultimaSaida = CoDateUtils.addMinutes(ultimaSaida, lLineUpItem.pedidoAtracacao.getTempo().intValue());
                    acumuladorTempo = acumuladorTempo + lLineUpItem.pedidoAtracacao.getTempo().intValue();
                }

                lFilaNaviosTemp.add(lLineUpItem);
            }

            item.setValue(lFilaNaviosTemp);
        }
    }

    private Double getAcumulado(PriorityQueue<LineUpItem> filaNavios, LineUpItem prLineUpItem) {

        Iterator<LineUpItem> lIterator = filaNavios.iterator();
        Double acumuladorTempo = 0.0;
        while (lIterator.hasNext()) {
            LineUpItem lLineUpItem = lIterator.next();
            // caso o navio a ser comparado esteja atracado ou com POB, deverá ser considerado no acumular independete de data referencia
            Boolean acumularAtracadoOuPOB = (lLineUpItem.ordem.equals(KDOrdemDataReferencia.kdAtracado)
                    || lLineUpItem.ordem.equals(KDOrdemDataReferencia.kdPOBaBordo)) && lLineUpItem.ordem.compareTo(prLineUpItem.ordem) < 0;

            if (!prLineUpItem.equals(lLineUpItem)) {
            	boolean acumulartempo=false;
            	if (acumularAtracadoOuPOB) {
            		acumulartempo=true;
            	}else if (prLineUpItem.referencia !=null && lLineUpItem.referencia!=null) {
            			if(prLineUpItem.referencia.after(lLineUpItem.referencia)) {
            				acumulartempo=true;
            			}    		
            	}
            	
            	if(acumulartempo) {
            		 if (lLineUpItem.dataManual && lLineUpItem.tempoOperacaoManual != null) {
                         acumuladorTempo = Double.sum(acumuladorTempo, lLineUpItem.tempoOperacaoManual.intValue());
                     } else {
                         acumuladorTempo = Double.sum(acumuladorTempo, lLineUpItem.pedidoAtracacao.getTempo());
                     }
            	}
            }
        }
        return acumuladorTempo;
    }
    // endregion

    // region Criar LineUpTemporary para eliminar as repetições

    private void semanticInserirLineUpTemporary() {
        PriorityQueue<LineUpItem> lFilaNavios;
        aLineUpTemporarySpecification.clean(); // delete all
        int sequencia = 0;
        for (Entry<Long, PriorityQueue<LineUpItem>> item : aBercosFilas.entrySet()) {
            lFilaNavios = item.getValue();
            LineUpItem lLineUpItem;

            Iterator<LineUpItem> lIterator = lFilaNavios.iterator();
            while (lIterator.hasNext()) {
                lLineUpItem = lIterator.next();
                if (lLineUpItem != null) {
                    semCriarLineUpTemporary(lLineUpItem, item.getKey(), sequencia++);
                } else {
                    break;
                }
            }

        }
    }

    private void semCriarLineUpTemporary(LineUpItem prLineUpItem, Long fluxoGrupoId, int sequencia) {
        LineUpTemporary lLineUpTemporary = new LineUpTemporary();
        lLineUpTemporary.setPedidoAtracacaoId(prLineUpItem.pedidoAtracacao.getId());
        lLineUpTemporary.setLiberado(prLineUpItem.liberado);

        if (prLineUpItem.ordem == KDOrdemDataReferencia.kdAncorado && prLineUpItem.pedidoAtracacao.getAtracacao() != null) {
            lLineUpTemporary.setSituacao(KDSituacao.kdAncorado.ordinal());
        } else {
            lLineUpTemporary.setSituacao(prLineUpItem.pedidoAtracacao.getSituacao() == null ? KDSituacao.kdEsperado.ordinal()
                    : prLineUpItem.pedidoAtracacao.getSituacao().ordinal());
        }

        lLineUpTemporary.setDataManual(prLineUpItem.dataManual ? 1 : 0);
        lLineUpTemporary.setReferencia(prLineUpItem.referencia);
        lLineUpTemporary.setPrioridade(prLineUpItem.prioridade);

        if (lLineUpTemporary.getSituacao().equals(PedidoAtracacao.KDSituacao.kdAtracado.ordinal())) {
            Date dataSaida = getPrevisaoSaidaNavio(prLineUpItem);
            if (dataSaida == null) {
                if (prLineUpItem.dataManual && prLineUpItem.tempoOperacaoManual != null) {
                    lLineUpTemporary.setTempo(prLineUpItem.tempoOperacaoManual.doubleValue());
                } else {
                    lLineUpTemporary.setTempo(prLineUpItem.pedidoAtracacao.getTempo().doubleValue());
                }
            } else {
                if (dataSaida.after(new Date())) {
                    LocalDateTime lLocalDate = new LocalDateTime(dataSaida.getTime());
                    double lHourOfDay = lLocalDate.getHourOfDay();
                    double lHourOfDayNow = LocalDateTime.now().getHourOfDay();

                    lLineUpTemporary.setTempo(lHourOfDay - lHourOfDayNow);
                } else
                    lLineUpTemporary.setTempo(0d);
            }

        } else if (prLineUpItem.pedidoAtracacao.getTempo() == null) {
            lLineUpTemporary.setTempo(csLineUpDeltaBercoLivre.doubleValue());
        } else {
            lLineUpTemporary.setTempo(prLineUpItem.pedidoAtracacao.getTempo());
        }

        lLineUpTemporary.setFluxoGrupoId(fluxoGrupoId);
        lLineUpTemporary.setCalado(prLineUpItem.calado);

        lLineUpTemporary.setSequencia(sequencia);
        lLineUpTemporary.setAcumulado(prLineUpItem.acumulado);
        if (!aManutenirLineUpTemporaryTaskActivity.Do(lLineUpTemporary, KDPersistence.kdInsert)) {
            this.aCoMessageList.addList(aManutenirLineUpTemporaryTaskActivity.aCoMessageList);

        }
    }

    private Date getPrevisaoSaidaNavio(LineUpItem prLineUpItem) {
        Date dataSaida = null;
        Long pedidoAtracacaoId = prLineUpItem.pedidoAtracacao.getId();
        aHashMap.clear();
        aHashMap.put("pedidoAtracacaoId", pedidoAtracacaoId);
        aHashMap.put("tipoManobra", MarcacaoManobra.KDTipoManobra.kdDesatracacao.ordinal());
        aHashMap.put("estado", MarcacaoManobra.KDEstado.kdAprovado.ordinal());

        List<MarcacaoManobra> lCoMarcacaoManobra = aMarcacaoManobraSpecification.findByFilter(aHashMap);
        if (lCoMarcacaoManobra != null && lCoMarcacaoManobra.size() > 0) {
            MarcacaoManobra lMarcacaoManobra = lCoMarcacaoManobra.get(0);
            if (lMarcacaoManobra.getAbordoPOB() != null) {
                dataSaida = lMarcacaoManobra.getAbordoPOB();
            } else {
                dataSaida = lMarcacaoManobra.getPrevisaoPOB();
            }

        }

        if (dataSaida != null && dataSaida.before(new Date())) {
            dataSaida = new Date();
        }
        return dataSaida;
    }

    private void semanticTransformarTemporaryLineUpItems(List<LineUpTemporary> prCoLineUpTemporary) {

        HashMap<Long, PriorityQueue<LineUpItem>> aBercosFilasTemporario = new HashMap<Long, PriorityQueue<LineUpItem>>();

        PriorityQueue<LineUpItem> filaBarcos;
        LineUpItem lLineUpItem;
        for (LineUpTemporary iLineUpTemporary : prCoLineUpTemporary) {

            Long fluxoGrupoId = iLineUpTemporary.getFluxoGrupoId();
            if (!aBercosFilasTemporario.containsKey(fluxoGrupoId)) {
                aBercosFilasTemporario.put(fluxoGrupoId, new PriorityQueue<LineUpItem>(new LineUpItemComparator()));
            }

            // pega o item na fila de bercos
            filaBarcos = aBercosFilas.get(fluxoGrupoId);
            lLineUpItem = findLineUpItem(iLineUpTemporary.getPedidoAtracacaoId(), filaBarcos);

            // adiciona a fila temporaria
            filaBarcos = aBercosFilasTemporario.get(fluxoGrupoId);
            filaBarcos.add(lLineUpItem);
            aBercosFilasTemporario.put(fluxoGrupoId, filaBarcos);
        }
        aBercosFilas = aBercosFilasTemporario;
    }

    private LineUpItem findLineUpItem(Long pedidoAtracacaoId, PriorityQueue<LineUpItem> prCoLineUpItems) {
        Object[] listaItems = (Object[]) prCoLineUpItems.toArray();
        LineUpItem lLineUpItem;
        for (Object item : listaItems) {
            lLineUpItem = (LineUpItem) item;
            if (lLineUpItem.pedidoAtracacao.getId().equals(pedidoAtracacaoId)) {
                return lLineUpItem;
            }
        }
        return null;
    }
    // endregion

    // endregion

    // region SUB- Persistir LineUP

    private void semanticPersistirLineUp() {

        PriorityQueue<LineUpItem> lFilaNavios;
        aGeracao = new Date();
        for (Entry<Long, PriorityQueue<LineUpItem>> item : aBercosFilas.entrySet()) {
            lFilaNavios = item.getValue();
            LineUpItem lLineUpItem;
            int sequencia = 1;
            Date ultimaSaida = null;
            Long fluxoGrupoId = item.getKey();
            while (!lFilaNavios.isEmpty()) {
                lLineUpItem = lFilaNavios.poll();

                LineUp lLineUp = new LineUp();
                lLineUp.setTipo(LineUp.KDTipo.kdAutomatico);
                lLineUp.setGeracao(aGeracao);
                if (lLineUpItem.ordem == KDOrdemDataReferencia.kdAncorado && lLineUpItem.pedidoAtracacao.getAtracacao() != null) {
                    lLineUp.setSituacao(KDSituacao.kdAncorado);
                } else {
                    lLineUp.setSituacao(lLineUpItem.pedidoAtracacao.getSituacao() == null ? KDSituacao.kdEsperado
                            : lLineUpItem.pedidoAtracacao.getSituacao());
                }
                
                lLineUp.setFluxoGrupoIdAut(fluxoGrupoId);
                lLineUp.setPedidoAtracacaoId(lLineUpItem.pedidoAtracacao.getId());
                if (lLineUpItem.lineUpUltimo != null) {
                    lLineUp.setObservacao(lLineUpItem.lineUpUltimo.getObservacao());
                    if ((lLineUpItem.lineUpUltimo.getManual() != null || lLineUpItem.lineUpUltimo.getABordoPOB() != null)) {

                        lLineUp.setMAtracacao(lLineUpItem.lineUpUltimo.getMAtracacao());
                        // caso já tenha um POB na última geração do lineup e o campo data de atracação não esteja nulo,
                        // significa que é uma segunda atracação na mesma viagem
                        if (lLineUpItem.lineUpUltimo.getABordoPOB() == null || (lLineUpItem.lineUpUltimo.getABordoPOB() != null
                                && lLineUpItem.pedidoAtracacao.getAtracacao() != null)) {
                            lLineUp.setFluxoGrupoIdMan(lLineUpItem.lineUpUltimo.getFluxoGrupoIdMan());
                        }

                        lLineUp.setManual(lLineUpItem.lineUpUltimo.getManual());
                        lLineUp.setUsuarioId(lLineUpItem.lineUpUltimo.getUsuarioId());
                        lLineUp.setMSaida(lLineUpItem.lineUpUltimo.getMSaida());

                        if (lLineUp.getFluxoGrupoIdMan() != null || lLineUpItem.lineUpUltimo.getMAtracacao() != null)
                            lLineUp.setTipo(LineUp.KDTipo.kdManual);

                        if (lLineUpItem.lineUpUltimo.getABordoPOB() != null) {
                            lLineUp.setABordoPOB(lLineUpItem.lineUpUltimo.getABordoPOB());
                        }
                    }
                }

                Date lAtracacao;
                if (sequencia == 1) {
                    // Pegar do CoSetting II.1

                    if (ultimaSaida != null && lLineUpItem.referencia.before(ultimaSaida)
                            && !lLineUp.getSituacao().equals(KDSituacao.kdAtracado))
                        lAtracacao = CoDateUtils.addMinutes(ultimaSaida, csLineUpDeltaEmOperacao);
                    else if (lLineUp.getSituacao().equals(KDSituacao.kdAtracado)) {
                        lAtracacao = lLineUpItem.referencia;
                    } else if (lLineUpItem.referencia.before(new Date())) {
                        lAtracacao = CoDateUtils.addMinutes(new Date(), csLineUpDeltaBercoLivre);
                    } else {
                        lAtracacao = CoDateUtils.addMinutes(lLineUpItem.referencia, csLineUpDeltaBercoLivre);
                    }

                } else {

                    if (lLineUpItem.referencia.before(ultimaSaida))
                        // Pegar do CoSetting II.2
                        lAtracacao = CoDateUtils.addMinutes(ultimaSaida, csLineUpDeltaEmOperacao);
                    else
                        lAtracacao = CoDateUtils.addMinutes(lLineUpItem.referencia, csLineUpDeltaBercoLivre);

                }

                lLineUp.setAAtracacao(lAtracacao);

                LocalDateTime lLocalDateTime;
                if (lLineUp.getSituacao().equals(KDSituacao.kdAtracado)) {
                    lLocalDateTime = LocalDateTime.now();
                } else {
                    lLocalDateTime = new LocalDateTime(lAtracacao);
                }

                Integer tempo;
                // caso seja definida saída manual, tem que pegar o tempo da diferença entre a saída e a previsão de atracação
                if (lLineUp.getMSaida() != null) {
                    Long tempoTemp;
                    if (lLineUp.getMAtracacao() != null) {
                        tempoTemp = Long.valueOf((lLineUp.getMSaida().getTime() - lAtracacao.getTime()));
                    } else {
                        tempoTemp = Long.valueOf((lLineUp.getMSaida().getTime() - new Date().getTime()));
                    }

                    tempoTemp = (tempoTemp / 1000) / 60;
                    tempo = tempoTemp.intValue();

                } else {
                    tempo = lLineUpItem.pedidoAtracacao.getTempo() != null ? lLineUpItem.pedidoAtracacao.getTempo().intValue() : 0;

                }

                // atualiza o tempo de operação do navio de acordo com o saldo do navio
                // só atualizo o tempo operacional no LineUp, não deverá atualizar a previsão de tempo operacional inicial
                if (lLineUp.getSituacao().equals(KDSituacao.kdAtracado)) {
                    Double tempoAtualizado = aExFuncoesLineup.getSaldoOperacao(lLineUpItem.pedidoAtracacao.getNavioMovimentoId(),
                            lLineUpItem.pranchas);
                    if (lLineUpItem.lineUpUltimo.getMSaida() == null)
                        tempo = tempoAtualizado.intValue();
                }

                lLocalDateTime = lLocalDateTime.plusMinutes(tempo);
                ultimaSaida = lLocalDateTime.toDate();

                lLineUp.setSaida(tempo);
                sequencia++;
                if (!aManutenirLineUpTaskActivity.Do(lLineUp, KDPersistence.kdInsert)) {
                    this.aCoMessageList.addList(aManutenirLineUpTaskActivity.aCoMessageList);
                    break;
                } else {
                    aCoLineUpGerado.add(lLineUp);
                }
            }

        }

    }

    // endregion

    // endregion

    // region posConditional

    @Override
    protected boolean posConditional() {

        enviarNotificacao();
        return !withError();
    }

    private void enviarNotificacao() {
        TipoEventoSpecification lTipoEventoSpecification = new TipoEventoSpecification(aCoContextExecution, aTransactionName);
        TipoEvento lTipoEvento = lTipoEventoSpecification.findByUniqueField("codigo", "CLCLNP");
        if (lTipoEvento != null) {
            TemplateMensagemSpecification lTemplateMensagemSpecification = new TemplateMensagemSpecification(aCoContextExecution,
                    aTransactionName);
            TemplateMensagem lTemplateMensagem = lTemplateMensagemSpecification.findByUniqueField("tipoEventoId", lTipoEvento.getId());

            if (lTemplateMensagem != null) {

                HashMap<String, String> lHashMap = new HashMap<>();
                lHashMap.put("dataGeracao", CoDateUtils.toDateTimeString(aGeracao, getLocale()));

                MensagemInstancia lMensagemInstancia = new MensagemInstancia();
                lMensagemInstancia.setParametros(CoJSON.toJSONFast(lHashMap));
                lMensagemInstancia.setTemplateMensagemId(lTemplateMensagem.getId());

                GerarMensagemInstanciaTaskActivity lGerarMensagemInstanciaTaskActivity = new GerarMensagemInstanciaTaskActivity(
                        aCoContextExecution, aTransactionName);
                lGerarMensagemInstanciaTaskActivity.Do(lMensagemInstancia);
                if (lGerarMensagemInstanciaTaskActivity.aCoMessageList.withError()) {
                    aCoTrace.trace(new Exception(lGerarMensagemInstanciaTaskActivity.aCoMessageList.getstMessage(";")));
                }
            }
        }

    }

    // endregion

    // region After Task - Atualizar Janelas Operações

    @Override
    protected void afterTask() {

        for (LineUp iLineup : aCoLineUpGerado) {

            if (atualizarJanelaOperacao(iLineup.getPedidoAtracacaoId(), iLineup.getFluxoGrupoIdAut())) {
                break;
            }

        }
        // return !withError();
    }

    private boolean atualizarJanelaOperacao(Long pedidoAtracacaoId, Long fluxoGrupoId) {

    	
        PedidoAtracacao lPedidoAtracacao = aPedidoAtracacaoSpecification.findById(pedidoAtracacaoId);
        if (lPedidoAtracacao != null && lPedidoAtracacao.getNavioMovimentoId() != null
                && !PedidoAtracacao.KDSituacao.kdAtracado.equals(lPedidoAtracacao.getSituacao())) {
            aHashMap.clear();
            aHashMap.put("transporteMovimentoId", lPedidoAtracacao.getNavioMovimentoId());

            List<OperacaoModal> lcoOperacaoModal = aOperacaoModalSpecification.findByFilter(aHashMap);

            if (lcoOperacaoModal != null && lcoOperacaoModal.size() > 0) {
                OperacaoModal lOperacaoModal = lcoOperacaoModal.get(0);
                if (lOperacaoModal.getDesatracacao() == null) {

                    aHashMap.clear();
                    aHashMap.put("operacaoModalId", lOperacaoModal.getId());
                    aHashMap.put("fluxoGrupoId", fluxoGrupoId);

                    CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
                    lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "operacaoModalId", lOperacaoModal.getId());
                    lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "fluxoGrupoId", fluxoGrupoId);

                    List<ExRealocarFluxoGrupoDTO> lcolRealocarFluxoGrupo = aOperacaoModalSpecification.findByRealocarFluxoGrupo(lCQOD);
                    CoQueryObject aCOQO = new CoQueryObject();

                    OperacaoNavio lOperacaoNavio = aOperacaoNavioSpecification.findById(lOperacaoModal.getId());
                    if (lOperacaoNavio == null) {
                        this.aCoMessageList.add(aCoLocalization.getMessage("kdOperacaoNavioNaoEncontrado", KDType.kdError));
                    } else {
                        OperacaoNavioDTO lOperacaoNavioDTO = new OperacaoNavioDTO(lOperacaoNavio, "pt-BR");
                        lOperacaoNavioDTO.setFluxoGrupoId(fluxoGrupoId);
                        aCOQO.add(lOperacaoNavioDTO);
                        aCOQO.addAll(lcolRealocarFluxoGrupo);

                        RealocarFluxoGrupoTaskActivity aRealocarFluxoGrupoTaskActivity = new RealocarFluxoGrupoTaskActivity(
                                aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);

                        if (!aRealocarFluxoGrupoTaskActivity.Do(aCOQO)) {
                            this.aCoMessageList.addList(aRealocarFluxoGrupoTaskActivity.aCoMessageList);
                        }
                    }

                }

            }

        }

        return withError();

    }

    // endregion

    public Boolean Do() {
        return action(aTransactionName);
    }

}
