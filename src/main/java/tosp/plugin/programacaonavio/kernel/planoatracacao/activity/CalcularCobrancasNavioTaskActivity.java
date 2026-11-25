package tosp.plugin.programacaonavio.kernel.planoatracacao.activity;

import java.math.RoundingMode;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coproperty.activity.MaintainCoPropertyTaskActivity;
import tosp.foundation.core.kernel.coproperty.model.CoProperty;
import tosp.foundation.core.kernel.coproperty.model.CoPropertyDTO;
import tosp.foundation.core.kernel.coproperty.model.CoPropertySpecification;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.programacaonavio.kernel.planoatracacao.model.PlanoAtracacaoDTO;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TotalServicoDTO;

public class CalcularCobrancasNavioTaskActivity extends CoTaskActivity{

	private MaintainCoPropertyTaskActivity aMaintainCoPropertyTaskActivity = null;
	private CoPropertySpecification aCoPropertySpecification = null;
	private BillEmapSpecification aBillEmapSpecification = null;
	
	private List<TotalServicoDTO> aListTotalServico;

	private PlanoAtracacaoDTO aPlanoAtracacaoDTO;
	private CoQueryObject aCoQueryObject;

	public CalcularCobrancasNavioTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {   
		super(prCoContextExecution, prTransactionName);
		aMaintainCoPropertyTaskActivity = new MaintainCoPropertyTaskActivity(prCoContextExecution, prTransactionName);
		aCoPropertySpecification = new CoPropertySpecification(prCoContextExecution, prTransactionName);
		aBillEmapSpecification = new BillEmapSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if (!aCoQueryObject.containtsType(PlanoAtracacaoDTO.class))
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));

		if(!withError())
			aPlanoAtracacaoDTO = aCoQueryObject.fromType(PlanoAtracacaoDTO.class).get(0);			
		
		if(!withError() && aPlanoAtracacaoDTO.getOperacaoModalId() == null)
			this.aCoMessageList.add(aCoLocalization.getMessage("erroOperacaoModalNaoDefinida", KDType.kdError));
		
		if(!withError()) {
			aHashMap.clear();
			aHashMap.put("module", "NUCLEUS");
			aHashMap.put("entity", "OPERACAONAVIO");
			aHashMap.put("entityId", aPlanoAtracacaoDTO.getOperacaoModalId());			
		}
		
		return !withError();
	}
	
	@Override
	protected boolean semantic(){    	
		aListTotalServico = aBillEmapSpecification.getTotalServicoFinanceiroPorOperacao(aPlanoAtracacaoDTO.getOperacaoModalId());
		
		if(aListTotalServico.isEmpty()) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, "Nenhum item de cobrança do navio encontrado."));
		}
		
		for(TotalServicoDTO lObject : aListTotalServico) {
			aKDPersistence = KDPersistence.kdInsert;
			String lProperty = ConstantBILLEmap.MAP_OPERACAO_PROPERTIES.get(lObject.getServicoId().intValue());
			String lValor = lObject.getTotal().setScale(2, RoundingMode.HALF_EVEN).toString();
			saveOrUpdateCoProperty(lProperty, lValor);
			if(withError()) break;
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, "Propriedade '" + lProperty + "' atualizada"));
		}

		return !withError();
	}

	private void saveOrUpdateCoProperty(String prProperty, String prValor) {
		aHashMap.put("key", prProperty);
		List<CoProperty> lColCoProperty = aCoPropertySpecification.findByFilter(aHashMap);	
		
		CoPropertyDTO lCoPropertyDTO = getPreparedCoProperty(prProperty, prValor);
		if(lColCoProperty.size() > 0) {
			aKDPersistence = KDPersistence.kdUpdate;		
			lCoPropertyDTO = new CoPropertyDTO(lColCoProperty.get(0), getCulture());
			lCoPropertyDTO.setValue(prValor);
		}
		
		if(!aMaintainCoPropertyTaskActivity.Do(lCoPropertyDTO, aKDPersistence)) {
			this.aCoMessageList.addList(aMaintainCoPropertyTaskActivity.aCoMessageList);
		}				
	}
	
	private CoPropertyDTO getPreparedCoProperty(String prKey, String prValor) {
		CoPropertyDTO lCoPropertyDTO = new CoPropertyDTO();
		lCoPropertyDTO.setModule("NUCLEUS");
		lCoPropertyDTO.setEntity("OPERACAONAVIO");
		lCoPropertyDTO.setEntityId(aPlanoAtracacaoDTO.getOperacaoModalId());
		lCoPropertyDTO.setKey(prKey);
		lCoPropertyDTO.setValue(prValor);
		return lCoPropertyDTO;
	}

	public boolean Do(CoQueryObject prCoQueryObject) {
		aCoQueryObject = prCoQueryObject;
		return action(aTransactionName);
	}
}