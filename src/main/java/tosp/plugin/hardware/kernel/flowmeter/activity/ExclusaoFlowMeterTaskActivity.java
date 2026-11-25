package tosp.plugin.hardware.kernel.flowmeter.activity;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import tosp.foundation.aut.generic.perfil.model.Perfil;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.kernel.corepository.CoResourceFactory;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.suportelog.activity.ManutenirSuporteLogTaskActivity;
import tosp.plugin.comun.generic.suportelog.model.KDAcaoSuporte;
import tosp.plugin.comun.generic.suportelog.model.SuporteLog;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacao;
import tosp.plugin.hardware.kernel.ajustemov.model.AjusteMovimentacaoSpecification;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterDTO;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterSpecification;
import tosp.plugin.hardware.kernel.flowmeter.snapshot.FlowMeterSnapshot;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.kernel.fluxoagregado.model.ItemFluxoAgregado;
import tosp.product.alm.nucleus.kernel.fluxoagregado.model.ItemFluxoAgregadoSpecification;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoDocumental;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoDocumentalSpecification;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoriaSpecification;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnalise;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnaliseSpecification;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoes.model.FluxoES;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoes.model.FluxoESSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class ExclusaoFlowMeterTaskActivity extends CoTaskActivity {

	private CoQueryObject aCoQueryObject;
	private FlowMeterDTO aFlowMeterDTO;
	private FlowMeterSpecification aFlowMeterSpecification;	
	private AjusteMovimentacaoSpecification aAjusteMovimentacaoSpecification;
	private FluxoAnaliseSpecification aFluxoAnaliseSpecification;
	private FluxoESSpecification aFluxoESSpecification;
	private FluxoMercadoriaSpecification aFluxoMercadoriaSpecification;
	private FluxoDocumentalSpecification aFluxoDocumentalSpecification;
	private ItemFluxoAgregadoSpecification aItemFluxoAgregadoSpecification;
	private ManutenirFlowMeterTaskActivity aFlowMeterTaskActivity;
	private MercadoriaSpecification aMercadoriaSpecification;
	private OperacaoJanelaSpecification aOperacaoJanelaSpecification;
	private ManutenirSuporteLogTaskActivity aSuporteLogTaskActivity;
	private CoResourceFactory aCoResourceFactory;
	
	public ExclusaoFlowMeterTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aFlowMeterSpecification = new FlowMeterSpecification(prCoContextExecution, prTransactionName);		
		aFluxoMercadoriaSpecification = new FluxoMercadoriaSpecification(prCoContextExecution, prTransactionName);
		aAjusteMovimentacaoSpecification = new AjusteMovimentacaoSpecification(prCoContextExecution, prTransactionName);
		aFluxoAnaliseSpecification = new FluxoAnaliseSpecification(prCoContextExecution, prTransactionName);
		aFluxoESSpecification = new FluxoESSpecification(prCoContextExecution, prTransactionName);
		aItemFluxoAgregadoSpecification = new ItemFluxoAgregadoSpecification(prCoContextExecution, prTransactionName);
		aFlowMeterTaskActivity = new ManutenirFlowMeterTaskActivity(prCoContextExecution, prTransactionName);	
		aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
		aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
		aFluxoDocumentalSpecification = new FluxoDocumentalSpecification(prCoContextExecution, prTransactionName);
		aSuporteLogTaskActivity = new ManutenirSuporteLogTaskActivity(prCoContextExecution, prTransactionName);		
		aCoResourceFactory = new CoResourceFactory(prCoContextExecution, prTransactionName);;
	}

	@Override
	protected boolean prepareTask() {
		List<FlowMeterDTO> lCoEntityDTO = aCoQueryObject.fromType(FlowMeterDTO.class);
		if (lCoEntityDTO.isEmpty())
			error("errorDadosInvalidos");

		if(withError()) return false;

		aFlowMeterDTO = lCoEntityDTO.get(0);

		if(aFlowMeterDTO.getFluxoMercadoriaIdEnt() == null || aFlowMeterDTO.getFluxoMercadoriaIdSai() == null)
			error("msgGenericDetail", "Não é possível excluir este item. Não é possível rastrear com precisão suas ligações ramificadas");

		return super.prepareTask();
	}

	@Override
	protected boolean preConditional() {
		aHashMap.clear();
		aHashMap.put("fluxoMercadoriaId", aFlowMeterDTO.getFluxoMercadoriaIdEnt());
		List<AjusteMovimentacao> lColAjustes = aAjusteMovimentacaoSpecification.findByFilter(aHashMap);
		if(lColAjustes.size() > 0)
			error("msgGenericDetail", "Existem ajustes de movimentação referentes a esse lançamento. Não é possível excluir.");
		
		List<Perfil> lColPerfil = aAjusteMovimentacaoSpecification.findPerfisByUserId(getCoSession().getCoUserId());
		
		Perfil lPerfil = lColPerfil.stream().filter(x -> x.getNome().equals(ConstantEmap.GRP_EXC_FLOWMETER)).findFirst().orElse(null);

		if(lPerfil == null)
			error("msgGenericDetail", "Somente <b>gestores</b> da GELOG e GEOPE podem executar essa ação.");
		
		return super.preConditional();
	}

	@Override
	protected boolean semantic() {
		FlowMeterSnapshot flowSnap = new FlowMeterSnapshot(aFlowMeterDTO.getId());
		
		OperacaoJanela lOperacaoJanela = aOperacaoJanelaSpecification.findById(aFlowMeterDTO.getOperacaoJanelaId());
		Mercadoria lMercadoria = aMercadoriaSpecification.findById(aFlowMeterDTO.getMercadoriaId());

		FluxoAnalise lFanEnt = aFluxoAnaliseSpecification.findByUniqueField("fluxoMercadoriaId", aFlowMeterDTO.getFluxoMercadoriaIdEnt());
		FluxoAnalise lFanSai = aFluxoAnaliseSpecification.findByUniqueField("fluxoMercadoriaId", aFlowMeterDTO.getFluxoMercadoriaIdSai());
		
		FluxoES lFesEnt = aFluxoESSpecification.findById(lFanEnt.getFluxoESId());
		FluxoES lFesSai = aFluxoESSpecification.findById(lFanSai.getFluxoESId());

		FluxoMercadoria lFmeEnt = aFluxoMercadoriaSpecification.findById(aFlowMeterDTO.getFluxoMercadoriaIdEnt());
		FluxoMercadoria lFmeSai = aFluxoMercadoriaSpecification.findById(aFlowMeterDTO.getFluxoMercadoriaIdSai());

		ItemFluxoAgregado lIfaEnt = aItemFluxoAgregadoSpecification.findById(lFmeEnt.getItemFluxoAgregadoId());
		ItemFluxoAgregado lIfaSai = aItemFluxoAgregadoSpecification.findById(lFmeSai.getItemFluxoAgregadoId());

		aHashMap.clear();
		aHashMap.put("fluxoId", lFmeEnt.getId());
		List<FluxoDocumental> lColFdmEnt = aFluxoDocumentalSpecification.findByFilter(aHashMap);
		List<Long> lColDocsEnt = lColFdmEnt.stream().map(FluxoDocumental::getDocumentalId).collect(Collectors.toList());

		aHashMap.clear();
		aHashMap.put("fluxoId", lFmeSai.getId());
		List<FluxoDocumental> lColFdmSai = aFluxoDocumentalSpecification.findByFilter(aHashMap);
		List<Long> lColDocsSai = lColFdmSai.stream().map(FluxoDocumental::getDocumentalId).collect(Collectors.toList());

		flowSnap.setFluxoAnaliseEnt(lFanEnt);
		flowSnap.setFluxoAnaliseSai(lFanSai);
		
		flowSnap.setFluxoEsEnt(lFesEnt);
		flowSnap.setFluxoEsSai(lFesSai);
		
		flowSnap.setFluxoMercadoriaEnt(lFmeEnt, lColDocsEnt);
		flowSnap.setFluxoMercadoriaSai(lFmeSai, lColDocsSai);
		
		flowSnap.setItemFluxoAgregadoEnt(lIfaEnt);
		flowSnap.setItemFluxoAgregadoSai(lIfaSai);				

		List<BigDecimal> lColFanIds = List.of(new BigDecimal(lFanEnt.getId()), new BigDecimal(lFanSai.getId()));
		List<BigDecimal> lColFesIds = List.of(new BigDecimal(lFanEnt.getFluxoESId()), new BigDecimal(lFanSai.getFluxoESId()));
		List<BigDecimal> lColFmeIds = List.of(new BigDecimal(lFmeEnt.getId()), new BigDecimal(lFmeSai.getId()));
		List<BigDecimal> lColIfads  = List.of(new BigDecimal(lFmeEnt.getItemFluxoAgregadoId()), new BigDecimal(lFmeSai.getItemFluxoAgregadoId()));		
		
		SuporteLog lSuporteLog = new SuporteLog(KDAcaoSuporte.kdExcluirFlowmeter.toString(), CoJSON.toJSONFast(flowSnap), "[]", aFlowMeterDTO.getObservacao());		
		aSuporteLogTaskActivity.Do(lSuporteLog, KDPersistence.kdInsert);
		this.aCoMessageList.addList(aSuporteLogTaskActivity.aCoMessageList);
				
		aFluxoAnaliseSpecification.delete(lColFanIds);
		this.aCoMessageList.addAll(aFluxoAnaliseSpecification.aCoMessageList);

		aFluxoESSpecification.delete(lColFesIds);
		this.aCoMessageList.addAll(aFluxoESSpecification.aCoMessageList);

		aFlowMeterSpecification.deleteFluxoDocumental(lColFmeIds);
		this.aCoMessageList.addAll(aFlowMeterSpecification.aCoMessageList);

		aFluxoMercadoriaSpecification.delete(lColFmeIds);
		this.aCoMessageList.addAll(aFluxoMercadoriaSpecification.aCoMessageList);

		aItemFluxoAgregadoSpecification.delete(lColIfads);
		this.aCoMessageList.addAll(aItemFluxoAgregadoSpecification.aCoMessageList);

		aFlowMeterTaskActivity.Do(aFlowMeterDTO, KDPersistence.kdUpdate);
		this.aCoMessageList.addAll(aFlowMeterTaskActivity.aCoMessageList);

		lOperacaoJanela.setQtdRealizada(lOperacaoJanela.getQtdRealizada() - aFlowMeterDTO.getPeso());

		lMercadoria.setPlr(lMercadoria.getPlr() - aFlowMeterDTO.getPeso()); 
		lMercadoria.setQtdEntrado(lMercadoria.getQtdEntrado() - aFlowMeterDTO.getPeso().intValue()); 
		lMercadoria.setQtdSaido(lMercadoria.getQtdSaido() - aFlowMeterDTO.getPeso().intValue()); 

		CoResource lCoResourceOperacaoJanela = aCoResourceFactory.buildCoResourceFactory(OperacaoJanela.class);
		CoResource lCoResourceMercadoria = aCoResourceFactory.buildCoResourceFactory(Mercadoria.class);

		lCoResourceOperacaoJanela.update(lOperacaoJanela);
		lCoResourceMercadoria.update(lMercadoria);
		return !withError();
	}
	
	@Override
	public String getResult() {
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = CoJSON.toJSON(this.aFlowMeterDTO);
		}
		return lResult;
	}

	public void Do(CoQueryObject prCoQueryObject) {
		aCoQueryObject = prCoQueryObject;
		action(aTransactionName);
	}

}