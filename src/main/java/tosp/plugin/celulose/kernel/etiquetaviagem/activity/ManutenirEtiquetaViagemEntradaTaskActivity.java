package tosp.plugin.celulose.kernel.etiquetaviagem.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagem;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntrada;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntradaDTO;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntradaResourceDTO;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntradaSpecification;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.model.Trem;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremSpecification;
import tosp.product.alm.nucleus.kernel.carga.model.Carga;
import tosp.product.alm.nucleus.kernel.carga.model.Carga.KDOrigem;
import tosp.product.alm.nucleus.kernel.carga.model.CargaSpecification;
import tosp.product.alm.nucleus.kernel.idemtificador.model.ExIdempotenciaESDTO;
import tosp.product.alm.nucleus.kernel.idemtificador.model.IdemMercadoria;
import tosp.product.alm.nucleus.kernel.idemtificador.model.IdemMercadoriaSpecification;
import tosp.product.alm.nucleus.kernel.liberacaotransporte.model.LiberacaoTransporte;
import tosp.product.alm.nucleus.kernel.liberacaotransporte.model.LiberacaoTransporteSpecification;
import tosp.product.alm.nucleus.segregated.registro.model.RegistroTransporte;
import tosp.product.alm.nucleus.segregated.registro.model.RegistroTransporteSpecification;

