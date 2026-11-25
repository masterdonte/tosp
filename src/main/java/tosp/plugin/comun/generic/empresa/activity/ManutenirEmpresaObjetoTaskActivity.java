package tosp.plugin.comun.generic.empresa.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.empresa.model.Empresa;
import tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjeto;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjetoDTO;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjetoResourceDTO;
import tosp.plugin.comun.generic.empresa.model.EmpresaObjetoSpecification;
import tosp.plugin.comun.generic.empresa.model.EmpresaSpecification;

public class ManutenirEmpresaObjetoTaskActivity extends CoMaintainTaskActivity<EmpresaObjeto, EmpresaObjetoDTO, EmpresaObjetoSpecification,  CoResource, EmpresaObjetoResourceDTO> {

	public ManutenirEmpresaObjetoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, EmpresaObjeto.class, EmpresaObjetoDTO.class, EmpresaObjetoSpecification.class, CoResource.class, EmpresaObjetoResourceDTO.class);
	}
	
	@Override
	protected boolean preConditional(){
		if(!aKDPersistence.equals(KDPersistence.kdSelect)){
			EmpresaSpecification spec = new EmpresaSpecification(aCoContextExecution, aTransactionName);
			Empresa empresa = spec.findById(aEntity.getEmpresaId());
			
			CoEnumWord<KDTipo> lCoEnumWord = new CoEnumWord<KDTipo>(KDTipo.kdPratico, KDTipo.values().length);		
			lCoEnumWord.setInteger(empresa.getTipo());		
			
			boolean flagPratico   = lCoEnumWord.isEnumEnabled(KDTipo.kdPratico);
			boolean flagReboque   = lCoEnumWord.isEnumEnabled(KDTipo.kdRebocador);
			boolean flagAmarracao = lCoEnumWord.isEnumEnabled(KDTipo.kdAmarracao);
			
			if(aEntity.getTipo() == KDTipo.kdPratico && !flagPratico){
				aCoMessageList.add(aCoLocalization.getMessage("erroNaoEmpresaPratico", KDType.kdError));
			}
			
			if(aEntity.getTipo() == KDTipo.kdRebocador && !flagReboque){			
				aCoMessageList.add(aCoLocalization.getMessage("erroNaoEmpresaRebocador", KDType.kdError));
			}
			
			if(aEntity.getTipo() == KDTipo.kdAmarracao && !flagAmarracao){			
				aCoMessageList.add(aCoLocalization.getMessage("erroNaoEmpresaAmarracao", KDType.kdError));
			}
		}
		return super.preConditional();
	}

}
