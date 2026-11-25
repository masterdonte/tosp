package tosp.plugin.programacaonavio.generic.getin.activity;

import tosp.common.abm.generic.mapeamento.model.Mapeamento;
import tosp.common.abm.generic.tipomensagem.model.TipoMensagem;
import tosp.common.abm.generic.tipomensagem.model.TipoMensagemSpecification;
import tosp.common.abm.kernel.mensagem.model.Mensagem;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.generic.getin.activity.GetinTaskActivity.KDAcaoGetin;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.segregated.EmapABMServiceActivity;

public class GetinServiceActivity extends CoServiceActivity {
	
    public GetinServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }
    
	public String doEfetuarAcao(CoQueryObjectDynamic prCoQueryObjectDynamic, KDAcaoGetin prKdAcaoGetin) {
		GetinTaskActivity lGetinTaskActivity = new GetinTaskActivity(aCoContextExecution, aTransactionName);
    	lGetinTaskActivity.Do(prCoQueryObjectDynamic, prKdAcaoGetin);
    	return lGetinTaskActivity.getResult();
	}
	
	public String doFecharOperacaoModal(CoQueryObjectDynamic prCQOD){
		TipoMensagemSpecification lTipoMsnSpec = new TipoMensagemSpecification(aCoContextExecution, aTransactionName);
		TipoMensagem lTipoMensagem = lTipoMsnSpec.findByUniqueField("nome", ConstantBILLEmap.EV_FECHAR_OPERACAO);
       
        Mensagem lMensagem = new Mensagem();
        lMensagem.setTipoMensagemId(lTipoMensagem.getId());               
        lMensagem.setParametros(prCQOD.toJSON()); // prJSON é um CoQueryObjectDynamic
        
        Mapeamento lMapeamento = new Mapeamento();
        lMapeamento.setProvedorId(lTipoMensagem.getProvedorId());
        
        EmapABMServiceActivity lServiceActivity = new EmapABMServiceActivity(aCoContextExecution);
        return lServiceActivity.tratarABM(lTipoMensagem.getNome(), lMensagem, lMapeamento);
		
	}
}
