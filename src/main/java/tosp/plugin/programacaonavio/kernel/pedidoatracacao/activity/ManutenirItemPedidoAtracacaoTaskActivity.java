package tosp.plugin.programacaonavio.kernel.pedidoatracacao.activity;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.BooleanUtils;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.kernel.cosession.model.CoSession;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.segregated.asm.activity.EnviarEmailTaskActivity;
import tosp.plugin.programacaonavio.generic.prancha.model.Prancha;
import tosp.plugin.programacaonavio.generic.prancha.model.PranchaSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoResourceDTO;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.TarifaPedidoAtracacao;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimento;
import tosp.product.alm.nucleus.generic.documento.tipomovimento.model.TipoMovimentoSpecification;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;

public class ManutenirItemPedidoAtracacaoTaskActivity extends
CoMaintainTaskActivity<ItemPedidoAtracacao, ItemPedidoAtracacaoDTO, ItemPedidoAtracacaoSpecification, CoResource, ItemPedidoAtracacaoResourceDTO> {

	private ManutenirPedidoAtracacaoTaskActivity aPedidoTaskActivity = null;
	private PedidoAtracacaoSpecification aPedidoSpecification = null;
	private PranchaSpecification aPranchaSpecification = null;
	private TipoMovimentoSpecification aTipoMovimentoSpecification = null;
	private PedidoAtracacao aPedidoAtracacao = null;
	private boolean aNovoProdutoInserido;
	
	private boolean aIsNotFromLiberacao;

	public ManutenirItemPedidoAtracacaoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, ItemPedidoAtracacao.class, ItemPedidoAtracacaoDTO.class,
				ItemPedidoAtracacaoSpecification.class, CoResource.class, ItemPedidoAtracacaoResourceDTO.class);
		aPedidoSpecification = new PedidoAtracacaoSpecification(prCoContextExecution, prTransactionName);
		aPranchaSpecification = new PranchaSpecification(prCoContextExecution, prTransactionName);
		aTipoMovimentoSpecification = new TipoMovimentoSpecification(prCoContextExecution, prTransactionName);
		aPedidoTaskActivity = new ManutenirPedidoAtracacaoTaskActivity(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		if (!KDPersistence.kdSelect.equals(aKDPersistence)) {

			aPedidoAtracacao = aPedidoSpecification.findById(aEntity.getPedidoAtracacaoId());
			if (aPedidoAtracacao == null) {
				this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
			}
			
			if(withError()) return false;

			boolean lHasDesatracacao = aPedidoSpecification.existeTipoManobraDesatracacao(aEntity.getPedidoAtracacaoId());
            if (lHasDesatracacao || aPedidoAtracacao.getEstado().ordinal() >= PedidoAtracacao.KDEstado.kdCancelado.ordinal()) {
            	this.aCoMessageList.add(aCoLocalization.getMessage("estadoProibidoAlterar", KDType.kdError));
            }
            
            aIsNotFromLiberacao = BooleanUtils.isNotTrue((Boolean) aCoContextExecution.get(ConstantEmap.TASK_TRATAR_LIBERACAO));

            if(isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)) {
            	validarMesmoTipoCarga();            	
            }
            
		}
		return super.preConditional();
	}

	@Override
	protected boolean semantic() {
		if(isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate )) {
			aNovoProdutoInserido = aSpecification.findByField("ncmId", aEntity.getNcmId()).isEmpty();// verificando se o produto nao existe na base
			calcularTempoBaseadoNaPrancha();
								
			if(isPersistence(KDPersistence.kdUpdate) && aIsNotFromLiberacao && !aPedidoAtracacao.isLiberadoEncerrado()) { // Se for update e nao vir da task, limpa as prontidoes
				aEntity.limparProntidoes();
			}
		}
		
		return super.semantic();
	}

	@Override
	protected boolean posConditional() {
		if (!KDPersistence.kdSelect.equals(aKDPersistence)) {
			
			if(aIsNotFromLiberacao)//Se nao tiver vindo la da liberacao pode atualizar
				atualizarTempoPedido();
			
			checarTarifas();
		}
		
		return !withError();
	}

	private void checarTarifas() {		
		List<TarifaPedidoAtracacao> lColTarifas = aPedidoSpecification.findTarifasFromPedido(aPedidoAtracacao.getId());
		if(!lColTarifas.isEmpty()) { //Se as tarifas já foram geradas, executar atualização
			GerarValidarTarifarioTaskActivity lTask = new GerarValidarTarifarioTaskActivity(aCoContextExecution, aTransactionName);
			if(lTask.Do(aPedidoAtracacao.getId())) {
				this.aCoMessageList.addList(lTask.aCoMessageList);
			}
		}
	}

	private void atualizarTempoPedido() {
		BigDecimal totalTempo = aSpecification.findTempoItensPedido(aEntity.getPedidoAtracacaoId(), aEntity.getId());
		totalTempo = totalTempo.add(new BigDecimal(aEntity.getTempo().intValue()));
		aPedidoAtracacao.setTempo(totalTempo.doubleValue());
		aCoContextExecution.put(ConstantEmap.TASK_ATUALIZAR_TEMPOOPERACAO, true);
		aCoContextExecution.put(ConstantEmap.TASK_ITEM_PEDIDO_ATUALIZADO, true);

		if (!aPedidoTaskActivity.Do(aPedidoAtracacao, KDPersistence.kdUpdate))
			this.aCoMessageList.addList(aPedidoTaskActivity.aCoMessageList);
	}

	private void calcularTempoBaseadoNaPrancha() {
		KDClasseCarga lClasseCarga = Configuracao.getClasseCarga(aEntity.getCarga());
		aHashMap.clear();
		aHashMap.put("carga", aEntity.getCarga().ordinal());
		aHashMap.put("classecarga", lClasseCarga.ordinal());
		aHashMap.put("categoria", aPedidoAtracacao.getCategoria().ordinal());

		List<TipoMovimento> lColTM = aTipoMovimentoSpecification.findByFilter(aHashMap);

		if (lColTM.isEmpty()) {
			aHashMap.remove("carga");
			lColTM = aTipoMovimentoSpecification.findByFilter(aHashMap);
		}
		Double lTaxa = null;
		if (!lColTM.isEmpty()) {
			List<Prancha> lcolPrancha = aPranchaSpecification.findByEspecializado(lColTM.get(0).getId(),
					aEntity.getNcmId(), aEntity.getOperadorModalId());
			if (!lcolPrancha.isEmpty()) {
				// por padrao, utiliza-se a taxa paralela, pois na emap é obrigatório rodar 2
				// ternos no minimo
				lTaxa = (lcolPrancha.get(0).getTaxaParalelo()) * 2;
			}
		}

		if (lTaxa == null) {
			lTaxa = aPranchaSpecification.getLinepUpDeltaNaFila();
		}

		Double lTempo = (aEntity.getPeso() / lTaxa) * 60;
		aEntity.setTempo(lTempo);
	}

	private void validarMesmoTipoCarga() {
		List<ItemPedidoAtracacao> lColItens = aSpecification.findByField("pedidoAtracacaoId", aPedidoAtracacao.getId());
		if (!lColItens.isEmpty()) {
			if(lColItens.size() == 1 && KDPersistence.kdUpdate.equals(aKDPersistence)) return;
			ItemPedidoAtracacao lFirstItem = lColItens.get(0);
			if (!lFirstItem.getCarga().equals(aEntity.getCarga())) {
				this.aCoMessageList.add(aCoLocalization.getMessage("errorCargaItemNaoPermitida", KDType.kdError));
			}
		}
	}
	
	@Override
	protected void afterTask() {
		enviarEmailNovoProdutoInserido();		
	}
	
	private void enviarEmailNovoProdutoInserido() {
		if(!aNovoProdutoInserido) return;
		
		CoSession lCoSession = (CoSession) aCoContextExecution.get(CoConstant.COSESSION);
		
		EnviarEmailTaskActivity lMailTask = new EnviarEmailTaskActivity(aCoContextExecution, aTransactionName);
		NCMSpecification lNCMSpecification = new NCMSpecification(aCoContextExecution, aTransactionName);
		
		PedidoAtracacaoResourceDTO lCoResourceDTO = new PedidoAtracacaoResourceDTO(new PedidoAtracacaoDTO(new PedidoAtracacao(), lCoSession.getCulture()), aCoContextExecution, aTransactionName);
		PedidoAtracacaoDTO lDTO = (PedidoAtracacaoDTO) lCoResourceDTO.getDTO(aPedidoAtracacao);			
		
		NCM lNCM = lNCMSpecification.findById(aEntity.getNcmId());	    		    	
		lMailTask.addParameterTemplate("codigoCompleto", lNCM.getCodigoCompleto());
		lMailTask.addParameterTemplate("descricao", lNCM.getDescricao());		
		lMailTask.addParameterTemplate("agencia", lDTO.getViewagenciaId());
		lMailTask.addParameterTemplate("navioPedidoAtracacao", lDTO.getViewnavioId() + "("+ lDTO.getImo() + ")");
		lMailTask.addParameterTemplate("dataSolicitacao", lDTO.getCreatedCoEntity());
		lMailTask.addParameterTemplate("eta", lDTO.getEta());
		lMailTask.addParameterTemplate("observacao", lDTO.getObservacao());
			
    	lMailTask.Do(ConstantEmap.TEMPLATE_ALERTA_NOVO_PRODUTO);
	}

}
