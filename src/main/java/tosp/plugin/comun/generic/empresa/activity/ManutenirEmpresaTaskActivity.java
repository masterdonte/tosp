package tosp.plugin.comun.generic.empresa.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoUtil;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.empresa.model.Empresa;
import tosp.plugin.comun.generic.empresa.model.EmpresaDTO;
import tosp.plugin.comun.generic.empresa.model.EmpresaResourceDTO;
import tosp.plugin.comun.generic.empresa.model.EmpresaSpecification;
import tosp.plugin.comun.generic.parametrizacao.util.EmapUtil;

public class ManutenirEmpresaTaskActivity extends CoMaintainTaskActivity<Empresa, EmpresaDTO, EmpresaSpecification, CoResource, EmpresaResourceDTO> {

	public ManutenirEmpresaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, Empresa.class, EmpresaDTO.class, EmpresaSpecification.class, CoResource.class, EmpresaResourceDTO.class);
	}

	@Override
	protected boolean preConditional() {
		if (isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate )) {
			aEntity.setCnpj(EmapUtil.removeMascaraNumericos(aEntity.getCnpj()));
			if (!CoUtil.isCNPJ(aEntity.getCnpj())) {
				aCoMessageList.add(aCoLocalization.getMessage("erroCNPJInvalido", KDType.kdError));
			}
		}
		return !withError();
	}  

	/*@SuppressWarnings({ "unused"})
	private void enviarEmailNovoProdutoInserido() {		
		EnviarEmailTaskActivity lMailTask = new EnviarEmailTaskActivity(aCoContextExecution, aTransactionName);
		NCMSpecification lNCMSpecification = new NCMSpecification(aCoContextExecution, aTransactionName);
		NCM lNCM = lNCMSpecification.findById(93L);	    		    	
		lMailTask.addParameterTemplate("codigoCompleto", lNCM.getCodigoCompleto());
		lMailTask.addParameterTemplate("descricao", lNCM.getDescricao());
		lMailTask.Do(ConstantEmap.TEMPLATE_ALERTA_NOVO_PRODUTO);
	}*/
}
