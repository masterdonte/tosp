package tosp.plugin.programacaonavio.kernel.planoatracacao.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacao;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.ItemPlanoAtracacaoSpecification;

public class ManutenirItemPlanoAtracacaoTaskActivity extends CoMaintainTaskActivity<ItemPlanoAtracacao, ItemPlanoAtracacaoDTO, ItemPlanoAtracacaoSpecification, CoResource, ItemPlanoAtracacaoResourceDTO> {

    public ManutenirItemPlanoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, ItemPlanoAtracacao.class, ItemPlanoAtracacaoDTO.class, ItemPlanoAtracacaoSpecification.class, CoResource.class, ItemPlanoAtracacaoResourceDTO.class);       
    }

}