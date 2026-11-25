package tosp.plugin.programacaonavio.kernel.planoatracacao.activity;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.BooleanUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacao;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacao;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoSpecification;

public class GerarPlanoAtracacaoTaskActivity extends CoTaskActivity{
	
	private Integer aNroAtracacao = null;
	private PlanoAtracacao aPlanoAtracacao = null;
	private List<ItemPedidoAtracacao> aItensPedido;
	private PedidoAtracacao aPedidoAtracacao = null;
	private CoQueryObjectDynamic aCoQueryObjectDyn = null;
	private PlanoAtracacaoSpecification aPlanoAtracacaoSpec = null;
	private PedidoAtracacaoSpecification aPedidoAtracacaoSpec = null;
	private ManutenirPlanoAtracacaoTaskActivity aPlanoTaskActivity = null;
	private ManutenirItemPlanoAtracacaoTaskActivity aItemPlanoTaskActivity = null;

	public GerarPlanoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aPlanoTaskActivity = new ManutenirPlanoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
		aPedidoAtracacaoSpec = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aPlanoAtracacaoSpec = new PlanoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aItemPlanoTaskActivity = new ManutenirItemPlanoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {
		aNroAtracacao = aCoQueryObjectDyn.getAsInteger(PedidoAtracacao.class.getSimpleName(), "atracacao");
		Long lPedidoId = aCoQueryObjectDyn.getAsLong(PedidoAtracacao.class.getSimpleName(), "pedidoAtracacaoId");
		
		aPedidoAtracacao = aPedidoAtracacaoSpec.findById(lPedidoId);		
		aItensPedido = aPedidoAtracacaoSpec.findItensDoPedidoAtracacao(lPedidoId, aNroAtracacao);
		
		if (aItensPedido.isEmpty())
			error("msgGenericDetail", "Não existem itens referente a " + aNroAtracacao + "º atracação");	
        
        return !withError();
	}
	
	@Override
	protected boolean preConditional() {
		aHashMap.clear();
		aHashMap.put("nroAtracacao", aNroAtracacao);
		aHashMap.put("pedidoAtracacaoId", aPedidoAtracacao.getId());
		List<PlanoAtracacao> lColPlano = aPlanoAtracacaoSpec.findByFilter(aHashMap);
		aPlanoAtracacao = lColPlano.isEmpty() ? null : lColPlano.get(0);    	
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		processarPlano();
		if(withError()) return false;
		processarItemPlano();
		return !withError();
	}
	
	private void processarPlano() {
		KDPersistence lKDPersistence = KDPersistence.kdUpdate;
		
		if(aPlanoAtracacao == null) {
			aPlanoAtracacao = new PlanoAtracacao();
			lKDPersistence = KDPersistence.kdInsert;
		}
		
		if(aPlanoAtracacao.getPrancha() == null)
			aPlanoAtracacao.setPrancha(300D); // Definido por Gervásio
		
		aPlanoAtracacao.setPedidoAtracacaoId(aPedidoAtracacao.getId());
		aPlanoAtracacao.setNroAtracacao(aNroAtracacao);
		aPlanoAtracacao.setNor(aPedidoAtracacao.getNor());
		aPlanoAtracacao.setProntidao(getProntidao());
		aPlanoAtracacao.setFluxoGrupoPrevId(aPedidoAtracacao.getFluxoGrupoId());
		
		aCoContextExecution.put(ConstantEmap.TASK_PLANO_ATRACACAO_AUTO, true);//NAO GERAR EMAIL QUANDO O PLANO FOR GERADO AUTOMATICAMENTE
		
		aPlanoTaskActivity.Do(aPlanoAtracacao, lKDPersistence);
		aCoMessageList.addAll(aPlanoTaskActivity.aCoMessageList);
		
		aPlanoAtracacaoSpec.deleteItensPlanoAtracacao(aPlanoAtracacao.getId());
	}
	
	private void processarItemPlano() {
		aPlanoAtracacao = aPlanoTaskActivity.getEntity();
		for(ItemPedidoAtracacao lItemPedido : aItensPedido) {
			ItemPlanoAtracacao lItemPlano = new ItemPlanoAtracacao(aPlanoAtracacao.getId(), lItemPedido);
			aItemPlanoTaskActivity.Do(lItemPlano, KDPersistence.kdInsert);
		}		
	}
	
	@Override
	protected boolean posConditional() {
		info("msgGenericDetail", "Plano atracação gerado com sucesso!");
		return super.posConditional();
	}
	
	/**
	 * Se foi marcado atracação parcial no pedido de atracação será a maior prontidão do conjunto mais antigo dentre os itens.
	 * Se não foi marcado a opção de atracação parcial será a maior prontidão do conjunto mais novo dentre os itens
	 * (geralmente a data/hora de prontidão mais recente dentre todos os itens)
	 * A lista de itens do pedido já esta vindo ordenada do banco de dados
	 */
	private Date getProntidao() {
		boolean isAtracacaoParcial = BooleanUtils.isTrue(BooleanUtils.toBooleanObject(aPedidoAtracacao.getAtracacaoParcial()));
		int idx = (isAtracacaoParcial) ? aItensPedido.size() - 1 : 0 ;
		ItemPedidoAtracacao lItemRef = aItensPedido.get(idx);	
		return lItemRef.getMaiorProntidao();		
	}

	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDyn) {
		aCoQueryObjectDyn = prCoQueryObjectDyn;
        return action(aTransactionName);
    }

}
