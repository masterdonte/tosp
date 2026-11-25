package tosp.plugin.hardware.kernel.produtodiversos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversos;
import tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversosDTO;
import tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversosResourceDTO;
import tosp.plugin.hardware.kernel.produtodiversos.model.ProdutoDiversosSpecification;

public class ManutenirProdutoDiversosTaskActivity extends
        CoMaintainTaskActivity<ProdutoDiversos, ProdutoDiversosDTO, ProdutoDiversosSpecification, CoResource, ProdutoDiversosResourceDTO> {

    public ManutenirProdutoDiversosTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, ProdutoDiversos.class, ProdutoDiversosDTO.class,
                ProdutoDiversosSpecification.class, CoResource.class, ProdutoDiversosResourceDTO.class);
    }
  
}
