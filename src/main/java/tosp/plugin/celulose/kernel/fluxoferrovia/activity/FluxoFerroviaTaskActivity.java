package tosp.plugin.celulose.kernel.fluxoferrovia.activity;

import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.celulose.kernel.fluxoferrovia.model.FluxoFerroviaDTO;
import tosp.plugin.celulose.kernel.fluxoferrovia.model.FluxoFerroviaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.condutor.model.CondutorSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.generic.transportes.composicao.activity.IniciarTerminarComposicaoTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao.KDEstado;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.activity.ManutenirTremMovimentoTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoSpecification;
import tosp.product.alm.nucleus.kernel.liberacaotransporte.model.LiberacaoTransporte;
import tosp.product.alm.nucleus.kernel.liberacaotransporte.model.LiberacaoTransporteSpecification;
import tosp.product.alm.nucleus.segregated.fluxocarga.activity.FecharFluxoCargaTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxocarga.model.FluxoCarga;
import tosp.product.alm.nucleus.segregated.fluxocarga.model.FluxoCargaSpecification;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.base.activity.TratarFluxoTransporteTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxoferroviario.base.model.ExFluxoFerroviarioDTO;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxoferroviario.carga.activity.TratarFluxoFerroviarioCargaTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxoferroviario.carga.model.ExFluxoFerroviarioCargaDTO;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxoferroviario.container.activity.TratarFluxoFerroviarioContainerTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxoferroviario.container.model.ExFluxoFerroviarioContainerDTO;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxoferroviario.granel.activity.TratarFluxoFerroviarioGranelTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxotransporte.fluxoferroviario.granel.model.ExFluxoFerroviarioGranelDTO;
import tosp.product.alm.nucleus.segregated.registro.activity.ManutenirRegistroTransporteTaskActivity;
import tosp.product.alm.nucleus.segregated.registro.model.RegistroTransporte;
import tosp.product.alm.nucleus.segregated.registro.model.RegistroTransporteSpecification;

@SuppressWarnings("rawtypes")
public class FluxoFerroviaTaskActivity extends CoTaskActivity {

	private IniciarTerminarComposicaoTaskActivity aIniTermComposicaoTaskActivity;
	private ComposicaoSpecification aComposicaoSpecification;
	private TransporteMovimentoSpecification aTransporteMovimentoSpecification;
	private TransporteSpecification aTransporteSpecification;
	private FluxoFerroviaSpecification aFluxoFerroviaSpecification;
	private CoQueryObject aCoQueryObject;
	private FluxoFerroviaDTO aFluxoFerroviaDTO;

	private ManutenirTremMovimentoTaskActivity aManutenirTremMovimentoTaskActivity;
	private RegistroTransporteSpecification aRegistroTransporteSpecification;
	private LiberacaoTransporteSpecification aLiberacaoTransporteSpecification;
	private ManutenirRegistroTransporteTaskActivity aManutenirRegistroTransporteTaskActivity;
	private FecharFluxoCargaTaskActivity aFecharFluxoCargaTaskActivity;
	private FluxoCargaSpecification aFluxoCargaSpecification;
	private TremMovimentoSpecification aTremMovimentoSpecification;
	private CondutorSpecification aCondutorSpecification;
	private OrganizacaoOperacional aCondutor;
	private TransporteMovimento aTranspMovLocomotiva;
	private Composicao aComposicao;

