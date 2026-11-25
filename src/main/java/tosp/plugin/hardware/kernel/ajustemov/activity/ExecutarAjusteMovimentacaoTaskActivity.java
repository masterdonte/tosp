package tosp.plugin.hardware.kernel.ajustemov.activity;

import java.util.Date;
import java.util.List;

import tosp.foundation.aut.generic.perfil.model.Perfil;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.segregated.coreverse.activity.ReverseExecuteTaskActivity;
import tosp.foundation.core.segregated.coreverse.model.CoReverse;
import tosp.foundation.core.segregated.coreverse.model.CoReverseDTO;
import tosp.foundation.core.segregated.coreverse.model.CoReverseSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao.KDEstado;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao.KDEstorno;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoDTO;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoResourceDTO;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoSpecification;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoriaSpecification;

public class ExecutarAjusteMovimentacaoTaskActivity extends CoTaskActivity {
	
	private ManutenirAjusteMovimentacaoTaskActivity aAjusteTaskActivity = null;
	private FluxoMercadoriaSpecification aFluxoMercSpecification = null;
	private AjusteMovimentacaoSpecification aAjusteSpecification = null;
	private ReverseExecuteTaskActivity aReverseExecuteTaskActivity = null;
	private CoReverseSpecification aCoReverseSpecification = null;
	private CoQueryObject aCoQueryObject;	
	private AjusteMovimentacao aAjuste;
	private KDAcao aAcao;
	
	public enum KDAcao {
		kdAprovar, kdExcluir
	}
	
	public ExecutarAjusteMovimentacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aCoReverseSpecification = new CoReverseSpecification(prCoContextExecution, prTransactionName);
		aAjusteSpecification = new AjusteMovimentacaoSpecification(prCoContextExecution, prTransactionName);
		aFluxoMercSpecification = new FluxoMercadoriaSpecification(prCoContextExecution, prTransactionName);
		aReverseExecuteTaskActivity = new ReverseExecuteTaskActivity(prCoContextExecution, prTransactionName);
		aAjusteTaskActivity = new ManutenirAjusteMovimentacaoTaskActivity(prCoContextExecution, prTransactionName);
	}
	
	@Override
	protected boolean prepareTask() {
		List<AjusteMovimentacaoDTO> lCoEntityDTO = aCoQueryObject.fromType(AjusteMovimentacaoDTO.class);
		if (lCoEntityDTO.isEmpty()) {
			error("errorDadosInvalidos");
			return false;
		}
		AjusteMovimentacaoDTO lAjusteDTO = lCoEntityDTO.get(0);
		aAjuste = aAjusteSpecification.findById(lAjusteDTO.getId());
		
		aAjuste.setAprovadorId(lAjusteDTO.getAprovadorId());
		aAjuste.setSenhaAprovador(lAjusteDTO.getSenhaAprovador());
		return !withError();
	}
	
	@Override
	protected boolean preConditional() {
		FluxoMercadoria lFluxoEnt = aFluxoMercSpecification.findById(aAjuste.getFluxoMercadoriaEntradaId());
		FluxoMercadoria lFluxoSai = aFluxoMercSpecification.findById(aAjuste.getFluxoMercadoriaSaidaId());

		if(lFluxoEnt.getQtd().longValue() != lFluxoSai.getQtd().longValue())
			error("errorQtdGranelInDiffQtdGranelOut");
		
		if (aAcao.equals(KDAcao.kdAprovar) && aAjuste.getQtdEntradaAnterior().longValue() != lFluxoEnt.getQtd().longValue())
			error("msgGenericDetail", "Essa entidade sofreu atualização. Feche a tela e refaça o processo.");
		
		if (isExcluirProcessado() && aAjuste.getQtdEntradaAjustada().longValue() != lFluxoEnt.getQtd().longValue())
			error("msgGenericDetail", "Existem ajustes mais recentes para este lançamento de FlowMeter. Exclua primeiro o último ajuste aprovado.");
		
		return !withError();
	}
	
	@Override
	protected boolean semantic() {
		if (aAcao.equals(KDAcao.kdAprovar)) {
			aAjuste.setEstado(KDEstado.kdProcessado);
			executarCoreverse(aAjuste.getCoReverseEntradaId(), aAjuste.getCoReverseSaidaId(), aAjuste.getTipoEstorno());
		}
		
		if (aAcao.equals(KDAcao.kdExcluir)) {
			aAjuste.setCancelado(new Date());//aAjuste.setCancelado(CoDateUtils.toDateTimeString2(new Date(), getLocale()));
			processarDelecao();
		}
		
		if(withError()) return false;
		
		aCoContextExecution.put(ConstantEmap.TASK_EXECUTAR_AJUSTEMOV, true);
		aAjusteTaskActivity.Do(aAjuste, KDPersistence.kdUpdate);
		aAjuste = aAjusteTaskActivity.getEntity();
		this.aCoMessageList.addAll(aAjusteTaskActivity.aCoMessageList);
		return !withError();
	}

	private void executarCoreverse(Long prCoreverseIdEnt, Long prCoreverseIdSai, KDEstorno prEstorno) {
		if(prEstorno.equals(KDEstorno.kdDecrescimo)) {
			Long temp = prCoreverseIdEnt;
			prCoreverseIdEnt = prCoreverseIdSai;
			prCoreverseIdSai = temp;
		}
		manutenirCoreverse(prCoreverseIdEnt);
		if(withError()) return; 
		manutenirCoreverse(prCoreverseIdSai);
	}
	
	private void manutenirCoreverse(Long prCoReverseId) {
		CoReverse lCoReverse = aCoReverseSpecification.findById(prCoReverseId);
		CoReverseDTO lcoCoReverseDTO = new CoReverseDTO(lCoReverse, getCoSession().getCulture());
		lcoCoReverseDTO.setApproverId(aAjuste.getAprovadorId());
		lcoCoReverseDTO.setApproverPassword(aAjuste.getSenhaAprovador());
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.add(lcoCoReverseDTO);
		aReverseExecuteTaskActivity.Do(lCoQueryObject);
		this.aCoMessageList.addAll(aReverseExecuteTaskActivity.aCoMessageList);
	}

	private void processarDelecao() {
		if (!aAjuste.isProposto() && (aAjuste.getCoreverseEntIdDel() == null || aAjuste.getCoreverseSaiIdDel() == null))
			error("msgGenericDetail", "Não é possível excluir este ajuste. Dados de exclusão não previamente computados.");
		
		if(withError()) return;
		
		AjusteMovimentacao lAjuste = aAjusteSpecification.getAjusteCorretoExclusao(aAjuste.getFluxoMercadoriaEntradaId());
		if(lAjuste != null && lAjuste.getId().longValue() != aAjuste.getId().longValue()) //lAjuste == null || TEm alguma coisa aqui que nao to prevendo...
			error("msgGenericDetail", "Exclua os registros mais recentes antes de remover este.<br/> Apenas o último ajuste do fluxo pode ser excluído.");

		if(withError() || aAjuste.isProposto()) return;//Não é preciso executar o coreverse se a exclusao é de ajuste proposto
		
		List<Perfil> lColPerfil = aAjusteSpecification.findPerfisByUserId(getCoSession().getCoUserId());
		
		Perfil lPerfil = lColPerfil.stream().filter(x -> x.getNome().equals(ConstantEmap.GRP_EXC_FLOWMETER)).findFirst().orElse(null);
		
		if(lPerfil == null) {
			error("msgGenericDetail", "Somente <b>gestores</b> da GELOG e GEOPE podem executar essa ação.");
			return;
		}
		
		KDEstorno lEstorno = aAjuste.getTipoEstorno().equals(KDEstorno.kdAcrescimo) ?  KDEstorno.kdDecrescimo : KDEstorno.kdAcrescimo;
		executarCoreverse(aAjuste.getCoreverseEntIdDel(), aAjuste.getCoreverseSaiIdDel(), lEstorno);
	}

	public void Do(CoQueryObject prCoQueryObject, KDAcao prAcao) {
		aAcao = prAcao;
		aCoQueryObject = prCoQueryObject;
		action(aTransactionName);
	}
	
	@Override
	public String getResult() {
		String lResult = super.getResult();
		if (!aCoMessageList.withError()) {
			AjusteMovimentacaoResourceDTO lCoResourceDTO = new AjusteMovimentacaoResourceDTO(new AjusteMovimentacaoDTO(), aCoContextExecution, aTransactionName);
			lResult = lCoResourceDTO.getDTO(aAjuste).toJSON();
		}
		return lResult;
	}
	
	private boolean isExcluirProcessado() {
		return aAcao.equals(KDAcao.kdExcluir) && aAjuste.getEstado().equals(KDEstado.kdProcessado);
	}
}
