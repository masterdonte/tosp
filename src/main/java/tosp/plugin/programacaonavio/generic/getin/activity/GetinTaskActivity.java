package tosp.plugin.programacaonavio.generic.getin.activity;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.cosession.model.CoSession;
import tosp.plugin.programacaonavio.generic.getin.model.EixoSpecification;
import tosp.plugin.programacaonavio.generic.getin.model.Getin;
import tosp.plugin.programacaonavio.generic.getin.model.GetinSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;

public class GetinTaskActivity extends CoTaskActivity {
	
	private Logger aLoggerGetin;
	
	private KDAcaoGetin aAcaoGetin;
	private CoQueryObjectDynamic aCoQueryObjectDynamic;
	private GetinSpecification aGetinSpecification;
	private EixoSpecification aEixoSpecification;
	private MercadoriaSpecification aMercadoriaSpecification;
	private CoSession aCoSession;
	
	public enum KDAcaoGetin	{
			kdAtualizaRetencao, kdEntradaDuplicada, kdAtualizarEixo, kdReabrirComposicao,
			kdApagarNotas, kdApagarApontamento, kdApagarNotaUnica, kdEfetuarConsulta,
			kdMudarTipoMovimento, kdAjusteCelulose, kdReabrirLiberacao, kdDesfazerLiberacao,
			kdAlterarClienteDoc, kdLiberarDocumental, kdExcluirDocumental, kdCancelarNotaCobranca, kdConsultarMotorista
	}
	
