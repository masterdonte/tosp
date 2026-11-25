package tosp.plugin.programacaonavio.kernel.planomanobra.activity;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.programacaonavio.kernel.lineup.activity.ExFuncoesLineUp;
import tosp.plugin.programacaonavio.kernel.lineup.activity.ManutenirLineUpTaskActivity;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp.KDTipo;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity.ManutenirPedidoAtracacaoTaskActivity;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.KDAcaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra.KDEstado;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra.KDTipoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraDTO;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraSpecification;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.RebocadorManobraSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.activity.RealocarFluxoGrupoTaskActivity;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.ExRealocarFluxoGrupoDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioSpecification;

public class TratarMarcacaoManobraTaskActivity extends CoTaskActivity {

	private RebocadorManobraSpecification aRebocadorManobraSpecification;
	private ManutenirLineUpTaskActivity aManutenirLineUpTaskActivity;
	private LineUpSpecification aLineUpSpecification;
	private PedidoAtracacaoSpecification aPedidoSpecification;
	private OperacaoModalSpecification aOperacaoModalSpecification;
	private OperacaoNavioSpecification aOperacaoNavioSpecification;
	private FluxoGrupoSpecification fluxoGrupoSpecification;
	private ManutenirMarcacaoManobraTaskActivity aManobraTaskActivity;
	private ManutenirPedidoAtracacaoTaskActivity aPedidoTaskActivity;
	private CoQueryObject aCoQueryObject;
	private MarcacaoManobraDTO aMarcacaoManobraDTO;
	private KDAcaoManobra aAcaoManobra;
	private PedidoAtracacao aPedidoAtracacao;
	private FluxoGrupo aFluxoGrupoDestino;
	private ExFuncoesLineUp aExFuncoesLineUp;
	private MarcacaoManobraSpecification aManobraSpecification;

	public TratarMarcacaoManobraTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aRebocadorManobraSpecification = new RebocadorManobraSpecification(prCoContextExecution, prTransactionName);
		aManobraTaskActivity = new ManutenirMarcacaoManobraTaskActivity(prCoContextExecution, prTransactionName);
		aPedidoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aPedidoTaskActivity = new ManutenirPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
		aLineUpSpecification = new LineUpSpecification(prCoContextExecution, prTransactionName);
		aManutenirLineUpTaskActivity = new ManutenirLineUpTaskActivity(prCoContextExecution, prTransactionName);
		aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
		aOperacaoNavioSpecification = new OperacaoNavioSpecification(prCoContextExecution, prTransactionName);
		fluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
		aExFuncoesLineUp = new ExFuncoesLineUp(prCoContextExecution, prTransactionName);
		aManobraSpecification = new MarcacaoManobraSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		List<MarcacaoManobraDTO> lCoMMDTO = aCoQueryObject.fromType(MarcacaoManobraDTO.class);
		if (lCoMMDTO.isEmpty()) {
			error("errorDadosInvalidos");
			return false;
		}
		aMarcacaoManobraDTO = lCoMMDTO.get(0);
		aPedidoAtracacao = aPedidoSpecification.findById(aMarcacaoManobraDTO.getPedidoAtracacaoId());
		aFluxoGrupoDestino = fluxoGrupoSpecification.findById(aMarcacaoManobraDTO.getFluxoGrupoDestinoId());		
		return !withError();
	}

	@Override
	protected boolean preConditional() {
		if (aAcaoManobra.isValidar()) {
			if (aMarcacaoManobraDTO.isValidado())
				error("errorMarcacaoJaValidada");

			if (!withError())
				aMarcacaoManobraDTO.setEstado(KDEstado.kdValidado);
		}

		if (aAcaoManobra.isAprovar()) {
			if (aMarcacaoManobraDTO.isAprovado())
				error("errorMarcacaoJaAprovada");	

			if (!withError())
				aMarcacaoManobraDTO.setEstado(KDEstado.kdAprovado);
		}

		if (aAcaoManobra.isReprovar()){
			if (aMarcacaoManobraDTO.isReprovado())
				error("errorMarcacaoJaReprovada");
			
			if (!withError())
				aMarcacaoManobraDTO.setEstado(KDEstado.kdReprovado);
		}

		if (aAcaoManobra.isCancelar()){
			if (!aMarcacaoManobraDTO.isAprovado())
				error("errorCancelarMarcacaoNaoAprovada");
			
			if (!withError())
				aMarcacaoManobraDTO.setEstado(KDEstado.kdCancelado);
		}

		if (aAcaoManobra.isABordo())			
			validarDadosABordo();

		if (aAcaoManobra.isEfetivar())
			validarDadosEfetivacao();

		if (aAcaoManobra.isDesDefinitivoFundeio() || aAcaoManobra.isDesFundeioDefinitivo())
			validarMudancaDesatracacao();		

		return !withError();
	}

	@Override
	protected boolean semantic() {
		aMarcacaoManobraDTO.setEstadoData(CoDateUtils.toDateTimeString(new Date(), getLocale()));
		if (!aManobraTaskActivity.Do(aMarcacaoManobraDTO, KDPersistence.kdUpdate, aAcaoManobra))
			this.aCoMessageList.addList(aManobraTaskActivity.aCoMessageList);

		return !withError();
	}

	@Override
	protected boolean posConditional() {
		if (aAcaoManobra.isABordo())
			atualizarLineUpABordo();

		if (aAcaoManobra.isEfetivar()) {
			atualizarDatasPedido();
			atualizaFluxoGrupoDestino();
		}
		//Se for manobras apos efetivacao, as datas serao atualizadas pelo manutenir de marcacao de manobra		
		return !withError();
	}
	
	private void validarMudancaDesatracacao() {
		if (!aMarcacaoManobraDTO.isEfetivado())
			error("erroManobraDeveEstaEfetivada");
		
		if (!withError() && !aMarcacaoManobraDTO.isDesatracacao())
			error("msgGenericDetail","Para realizar esta operação, a manobra deve ser de desatracação.");
		
		MarcacaoManobra lManobra = aManobraSpecification.findLastManobraByPedido(aMarcacaoManobraDTO.getPedidoAtracacaoId());
		
		if(!withError() && !aMarcacaoManobraDTO.getId().equals(lManobra.getId()))//Essas operacoes devem ser feitas apenas na ultima manobra
			error("msgGenericDetail","Esta operação deve ser realizada apenas na última manobra do pedido pedido de atracação.");	
		
		if (aAcaoManobra.isDesFundeioDefinitivo())
			aMarcacaoManobraDTO.setTipoManobra(KDTipoManobra.kdDesatracacao);			
		
		if (aAcaoManobra.isDesDefinitivoFundeio())
			aMarcacaoManobraDTO.setTipoManobra(KDTipoManobra.kdDesatracacaoFundeio);
		

		//Validacao nao mais necessaria uma vez que vou sempre verificar se eh a ultima manobra
		/*		 		
		 if (!withError() && marcacaoManobraSpecification.existeManobraAposDesatracaoFundeio(aMarcacaoManobraDTO.getId(), aMarcacaoManobraDTO.getPedidoAtracacaoId()))
			error("errorDesatracacaoDefinitivoExisteManobraApos");
		
		if (!aMarcacaoManobraDTO.getTipoManobra().equals(KDTipoManobra.kdDesatracacaoFundeio))
			error("errorTipoManobraDeveSerDesatracacaoFundeio");
		*/
	}

	private void atualizarDatasPedido() {
		boolean isAtracacao = KDTipoManobra.kdAtracacao.equals(aMarcacaoManobraDTO.getTipoManobra());
		boolean isAtracacaoFundeio = KDTipoManobra.kdAtracacaoFundeio.equals(aMarcacaoManobraDTO.getTipoManobra());
		boolean isDesatracacao = KDTipoManobra.kdDesatracacao.equals(aMarcacaoManobraDTO.getTipoManobra());
		boolean isDesatracacaoFundeio = KDTipoManobra.kdDesatracacaoFundeio.equals(aMarcacaoManobraDTO.getTipoManobra());
		
		Date lData = CoDateUtils.toDateTime(aMarcacaoManobraDTO.getEfetivacaoManobra(), getLocale());
		if (isAtracacao) {
			aPedidoAtracacao.setAtracacao(lData);
		} else if (isAtracacaoFundeio) {
			return;
		} else if (isDesatracacao) {
			aPedidoAtracacao.setSaida(lData);
			aPedidoAtracacao.setEstado(PedidoAtracacao.KDEstado.kdEncerrado);
		} else if (isDesatracacaoFundeio){ // essas linhas abaixo tbm foram implementadas quando houver desatracacao definitiva para desatracacao fundeio
			Double tempo = aExFuncoesLineUp.getSaldoOperacao(aPedidoAtracacao.getNavioMovimentoId(), aPedidoAtracacao.getId(), aPedidoAtracacao.getCategoria().ordinal());
			aPedidoAtracacao.setTempo(tempo);
		} else {			
			return;
		}
		aCoContextExecution.put(ConstantEmap.TASK_TRATAR_MANOBRA, true);
		if (!aPedidoTaskActivity.Do(aPedidoAtracacao, KDPersistence.kdUpdate))
			this.aCoMessageList.addList(aPedidoTaskActivity.aCoMessageList);

	}

	private void atualizaFluxoGrupoDestino() {
		if (!withError() && aMarcacaoManobraDTO.getTipoManobra().equals(KDTipoManobra.kdPermutacao)) {

			if (!atualizarJanelaOperacao(aFluxoGrupoDestino.getId()))
				this.aCoMessageList.add(aCoLocalization.getMessage("errorShiftFluxoDestino", KDType.kdError));

			if (!withError()) {
				// Atualizando o fluxo grupo no pedido de atracação para o tipo de manobra shift
				aPedidoAtracacao.setFluxoGrupoId(aFluxoGrupoDestino.getId());
				if (!aPedidoTaskActivity.Do(aPedidoAtracacao, KDPersistence.kdUpdate)) {
					this.aCoMessageList.addList(aPedidoTaskActivity.aCoMessageList);
				}
			}
		}
	}
	
	private void atualizarLineUpABordo() {
		LineUp lLineUp = aLineUpSpecification.findByUltimo(aPedidoAtracacao.getId());
		if (lLineUp != null) {
			if (aMarcacaoManobraDTO.isAtracacao()) {
				lLineUp.setABordoPOB(CoDateUtils.toDateTime(aMarcacaoManobraDTO.getAbordoPOB(), getLocale()));
			} else if (aMarcacaoManobraDTO.getTipoManobra().equals(KDTipoManobra.kdDesatracacaoFundeio)) {
				lLineUp.setManual(null);
				lLineUp.setMAtracacao(null);
				lLineUp.setMSaida(null);
				lLineUp.setFluxoGrupoIdMan(null);
				lLineUp.setABordoPOB(null);
				lLineUp.setTipo(KDTipo.kdAutomatico);
			}

			if (!aManutenirLineUpTaskActivity.Do(lLineUp, KDPersistence.kdUpdate)) {
				this.aCoMessageList.addList(aManutenirLineUpTaskActivity.aCoMessageList);
			}
		}
	}

	private void validarDadosEfetivacao() {
		List<RebocadorManobra> lColTugs = aRebocadorManobraSpecification.findByField("marcacaoManobraId", aMarcacaoManobraDTO.getId());
		if (lColTugs.isEmpty())
			error("errorMarcacaoSemRebocador");

		if (StringUtils.isBlank(aMarcacaoManobraDTO.getAbordoPOB()))
			error("errorABordoVazio");

		if (aMarcacaoManobraDTO.checarCamposObrigatorios() == false)
			error("ErrorCamposObrigatoriosNaoPreenchidos");

		if (aMarcacaoManobraDTO.getCaladoEntrada() == null && aMarcacaoManobraDTO.isShift())// caso o tipo de manobra // seja shift
			error("errorCaladoEntradaVazio");

		if (aMarcacaoManobraDTO.getCaladoSaida() == null && aMarcacaoManobraDTO.isShift()) // caso o tipo de manobra seja shift
			error("errorCaladoSaidaVazio");
		
		if(aMarcacaoManobraDTO.isDesatracacao() && aMarcacaoManobraDTO.getMotivoDesatracacao() == null)
			error("msgGenericDetail","Informar o motivo da desatracação");
		
		if (!withError())
			aMarcacaoManobraDTO.setEstado(KDEstado.kdEfetivado);
	}

	private void validarDadosABordo() {
		Date previsaoPOB = CoDateUtils.toDateTime(aMarcacaoManobraDTO.getPrevisaoPOB(), getLocale());
		Date aBordoPOB = CoDateUtils.toDateTime(aMarcacaoManobraDTO.getAbordoPOB(), getLocale());

		if (aBordoPOB == null)
			error("errorABordoVazio");			

		if (!withError() && previsaoPOB == null)
			error("errorPrevisaoPOBVazio");			

		if (!withError() && CoDateUtils.diff(aPedidoAtracacao.getEta(), previsaoPOB) <= 0)
			error("errorPrevisaoPOBMenorQueETA");			

		if (!withError() && CoDateUtils.diff(aPedidoAtracacao.getNor(), aBordoPOB) < 0)
			error("errorPOBMenorQueNOR");

		if (!withError())
			aMarcacaoManobraDTO.setEstado(KDEstado.kdABordo);
	}

	public boolean Do(CoQueryObject prCoQueryObject, KDAcaoManobra prAcao) {
		aKDPersistence = KDPersistence.kdUpdate;
		aCoQueryObject = prCoQueryObject;
		aAcaoManobra = prAcao;
		return action(aTransactionName);
	}

	public String getResult() {
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError() && aManobraTaskActivity != null) {
			lResult = aManobraTaskActivity.getResult();
		}
		return lResult;
	}

	private boolean atualizarJanelaOperacao(Long fluxoGrupoId) {
		if (aPedidoAtracacao != null && aPedidoAtracacao.getNavioMovimentoId() != null && aPedidoAtracacao.getAtracacao() != null) {
			aHashMap.clear();
			aHashMap.put("transporteMovimentoId", aPedidoAtracacao.getNavioMovimentoId());

			List<OperacaoModal> lcoOperacaoModal = aOperacaoModalSpecification.findByFilter(aHashMap);

			if (lcoOperacaoModal.isEmpty()) {
				error("kdOperacaoModalNaoEncontradaNoTOS");
			} else {
				OperacaoModal lOperacaoModal = lcoOperacaoModal.get(0);
				if (lOperacaoModal.getFluxoGrupoId() != fluxoGrupoId) {

					aHashMap.clear();
					aHashMap.put("operacaoModalId", lOperacaoModal.getId());
					aHashMap.put("fluxoGrupoId", fluxoGrupoId);

					CoQueryObjectDynamic lCQOD = new CoQueryObjectDynamic();
					lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "operacaoModalId", lOperacaoModal.getId());
					lCQOD.addFilterField(OperacaoModal.class.getSimpleName(), "fluxoGrupoId", fluxoGrupoId);

					List<ExRealocarFluxoGrupoDTO> lcolRealocarFluxoGrupo = aOperacaoModalSpecification.findByRealocarFluxoGrupo(lCQOD);
					CoQueryObject aCOQO = new CoQueryObject();

					OperacaoNavio lOperacaoNavio = aOperacaoNavioSpecification.findById(lOperacaoModal.getId());
					if (lOperacaoNavio == null) {
						error("kdOperacaoNavioNaoEncontrado");
					} else {
						OperacaoNavioDTO lOperacaoNavioDTO = new OperacaoNavioDTO(lOperacaoNavio, "pt-BR");
						lOperacaoNavioDTO.setFluxoGrupoId(fluxoGrupoId);
						aCOQO.add(lOperacaoNavioDTO);
						aCOQO.addAll(lcolRealocarFluxoGrupo);

						RealocarFluxoGrupoTaskActivity aRealocarFluxoGrupoTaskActivity = new RealocarFluxoGrupoTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_DEFAULT);

						if (!aRealocarFluxoGrupoTaskActivity.Do(aCOQO)) {
							this.aCoMessageList.addList(aRealocarFluxoGrupoTaskActivity.aCoMessageList);
						}
					}
				}
			}
		}
		return !withError();
	}
}
