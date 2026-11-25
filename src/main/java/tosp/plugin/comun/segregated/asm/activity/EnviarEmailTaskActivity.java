package tosp.plugin.comun.segregated.asm.activity;

import java.util.HashMap;
import java.util.List;

import tosp.common.abm.generic.evento.model.TipoEvento;
import tosp.common.abm.generic.evento.model.TipoEventoSpecification;
import tosp.common.amm.generic.template.model.TemplateMensagem;
import tosp.common.amm.generic.template.model.TemplateMensagemSpecification;
import tosp.common.amm.kernel.mensagem.activity.GerarMensagemInstanciaTaskActivity;
import tosp.common.amm.kernel.mensagem.model.MensagemInstancia;
import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;


public class EnviarEmailTaskActivity extends CoTaskActivity {
	
	private GerarMensagemInstanciaTaskActivity aGerarMensagemInstanciaTaskActivity;
	private TemplateMensagemSpecification aTemplateMensagemSpecification;
	private TipoEventoSpecification aTipoEventoSpecification;
	private List<TemplateMensagem> aListTemplate;
	private HashMap<String, String> aParametros = new HashMap<String, String>() ;
	private List<Usuario> aDestinatarios = null;
	private String aCodigoTipoEvento;
	
	public EnviarEmailTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aGerarMensagemInstanciaTaskActivity = new GerarMensagemInstanciaTaskActivity(prCoContextExecution, prTransactionName);
		aTemplateMensagemSpecification = new TemplateMensagemSpecification(prCoContextExecution, prTransactionName);
		aTipoEventoSpecification = new TipoEventoSpecification(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {	
		TipoEvento lTipoEvento = aTipoEventoSpecification.findByUniqueField("codigo", aCodigoTipoEvento);		
		
		if(lTipoEvento == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Tipo evento não encontrado."));
			return false;
		}
		
		aHashMap.clear();
		aHashMap.put("tipoEventoId", lTipoEvento.getId());
		aListTemplate = aTemplateMensagemSpecification.findByFilter(aHashMap);
		
		if(aListTemplate.isEmpty()) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nenhum template encontrado."));
		}
		
		return !withError();
	}
	
	@Override
	protected boolean semantic() {		
		for (TemplateMensagem itemTemplateMensagem : aListTemplate) {
			enviarMensagemInstancia(itemTemplateMensagem);
		}	
		return super.semantic();
	}

	private void enviarMensagemInstancia(TemplateMensagem lTemplateMensagem) {
		MensagemInstancia lMensagemInstancia = new MensagemInstancia();
		lMensagemInstancia.setParametros(CoJSON.toJSONFast(aParametros));
		lMensagemInstancia.setTemplateMensagemId(lTemplateMensagem.getId());

		if (aDestinatarios != null) {
			aGerarMensagemInstanciaTaskActivity.Do(lMensagemInstancia, aDestinatarios);
		} else {
			aGerarMensagemInstanciaTaskActivity.Do(lMensagemInstancia);
		}

		if (aGerarMensagemInstanciaTaskActivity.aCoMessageList.withError()) {
			aCoTrace.trace(new Exception(aGerarMensagemInstanciaTaskActivity.aCoMessageList.getstMessage(";")));
		}
	}
	
	public void addParameterTemplate(String key, String value) {
		aParametros.put(key, value);
	}

	public boolean Do(String prCodigoTipoEvento, HashMap<String, String> prParametros, List<Usuario> prDestinatarios) {
		aCodigoTipoEvento = prCodigoTipoEvento;
		aParametros = prParametros;
		aDestinatarios = prDestinatarios;
		return action(aTransactionName);
	}
	
	public boolean Do(String prCodigoTipoEvento, List<Usuario> prDestinatarios) {
		aCodigoTipoEvento = prCodigoTipoEvento;
		aDestinatarios = prDestinatarios;
		return action(aTransactionName);
	}
	
	public boolean Do(String prCodigoTipoEvento) {
		aCodigoTipoEvento = prCodigoTipoEvento;
		return action(aTransactionName);
	}
	
}