	public GetinTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aLoggerGetin = LogManager.getLogger(GetinTaskActivity.class);
		this.aGetinSpecification = new GetinSpecification(prCoContextExecution, prTransactionName);
		this.aEixoSpecification = new EixoSpecification(prCoContextExecution, prTransactionName);
		this.aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
		this.aCoSession = (CoSession) aCoContextExecution.get(CoConstant.COSESSION);
	}
	
   @Override
    protected boolean prepareTask() {
        return !withError();
    }

    @Override
    protected boolean preConditional(){
    	aCoQueryObjectDynamic.addFilterField(Getin.class.getSimpleName(), "userId", aCoSession.getCoUserId());
        return !withError();
    }
	
    @Override
    protected boolean semantic() {
    	if (aAcaoGetin == KDAcaoGetin.kdAtualizaRetencao) {
    		int retorno = this.aGetinSpecification.somaQtdGranel(aCoQueryObjectDynamic);
    		
    		if (retorno > 0) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgRegistroAtualizado", KDType.kdInformation));
    		} else {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrNadaAAtualizar", KDType.kdError));
    		}
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdEntradaDuplicada) {
    		int retorno = this.aGetinSpecification.corrigirEntradaDuplicadaPan(aCoQueryObjectDynamic);
    		
    		if (retorno > 0) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgRegistroAtualizado", KDType.kdInformation));
    		} else {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrNadaAAtualizar", KDType.kdError));
    		}
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdAtualizarEixo) {
    		int retorno = this.aEixoSpecification.atualizaEixo(aCoQueryObjectDynamic);    		
    		if (retorno > 0) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgRegistroAtualizado", KDType.kdInformation));
    		} else {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrNadaAAtualizar", KDType.kdError));
    		}
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdReabrirComposicao) {
    		int retorno = aGetinSpecification.reabrirComposicao(aCoQueryObjectDynamic);
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno + " registro(s) atualizado(s)."));
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdApagarNotas) {
    		String retorno = aGetinSpecification.apagarNotasCobranca(aCoQueryObjectDynamic);
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno));
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdApagarApontamento) {
    		String retorno = aGetinSpecification.apagarApontamento(aCoQueryObjectDynamic);
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno));
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdApagarNotaUnica) {
    		String retorno = aGetinSpecification.apagarNotaCobrancaUnica(aCoQueryObjectDynamic);
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno));    	
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdMudarTipoMovimento) {
    		String retorno = aGetinSpecification.mudarTipoMovimento(aCoQueryObjectDynamic);    		 		
    		Long lGranelId = aCoQueryObjectDynamic.getAsLong(Getin.class.getSimpleName(), "granelId");
    		Long lTipoMovimentoId = aCoQueryObjectDynamic.getAsLong(Getin.class.getSimpleName(), "tipoMovimentoId");    		
    		String lMessage = String.format("Usuario ID: %d alterando Tipo de Movimento: Granel ID: %d; TipoMovimento ID : %d%n",aCoSession.getCoUserId(), lGranelId, lTipoMovimentoId);
    		aLoggerGetin.warn(lMessage);
    		
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno));    	
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdAjusteCelulose) { // -1 = Decréscimo  1 = acréscimo    		
    		Integer lTipo = aCoQueryObjectDynamic.getAsInteger(Getin.class.getSimpleName(), "tipo");
    		Integer lFardos = aCoQueryObjectDynamic.getAsInteger(Getin.class.getSimpleName(), "fardos");
    		String lNroGrupo = aCoQueryObjectDynamic.getAsString(Getin.class.getSimpleName(), "nroGrupo");
    		
    		aHashMap.clear();
    		aHashMap.put("nroGrupo", lNroGrupo);
    		List<Mercadoria> lMercadorias = aMercadoriaSpecification.findByFilter(aHashMap);
    		
    		if(lMercadorias.size() > 1) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Existe outras mercadorias que contem esse numero grupo. Escolha outro."));
    			return false;
    		}
    		
    		Integer lNewPbm = lMercadorias.get(0).getPbm().intValue() + lFardos * 2000 * lTipo;    		
    		Integer lNewFardos =  lMercadorias.get(0).getQtdEntrado() + lFardos * lTipo;
    		
    		if(lNewFardos < 1) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "A quantidade de fardos não pode ser menor que 1"));
    			return false;
    		}
    		    		
    		System.out.print("ID: " + lMercadorias.get(0).getId() + " PBM: " + lMercadorias.get(0).getPbm() + " FARDO: " + lMercadorias.get(0).getQtdEntrado());
    		System.out.println(" NOVO PBM: " + lNewPbm + "NOVO FARDO: " + lNewFardos);    		
    		
    		String retorno = aGetinSpecification.ajustarFardoCelulose(lMercadorias.get(0).getId(), lNewFardos, lNewPbm);
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno));    	
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdReabrirLiberacao) {    		
    		int retorno = aGetinSpecification.reabrirLiberacao(aCoQueryObjectDynamic);    	
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno + " registro(s) atualizado(s)."));
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdDesfazerLiberacao) {    		
    		String retorno = aGetinSpecification.desfazerLiberacaoNota(aCoQueryObjectDynamic);    	
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno));
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdAlterarClienteDoc) {    		
    		int retorno = aGetinSpecification.alterarClienteDocumental(aCoQueryObjectDynamic);
    		if(retorno == -1) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Parâmetros inválidos"));
    			return false;
    		}
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno + " registro(s) atualizado(s)."));
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdLiberarDocumental) {    		
    		int retorno = aGetinSpecification.liberarDocumental(aCoQueryObjectDynamic);
    		if(retorno == -1) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Parâmetros inválidos"));
    			return false;
    		}
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno + " registro(s) atualizado(s)."));
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdExcluirDocumental) {
			int retorno = aGetinSpecification.excluirDocumental(aCoQueryObjectDynamic);
			if(retorno == -1)
				this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Parâmetros inválidos"));
			else
				this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, "Procedimento executado com sucesso"));    	
		}

		if (aAcaoGetin == KDAcaoGetin.kdCancelarNotaCobranca) {    		
			if(aGetinSpecification.cancelarNotaCobranca(aCoQueryObjectDynamic) == -1)
				this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Parâmetros inválidos"));
			else
				this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, "Nota cancelada."));    		
		}
			    
    	if (aAcaoGetin == KDAcaoGetin.kdConsultarMotorista) {
    		String retorno = aGetinSpecification.consultarMotorista(aCoQueryObjectDynamic);
    		if(retorno == null)
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "CPF inválido."));    		
    		if(!withError())
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdWarning, retorno));    	
    	}
    	
    	if (aAcaoGetin == KDAcaoGetin.kdEfetuarConsulta) {
    		Object retorno = aGetinSpecification.testarQuery(aCoQueryObjectDynamic);
    		this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, retorno != null ? retorno.toString() : "vazio" ));    	
    	}
    	
        return !withError();
    }

    @Override
    protected boolean posConditional() {
    	aLoggerGetin.warn("Operação executada: " + aAcaoGetin.name() + " <=> " + aCoQueryObjectDynamic.toString());
        return !withError();
    }
    
    public boolean Do(CoQueryObjectDynamic coQueryObjectDynamic, KDAcaoGetin prAcao) {
    	aCoQueryObjectDynamic = coQueryObjectDynamic;
    	aAcaoGetin = prAcao;
        return action(aTransactionName);
    }
    
}
