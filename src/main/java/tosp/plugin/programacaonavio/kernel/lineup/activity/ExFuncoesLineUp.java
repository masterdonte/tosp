package tosp.plugin.programacaonavio.kernel.lineup.activity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.plugin.programacaonavio.generic.prancha.model.Prancha;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimento;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimentoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class ExFuncoesLineUp {
    HashMap<String, Object> aHashMap;
    private OperacaoJanelaSpecification aOperacaoJanelaSpecification;
    private TipoMovimentoSpecification aTipoMovimentoSpecification;
    private PranchaSpecification aPranchaSpecification;
    private ItemPedidoAtracacaoSpecification aItemPedidoAtracacaoSpecification;

    public ExFuncoesLineUp(CoContextExecution prCoContextExecution, String prTransactionName) {
        aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
        aTipoMovimentoSpecification = new TipoMovimentoSpecification(prCoContextExecution, prTransactionName);
        aPranchaSpecification = new PranchaSpecification(prCoContextExecution, prTransactionName);
        aItemPedidoAtracacaoSpecification = new ItemPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
        aHashMap = new HashMap<String, Object>();
    }

    public Double getSaldoOperacao(Long prNavioMovimentoId, List<Prancha> pranchas) {
        Double tempo = 0D;
        Double saldoNavio = 0D;
        aHashMap.clear();
        aHashMap.put("transporteMovimentoId", prNavioMovimentoId);
        Prancha lPrancha;

        if (!pranchas.isEmpty()) {
            lPrancha = pranchas.get(0);
            List<OperacaoJanela> coOperacaoJanela = aOperacaoJanelaSpecification.findByFilter(aHashMap);
            for (OperacaoJanela lOperacaoJanela : coOperacaoJanela) {

                BigDecimal saldoJanela = new BigDecimal(lOperacaoJanela.getQtdPrevista())
                        .subtract(new BigDecimal(lOperacaoJanela.getQtdRealizada()));

                if (saldoJanela.intValue() > 0) {
                    saldoNavio = saldoNavio + saldoJanela.doubleValue();
                }
            }
            tempo = (saldoNavio.doubleValue() / (lPrancha.getTaxaParalelo() * 2));
        }

        return tempo < 0 ? 0 : tempo * 60;
    }
    
    public Double getSaldoOperacao(Long prViagemId, Long prPedidoId, Integer prCatedoriaPedido) {
    	List<Prancha> pranchas = getPranchas(prPedidoId, prCatedoriaPedido);
		return getSaldoOperacao(prViagemId, pranchas);
    }

    @SuppressWarnings("unused")
    private boolean existeOperacaoJanelaParalela(List<OperacaoJanela> coOperacaoJanela, OperacaoJanela prOperacaoJanela) {

        for (OperacaoJanela lOperacaoJanela : coOperacaoJanela) {
            if (lOperacaoJanela.getId() != prOperacaoJanela.getId() && lOperacaoJanela.getSequencia() == prOperacaoJanela.getSequencia())
                return true;
        }
        return false;
    }

    public List<Prancha> getPranchas(Long prPedidoAtracacaoId, Integer prPedidoAtracaoCategoria) {

        aHashMap.clear();
        aHashMap.put("pedidoAtracacaoId", prPedidoAtracacaoId);
        List<ItemPedidoAtracacao> lcoItemPedidoAtracacao = aItemPedidoAtracacaoSpecification.findByFilter(aHashMap);

        aHashMap.clear();
        aHashMap.put("categoria", prPedidoAtracaoCategoria);
        // todos os itens devem ser do mesmo tipo de carga, entao o tipomovimento é um só
        aHashMap.put("classecarga", Configuracao.getClasseCarga(lcoItemPedidoAtracacao.get(0).getCarga()).ordinal());
        aHashMap.put("carga", lcoItemPedidoAtracacao.get(0).getCarga().ordinal());

        List<TipoMovimento> lcoTipoMovimento = aTipoMovimentoSpecification.findByFilter(aHashMap);
        if (lcoTipoMovimento.isEmpty()) {
            // this.aCoMessageList.add(aCoLocalization.getMessage("ErrorTipoMovimentoNotFound", KDType.kdError));
            return null;
        }
        TipoMovimento lTipoMovimento = lcoTipoMovimento.get(0);

        List<Prancha> lCoPrancha = new ArrayList<Prancha>();

        for (ItemPedidoAtracacao iItemPedidoAtracacao : lcoItemPedidoAtracacao) {
            List<Prancha> lcoPrancha = aPranchaSpecification.findByEspecializado(lTipoMovimento.getId(), iItemPedidoAtracacao.getNcmId(),
                    iItemPedidoAtracacao.getOperadorModalId());
            lCoPrancha.addAll(lcoPrancha);
        }
        return lCoPrancha;
    }

    public int getMaiorPriodidade(List<Prancha> pranchas) {
        Integer prioridade = null;
        if (pranchas != null && pranchas.size() > 0) {
            for (Prancha item : pranchas) {
                if (!(item.getPrioridade() == null)) {
                    if (prioridade == null || item.getPrioridade() < prioridade) {
                        prioridade = item.getPrioridade().intValue();
                    }
                }
            }
        }

        return (prioridade == null ? 0 : prioridade.intValue());
    }

}
