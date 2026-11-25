package tosp.product.alm.management.exbillemap.segregated.asm.activity;

import tosp.common.abm.generic.mapeamento.model.Mapeamento;
import tosp.common.abm.generic.tipomensagem.model.TipoMensagem;
import tosp.common.abm.generic.tipomensagem.model.TipoMensagemSpecification;
import tosp.common.abm.kernel.mensagem.model.Mensagem;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.segregated.EmapABMServiceActivity;

public class BillEmapServiceActivity extends CoServiceActivity  {

	public BillEmapServiceActivity(CoContextExecution prCoContextExecution) {
		super(prCoContextExecution);
	}	

	public String tratarFaturamento(CoQueryObjectDynamic prCQOD, String prConstante){
		TipoMensagemSpecification lTipoMsnSpec = new TipoMensagemSpecification(aCoContextExecution, aTransactionName);
		TipoMensagem lTipoMensagem = lTipoMsnSpec.findByUniqueField("nome", prConstante);

		Mensagem lMensagem = new Mensagem();
		lMensagem.setTipoMensagemId(lTipoMensagem.getId());               
		lMensagem.setParametros(prCQOD.toJSON()); 

		Mapeamento lMapeamento = new Mapeamento();
		lMapeamento.setProvedorId(lTipoMensagem.getProvedorId());

		EmapABMServiceActivity lServiceActivity = new EmapABMServiceActivity(aCoContextExecution);
		return lServiceActivity.tratarABM(lTipoMensagem.getNome(), lMensagem, lMapeamento);
	}
	
	public String tratarFatContainer(String prMessage){
		TipoMensagemSpecification lTipoMsnSpec = new TipoMensagemSpecification(aCoContextExecution, aTransactionName);
		TipoMensagem lTipoMensagem = lTipoMsnSpec.findByUniqueField("nome", ConstantBILLEmap.EV_FATURAMENTO_CONTAINER);

		Mensagem lMensagem = new Mensagem();
		lMensagem.setTipoMensagemId(lTipoMensagem.getId());               
		lMensagem.setParametros(prMessage); 

		Mapeamento lMapeamento = new Mapeamento();
		lMapeamento.setProvedorId(lTipoMensagem.getProvedorId());

		EmapABMServiceActivity lServiceActivity = new EmapABMServiceActivity(aCoContextExecution);
		return lServiceActivity.tratarABM(lTipoMensagem.getNome(), lMensagem, lMapeamento);
	}
	
}
