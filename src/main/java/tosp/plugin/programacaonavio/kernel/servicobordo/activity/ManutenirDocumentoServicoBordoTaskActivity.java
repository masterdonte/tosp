package tosp.plugin.programacaonavio.kernel.servicobordo.activity;

import tosp.common.aft.kernel.arquivo.activity.ManutenirArquivoTaskActivity;
import tosp.common.aft.kernel.arquivo.model.Arquivo;
import tosp.common.aft.kernel.arquivo.model.ArquivoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.DocumentoServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.DocumentoServicoBordoDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.DocumentoServicoBordoResourceDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.DocumentoServicoBordoSpecification;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoSpecification;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo.KDEstadoServicoBordo;

public class ManutenirDocumentoServicoBordoTaskActivity extends CoMaintainTaskActivity<DocumentoServicoBordo, DocumentoServicoBordoDTO, DocumentoServicoBordoSpecification, CoResource, DocumentoServicoBordoResourceDTO>{

	private ArquivoSpecification aArquivoSpeficication;
	
	private ManutenirArquivoTaskActivity aManutenirArquivoTaskActivity;
	private ServicoBordoSpecification aServicoBordoSpecification = null;
	
	public ManutenirDocumentoServicoBordoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, DocumentoServicoBordo.class, DocumentoServicoBordoDTO.class, DocumentoServicoBordoSpecification.class, CoResource.class,
        		DocumentoServicoBordoResourceDTO.class);

	    aArquivoSpeficication = new ArquivoSpecification(prCoContextExecution, prTransactionName);
	    aManutenirArquivoTaskActivity = new ManutenirArquivoTaskActivity(aCoContextExecution, aTransactionName);
	    aServicoBordoSpecification = new ServicoBordoSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean posConditional() {
	    if (KDPersistence.kdDelete.equals(aKDPersistence)) {
	    	ServicoBordo servicoBordo = aServicoBordoSpecification.findById(aEntity.getServicoBordoId());
			if (!servicoBordo.getEstado().equals(KDEstadoServicoBordo.kdProposto)) {
				this.aCoMessageList.add(aCoLocalization.getMessage("errorNaoPodeExcluirComEstadoServicoBordoDiferenteProposto", KDType.kdError));
			}
			
	        Arquivo lArquivo = aArquivoSpeficication.findById(aEntity.getArquivoId());
	        aManutenirArquivoTaskActivity.Do(lArquivo, KDPersistence.kdDelete);
	    }
	    
		return !withError();
	}

}