package tosp.product.alm.management.exbillemap.segregated;

import java.util.List;
import java.util.Random;

import tosp.common.abm.cohesivemechanism.constant.ConstantABM;
import tosp.common.abm.generic.mapeamento.model.Mapeamento;
import tosp.common.abm.generic.provedor.model.Provedor;
import tosp.common.abm.generic.provedor.model.ProvedorSpecification;
import tosp.common.abm.generic.tipomensagem.model.TipoMensagemSpecification;
import tosp.common.abm.kernel.mensagem.model.Mensagem;
import tosp.common.abm.segregated.abm.activity.ABMServiceActivity;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.cocall.CoCall;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.product.alm.management.bill.cohesivemechanism.constant.ConstantBILL;

@SuppressWarnings({ "rawtypes", "unchecked" })
public class EmapABMServiceActivity extends ABMServiceActivity {

	private ProvedorSpecification aProvedorSpecification = null;
	private TipoMensagemSpecification aTipoMensagemSpecification = null;

	public EmapABMServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);		
		aProvedorSpecification = new ProvedorSpecification(aCoContextExecution, aTransactionName);
		aTipoMensagemSpecification = new TipoMensagemSpecification(aCoContextExecution, aTransactionName);

		aTransactionName = ConstantABM.TRANSACTION + "_" + new Random().nextInt(100);
	}

	@Override
	public String tratarABM(String prTipoMensagem, Mensagem prMensagem, Mapeamento prMapeamento) {
		String lResult = "NOK";
		String jsonObjectEvento = "";
		
		aTipoMensagem = aTipoMensagemSpecification.findByUniqueField("nome", prTipoMensagem);

		Provedor lProvedor = aProvedorSpecification.findById(prMapeamento.getProvedorId());
		String lClassPreNameEvento = lProvedor.getTargetCliente(); // tosp.product.aop.itos.segregated.tratadorevento.activity.TEITOS

		String lClassPosNameEvento = "TaskActivity";
		String lClassNameEvento = null;

		String lClassName = prTipoMensagem;
		if (prTipoMensagem.toUpperCase().indexOf("EV_") > -1)
			lClassName = prTipoMensagem.substring(prTipoMensagem.toUpperCase().indexOf("EV_") + 3);

		if (prTipoMensagem.toUpperCase().equals(ConstantBILL.ABM_EV_ERP_VALIDARNF))
			lClassName = "ValidarNota";// Sem esse If a classe deveria ser TEBillERP_VALIDARNFTaskActivity

		lClassNameEvento = lClassPreNameEvento + lClassName + lClassPosNameEvento;

		try {
			CoCall lCoCallEstabilizar = new CoCall();
			Class[] prparamctor = new Class[2];
			prparamctor[0] = CoContextExecution.class;
			prparamctor[1] = String.class;
			lCoCallEstabilizar.doClassCall(lClassNameEvento, prparamctor, new Object[] { aCoContextExecution, aTransactionName }, "Do",
					new Class[] { Mensagem.class }, new Object[] { prMensagem });
			jsonObjectEvento = (String) lCoCallEstabilizar.getResult();

			Object lObject = lCoCallEstabilizar.getResult();
			if (lObject instanceof String)
				lResult = (String) lCoCallEstabilizar.getResult();

			if (lResult == null || lObject == null)
				this.aCoMessageList.add(lProvedor.getModulo() + ": Classe=" + lClassNameEvento + " não encontrada.",
						CoMessage.KDType.kdError, "");

			List<CoMessage> lCoMessage = null;
			lCoMessage = CoJSON.fromJSON(jsonObjectEvento, CoMessage.class);
			aCoMessageList.addAll(lCoMessage);
		} catch (Exception e) {
			aCoTrace.trace(e);
			this.aCoMessageList.add(lProvedor.getModulo() + ": Erro ao executar " + lClassNameEvento, CoMessage.KDType.kdError, "");
		}

		if (!withError())
			return lResult;
		else
			return CoJSON.toJSON(this.aCoMessageList);
	}

}