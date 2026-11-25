package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoSpecification;

public class TratarProntidaoItemTaskActivity extends CoTaskActivity {

	public enum KDProntidao {
		kdDocumental,kdOperacional
	}

	private Date aProntidao;
	private List<Long> aItensId;
	private KDProntidao aTipoProntidao;
	private ItemPedidoAtracacao aItemPedido;
	private CoQueryObjectDynamic aObjectDynamic;
	private ItemPedidoAtracacaoSpecification aItemPedidoSpecification;
	private ManutenirItemPedidoAtracacaoTaskActivity aItemPedidoTaskActivity;
	private LiberarPedidoAtracacaoTaskActivity aLiberarPATaskActivity;

	public TratarProntidaoItemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aLiberarPATaskActivity = new LiberarPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
		aItemPedidoSpecification = new ItemPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aItemPedidoTaskActivity = new ManutenirItemPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		aProntidao = aObjectDynamic.getAsDateTime(ItemPedidoAtracacao.class.getSimpleName(), "data", new Locale(getCulture()));
		String lIds = aObjectDynamic.getAsString(ItemPedidoAtracacao.class.getSimpleName(), "ids");	
		aItensId = Arrays.stream(lIds.split(",")).map(Long::valueOf).collect(Collectors.toList());

		if (aItensId.size() == 0 || aProntidao == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		}

		return !withError();
	}

	@Override
	protected boolean semantic() {
		aCoContextExecution.put(ConstantEmap.TASK_TRATAR_LIBERACAO, true);
		
		for(Long itemId : aItensId) {
			ItemPedidoAtracacao lItemPedido = aItemPedidoSpecification.findById(itemId);
			
			if(aTipoProntidao.equals(KDProntidao.kdDocumental)) {
				lItemPedido.setUsuarioIdDoc(getCoSession().getCoUserId());
				lItemPedido.setProntidaoDoc(aProntidao);
			}

			if(aTipoProntidao.equals(KDProntidao.kdOperacional)) {
				lItemPedido.setUsuarioIdOper(getCoSession().getCoUserId());
				lItemPedido.setProntidaoOper(aProntidao);
			}

			if(!aItemPedidoTaskActivity.Do(lItemPedido, KDPersistence.kdUpdate)) {
				this.aCoMessageList.addList(aItemPedidoTaskActivity.aCoMessageList);
				break;
			}else
				aItemPedido = aItemPedidoTaskActivity.getEntity();
		}

		return !withError();
	}

	@Override
	protected boolean posConditional() {
		aLiberarPATaskActivity.Do(aItemPedido);//Pegando sempre o ultimo
		this.aCoMessageList.addList(aLiberarPATaskActivity.aCoMessageList);       
		return !withError();
	}

	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic, KDProntidao prTipoProntidao) {
		aObjectDynamic = prCoQueryObjectDynamic;
		aTipoProntidao = prTipoProntidao;
		return action(aTransactionName);
	}

	/*@Override
	public String getResult() {
		String lResult = withError() ? super.getResult() : aItemPedidoTaskActivity.getResult();
		return lResult;
	}*/
}
