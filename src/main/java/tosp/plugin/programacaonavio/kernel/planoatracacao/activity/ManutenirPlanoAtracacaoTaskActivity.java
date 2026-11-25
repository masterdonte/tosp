package tosp.plugin.programacaonavio.kernel.planoatracacao.activity;

import java.util.List;

import org.apache.commons.lang3.BooleanUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDOpcoes;
import tosp.plugin.comun.segregated.asm.activity.EnviarEmailTaskActivity;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacao;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacao;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoSpecification;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMSpecification;

public class ManutenirPlanoAtracacaoTaskActivity extends CoMaintainTaskActivity<PlanoAtracacao, PlanoAtracacaoDTO, PlanoAtracacaoSpecification, CoResource, PlanoAtracacaoResourceDTO> {
	
	private NCMSpecification aNCMSpec = null;
	
    public ManutenirPlanoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, PlanoAtracacao.class, PlanoAtracacaoDTO.class, PlanoAtracacaoSpecification.class, CoResource.class, PlanoAtracacaoResourceDTO.class);
        aNCMSpec = new NCMSpecification(prCoContextExecution, prTransactionName);
    }
    
    @Override
    protected boolean prepareTask() {
    	if (isPersistence(KDPersistence.kdInsert)) {
    		aEntity.setAcordo(KDOpcoes.kdSim);
    		aEntity.setMareAdicional(KDOpcoes.kdNao);
    		aEntity.setDesatracouCarga(KDOpcoes.kdNao);   	
    	}
    	System.out.println(aDTO);
    	return super.prepareTask();
    }
    
    @Override
	protected void afterTask() {
    	boolean lIsPlanoAuto = BooleanUtils.isTrue((Boolean) aCoContextExecution.get(ConstantEmap.TASK_PLANO_ATRACACAO_AUTO));
    	if (lIsPlanoAuto || !isPersistence(KDPersistence.kdUpdate) ) return;
    	enviarNotificacao("PLAUPD");
	}

	private void enviarNotificacao(String prCodigoEvento) {
		EnviarEmailTaskActivity lMailTask = new EnviarEmailTaskActivity(aCoContextExecution, aTransactionName);
		
		lMailTask.addParameterTemplate("numero", aDTO.getId().toString());
		lMailTask.addParameterTemplate("pedido", aDTO.getViewpedidoAtracacaoId());
		lMailTask.addParameterTemplate("operacao", aDTO.getOperacaoModalId() == null ? "-" :aDTO.getViewoperacaoModalId());
		lMailTask.addParameterTemplate("berco", aDTO.getViewfluxoGrupoPrevId());
		lMailTask.addParameterTemplate("etb", aDTO.getEtb());
		lMailTask.addParameterTemplate("ets", aDTO.getEts());
		lMailTask.addParameterTemplate("prontidao", aDTO.getProntidao());
		lMailTask.addParameterTemplate("prancha", aDTO.getPrancha().toString());
		lMailTask.addParameterTemplate("hrplan", aDTO.minToHours(aDTO.getMinPlanejados()));
		lMailTask.addParameterTemplate("hrexcl", aDTO.getMinExcludentes() == null ? "-" : aDTO.minToHours(aDTO.getMinExcludentes()));
		lMailTask.addParameterTemplate("itens", prepareItens());
		lMailTask.Do(prCodigoEvento);	
	}
	
	private String prepareItens() {
		List<ItemPlanoAtracacao> lItens = aSpecification.findItensDoPlano(aDTO.getId());
		String itens = "<table style='border:1px solid;border-collapse:collapse;'>"
					   + "<thead><th style='border:1px solid;'>NCM</th>"
					   + "<th style='border:1px solid;'>PESO</th></thead>";
	    for(ItemPlanoAtracacao item : lItens) {
	    	NCM lNCM = aNCMSpec.findById(item.getNcmId());
	    	itens += "<tr><td style='border:1px solid;'>" + lNCM.getDescricao() + "</td>";
	    	itens += "<td style='border:1px solid;'>"     + item.getPeso() + "</td></tr>";
	    }
	    itens += "</table>";					
		return itens;
	}

}