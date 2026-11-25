package tosp.plugin.programacaonavio.generic.suporte.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.programacaonavio.generic.suporte.model.SuporteCoplaSpecification;
import tosp.product.alm.nucleus.abstraction.documental.model.DocumentalDTO;

public class CoplaTaskActivity extends CoTaskActivity {

	private KDAcaoSuporte aAcaoSuporte;
	private CoQueryObject aCoQueryObject;
	private List<DocumentalDTO> aListDocumentalDTO;
	private SuporteCoplaSpecification aSuporteCoplaSpecification;
	
	public CoplaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		this.aSuporteCoplaSpecification = new SuporteCoplaSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {
		return !withError();
	}
	
	@Override
	protected boolean preConditional() {
		if(aAcaoSuporte.equals(KDAcaoSuporte.kdExcluirDocumental)) {
			aListDocumentalDTO = aCoQueryObject.fromType(DocumentalDTO.class);
			
	        if (aListDocumentalDTO.isEmpty()) {
	            this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
	        }
		}
		
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		if (aAcaoSuporte == KDAcaoSuporte.kdExcluirDocumental) {
			DocumentalDTO lDocumentalDTO = aListDocumentalDTO.get(0);
			int retorno = aSuporteCoplaSpecification.excluirDocumental(lDocumentalDTO.getId());
			if(retorno == -1)
				this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Parâmetros inválidos"));
			else
				this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, "Procedimento executado com sucesso"));    	
		}
		return !withError();
	}
	
	public boolean Do(CoQueryObject coQueryObject, KDAcaoSuporte prAcao) {
    	aCoQueryObject = coQueryObject;
    	aAcaoSuporte = prAcao;
        return action(aTransactionName);
    }

}
