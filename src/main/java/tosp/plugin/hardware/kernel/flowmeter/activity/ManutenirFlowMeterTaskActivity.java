package tosp.plugin.hardware.kernel.flowmeter.activity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

import tosp.common.aam.cohesivemechanism.constant.ConstantAAM;
import tosp.common.aam.generic.dispositivo.model.DispositivoFisico;
import tosp.common.aam.generic.dispositivo.model.DispositivoFisicoSpecification;
import tosp.common.aam.kernel.ativacao.activity.AtivacaoLeituraProcessActivity;
import tosp.common.aam.kernel.ativacao.model.AtivacaoDVDF;
import tosp.common.aam.kernel.ativacao.model.AtivacaoDVDFSpecification;
import tosp.common.aam.kernel.ativacao.model.AtivacaoDispositivo;
import tosp.common.aam.kernel.ativacao.model.AtivacaoDispositivoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeter;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterDTO;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterResourceDTO;
import tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria.KDTransito;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.kernel.movimentacao.activity.ManutenirMovimentacaoTaskActivity;
import tosp.product.alm.nucleus.kernel.movimentacao.model.Movimentacao;
import tosp.product.alm.nucleus.kernel.movimentacao.model.MovimentacaoSpecification;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxomecanoviario.granel.activity.TratarFluxoMecanoviarioGranelTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxomecanoviario.granel.model.ExFluxoMecanoviarioGranelDTO;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxomodal.granel.activity.TratarFluxoModalGranelTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxomodal.granel.model.ExFluxoModalGranelDTO;
import tosp.product.alm.nucleus.segregated.modal.liberacaomodal.model.LiberacaoModal;
import tosp.product.alm.nucleus.segregated.modal.liberacaomodal.model.LiberacaoModalSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela.KDEstado;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class ManutenirFlowMeterTaskActivity
extends CoMaintainTaskActivity<FlowMeter, FlowMeterDTO, FlowMeterSpecification, CoResource, FlowMeterResourceDTO> {

	private DispositivoFisicoSpecification aDeviceSpecification = null;
	private AtivacaoDVDFSpecification aAtivacaoDVDFSpecification = null;
	private AtivacaoDispositivoSpecification aAtivacaoDispositivoSpecification = null;
	private OperacaoJanelaSpecification aOperacaoJanelaSpecification = null;
	private MovimentacaoSpecification aMovimentacaoSpecification = null;
	private LiberacaoModalSpecification aLiberacaoSpecification = null;
	private MercadoriaSpecification aMercadoriaSpecification = null;
	private GrupoMercadoriaSpecification aGMSpecification = null;
	private boolean aHasChangePortal = false;
	private OperacaoJanela aOperacaoJanela = null;

	public ManutenirFlowMeterTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, FlowMeter.class, FlowMeterDTO.class, FlowMeterSpecification.class, CoResource.class, FlowMeterResourceDTO.class);
		aDeviceSpecification = new DispositivoFisicoSpecification(prCoContextExecution, prTransactionName);
		aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
		aMovimentacaoSpecification = new MovimentacaoSpecification(prCoContextExecution, prTransactionName);
		aAtivacaoDVDFSpecification = new AtivacaoDVDFSpecification(prCoContextExecution, prTransactionName);
		aAtivacaoDispositivoSpecification = new AtivacaoDispositivoSpecification(prCoContextExecution, prTransactionName);
		aLiberacaoSpecification = new LiberacaoModalSpecification(prCoContextExecution, prTransactionName);
		aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
		aGMSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		if (!isPersistence(KDPersistence.kdSelect, KDPersistence.kdInsert, KDPersistence.kdUpdate))
			error("errorOperacaoNaoPermitida");

		if(aCoContextExecution.get("portal").equals("ORG")){
			aCoContextExecution.put("portal", "ALM");
			aHasChangePortal = true;
		}

		return super.prepareTask();
	}

	@Override
	protected boolean preConditional() {
		if (!KDPersistence.kdInsert.equals(aKDPersistence)) return true;

		if (aEntity.getPeso() != null && aEntity.getPeso() > 20000000.00D)
			error("flowMeterLimitePeso");				

		aOperacaoJanela = aOperacaoJanelaSpecification.findById(aEntity.getOperacaoJanelaId());
		
		if(aEntity.getEmpresaId() != null && aOperacaoJanela.getOperadorModalId().longValue() != aEntity.getEmpresaId().longValue()) {
			error("msgGenericDetail", "Janela não pertence a operadora do usuário logado.");
		}

		if(aOperacaoJanela == null || !aOperacaoJanela.getEstado().equals(KDEstado.kdEmOperacao))
			error("operacaoJanelaAtivaNaoEncontradaParaEsteFluxo");

		if(withError()) return false;

		Mercadoria lMercadoria = aMercadoriaSpecification.findById(aOperacaoJanela.getMercadoriaId());

		if(lMercadoria.getCarga() == KDCarga.kdGranelLiquido && aEntity.getLinhaId() == null) {
			error("msgGenericDetail", "O linha é obrigatória para granel líquido.");
		}

		aHashMap.clear();
		aHashMap.put("operacaoModalId", aOperacaoJanela.getOperacaoModalId());                
		aHashMap.put("mercadoriaId", aOperacaoJanela.getMercadoriaId());          
		List<LiberacaoModal> lLiberacoes = aLiberacaoSpecification.findByFilter(aHashMap);

		if(lLiberacoes.isEmpty())
			error("msgGenericDetail", "Não há liberação modal dessa mercadoria na operação atual");

		lLiberacoes.stream().filter(x -> x.getNegada() != null).findFirst().ifPresent(x -> error("msgGenericDetail", "Liberação modal negada para esta mercadoria"));

		aHashMap.clear();
		aHashMap.put("dispositivoFisicoId", aEntity.getDispositivoFisicoId());                
		aHashMap.put("ativo", Boolean.TRUE);
		List<Movimentacao> lMovs = aMovimentacaoSpecification.findByFilter(aHashMap);
		for(Movimentacao mov: lMovs) {
			if(mov.getMercadoriaId().equals(aOperacaoJanela.getMercadoriaId())) continue;// Se for a mesma mercadoria, não precisa verificar
			GrupoMercadoria lGm = aGMSpecification.findByMercadoriaId(mov.getMercadoriaId()).stream().findFirst().orElse(null);
			if(lGm == null ) continue;
			error("msgGenericDetail", "Existe uma movimentação ativa para o grupo mercadoria '" + lGm.getNroGrupo() + "' neste dispositivo.");
		}

		return super.preConditional();
	}

	@Override
	protected boolean semantic() {

		if (isPersistence(KDPersistence.kdInsert)) {			
			aEntity.setInicio(new Date());
			registrarFlowmeter();
			aEntity.setFim(new Date());
		}

		return super.semantic();
	}

	private void registrarFlowmeter() {

		aEntity.setGrupoMercadoriaId(aOperacaoJanela.getGrupoMercadoriaId());
		aEntity.setMercadoriaId(aOperacaoJanela.getMercadoriaId());
		aEntity.setTipoES(aOperacaoJanela.getTipoES());

		boolean semEntrada = semAtivacaoIn();
		boolean semSaida = semAtivacaoOut();
		boolean isEntrada = aOperacaoJanela.getTipoES().equals(KDTipoES.kdEntrada);

		if (semEntrada && semSaida) {
			if(isEntrada) gerarAtivacaoFluxoNavio(KDTipoES.kdEntrada);
			else gerarAtivacaoFluxoMecanoviario(KDTipoES.kdEntrada);           
		}               

		Long prFluxoId = null;
		
		if (!withError() && semSaida) {
			gerarAtivacaoFlowMeter(); // pesagem
			
			prFluxoId = isEntrada ? aOperacaoJanela.getFluxoId() : aEntity.getFluxoCargaId(); //AO GERAR O FLUXOENTRADA E SE FOR ENTRADA NO PORTO
			
			FluxoMercadoria lFluxoIn = aSpecification.getFluxoMercadoriaCorrelato(aEntity, KDTipoES.kdEntrada.ordinal(), prFluxoId);
			aEntity.setFluxoMercadoriaIdEnt(lFluxoIn.getId());
			
			Movimentacao lMovimentacaoIn = aSpecification.getMovimentacaoCorrelata(aEntity, "1IN", prFluxoId);
			aEntity.setMovimentacaoIdEnt(lMovimentacaoIn.getId());			
		}

		if (!withError()) {
			if(isEntrada) gerarAtivacaoFluxoMecanoviario(KDTipoES.kdSaida);
			else gerarAtivacaoFluxoNavio(KDTipoES.kdSaida);            
		}
		
		prFluxoId = isEntrada ? aEntity.getFluxoCargaId() : aOperacaoJanela.getFluxoId(); //AO GERAR O FLUXOSAIDA E SE FOR ENTRADA NO PORTO

		FluxoMercadoria lFluxoOut = aSpecification.getFluxoMercadoriaCorrelato(aEntity, KDTipoES.kdSaida.ordinal(), prFluxoId);
		aEntity.setFluxoMercadoriaIdSai(lFluxoOut.getId());
		
		Movimentacao lMovimentacaoOut = aSpecification.getMovimentacaoCorrelata(aEntity, "1OUT", prFluxoId);
		aEntity.setMovimentacaoIdSai(lMovimentacaoOut.getId());		
	}

	private boolean semAtivacaoIn() {
		aHashMap.clear();
		aHashMap.put("dispositivoFisicoId", aEntity.getDispositivoFisicoId());
		aHashMap.put("fluxoId", aOperacaoJanela.getTipoES().equals(KDTipoES.kdEntrada) ? aOperacaoJanela.getFluxoId() : aEntity.getFluxoCargaId());
		aHashMap.put("ativo", Boolean.TRUE);
		aHashMap.put("transito", KDTransito.kdTransitoIn);
		List<Movimentacao> lList = aMovimentacaoSpecification.findByFilter(aHashMap);
		return processarListaMovimentacao(lList);
	}

	private boolean semAtivacaoOut() {
		aHashMap.clear();
		aHashMap.put("dispositivoFisicoId", aEntity.getDispositivoFisicoId());
		aHashMap.put("ativo", Boolean.TRUE);
		aHashMap.put("transito", KDTransito.kdTransitoOut);
		List<Movimentacao> lList = aMovimentacaoSpecification.findByFilter(aHashMap);
		return processarListaMovimentacao(lList);
	}

	private boolean processarListaMovimentacao(List<Movimentacao> list) {
		boolean result = true;
		if (list.isEmpty())	return result;

		for (Movimentacao mov : list) {
			if (mov.getQtd() != null && mov.getQtd().intValue() > 0) {
				result = false; // se tiver pelo menos uma movimentacao com qtde > 0 retornar false mesmo que as demais tenham qtde = 0 e sejam apagadas

				if (!mov.getQtd().equals(aEntity.getPeso().intValue()))
					error("flowmeterPesoDiferenteMovPendente", mov.getQtd().toString());
				else if(!mov.getMercadoriaId().equals(aOperacaoJanela.getMercadoriaId()))
					error("flowmeterMercadoriaDiferentePendente", mov.getQtd().toString());

			} else {
				ManutenirMovimentacaoTaskActivity lMovimentacaoTaskActivity = new ManutenirMovimentacaoTaskActivity(aCoContextExecution, ConstantAAM.TRANSACTION);
				lMovimentacaoTaskActivity.Do(mov, KDPersistence.kdDelete);
				this.aCoMessageList.addAll(lMovimentacaoTaskActivity.aCoMessageList);
			}
		}
		return result;
	}

	@SuppressWarnings("unchecked")
	private void gerarAtivacaoFlowMeter() {
		AtivacaoLeituraProcessActivity aAtivacaoProcessActivity = new AtivacaoLeituraProcessActivity(aCoContextExecution, ConstantAAM.TRANSACTION);
		DispositivoFisico lDevice = aDeviceSpecification.findById(aEntity.getDispositivoFisicoId());

		JSONObject json = new JSONObject();
		json.put("UniversalId", UUID.randomUUID().toString());
		json.put("TosId", lDevice.getCodigo());
		json.put("type", 0);
		json.put("occurrence", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
		json.put("weight", aEntity.getPeso().intValue());

		aAtivacaoProcessActivity.DoAtivar(json.toString());		
		List<CoMessage> lColMess = CoJSON.fromJSON(aAtivacaoProcessActivity.getResult(), CoMessage.class);
		CoMessage lMessage = lColMess.get(0);

		if(lMessage.astDetail != null && lMessage.astDetail.matches("\\d+"))
			aEntity.setAtivacaoId(Long.valueOf(lMessage.astDetail));					

		if (KDType.kdError.equals(lMessage.akdType))
			aCoMessageList.add(lMessage);

		AtivacaoDVDF lAtivacaoDVDF = aAtivacaoDVDFSpecification.findByField("ativacaoDFId", aEntity.getAtivacaoId()).stream().findFirst().orElse(null);
		if(lAtivacaoDVDF == null) return;

		AtivacaoDispositivo lAtivacaoDispositivo = aAtivacaoDispositivoSpecification.findById(lAtivacaoDVDF.getAtivacaoDVId());
		aEntity.setOcorrencia(lAtivacaoDispositivo.getOcorrencia());

		if (StringUtils.isNotBlank(lAtivacaoDispositivo.getErro())) {
			CoMessage novaMensagem = new CoMessage();
			novaMensagem.astMessage = lAtivacaoDispositivo.getErro();
			novaMensagem.astOriginalMessage = lAtivacaoDispositivo.getErro();
			novaMensagem.akdType = KDType.kdError;
			this.aCoMessageList.add(novaMensagem);
		}
	}

	public boolean gerarAtivacaoFluxoMecanoviario(KDTipoES tipoES) {
		CoQueryObject lCoQueryObj = new CoQueryObject();
		ExFluxoMecanoviarioGranelDTO ldto = new ExFluxoMecanoviarioGranelDTO();
		ldto.setDispositivoFisicoId(aEntity.getDispositivoFisicoId());
		ldto.setFluxoId(aEntity.getFluxoCargaId());
		ldto.setGrupoMercadoriaId(aOperacaoJanela.getGrupoMercadoriaId());
		ldto.setMercadoriaId(aOperacaoJanela.getMercadoriaId());
		ldto.setTipoES(tipoES.ordinal());
		ldto.setClasseCarga(KDClasseCarga.kdGranel);//É setado na classe a seguir(TratarFluxoMecanoviarioGranelTaskActivity)
		ldto.setOrigemCarga(0); // Mensagem localizada em CadastrarFluxoMecanicoController.js linha 154 -- Mercadoria por enquanto;
		lCoQueryObj.add(ldto);

		aCoContextExecution.remove("TratarFluxoNavio");// Gambiarra Athenas na classe EstoqueFluxoAgregadoTaskActivity
		TratarFluxoMecanoviarioGranelTaskActivity lTask = new TratarFluxoMecanoviarioGranelTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_INTERNAL);
		lTask.Do(lCoQueryObj);
		this.aCoMessageList.addAll(lTask.aCoMessageList);
		return !withError();
	}

	public boolean gerarAtivacaoFluxoNavio(KDTipoES tipoES) {
		CoQueryObject object = new CoQueryObject();

		ExFluxoModalGranelDTO ldto = new ExFluxoModalGranelDTO();
		ldto.setDispositivoFisicoId(aEntity.getDispositivoFisicoId());
		ldto.setFluxoId(aOperacaoJanela.getFluxoId());
		ldto.setClasseCarga(KDClasseCarga.kdGranel);//Também é setado na classe a seguir (TratarFluxoModalGranelTaskActivity).
		ldto.setTipoES(tipoES.ordinal());
		ldto.setFila(aOperacaoJanela.getFila());
		ldto.setGrupoMercadoriaId(aOperacaoJanela.getGrupoMercadoriaId());
		ldto.setOrigemCarga(0); // Mensagem localizada em ProcessarFluxoNavioController.js linha 89 -- Mercadoria por enquanto; KDOrigemCarga.kdMercadoria.ordinal()
		object.add(ldto);

		TratarFluxoModalGranelTaskActivity lTask = new TratarFluxoModalGranelTaskActivity(aCoContextExecution, CoConstant.TRANSACTION_INTERNAL);
		lTask.Do(object);
		this.aCoMessageList.addAll(lTask.aCoMessageList);
		return !withError();
	}

	@Override
	protected void afterTask() {
		if(aHasChangePortal)
			aCoContextExecution.put("portal", "ORG");
		super.afterTask();
	}

}