	public FluxoFerroviaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aTransporteSpecification = new TransporteSpecification(prCoContextExecution, prTransactionName);
		aTransporteMovimentoSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);

		aRegistroTransporteSpecification = new RegistroTransporteSpecification(prCoContextExecution, prTransactionName);
		aLiberacaoTransporteSpecification = new LiberacaoTransporteSpecification(prCoContextExecution, prTransactionName);
		aCondutorSpecification = new CondutorSpecification(prCoContextExecution, prTransactionName);
		aManutenirRegistroTransporteTaskActivity = new ManutenirRegistroTransporteTaskActivity(prCoContextExecution, prTransactionName);
		aFluxoFerroviaSpecification = new FluxoFerroviaSpecification(prCoContextExecution, prTransactionName);
		aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);
		//aComposicaoTransporteSpecification = new ComposicaoTransporteSpecification(prCoContextExecution, prTransactionName);
		aIniTermComposicaoTaskActivity = new IniciarTerminarComposicaoTaskActivity(prCoContextExecution, prTransactionName);
		aFecharFluxoCargaTaskActivity = new FecharFluxoCargaTaskActivity(prCoContextExecution, CoConstant.TRANSACTION_INTERNAL); 
		aFluxoCargaSpecification = new FluxoCargaSpecification(prCoContextExecution, prTransactionName);
		aTremMovimentoSpecification = new TremMovimentoSpecification(prCoContextExecution, prTransactionName);
		aManutenirTremMovimentoTaskActivity = new ManutenirTremMovimentoTaskActivity(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		List<FluxoFerroviaDTO> lCoEntityDTO = aCoQueryObject.fromType(FluxoFerroviaDTO.class);
		if (lCoEntityDTO.isEmpty()) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		} else {
			aFluxoFerroviaDTO = lCoEntityDTO.get(0);
			aTranspMovLocomotiva = aTransporteMovimentoSpecification.findById(aFluxoFerroviaDTO.getTremMovimentoId());
			aComposicao = aComposicaoSpecification.findByTransporteMovimentoId(aTranspMovLocomotiva.getId());
		}
		return super.prepareTask();
	}

	@Override
	protected boolean preConditional() {
		if (aFluxoFerroviaDTO.getTremMovimentoId() == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("erroTransporteMovimentoNaoDefinido", KDType.kdError));
		}

		aCondutor = aCondutorSpecification.findByUniqueField("idOO", aFluxoFerroviaDTO.getDocumento());

		if (aCondutor == null || aFluxoFerroviaDTO.getTipoES() == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		}
		
		if (aFluxoFerroviaDTO.getListaTransporte() == null || aFluxoFerroviaDTO.getListaTransporte().length == 0) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		}

		return !withError();
	}

	@Override
	protected boolean semantic() {

		if(aFluxoFerroviaDTO.isEntrada())
			processarEntradaLocomotiva();

		for(Long transporteId : aFluxoFerroviaDTO.getListaTransporte()) {
			ExFluxoFerroviarioDTO lFluxoFerroviarioVagao = getObjetoFerroviario(transporteId);

			if(aFluxoFerroviaDTO.isEntrada())//  se eh entrada
				alterarCondutor(aFluxoFerroviaDTO.getTremMovimentoId(), transporteId);

			if(!aFluxoFerroviaDTO.isEntrada())// se eh saida
				fecharFluxoCarga(transporteId);

			if(withError())  return false;

			processarFluxoFerrovia(lFluxoFerroviarioVagao);
		}

		if(!aFluxoFerroviaDTO.isEntrada())
			verificaTodosVagoesSairam();	

		return !withError();
	}

	private void verificaTodosVagoesSairam() {
		boolean todosVagoesSairam = aFluxoFerroviaSpecification.todosVagoesSairam(aComposicao.getId());
		
		if (aTranspMovLocomotiva.getChegada() != null && aTranspMovLocomotiva.getSaida() == null && todosVagoesSairam) {
			
			if(!aFluxoFerroviaSpecification.fecharLocomotiva(aTranspMovLocomotiva.getId()))
				aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Não foi possível atualizar a locomotiva."));

			if (!withError() && aComposicao.getEstado() == KDEstado.kdEmOperacao && !aIniTermComposicaoTaskActivity.DoTerminar(aComposicao))
				aCoMessageList.addList(aIniTermComposicaoTaskActivity.aCoMessageList);

		}
	}

	private void processarEntradaLocomotiva() {
		if (aTranspMovLocomotiva.getChegada() != null) return;
		if (aComposicao.getEstado() == KDEstado.kdPrevisto && !aIniTermComposicaoTaskActivity.DoIniciar(aComposicao))
			aCoMessageList.addList(aIniTermComposicaoTaskActivity.aCoMessageList);
		alterarCondutor(aFluxoFerroviaDTO.getTremMovimentoId(), aFluxoFerroviaDTO.getTransporteId());
		if (withError()) return;
		aTranspMovLocomotiva.setChegada(new Date());
		aTranspMovLocomotiva.setEstado(TransporteMovimento.KDEstado.kdEmOperacao);
		aTranspMovLocomotiva.setAreaId(44L);
		aManutenirTremMovimentoTaskActivity.Do(aTranspMovLocomotiva, KDPersistence.kdUpdate);
		this.aCoMessageList.addList(aManutenirTremMovimentoTaskActivity.aCoMessageList);

	}

	private void fecharFluxoCarga(Long prTransporteId){
		aHashMap.clear();
		aHashMap.put("tremId", prTransporteId);
		aHashMap.put("estado", 3);
		List<TremMovimento> lCoTremMovimento = aTremMovimentoSpecification.findByFilter(aHashMap);
		if( lCoTremMovimento.size() == 0) return;
		aHashMap.clear();
		aHashMap.put("transporteMovimentoId", lCoTremMovimento.get(0).getId());
		List<FluxoCarga> lCoFluxoCarga= aFluxoCargaSpecification.findByFilter(aHashMap);

		for (FluxoCarga lFluxoCarga : lCoFluxoCarga)
			if (!withError() && aFecharFluxoCargaTaskActivity.Do(lFluxoCarga))
				this.aCoMessageList.addAll(aFecharFluxoCargaTaskActivity.aCoMessageList);

	}

	private ExFluxoFerroviarioDTO getObjetoFerroviario(Long prTransporteId) {
		ExFluxoFerroviarioDTO lObjeto = null;

		if(aFluxoFerroviaDTO.getClasseCarga().equals(KDClasseCarga.kdCarga)) 
			lObjeto = new ExFluxoFerroviarioCargaDTO();
		if(aFluxoFerroviaDTO.getClasseCarga().equals(KDClasseCarga.kdGranel)) 
			lObjeto = new ExFluxoFerroviarioGranelDTO();
		if(aFluxoFerroviaDTO.getClasseCarga().equals(KDClasseCarga.kdContainer)) 
			lObjeto = new ExFluxoFerroviarioContainerDTO();

		Transporte lTransporte = aTransporteSpecification.findById(prTransporteId);
		lObjeto.setIdentificador(lTransporte.getIdentificador());

		lObjeto.setClasseCarga(aFluxoFerroviaDTO.getClasseCarga());
		lObjeto.setDocumento(aFluxoFerroviaDTO.getDocumento());
		lObjeto.setFluxoId(aFluxoFerroviaDTO.getFluxoId());        
		lObjeto.setNumber(1);
		lObjeto.setOrigemCarga(0);
		lObjeto.setTipoES(aFluxoFerroviaDTO.getTipoES());	
		return lObjeto;
	}

	private void processarFluxoFerrovia(ExFluxoFerroviarioDTO prFluxoFerroviario) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
		lCoQueryObject.fromJSON(prFluxoFerroviario.toJSON());

		TratarFluxoTransporteTaskActivity lTask = null;

		if(aFluxoFerroviaDTO.getClasseCarga().equals(KDClasseCarga.kdCarga)) 
			lTask = new TratarFluxoFerroviarioCargaTaskActivity(this.aCoContextExecution, this.aTransactionName);
		if(aFluxoFerroviaDTO.getClasseCarga().equals(KDClasseCarga.kdGranel)) 
			lTask = new TratarFluxoFerroviarioGranelTaskActivity(this.aCoContextExecution, this.aTransactionName);
		if(aFluxoFerroviaDTO.getClasseCarga().equals(KDClasseCarga.kdContainer)) 
			lTask = new TratarFluxoFerroviarioContainerTaskActivity(this.aCoContextExecution, this.aTransactionName);

		if (!lTask.Do(lCoQueryObject)) {
			this.aCoMessageList.addList(lTask.aCoMessageList);
		}

	}

	private void alterarCondutor(Long transporteMovimentoId, Long transporteId) {
		aHashMap.clear();
		aHashMap.put("transporteMovimentoId", transporteMovimentoId);
		List<LiberacaoTransporte> lCoLiberacaoTransporte = aLiberacaoTransporteSpecification.findByFilter(aHashMap);
		if (lCoLiberacaoTransporte != null && lCoLiberacaoTransporte.size() > 0) {
			for (LiberacaoTransporte iLibTransporte : lCoLiberacaoTransporte) {
				aHashMap.clear();
				aHashMap.put("transporteMovimentoId", transporteMovimentoId);
				aHashMap.put("liberacaoTransporteId", iLibTransporte.getId());
				aHashMap.put("transporteId", transporteId);

				List<RegistroTransporte> lListRegistroTransporte = aRegistroTransporteSpecification.findByFilter(aHashMap);

				for (RegistroTransporte iRegistroTransporte : lListRegistroTransporte) {
					iRegistroTransporte.setCondutorId(aCondutor.getId());
					if (!aManutenirRegistroTransporteTaskActivity.Do(iRegistroTransporte, KDPersistence.kdUpdate)) {
						this.aCoMessageList.addAll(aManutenirRegistroTransporteTaskActivity.aCoMessageList);
					}
				}
			}
		}
	}

	@Override
	public String getResult() {
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = CoJSON.toJSON(this.aFluxoFerroviaDTO);
		}
		return lResult;
	}

	public void Do(CoQueryObject prCoQueryObjectDynamic) {
		aCoQueryObject = prCoQueryObjectDynamic;
		action(aTransactionName);
	}

}