public class ManutenirEtiquetaViagemEntradaTaskActivity extends
CoMaintainTaskActivity<EtiquetaViagemEntrada, EtiquetaViagemEntradaDTO, EtiquetaViagemEntradaSpecification, CoResource, EtiquetaViagemEntradaResourceDTO> {

	private CargaSpecification aCargaSpecification = null;
	//private IdemtificarEntradaTaskActivity aIdemtificarEntradaTaskActivity = null;
	private IdemMercadoriaSpecification aIdemMercadoriaSpecification = null;
	//private IdemtificadorSpecification aIdemtificadorSpecification = null;
	private EtiquetaViagemSpecification aEtiquetaViagemSpecification = null;
	private RegistroTransporteSpecification aRegistroTransporteSpecification = null;
	private TremSpecification aTremSpecification = null;
	private TremMovimentoSpecification aTremMovimentoSpecification = null;
	private LiberacaoTransporteSpecification aLiberacaoTransporteSpecification = null;
	private EtiquetaViagem aEtiquetaViagem;

	public ManutenirEtiquetaViagemEntradaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, EtiquetaViagemEntrada.class, EtiquetaViagemEntradaDTO.class,
				EtiquetaViagemEntradaSpecification.class, CoResource.class, EtiquetaViagemEntradaResourceDTO.class);
		aCargaSpecification = new CargaSpecification(prCoContextExecution, prTransactionName);
		//aIdemtificarEntradaTaskActivity = new IdemtificarEntradaTaskActivity(prCoContextExecution, prTransactionName);
		aEtiquetaViagemSpecification = new EtiquetaViagemSpecification(prCoContextExecution, prTransactionName);
		aIdemMercadoriaSpecification = new IdemMercadoriaSpecification(prCoContextExecution, prTransactionName);
		//aIdemtificadorSpecification = new IdemtificadorSpecification(prCoContextExecution, prTransactionName);
		aRegistroTransporteSpecification = new RegistroTransporteSpecification(prCoContextExecution, prTransactionName);
		aTremSpecification = new TremSpecification(prCoContextExecution, prTransactionName);
		aTremMovimentoSpecification = new TremMovimentoSpecification(prCoContextExecution, prTransactionName);
		aLiberacaoTransporteSpecification = new LiberacaoTransporteSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {

		if (!aKDPersistence.equals(KDPersistence.kdSelect)) {
			aEtiquetaViagem = aEtiquetaViagemSpecification.findById(aDTO.getEtiquetaViagemId());
			if (aEtiquetaViagem == null) {
				this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
			}
		}

		return super.prepareTask();
	}

	@Override
	protected boolean semantic() {

		if (aKDPersistence.equals(KDPersistence.kdInsert)) {

			List<Carga> lCoCarga = aCargaSpecification.findByField("grupoMercadoriaId", aDTO.getNotaFiscalId());

			if (lCoCarga != null && lCoCarga.size() > 0) {
				for (Carga itemCarga : lCoCarga) {

					List<IdemMercadoria> lCoIdemMercadoria = aIdemMercadoriaSpecification.findByField("mercadoriaId", itemCarga.getId());
					TremMovimento lTremMovimento = getTransporteMovimentoVagao(itemCarga.getId(), aEtiquetaViagem.getTremMovimentoId());
					if (lTremMovimento == null)
						this.aCoMessageList.add(aCoLocalization.getMessage("notaFiscalSemVagao", KDType.kdError));

					if (lCoIdemMercadoria == null || lCoIdemMercadoria.size() == 0)
						this.aCoMessageList.add(aCoLocalization.getMessage("errorNotaFiscalSemEtiqueta", KDType.kdError));

					if(withError()) return false;

					for (IdemMercadoria itemIdemMercadoria : lCoIdemMercadoria) {

						ExIdempotenciaESDTO lExIdempotenciaESDTO = new ExIdempotenciaESDTO();
						lExIdempotenciaESDTO.setDispositivoFisicoId(aEtiquetaViagem.getDispositivoFisicoId());
						lExIdempotenciaESDTO.setTipoES(0); // TipoES de Entrada sempre
						lExIdempotenciaESDTO.setFluxoId(aEtiquetaViagem.getFluxoId());
						lExIdempotenciaESDTO.setTransporteMovimentoId(lTremMovimento.getId());
						lExIdempotenciaESDTO.setGrupoMercadoriaId(aDTO.getNotaFiscalId());
						lExIdempotenciaESDTO.setCargaId(itemCarga.getId());
						lExIdempotenciaESDTO.setQtd(itemIdemMercadoria.getQtd());
						//lExIdempotenciaESDTO.setQtdP(0);
						lExIdempotenciaESDTO.setCodigoAvaria("00"); // AVARIA PADRÃO
						//lExIdempotenciaESDTO.setForaPadrao(false);
						lExIdempotenciaESDTO.setObservacao("");
						lExIdempotenciaESDTO.setIdemtificador(itemIdemMercadoria.getCodigo());
						lExIdempotenciaESDTO.setIdemtificadorCliente(itemIdemMercadoria.getCodigoCliente());
						lExIdempotenciaESDTO.setFluxoCarga(1);// Transporte Movimento
						lExIdempotenciaESDTO.setOperacao(0L);// Entrada
						lExIdempotenciaESDTO.setQtdAvaria(aEtiquetaViagem.getQuantidadeAvaria());
						lExIdempotenciaESDTO.setConfirmacao(true);
						lExIdempotenciaESDTO.setTipo(1);
						
						lExIdempotenciaESDTO.setOrigem(KDOrigem.kdManifestado);

						//Plugin Descontinuado
						/*if (!aIdemtificarEntradaTaskActivity.Do(lExIdempotenciaESDTO)) {
							aCoMessageList.addAll(aIdemtificarEntradaTaskActivity.aCoMessageList);
							return false;
						}*/
					}

				}
			}

		}

		return super.semantic();

	}

	private TremMovimento getTransporteMovimentoVagao(Long cargaId, Long tremMovimentoId) {

		TremMovimento lTremMovimento = null;
		aHashMap.clear();
		aHashMap.put("mercadoriaId", cargaId);
		List<LiberacaoTransporte> lCoLiberacaoTransporte = aLiberacaoTransporteSpecification.findByFilter(aHashMap);
		if (lCoLiberacaoTransporte != null && lCoLiberacaoTransporte.size() > 0) {
			aHashMap.clear();
			aHashMap.put("liberacaoTransporteId", lCoLiberacaoTransporte.get(0).getId());
			List<RegistroTransporte> lCoRegistroTransporte = aRegistroTransporteSpecification.findByFilter(aHashMap);
			for (RegistroTransporte itemRegistroTranporte : lCoRegistroTransporte) {
				Trem lTrem = aTremSpecification.findById(itemRegistroTranporte.getTransporteId());
				if (lTrem.getTipo().equals(Trem.KDTipo.kdVagao)) {
					aHashMap.clear();
					aHashMap.put("tremId", lTrem.getId());
					aHashMap.put("tremMovimentoId", tremMovimentoId);
					List<TremMovimento> lCoTremMovimento = aTremMovimentoSpecification.findByFilter(aHashMap);
					for (TremMovimento tremMov : lCoTremMovimento) {
						if (tremMov.getChegada() != null && tremMov.getSaida() == null) {
							lTremMovimento = tremMov;
							break;
						}
					}
				}
			}
		}

		return lTremMovimento;
	}

	
}