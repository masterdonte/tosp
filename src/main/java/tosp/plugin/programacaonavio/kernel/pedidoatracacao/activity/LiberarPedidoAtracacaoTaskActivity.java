package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.BooleanUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;

public class LiberarPedidoAtracacaoTaskActivity extends CoTaskActivity {

	private PedidoAtracacao aPedidoAtracacao = null;
	private ItemPedidoAtracacao aItemPedidoAtracacao = null;
	private PedidoAtracacaoSpecification aPedidoSpecification = null;
	private ManutenirPedidoAtracacaoTaskActivity aManutenirPedidoAtracacaoTaskActivity = null;

	public LiberarPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aPedidoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aManutenirPedidoAtracacaoTaskActivity = new ManutenirPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);                
	}

	@Override
	protected boolean prepareTask() {
		if (aItemPedidoAtracacao == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
			return false;
		}
		aPedidoAtracacao = aPedidoSpecification.findById(aItemPedidoAtracacao.getPedidoAtracacaoId());
		return !withError();
	}

	@Override
	protected boolean semantic() {		
		boolean isAtualizarPedido = false;

		if(aPedidoAtracacao.getEstado().equals(KDEstado.kdProposto) && aItemPedidoAtracacao.isLiberado()) {
			aPedidoAtracacao.setEstado(KDEstado.kdEmLiberacao);
			isAtualizarPedido = true;
		}
		
		// verificar uma forma melhor de ver essa atribuicao
		boolean isPedidoEmLiberacao = aPedidoAtracacao.getEstado().equals(KDEstado.kdEmLiberacao);		
		boolean isAtracacaoParcial = BooleanUtils.isTrue(BooleanUtils.toBooleanObject(aPedidoAtracacao.getAtracacaoParcial()));

		if ( isPedidoEmLiberacao && (isAtracacaoParcial || todosLiberados()) ) {
			aPedidoAtracacao.setEstado(KDEstado.kdLiberado);
			aPedidoAtracacao.setLiberado(new Date());
			isAtualizarPedido = true;
		}

		if (!withError() && isAtualizarPedido) {
			atualizarPedidoAtracacao();
		}            

		return !withError();
	}

	private boolean todosLiberados() {
		List<ItemPedidoAtracacao> lColItens = aPedidoSpecification.findItensDoPedidoAtracacao(aPedidoAtracacao.getId(), null);
		for (ItemPedidoAtracacao item : lColItens) {
			if(!item.isLiberado())
				return false;
		}
		return true;
	}

	public boolean Do(ItemPedidoAtracacao prItemPedidoAtracacao) {
		aItemPedidoAtracacao = prItemPedidoAtracacao;
		return action(aTransactionName);
	}

	private void atualizarPedidoAtracacao() {
		if (!aManutenirPedidoAtracacaoTaskActivity.Do(aPedidoAtracacao, KDPersistence.kdUpdate))
			this.aCoMessageList.addList(aManutenirPedidoAtracacaoTaskActivity.aCoMessageList);
	}

}
