package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.NumberFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.joda.time.LocalDateTime;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDCategoria;
import tosp.plugin.comun.segregated.asm.activity.EnviarEmailTaskActivity;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.HistoricoPedidoAtracacao.KDField;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacao;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.activity.ManutenirNavioMovimentoTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento.KDDirecao;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoDTO;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte.KDClasse;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.activity.ManutenirOperacaoNavioTaskActivity;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.activity.TratarOperacaoNavioTaskActivity;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavio.KDBordo;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaonavio.model.OperacaoNavioSpecification;

@SuppressWarnings("rawtypes")
public class ManutenirPedidoAtracacaoTaskActivity extends
CoMaintainTaskActivity<PedidoAtracacao, PedidoAtracacaoDTO, PedidoAtracacaoSpecification, CoResource, PedidoAtracacaoResourceDTO> {

	private NavioSpecification aNavioSpecification = null;
	private OperacaoNavioSpecification aOperacaoNavioSpecification = null;

	private ManutenirNavioMovimentoTaskActivity aViagemTask = null;
	private ManutenirOperacaoNavioTaskActivity aOperacaoNavioTaskActivity = null;
	private NavioMovimentoSpecification aViagemSpecification = null;
	private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
	private UsuarioSpecification aUsuarioSpecification = null;
	private CoSettingSpecification aCoSettingSpecification = null;
	private FluxoGrupoSpecification aFluxoGrupoSpecification = null;
	private ItemPedidoAtracacaoSpecification aItemPedidoAtracacaoSpecification = null;

	private PedidoAtracacao aPedidoOld = null;

	public ManutenirPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, PedidoAtracacao.class, PedidoAtracacaoDTO.class, PedidoAtracacaoSpecification.class,
				CoResource.class, PedidoAtracacaoResourceDTO.class);
		aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
		aOperacaoNavioSpecification = new OperacaoNavioSpecification(prCoContextExecution, prTransactionName);
		aViagemTask = new ManutenirNavioMovimentoTaskActivity(prCoContextExecution, prTransactionName);
		aViagemSpecification = new NavioMovimentoSpecification(prCoContextExecution, prTransactionName);
		aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
		aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
		aCoSettingSpecification = new CoSettingSpecification(prCoContextExecution, prTransactionName);
		aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
		aItemPedidoAtracacaoSpecification = new ItemPedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aOperacaoNavioTaskActivity = new ManutenirOperacaoNavioTaskActivity(prCoContextExecution, prTransactionName);	
	}
	// region prepareTask

	@Override
	protected boolean prepareTask() {

		  
		if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
			aPedidoOld = aSpecification.findById(aEntity.getId());
			// ao atualizar Nor, deve preencher o ETA com NOR Informado
			//if (aEntity.getNor() != null) {
			//	aEntity.setEta(aEntity.getNor());
			//}
			Boolean isAtualizarTempoOperacao = (Boolean) aCoContextExecution.get(ConstantEmap.TASK_ATUALIZAR_TEMPOOPERACAO);
			if ((isAtualizarTempoOperacao == null || !isAtualizarTempoOperacao) && aEntity != null && aEntity.getTempo() == null) {
				aEntity.setTempo(aPedidoOld.getTempo());
			}
			verificaEstadoDoPedido();
		}

		if (KDPersistence.kdDelete.equals(aKDPersistence)) {
			aCoMessageList.add(aCoLocalization.getMessage("erroNaoDeletarAtracacao", KDType.kdError));
		}

		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			aEntity.setEstado(KDEstado.kdProposto);
			aEntity.setSituacao(KDSituacao.kdEsperado);
			aEntity.setPortoIdDes(ConstantEmap.BRIQI_ID);
			// aEntity.setTempo(aCsLineUpDeltaNaFila); - nao necessario ter um delta caso nao tenha item
		}
		return super.prepareTask();
	}

	private void verificaEstadoDoPedido() {
		boolean isValidState = aEntity.isValidState(aPedidoOld, KDPersistence.kdState);
		if (!isValidState) {
			aCoMessageList.add(aCoLocalization.getMessage("erroAtracacaoEstadoImutavel", KDType.kdError));
		}
		if (!withError() && !canSkipValidationState()) {
			boolean isCancelado = aPedidoOld.getEstado() == KDEstado.kdCancelado;
			boolean isEncerrado = aPedidoOld.getEstado() == KDEstado.kdEncerrado;

			if (isCancelado || isEncerrado) {
				aCoMessageList.add(aCoLocalization.getMessage("erroAtracacaoEstadoImutavel", KDType.kdError));
			}
		}
	}

	private boolean canSkipValidationState() {
		Boolean executarCancel = (Boolean) aCoContextExecution.get(ConstantEmap.TASK_CANCELAR_PEDIDO);
		Boolean executarManobra = (Boolean) aCoContextExecution.get(ConstantEmap.TASK_TRATAR_MANOBRA);
		boolean isCancel = executarCancel != null && executarCancel.booleanValue() == true;
		boolean isManobra = executarManobra != null && executarManobra.booleanValue() == true;
		return isCancel || isManobra;
	}

	// endregion

	// region preConditional

	@Override
	protected boolean preConditional() {
		if(!super.preConditional()) return false;
		if ((KDPersistence.kdInsert.equals(aKDPersistence) || KDPersistence.kdUpdate.equals(aKDPersistence))) {
			validaEmbarcacao();
			validacaoPrimeiraAtracacao();
		}
		return !withError();
	}

	private void validacaoPrimeiraAtracacao(){
		if(aEntity.getNavioMovimentoId() == null) return;
		boolean lExists = aSpecification.existeAlgumaAtracacao(aEntity.getNavioMovimentoId());
		if(!lExists) return;
		Class<?>[] parameterType = null;
		try {
			for(String field : aEntity.getFieldsPrimeiraAtracacao()) {
				String lMethodName = "get" + field.substring(0, 1).toUpperCase() + field.substring(1);
				Method lMethod = PedidoAtracacao.class.getMethod(lMethodName, parameterType);
				Object lResult1 = lMethod.invoke(aEntity);
				Object lResult2 = lMethod.invoke(aPedidoOld);
				boolean lFlag1 =  lResult1 == null && lResult2 == null;
				boolean lFlag2 =  lResult1 != null && lResult2 != null && lResult1.equals(lResult2);				
				if(!(lFlag1 || lFlag2)) {
					error("msgGenericDetail", "Não é possivel modificar alguns campos depois que a primeira atracação foi realizada.");
					return;
				}
			}
		} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException |NoSuchMethodException | SecurityException e) {
			error("msgGenericDetail", "Ocorreu um erro ao validar os campos relativos a primeira atracacao.");
			e.printStackTrace();
		}
	}

	private void validaEmbarcacao() {
		if(aEntity.getPortoIdPro().equals(ConstantEmap.BRIQI_ID) || aEntity.getPortoIdOri().equals(ConstantEmap.BRIQI_ID)) {
			error("msgGenericDetail", "Porto Origem e/ou Próximo nao podem ser ITAQUI.");
		}
		
		Navio lNavio = aNavioSpecification.findById(aEntity.getNavioId());

		if (lNavio.getVpLargura() == null || lNavio.getVpArqueacaoBruta() == null || lNavio.getVpArqueacaoLiquida() == null
				|| lNavio.getVpAnoConstrucao() == null || lNavio.getVpComprimento() == null || lNavio.getVpPorte() == null) {
			aCoMessageList.add(aCoLocalization.getMessage("errorDadosNavioIncompleto", KDType.kdError));
		}

		boolean etaInvalido = aEntity.getEta() != null && aEntity.getEta().before(DateUtils.addDays(new Date(), -100));
		boolean norInvalido = aEntity.getNor() != null && (aEntity.getNor().before(DateUtils.addDays(new Date(), -100))
								|| aEntity.getNor().after(new Date()));
		boolean hasPedidoOld = aPedidoOld != null;

		if ((hasPedidoOld && etaInvalido && aPedidoOld.getEta() != null && aPedidoOld.getEta().compareTo(aEntity.getEta()) != 0) || (!hasPedidoOld && etaInvalido)) {
			aCoMessageList.add(aCoLocalization.getMessage("errorDadosETADataPassada", KDType.kdError));
		}

		if (hasPedidoOld && norInvalido && aPedidoOld.getNor() != null && aPedidoOld.getNor().compareTo(aEntity.getNor()) != 0) {
			aCoMessageList.add(aCoLocalization.getMessage("errorDadosNORDataPassada", KDType.kdError));
		}

		if (KDClasse.kdCarga.equals(lNavio.getClasse())) {
			if (aEntity.getModalidade() == null || aEntity.getObjetivoAtracacao() == null) {
				aCoMessageList.add(aCoLocalization.getMessage("errorModalidadeObjAtracObrigatorios", KDType.kdError));
			}
		} else {
			if (aEntity.getModalidade() != null || aEntity.getObjetivoAtracacao() != null) {
				aCoMessageList.add(aCoLocalization.getMessage("errorModalidadeEObjetivoNaoNulos", KDType.kdError));
			}
		}

		Boolean isFromLineUp = (Boolean) aCoContextExecution.get(ConstantEmap.TASK_MANUTENIR_LINEUP);

		if (isFromLineUp == null || !isFromLineUp) {
	
			if (KDCategoria.kdImportacao.equals(aEntity.getCategoria())) {
				if (StringUtils.isEmpty(aEntity.getNroImportacao())) {
					aCoMessageList.add(aCoLocalization.getMessage("errorNroImpVazio", KDType.kdError));
				}

				if (aEntity.getObjetivoAtracacao().equals(KDFinalidade.kdMovimentacaoCarga)
						&& !(aEntity.getCaladoIn().compareTo(aEntity.getCaladoOut()) > 0)) {
					aCoMessageList.add(aCoLocalization.getMessage("errorCaladoInMenorCaladoOutImpMov", KDType.kdError));
				} 
			} else if (KDCategoria.kdExportacao.equals(aEntity.getCategoria())) {
				if (StringUtils.isEmpty(aEntity.getNroExportacao())) {
					aCoMessageList.add(aCoLocalization.getMessage("errorNroExpVazio", KDType.kdError));
				}
				
				if (aEntity.getObjetivoAtracacao() != null) {
					boolean isMovimentacao   = aEntity.getObjetivoAtracacao().equals(KDFinalidade.kdMovimentacaoCarga);					
					if (isMovimentacao && !(aEntity.getCaladoOut().compareTo(aEntity.getCaladoIn()) > 0)) {
						aCoMessageList.add(aCoLocalization.getMessage("errorCaladoOutMenorCaladoInExpMov", KDType.kdError));
					}
				}				
			}
		}

		if (!(KDCategoria.kdExportacao.equals(aEntity.getCategoria()) || KDCategoria.kdImportacao.equals(aEntity.getCategoria()))) {
			if (StringUtils.isEmpty(aEntity.getNroImportacao()) && StringUtils.isEmpty(aEntity.getNroExportacao()))
				aCoMessageList.add(aCoLocalization.getMessage("errorNroImpExpVazio", KDType.kdError));
		}

		validaCalado();
	}

	private void validaCalado() {
		double lDeepest = 0.0;
		aHashMap.clear();
		aHashMap.put("nome", "B_");
		aHashMap.put("modal", Configuracao.KDModal.kdPortuario.ordinal());
		List<FluxoGrupo> lBercos = aFluxoGrupoSpecification.findByFilter(aHashMap);
		Double caladoIn = aEntity.getCaladoIn() != null ? aEntity.getCaladoIn() : 0.0;
		Double caladoOut = aEntity.getCaladoOut() != null ? aEntity.getCaladoOut() : 0.0;
		for (FluxoGrupo l : lBercos) {
			if (l.getVpProfundidade() != null && l.getVpProfundidade().doubleValue() > lDeepest)
				lDeepest = l.getVpProfundidade().doubleValue();
		}
		if (caladoIn > lDeepest || caladoOut > lDeepest) {
			aCoMessageList.add(aCoLocalization.getMessage("errorMaxProfundidadeCalado", KDType.kdError, String.valueOf(lDeepest)));
		}
	}

	// endregion
	@Override
	protected boolean semantic() {
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			gerarViagem();
		} 
		return super.semantic();
	}
	
	private void prepareHistoricoPedido() {
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			salvarHistoricoPedido(KDField.ETA, CoDateUtils.toDateTimeString(aEntity.getEta(), getLocale()));
			salvarHistoricoPedido(KDField.CALADOIN, aEntity.getCaladoIn().toString());
			salvarHistoricoPedido(KDField.CALADOOUT, aEntity.getCaladoOut().toString());
		}
		if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
			if (aEntity.getEta().compareTo(aPedidoOld.getEta()) != 0) {
				salvarHistoricoPedido(KDField.ETA, CoDateUtils.toDateTimeString(aEntity.getEta(), getLocale()));
			}
			if (aEntity.getCaladoIn().compareTo(aPedidoOld.getCaladoIn()) != 0) {
				salvarHistoricoPedido(KDField.CALADOIN, aEntity.getCaladoIn().toString());
			}
			if (aEntity.getCaladoOut().compareTo(aPedidoOld.getCaladoOut()) != 0) {
				salvarHistoricoPedido(KDField.CALADOOUT, aEntity.getCaladoOut().toString());
			}
		}
	}

	private void salvarHistoricoPedido(KDField prField, String prValor) {
		HistoricoPedidoAtracacao lHist = new HistoricoPedidoAtracacao(new Date(), prField, prValor, aEntity.getId(), getCoSession().getCoUserId());
		ManutenirHistoricoPedidoAtracacaoTaskActivity lTask = new ManutenirHistoricoPedidoAtracacaoTaskActivity(aCoContextExecution, aTransactionName);
		if (!lTask.Do(lHist, KDPersistence.kdInsert)) {
			this.aCoMessageList.addList(lTask.aCoMessageList);
		}
	}
	
	@Override
	protected boolean posConditional() {
		if (KDPersistence.kdUpdate.equals(aKDPersistence)) {
			verificarAlteracoesParamTarifas();			
			tratarOperacoesNavio();
		}
		prepareHistoricoPedido();
		return !withError();
	}
	
	private void verificarAlteracoesParamTarifas() {
		boolean hasChange1 = aEntity.getCategoria() 		!= aPedidoOld.getCategoria();
		boolean hasChange2 = aEntity.getModalidade()        != aPedidoOld.getModalidade();
		boolean hasChange3 = aEntity.getObjetivoAtracacao() != aPedidoOld.getObjetivoAtracacao();
		boolean hasChange4 = !aEntity.getAgenciaId().equals(aPedidoOld.getAgenciaId());
		
		if (hasChange1 || hasChange2 || hasChange3 || hasChange4) {
			List<TarifaPedidoAtracacao> lColTarifas = aSpecification.findTarifasFromPedido(aEntity.getId());
			if(!lColTarifas.isEmpty()) { //Se as tarifas já foram geradas, executar atualização
				GerarValidarTarifarioTaskActivity lTask = new GerarValidarTarifarioTaskActivity(aCoContextExecution, aTransactionName);
				if(lTask.Do(aEntity.getId())) {
					this.aCoMessageList.addList(lTask.aCoMessageList);
				}
			}
		}
	}
	
	private void tratarOperacoesNavio() {
		if(aEntity.getNavioMovimentoId() == null) return;		
		NavioMovimento lViagem = aViagemSpecification.findById(aEntity.getNavioMovimentoId());
		atualizarNavioMovimento(lViagem);
		if(!withError()) {
			gerarAtualizarOperacaoNavio();	
		}
		if(!withError()) {
			notificarChegadaTos(lViagem);	
		}		
	}

	private void atualizarNavioMovimento(NavioMovimento prViagem) {
		if (aEntity.getSaida() != null || aEntity.getAtracacao() != null) return;
		boolean hasChangeETA = aPedidoOld.getEta() != null && aEntity.getEta().compareTo(aPedidoOld.getEta()) != 0;	
		
		prViagem.setNroMovImp(aEntity.getNroImportacao());
		prViagem.setNroMovExp(aEntity.getNroExportacao());
		prViagem.setNroEscala(aEntity.getEscala());
		prViagem.setCarrierId(aEntity.getArmadorId());
		prViagem.setPortoIdPro(aEntity.getPortoIdPro());
		prViagem.setPortoIdAnt(aEntity.getPortoIdOri());
		prViagem.setPortoIdOri(aEntity.getPortoIdOri());
		prViagem.setModalidade(aEntity.getModalidade());
		prViagem.setAgenciaId(aEntity.getAgenciaId());
		prViagem.setLinhaServicoId(aEntity.getLinhaServicoId());
		if (hasChangeETA) {
			prViagem.setPrevisaoChegada(aEntity.getEta());
			Date previsaoSaida;
			if (aEntity.getTempo() != null && aEntity.getTempo().intValue() != 0) {
				previsaoSaida = new LocalDateTime(aEntity.getEta()).plusMinutes(aEntity.getTempo().intValue()).toDate();
			} else {
				CoSetting lCoSetting = aCoSettingSpecification.findByUniqueField("key", "LINEUP_DELTA_EMOPERACAO");
				if (lCoSetting != null) {
					Integer csLineUpDeltaEmOperacao = Integer.parseInt(lCoSetting.getValue());
					previsaoSaida = new LocalDateTime(aEntity.getEta()).plusMinutes(csLineUpDeltaEmOperacao).toDate();
				} else {
					previsaoSaida = new LocalDateTime(aEntity.getEta()).plusMinutes(30).toDate();
				}
			}
			if (prViagem.getPrevisaoSaida()==null || prViagem.getPrevisaoSaida().before(aEntity.getEta())) {
				prViagem.setPrevisaoSaida(previsaoSaida);
			}	
		}		
		if (prViagem != null && !aViagemTask.Do(prViagem, KDPersistence.kdUpdate)) {
			this.aCoMessageList.addList(aViagemTask.aCoMessageList);
		}
	}
	
	private void gerarAtualizarOperacaoNavio() {
		if(aEntity.getFluxoGrupoId() == null) {
			aEntity.setFluxoGrupoId(1L);// 1-B100
		}
		
		OperacaoNavio lOperacaoNavio = aOperacaoNavioSpecification.findByViagem(aEntity.getNavioMovimentoId());		
		
		if(lOperacaoNavio!=null ) {						
			Boolean isFromLineUp = (Boolean) aCoContextExecution.get(ConstantEmap.TASK_MANUTENIR_LINEUP);
			if(isFromLineUp!=null && isFromLineUp) {
				if (lOperacaoNavio.getAtracacao()== null) {
					lOperacaoNavio.setPrevisaoAtracacao(aEntity.getPrevisaoAtracacao());
					lOperacaoNavio.setFluxoGrupoId(aEntity.getFluxoGrupoId());						
				}				           
			}else {
				if (aEntity.getPrevisaoAtracacao() != null)
					lOperacaoNavio.setPrevisaoAtracacao(aEntity.getPrevisaoAtracacao());
				if (aEntity.getNor()!=null) 
					lOperacaoNavio.setJanelaIn(CoDateUtils.addHours(aEntity.getNor(), -1));				
				if (aEntity.getPrevisaoSaida() != null)
					lOperacaoNavio.setPrevisaoDesatracacao(aEntity.getPrevisaoSaida());
			}
			
			if (!aOperacaoNavioTaskActivity.Do(lOperacaoNavio, KDPersistence.kdUpdate)) {
				this.aCoMessageList.addList(aOperacaoNavioTaskActivity.aCoMessageList);
                this.aCoMessageList.add("Erro atualizar operação navio do Pedido: " + aEntity.getId() ,KDType.kdError, "");
            }
		}else {
			OperacaoNavioDTO lOperacaoNavioDTO = new OperacaoNavioDTO();
			lOperacaoNavioDTO.setTransporteMovimentoId(aEntity.getNavioMovimentoId());
			lOperacaoNavioDTO.setFluxoGrupoId(aEntity.getFluxoGrupoId());
			lOperacaoNavioDTO.setModal(KDModal.kdPortuario);
			//Se for maior que 1 tanto faz, entao seleciono bombordo, do contrario vai a opcao que for selecionada (Estibordo na OPNavio é Boreste no PedidoA)
			int lIndexBordo = aEntity.getBordoPreferencial() == null || aEntity.getBordoPreferencial().ordinal() > 1 ? 0 : aEntity.getBordoPreferencial().ordinal();
			lOperacaoNavioDTO.setPosicaoAtracacao(KDBordo.values()[lIndexBordo]);
			lOperacaoNavioDTO.setEstado(OperacaoModal.KDEstado.kdPrevisto);
			KDFinalidade lFinalidade = aEntity.getObjetivoAtracacao() == null ? KDFinalidade.kdOutros : aEntity.getObjetivoAtracacao();
			lOperacaoNavioDTO.setFinalidade(lFinalidade); 

			if (aEntity.getPrevisaoAtracacao() != null)
				lOperacaoNavioDTO.setPrevisaoAtracacao(CoDateUtils.toDateTimeString(aEntity.getPrevisaoAtracacao(), getLocale()));

			if (aEntity.getNor()!=null)
				lOperacaoNavioDTO.setJanelaIn(CoDateUtils.toDateTimeString(CoDateUtils.addHours(aEntity.getNor(), -1), getLocale()));
			
			if (aEntity.getPrevisaoSaida() != null)
				lOperacaoNavioDTO.setPrevisaoSaida(CoDateUtils.toDateTimeString(aEntity.getPrevisaoSaida(), getLocale()));

			if (!aOperacaoNavioTaskActivity.Do(lOperacaoNavioDTO, KDPersistence.kdInsert)) {
				this.aCoMessageList.addList(aOperacaoNavioTaskActivity.aCoMessageList);
				this.aCoMessageList.add("Erro cadastrar operação navio do Pedido: " + aEntity.getId() ,KDType.kdError, "");
			}	
		}
	}

	private void notificarChegadaTos(NavioMovimento prViagem) {						
		OperacaoNavio lOperacaoNavio = aOperacaoNavioSpecification.findByViagem(prViagem.getId());	
		if(aEntity.getNor() == null || prViagem.getChegada() != null || lOperacaoNavio == null) return;
		lOperacaoNavio.setJanelaIn(CoDateUtils.addHours(aEntity.getNor(), -1));
		if (!aOperacaoNavioTaskActivity.Do(lOperacaoNavio, KDPersistence.kdUpdate)) {
			this.aCoMessageList.addList(aOperacaoNavioTaskActivity.aCoMessageList);
		}
		if (withError()) return;
		CoQueryObjectDynamic prCQOD = new CoQueryObjectDynamic();
		prCQOD.addFilterField(OperacaoNavio.class.getSimpleName(), "id", lOperacaoNavio.getId());
		prCQOD.addFilterField(OperacaoNavio.class.getSimpleName(), "ocorrencia", CoDateUtils.toDateTimeString(aEntity.getNor(), getLocale()));
		prCQOD.addFilterField(OperacaoNavio.class.getSimpleName(), "eventomodal", "kdChegada");
		TratarOperacaoNavioTaskActivity lTask = new TratarOperacaoNavioTaskActivity(aCoContextExecution, aTransactionName);
		if (!lTask.Do(prCQOD)) {
			this.aCoMessageList.addList(lTask.aCoMessageList);
		}		
	}
	
	private void gerarViagem() {		
		if( aEntity.getNavioMovimentoId() != null ) return;
		NavioMovimentoDTO lViagemDTO = new NavioMovimentoDTO();
		lViagemDTO.setDirecaoI(KDDirecao.kdNorte);
		lViagemDTO.setDirecaoE(KDDirecao.kdLeste);
		lViagemDTO.setInicioSiscomex(null);
		lViagemDTO.setTerminalId(ConstantEmap.TERMINAL_ID);	
		lViagemDTO.setTransporteId(aEntity.getNavioId());
		lViagemDTO.setPrevisaoChegada(CoDateUtils.toDateTimeString(aEntity.getEta(), getLocale()));		
		lViagemDTO.setNroMovImp(aEntity.getNroImportacao());
		lViagemDTO.setNroMovExp(aEntity.getNroExportacao());
		lViagemDTO.setNroEscala(aEntity.getEscala());
		lViagemDTO.setCarrierId(aEntity.getArmadorId());
		lViagemDTO.setPortoIdPro(aEntity.getPortoIdPro());
		lViagemDTO.setPortoIdAnt(aEntity.getPortoIdOri());
		lViagemDTO.setPortoIdOri(aEntity.getPortoIdOri());
		lViagemDTO.setModalidade(aEntity.getModalidade());                                    
		lViagemDTO.setAgenciaId(aEntity.getAgenciaId());
		lViagemDTO.setLinhaServicoId(aEntity.getLinhaServicoId());
		
		if (!aViagemTask.Do(lViagemDTO, KDPersistence.kdInsert))
			this.aCoMessageList.addList(aViagemTask.aCoMessageList);
		else {
			NavioMovimento lNavioMov = (NavioMovimento) aViagemTask.getEntity();
			aEntity.setNavioMovimentoId(lNavioMov.getId());
		}		
	}
	
	private void checkApagarViagem() {
		if(aEntity.getEstado().equals(KDEstado.kdCancelado)){
			NavioMovimento lViagem = aViagemSpecification.findById(aEntity.getNavioMovimentoId());
			if (!aViagemTask.Do(lViagem, KDPersistence.kdDelete)) {
				aCoTrace.trace(new Exception(aViagemTask.aCoMessageList.getstMessage(";")));
			}
		}
	}
	
	@Override
	protected void afterTask() {    	
		if(KDPersistence.kdInsert.equals(aKDPersistence)) {
			enviarNotificacaoCriacao();
		}    	
		if (KDPersistence.kdUpdate.equals(aKDPersistence)) {            
			enviarNotificacaoAtualizacao();
			checkApagarViagem();
		}		
		super.afterTask();
	}
	
	private void enviarNotificacaoCriacao() {
		aHashMap.clear();
		aHashMap.put("clienteId", aEntity.getAgenciaId());
		enviarEmail("PACINS", aUsuarioSpecification.findByFilter(aHashMap));
		enviarEmail("PAINS", null);
	}
	
	private void enviarEmail(String prTemplate, List<Usuario> prUsers) {
		EnviarEmailTaskActivity lMailTask = new EnviarEmailTaskActivity(aCoContextExecution, aTransactionName);
		lMailTask.Do(prTemplate, getHashMapParametrosMensagem(), prUsers);
	}

	private void enviarNotificacaoAtualizacao() {
		boolean lIsFromItemPedido = Objects.requireNonNullElse((Boolean) aCoContextExecution.get(ConstantEmap.TASK_ITEM_PEDIDO_ATUALIZADO), false);
		if ( (aEntity.isCancelado() && !lIsFromItemPedido )
				|| (aEntity.getEta() != null && !aEntity.getEta().equals(aPedidoOld.getEta()))
				|| (aEntity.getNor() != null && !aEntity.getNor().equals(aPedidoOld.getNor()))
				|| (aEntity.getCaladoIn() != null && !aEntity.getCaladoIn().equals(aPedidoOld.getCaladoIn()))
				|| (aEntity.getObservacao() != null && !aEntity.getObservacao().equals(aPedidoOld.getObservacao()))
				|| (lIsFromItemPedido)) {
			enviarEmail(aEntity.isCancelado() ? "PACAN" : "PAUPD", null);			
		}
	}

	private HashMap<String, String> getHashMapParametrosMensagem() {
		Navio lNavio = aNavioSpecification.findById(aEntity.getNavioId());
		Usuario lUsuario = aUsuarioSpecification.findById(aEntity.getCouseridcre());
		OrganizacaoOperacional lAgencia = aOrganizacaoOperacionalSpecification.findById(aEntity.getAgenciaId());
		HashMap<String, String> lHashMap = new HashMap<>();
		lHashMap.put("numeroPedidoAtracacao", aEntity.getId().toString());
		lHashMap.put("agencia", lAgencia.getNome());
		lHashMap.put("navioPedidoAtracacao", lNavio.getNome() + " (" + lNavio.getIdentificador() + ")");
		lHashMap.put("dataSolicitacao", CoDateUtils.toDateTimeString(aEntity.getCreated(), getLocale()));
		lHashMap.put("eta", CoDateUtils.toDateTimeString(aEntity.getEta(), getLocale()));
		lHashMap.put("nor",aEntity.getNor() == null ? "N/A" : CoDateUtils.toDateTimeString(aEntity.getNor(), getLocale()));
		lHashMap.put("caladoIn", aEntity.getCaladoIn().toString());
		lHashMap.put("caladoOut", aEntity.getCaladoOut().toString());
		lHashMap.put("observacao", Optional.ofNullable(aEntity.getObservacao()).orElse("-"));		
		lHashMap.put("solicitante", lUsuario.getName());
		lHashMap.put("motivoCancelamento", aEntity.getCancelamento());
		lHashMap.put("itens", prepareItens());	
		return lHashMap;
	}

	private String prepareItens() {
	    List<ItemPedidoAtracacao> lItens = aItemPedidoAtracacaoSpecification.findByField("pedidoAtracacaoId", aEntity.getId());
	    ItemPedidoAtracacaoResourceDTO lCoResourceDTO = new ItemPedidoAtracacaoResourceDTO(new ItemPedidoAtracacaoDTO(), aCoContextExecution, aTransactionName);
	    StringBuilder builder = new StringBuilder();
	    builder.append("<pre style=\"font-family: monospace;\">");
	    builder.append(String.format("%-40s | %-16s | %-40s | %-16s | %11s%n", "CLIENTE", "PRONT. DOC", "OPERADOR", "PRONT. OPER", "PESO"));
	    builder.append(String.format("%-40s-+-%-16s-+-%-40s-+-%-16s-+-%11s%n", repeat("-", 40), repeat("-", 16), repeat("-", 40), repeat("-", 16), repeat("-", 11)));
	    long lTotal = 0;

	    for (ItemPedidoAtracacao lItem : lItens) {
	        ItemPedidoAtracacaoDTO lDTO = (ItemPedidoAtracacaoDTO) lCoResourceDTO.getDTO(lItem);
	        lTotal += lDTO.getPeso();
	        builder.append(String.format("%-40s | %-16s | %-40s | %-16s | %11s%n",
	                limit(lDTO.getViewobjetoClienteId(), 40),
	                limit(lDTO.getProntidaoDoc() == null ? "N/A" : lDTO.getProntidaoDoc(), 16),
	                limit(lDTO.getViewoperadorModalId(), 40),
	                limit(lDTO.getProntidaoOper() == null ? "N/A" : lDTO.getProntidaoOper(), 16),
	                limit(NumberFormat.getInstance().format(lDTO.getPeso()), 11)
	        ));
	    }
	    builder.append("\n");
	    builder.append(String.format("%-121s | %11s", "TOTAL", NumberFormat.getInstance().format(lTotal)));
	    builder.append("</pre>");
	    return builder.toString();
	}
	
	private String limit(String value, int max) {
	    if (value == null) {
	        return "";
	    }

	    return value.length() > max ? value.substring(0, max) : value;
	}
	
	private String repeat(String value, int times) {
	    StringBuilder sb = new StringBuilder();
	    for (int i = 0; i < times; i++) {
	        sb.append(value);
	    }
	    return sb.toString();
	}
}
