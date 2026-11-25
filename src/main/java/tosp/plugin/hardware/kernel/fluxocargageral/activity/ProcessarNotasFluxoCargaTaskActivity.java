package tosp.plugin.hardware.kernel.fluxocargageral.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeralDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoESO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;
import tosp.product.alm.nucleus.kernel.idemtificador.model.IdemMercadoria;
import tosp.product.alm.nucleus.kernel.idemtificador.model.IdemMercadoriaSpecification;
import tosp.product.alm.nucleus.kernel.movimentacao.activity.ManutenirMovimentacaoTaskActivity;
import tosp.product.alm.nucleus.kernel.movimentacao.model.MovimentacaoDTO;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxomodal.cargageral.activity.TratarFluxoModalCargaGeralTaskActivity;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxomodal.cargageral.model.ExFluxoModalCargaGeralDTO;

public class ProcessarNotasFluxoCargaTaskActivity extends CoTaskActivity {

	private ManutenirMovimentacaoTaskActivity aManutenirMovimentacaoTaskActivity = null;
	private TratarFluxoModalCargaGeralTaskActivity aRealizarFluxoNavioCargaGeralTask = null;
	private ManutenirNotaFluxoCargaGeralTaskActivity aNotaFluxoCargaTask = null;
	private ComposicaoSpecification aComposicaoSpecification = null;
	private IdemMercadoriaSpecification aIdemMercadoriaSpecification = null;
	
	private MercadoriaSpecification aMercadoriaSpecification = null;
	private CoQueryObject aCoQueryObject;
	private NotaFluxoCargaGeralDTO aNotaFluxoCargaGeralDTO;	

	public ProcessarNotasFluxoCargaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aManutenirMovimentacaoTaskActivity = new ManutenirMovimentacaoTaskActivity(prCoContextExecution, prTransactionName);
		aNotaFluxoCargaTask = new ManutenirNotaFluxoCargaGeralTaskActivity(prCoContextExecution, prTransactionName);		
		aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
		aRealizarFluxoNavioCargaGeralTask = new TratarFluxoModalCargaGeralTaskActivity(prCoContextExecution, prTransactionName);
		aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);
		aIdemMercadoriaSpecification = new IdemMercadoriaSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		List<NotaFluxoCargaGeralDTO> lColNotasFluxo = aCoQueryObject.fromType(NotaFluxoCargaGeralDTO.class);
		if (lColNotasFluxo.isEmpty()) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		} else {
			aNotaFluxoCargaGeralDTO = lColNotasFluxo.get(0); 
			if(aNotaFluxoCargaGeralDTO.getListaNotasIds() == null || aNotaFluxoCargaGeralDTO.getListaNotasIds().length == 0) {
				this.aCoMessageList.add(aCoLocalization.getMessage("erroNotaFiscalNaoSelecionada", KDType.kdError));
			}
		}
		return !withError();
	}

	@Override
	protected boolean preConditional() {	
		if(aNotaFluxoCargaGeralDTO.getComposicaoId() == null) 
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));

		if(withError()) return false;

		Composicao lComposicao = aComposicaoSpecification.findById(aNotaFluxoCargaGeralDTO.getComposicaoId());
		if(lComposicao == null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrComposicao", KDType.kdError));
		}

		if(!withError() && lComposicao.getTermino() != null) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgErrComposicaoJaTerminada", KDType.kdError));
		}		

		return !withError();
	}

	@Override
	protected boolean semantic() {

		for(int i = 0 ; i < aNotaFluxoCargaGeralDTO.getListaNotasIds().length ; i ++) {
			Long lNotaFiscalId = aNotaFluxoCargaGeralDTO.getListaNotasIds()[i];

			aNotaFluxoCargaGeralDTO.setNotaFiscalId(lNotaFiscalId);

			salvarRegistroProcessamentoNota(aNotaFluxoCargaGeralDTO);
			if(withError()) break;

			aHashMap.clear();
			aHashMap.put("grupoMercadoriaId", lNotaFiscalId);
			List<Mercadoria> lColMercadoria = aMercadoriaSpecification.findByFilter(aHashMap);

			if(lColMercadoria.isEmpty()) {
				this.aCoMessageList.add(aCoLocalization.getMessage("erroNotaSemMercadoria", KDType.kdError));
				break;
			}

			for(Mercadoria merc : lColMercadoria){
				IdemMercadoria lEtiquetaMercadoria = getEtiquetaMercadoria(merc.getId());
				if(withError()) break;
				gerarMovimentacaoOut(merc.getId(), merc.getQtd(), lEtiquetaMercadoria);
				if(withError()) break;
				realizarEmbarqueNavio(lNotaFiscalId, merc.getId(), merc.getQtd(), lEtiquetaMercadoria);
				if(withError()) break;			
			}	        
			if(withError()) break;	

		}		
		return !withError();
	}

	private void gerarMovimentacaoOut(Long prMercadoriaId, Integer prQtd, IdemMercadoria prEtiqueta) {
		MovimentacaoDTO lMovimentacaoDTO = new MovimentacaoDTO();
		lMovimentacaoDTO.setDispositivoFisicoId(aNotaFluxoCargaGeralDTO.getDispositivoId());
		lMovimentacaoDTO.setFluxoId(aNotaFluxoCargaGeralDTO.getFluxoId());
		lMovimentacaoDTO.setEndereco("1OUT"); 	//	lMovimentacaoDTO.setc isContainer: false isContainer: false
		lMovimentacaoDTO.setMercadoriaId(prMercadoriaId);
		lMovimentacaoDTO.setQtd(prQtd);
		lMovimentacaoDTO.setIdemMercadoriaId(prEtiqueta.getId());
		lMovimentacaoDTO.setTransporte(aNotaFluxoCargaGeralDTO.getViewtransporteId());
		if (!aManutenirMovimentacaoTaskActivity.Do(lMovimentacaoDTO, KDPersistence.kdInsert)) {
			this.aCoMessageList.addAll(aManutenirMovimentacaoTaskActivity.aCoMessageList);
		}		
	}

	private void realizarEmbarqueNavio(Long prNotaFiscalId, Long prMercadoriaId, Integer prQtd, IdemMercadoria prEtiqueta) {		
		ExFluxoModalCargaGeralDTO ldto = new ExFluxoModalCargaGeralDTO();
		ldto.setFluxoId(aNotaFluxoCargaGeralDTO.getFluxoId());
		ldto.setFila(aNotaFluxoCargaGeralDTO.getFila());		
		ldto.setDispositivoFisicoId(aNotaFluxoCargaGeralDTO.getDispositivoId());
		ldto.setTipoES(KDTipoESO.kdSaida.ordinal());        
		ldto.setClasseCarga(KDClasseCarga.kdCarga);
		ldto.setTransporte(aNotaFluxoCargaGeralDTO.getViewtransporteId());        
		ldto.setGrupoMercadoriaId(prNotaFiscalId);
		ldto.setId(prMercadoriaId);
		ldto.setQtd(prQtd);
		ldto.setOrigemCarga(0);
		ldto.setExIdemtificador(prEtiqueta.getCodigo());

		CoQueryObject lCQO = new CoQueryObject();
		lCQO.add(ldto);

		if (!aRealizarFluxoNavioCargaGeralTask.Do(lCQO)) {
			this.aCoMessageList.addAll(aRealizarFluxoNavioCargaGeralTask.aCoMessageList);
		}
	}
	
	private IdemMercadoria getEtiquetaMercadoria(Long prMercadoriaId) {
		aHashMap.clear();
		aHashMap.put("mercadoriaId", prMercadoriaId);        
		List<IdemMercadoria> lColIdemtificador = aIdemMercadoriaSpecification.findByFilter(aHashMap);

		if(lColIdemtificador.isEmpty()) {
			this.aCoMessageList.add(aCoLocalization.getMessage("kdErrorIdemtificador", KDType.kdError));
			return null;
		}
		
		if(lColIdemtificador.size() > 1) {
			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Existe mais de uma etiqueta para essa mercadoria. Somente uma (etiqueta) é necessária"));
			return null;
		}
		
		return lColIdemtificador.get(0);
	}

	private void salvarRegistroProcessamentoNota(NotaFluxoCargaGeralDTO prNotaFluxoCargaGeralDTO) {
		if(!aNotaFluxoCargaTask.Do(prNotaFluxoCargaGeralDTO, KDPersistence.kdInsert)){
			this.aCoMessageList.addList(aNotaFluxoCargaTask.aCoMessageList);
		}
	}

	public void Do(CoQueryObject prCoQueryObject) {
		aCoQueryObject = prCoQueryObject;	
		action(aTransactionName);
	}

}
