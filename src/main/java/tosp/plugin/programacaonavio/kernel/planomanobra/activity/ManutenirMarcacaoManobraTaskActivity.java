package tosp.plugin.programacaonavio.kernel.planomanobra.activity;

import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.lineup.activity.ExFuncoesLineUp;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.KDAcaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra.KDEstado;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraDTO;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.activity.ManutenirOperacaoNavioTaskActivity;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.activity.TratarOperacaoNavioTaskActivity;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioSpecification;

@SuppressWarnings({ "rawtypes" })
public class ManutenirMarcacaoManobraTaskActivity extends
CoMaintainTaskActivity<MarcacaoManobra, MarcacaoManobraDTO, MarcacaoManobraSpecification, CoResource, MarcacaoManobraResourceDTO> {

	private ManutenirOperacaoNavioTaskActivity aManutenirOperacaoNavioTaskActivity = null;
	private TratarOperacaoNavioTaskActivity aTratarOperacaoNavioTaskActivity = null;
	private OperacaoNavioSpecification aOperacaoNavioSpecification = null;
	private PedidoAtracacaoSpecification aPedidoSpecification = null;
	private ManutenirOperacaoNavioTaskActivity aOperacaoNavioTaskActivity = null;
	private MarcacaoManobra aMarcaoManobraOld = null;
	private PedidoAtracacao aPedidoAtracacao = null;
	private KDAcaoManobra aAcaoManobra;
	private boolean aIsPrimeiraManobra;

	public ManutenirMarcacaoManobraTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, MarcacaoManobra.class, MarcacaoManobraDTO.class, MarcacaoManobraSpecification.class,	CoResource.class, MarcacaoManobraResourceDTO.class);
		aManutenirOperacaoNavioTaskActivity = new ManutenirOperacaoNavioTaskActivity(aCoContextExecution, aTransactionName);
		aTratarOperacaoNavioTaskActivity = new TratarOperacaoNavioTaskActivity(aCoContextExecution, aTransactionName);
		aOperacaoNavioSpecification = new OperacaoNavioSpecification(prCoContextExecution, prTransactionName);
		aPedidoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aOperacaoNavioTaskActivity = new  ManutenirOperacaoNavioTaskActivity(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if (isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)) {
			aPedidoAtracacao = aPedidoSpecification.findById(aEntity.getPedidoAtracacaoId());
			if (KDPersistence.kdInsert.equals(aKDPersistence))
				aEntity.setEstado(KDEstado.kdProposto);
			if (KDPersistence.kdUpdate.equals(aKDPersistence))
				aMarcaoManobraOld = aSpecification.findById(aEntity.getId());
		}
		return !withError();
	}

	@Override
	protected boolean preConditional() {
		if (isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)){
			aIsPrimeiraManobra = checkPrimeiraManobra();
			if (isPersistence(KDPersistence.kdInsert))
				tratarPreCondicoesInsert();

			if (isPersistence(KDPersistence.kdUpdate))
				tratarPreCondicoesUpdate();
			//Se ja houve uma atracacao e a manobra atual é de atracacao, obrigatoriamente ela deve ser atracacaofundeio
			if(aEntity.isAtracacao() && aIsPrimeiraManobra == false && aEntity.isManobraFundeio() == false && !aEntity.isEfetivado())
				error("msgGenericDetail", "Toda segunda atracação deve ser do tipo ATRACAÇÃO-FUNDEIO.");
		}
		return super.preConditional();
	}

	private void tratarPreCondicoesInsert() {
		if (aPedidoAtracacao.getNor() == null)
			error("errorPedidoSemNor");

		if (CoDateUtils.diff(aPedidoAtracacao.getEta(), aEntity.getPrevisaoPOB()) <= 0) 
			error("errorPrevisaoPOBMenorQueETA");

		if (aPedidoAtracacao.getEscala() == null)
			error("errorPedidoEscalaNaoDefinido");

		if (aPedidoAtracacao.getDuv() == null)
			error("errorPedidoDuvNaoDefinido");

		if (aEntity.getEmpresaAmarracaoId() == null)
			error("empresaAmarracaoId.notnull");

		if (!withError()){
			MarcacaoManobra lManobra = aSpecification.findLastManobraByPedido(aEntity.getPedidoAtracacaoId());
			if (lManobra == null && (!aEntity.isAtracacao() || aEntity.isManobraFundeio()))
				error("errorMarcacaoPrimeiraManobra");

			if (lManobra != null && lManobra.getEfetivacaoManobra() == null) // nao é permitido uma nova manobra se a ultima nao estiver efetivada
				error("errorMarcacaoSemHorarioEfetivo");

			if (lManobra != null && lManobra.isAtracacao() && aEntity.isAtracacao()) // se tentar uma atracacao quando a ultima for atracacao
				error("errorMarcacaoNaoPermitida");

			if (lManobra != null && lManobra.isShift() && aEntity.isAtracacao()) // se tentar uma atracacao se a ultima for shift
				error("errorMarcacaoNaoPermitida");

			if (lManobra != null && lManobra.isDesatracacao() && !aEntity.isAtracacao()) // Se a ultima foi desatracacao, so é permitido atracacao
				error("errorMarcacaoNaoPermitida");
		}

		validarCalado();
	}

	private void tratarPreCondicoesUpdate(){
		if (aEntity.isEfetivado()) {
			if (aEntity.getEfetivacaoManobra() == null)
				error("msgGenericDetail", "Data de efetivação inválida.");
			if (!withError() && aEntity.getEfetivacaoManobra().after(new Date()))
				error("erroDataEfetivacaoMaiorQueDataAtual");			
		}
		
		if (aEntity.isABordo()) {
			if (aEntity.getAbordoPOB() == null)
				error("msgGenericDetail", "Data de prático a bordo inválida.");
			if (!withError() && aEntity.getAbordoPOB().after(new Date()))
				error("erroDataABordoPOBMaiorQueDataAtual");
			if (!withError()) {
				OperacaoNavio lOperacaoNavio = getOperacaoNavio();
				if(lOperacaoNavio != null) aEntity.setOperacaoNavioId(lOperacaoNavio.getId());
			}
		}
		
		if (!withError() && aEntity.isMudancaManobra(aMarcaoManobraOld) && aEntity.isStateBeforePOB()) {
			if (aMarcaoManobraOld.isAtracacao()) {
				if(!aEntity.isAtracacao())
					error("errorMarcacaoNaoPermitida");
				
				if(!withError() && aEntity.isManobraFundeio() && aIsPrimeiraManobra)//sendo atracacao e se for atualizacao primeira manobra ela deve ser ATRACACAO
					error("errorMarcacaoNaoPermitida");
			}
			
			if (aMarcaoManobraOld.isDesatracacao() && !aEntity.isDesatracacao())
				error("errorMarcacaoNaoPermitida");
			
			if (aMarcaoManobraOld.isShift() && !aEntity.isDesatracacao())
				error("errorMarcacaoNaoPermitida");
		}
		
		if (!withError() && aEntity.isCancelado()) {
			if(aEntity.getTipoCancelamento() == null)
				error("msgGenericDetail","Tipo cancelamento não pode ser vazio.");
			
			if(aEntity.getMotivo() == null || aEntity.getMotivo().length() < 10)
				error("msgGenericDetail","O Motivo deve ter pelo menos 10 caracteres");
		}
		
		if (!withError() && !aEntity.isMudancaEstado(aMarcaoManobraOld) && aEntity.isStateBeforePOB()) 
			aEntity.setEstado(KDEstado.kdProposto);// Se nao foi mudanca de estado e se o estado permitir, voltar pra proposto
		
		validarCalado();
	}

	private void validarCalado() {
		if ((aEntity.isAtracacao() || aEntity.isShift()) && aEntity.getCaladoEntrada() == null)
			error("errorCaladoEntradaVazio");

		if ((aEntity.isDesatracacao() || aEntity.isShift()) && aEntity.getCaladoSaida() == null)
			error("errorCaladoSaidaVazio");
	}

	@Override
	protected boolean posConditional() {		
		if (isPersistence(KDPersistence.kdUpdate))
			tratarOperacoesPosUpdate();
		
		return !withError();
	}

	private void tratarOperacoesPosUpdate() {
		if (/*!aMarcaoManobraOld.isABordo() &&*/ aEntity.isABordo() && aEntity.isAtracacao())
			notificarPOBPrevistoTOS();

		if (!withError() && aEntity.isAtracaoOuDesatracao())
			validarOperacaoNavio(aEntity.getEstado());
	}
	
	private void notificarPOBPrevistoTOS() {
		OperacaoNavio lOperacaoNavio = getOperacaoNavio();
		if (lOperacaoNavio == null){
			error("errorOperacaoNavioNaoEncontrada");
			return;
		}
		lOperacaoNavio.setPrevisaoPraticoaBordo(aEntity.getPrevisaoPOB());
		aManutenirOperacaoNavioTaskActivity.Do(lOperacaoNavio, KDPersistence.kdUpdate);
		this.aCoMessageList.addList(aManutenirOperacaoNavioTaskActivity.aCoMessageList);
		tratarOperacaoNavio(lOperacaoNavio.getId(), aEntity.getAbordoPOB(), "kdPraticoaBordo");
		/** Incluindo o berço no pedido ao colocar ao colocar o prático a bordo */
		aSpecification.atualizarBercoPedidoAtracacao(aEntity.getPedidoAtracacaoId(), lOperacaoNavio.getFluxoGrupoId());
	}

	private void validarOperacaoNavio(KDEstado prEstado) {
		if(!aEntity.isEfetivado()) return;
		
		OperacaoNavio lOperacaoNavio = getOperacaoNavio();
		
		if (lOperacaoNavio == null) {
			error("errorOperacaoNavioNaoEncontrada");
			return;
		}
		
		if(aEntity.isMudancaEstado(aMarcaoManobraOld)){ // fluxo normal
			String lEvento = aEntity.isAtracacao() ? "kdAtracacao": "kdDesatracacao";
			Date lOcorrencia = aEntity.getEfetivacaoManobra();
			
			if (aEntity.isAtracacao()) {
				lOperacaoNavio.setCaladoIn(aEntity.getCaladoEntrada());
				lOperacaoNavio.setPosicaoAtracacao(aEntity.getBordo());
				lOperacaoNavio.setJanelaIn(CoDateUtils.addMinutes(aEntity.getEfetivacaoManobra(), +1));
			}

			if (aEntity.isDesatracacao()) {
				lOperacaoNavio.setJanelaOut(CoDateUtils.addMinutes(aEntity.getEfetivacaoManobra(), -1));
				lOperacaoNavio.setCaladoOut(aEntity.getCaladoSaida());
			}

			atualizarJanelaOperacaoNavio(lOperacaoNavio);
			tratarOperacaoNavio(lOperacaoNavio.getId(), lOcorrencia, lEvento);

			if (!withError() && aEntity.isDesatracacaoFundeio())
				gerarNovaOperacaoNavio();
			
			if (!withError() && aEntity.isDesatracacaoDefinitiva()){
				lOcorrencia = CoDateUtils.addMinutes(lOcorrencia, +1); // adiciona 1 minuto para saida apos a desatracação pq o sistema exige que seja apos
				tratarOperacaoNavio(lOperacaoNavio.getId(), lOcorrencia, "kdSaida");
			}
			
			return;// se houve mudanca de estado, terminar a funcao aqui
		}
		// a partir daqui, vai rodar somente se nao houver mudanca de estado
		// pode ser atualizacao dos campos para quem tem permissao ou mudanca de manobra de desatracacao
		
		if(aAcaoManobra != null && aAcaoManobra.isDesFundeioDefinitivo()){
			if (lOperacaoNavio.getInicio() == null) { // As vezes deletam a operacao manualmente. Melhor testar entao.
				aOperacaoNavioTaskActivity.Do(lOperacaoNavio, KDPersistence.kdDelete);
				this.aCoMessageList.addList(aOperacaoNavioTaskActivity.aCoMessageList);				
			}
		}
		
		tratarDatasAposEfetivacao();
		//Se for de definitivo pra fundeio, melhor atualizar as datas para evitar erro no manutenir de operacaonavio
		if(aAcaoManobra != null && aAcaoManobra.isDesDefinitivoFundeio()){
			gerarNovaOperacaoNavio();
		}
		
	}
	

	private void atualizarJanelaOperacaoNavio(OperacaoNavio prOperacaoNavio) {
		ManutenirOperacaoNavioTaskActivity lTask = new ManutenirOperacaoNavioTaskActivity(aCoContextExecution, aTransactionName);
		if (!lTask.Do(prOperacaoNavio, KDPersistence.kdUpdate)) {
			this.aCoMessageList.addList(lTask.aCoMessageList);
		}
	}

	private void tratarOperacaoNavio(Long prNavioId, Date prOcorrencia, String prEvento) {
		CoQueryObjectDynamic prCQOD = new CoQueryObjectDynamic();
		String lOcorrencia = CoDateUtils.toDateTimeString(prOcorrencia, getLocale());

		prCQOD.addFilterField(OperacaoNavio.class.getSimpleName(), "id", prNavioId);
		prCQOD.addFilterField(OperacaoNavio.class.getSimpleName(), "ocorrencia", lOcorrencia);
		prCQOD.addFilterField(OperacaoNavio.class.getSimpleName(), "eventomodal", prEvento);

		//Não tratar a operação navio nessas condicoes,uma vez que Athenas adicionou um novo estado depois que a logica estava implementada.
		String lEstado = getOperacaoNavio().getEstado().name();
		if(lEstado.equals("kdEncerrado") && prEvento.equals("kdDesatracacao")) return;

		if (!aTratarOperacaoNavioTaskActivity.Do(prCQOD)) {
			this.aCoMessageList.addList(aTratarOperacaoNavioTaskActivity.aCoMessageList);
		}
	}

	private OperacaoNavio getOperacaoNavio() {       
		return aOperacaoNavioSpecification.findByViagem(aPedidoAtracacao.getNavioMovimentoId());
	}

	private void gerarNovaOperacaoNavio() {
		OperacaoNavioDTO lOperacaoNavioDTO = new OperacaoNavioDTO();
		lOperacaoNavioDTO.setTransporteMovimentoId(aPedidoAtracacao.getNavioMovimentoId());
		lOperacaoNavioDTO.setFluxoGrupoId(aPedidoAtracacao.getFluxoGrupoId());
		lOperacaoNavioDTO.setModal(KDModal.kdPortuario);
		lOperacaoNavioDTO.setPosicaoAtracacao(aEntity.getBordo());
		lOperacaoNavioDTO.setEstado(OperacaoModal.KDEstado.kdPrevisto);
		lOperacaoNavioDTO.setFinalidade(aPedidoAtracacao.getObjetivoAtracacao());
		Date janelaIn = CoDateUtils.addMinutes(aPedidoAtracacao.getChegadaBarra(), +1);
		lOperacaoNavioDTO.setJanelaIn(CoDateUtils.toDateTimeString(janelaIn, getLocale()));
		aOperacaoNavioTaskActivity.Do(lOperacaoNavioDTO, KDPersistence.kdInsert);
		this.aCoMessageList.addList(aOperacaoNavioTaskActivity.aCoMessageList);
	}
	
	private void tratarDatasAposEfetivacao(){
		if(aEntity.getOperacaoNavioId() == null) {			
			error("msgGenericDetail", "Operação modal não foi previamente informada.");
		}
		
		if(!withError() && aEntity.isAtracacao()) {
			aSpecification.atualizarDatasAtracacao(aEntity);
		}
		
		if(!withError() && aEntity.isDesatracacao()){
			Double lTempo = calcularTempoLineUp();
			aSpecification.atualizarDatasDesatracacao(aEntity, aPedidoAtracacao.getNavioMovimentoId(), lTempo);
		}
	}
	
	private Double calcularTempoLineUp() {
		if(aEntity.isDesatracacaoDefinitiva()) return aPedidoAtracacao.getTempo();
		ExFuncoesLineUp lFuncoes = new ExFuncoesLineUp(aCoContextExecution, aTransactionName);
		return lFuncoes.getSaldoOperacao(aPedidoAtracacao.getNavioMovimentoId(), aPedidoAtracacao.getId(), aPedidoAtracacao.getCategoria().ordinal() );
	}
	
	private boolean checkPrimeiraManobra() {
		aHashMap.clear();
		aHashMap.put("pedidoAtracacaoId", aEntity.getPedidoAtracacaoId());
		aHashMap.put("estadoDiferenteDe", MarcacaoManobra.KDEstado.kdCancelado.ordinal());
		aHashMap.put("manobraAtualId", aEntity.getId() != null ? aEntity.getId() : 0L);
		List<MarcacaoManobra> lCol = aSpecification.findByFilter(aHashMap);
		return lCol.size() <= 1;
	}

	public boolean Do(CoEntityDTO prCoEntityDTO, KDPersistence prKDPersistence, KDAcaoManobra prAcaoManobra) {
		aAcaoManobra = prAcaoManobra;
		return super.Do(prCoEntityDTO, prKDPersistence);
	}
}
