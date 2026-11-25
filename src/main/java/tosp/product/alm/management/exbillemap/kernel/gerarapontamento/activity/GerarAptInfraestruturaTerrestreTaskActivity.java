package tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria;
import tosp.product.alm.management.bill.kernel.apontamento.activity.GerarApontamentoTaskActivity;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TotalClienteDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class GerarAptInfraestruturaTerrestreTaskActivity extends GerarApontamentoTaskActivity {

	private OperacaoModalSpecification aOperacaoModalSpecification;
	private OperacaoModal aOperacaoModal;
	private ExTratarApontamentos aTratarAponts;
	private boolean aHasApont;

	public GerarAptInfraestruturaTerrestreTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean preConditional() {
		if (!super.preConditional()) return false;

		Long lOperacaoModalId = aParametros.getAsLong(OperacaoModal.class.getSimpleName(), "id");
		Long lTransporteMovimentoId = aParametros.getAsLong(TransporteMovimento.class.getSimpleName(), "id");

		aOperacaoModal = aOperacaoModalSpecification.findById(lOperacaoModalId);
		aTransporteMovimento = aTransporteMovimentoSpecification.findById(lTransporteMovimentoId);

		aServicoFinanceiro = aServicoFinanceiroSpecification.findByUniqueField("CONSTANTE", ConstantBILLEmap.CS_TABELA_III);
		if (aServicoFinanceiro == null) {
			aCoMessageList.add(aCoLocalization.getMessage("ErrorServicoFinanceiroNotFound", KDType.kdError));
		}

		return !aCoMessageList.withError();
	}

	@Override
	protected boolean semantic() {
		if (!super.semantic()) return false;
		aTratarAponts = new ExTratarApontamentos(aCoContextExecution, aTransactionName, ConstantBILLEmap.CS_TABELA_III, aOperacaoModal, aTransporteMovimento.getId());
		aHasApont = false;
		
		tratarCargaGeral();
		tratarContainers();
		tratarGraneis();
		return !aCoMessageList.withError();
	}
	
	private void tratarCargaGeral() {
		List<TotalClienteDTO> lObjetoCargaGeral = aTratarAponts.getTotalCargaGeralPorCliente(KDCarga.kdCargaGeral.ordinal());
		List<TotalClienteDTO> lObjetoCargaSolta = aTratarAponts.getTotalCargaGeralPorCliente(KDCarga.kdCargaSolta.ordinal());
		
		for(TotalClienteDTO objeto : lObjetoCargaGeral) {
			if(objeto.getTotal().longValue() > 0) {
				persistirApontamento(objeto.getClienteId(), objeto.getClienteId(), KDCarga.kdCargaGeral, null);
			}
		}
		
		for(TotalClienteDTO objeto : lObjetoCargaSolta) {			
			if(objeto.getTotal().longValue() > 0) {
				persistirApontamento(objeto.getClienteId(),objeto.getClienteId(), KDCarga.kdCargaSolta, null);
			}
		}
	}

	private void tratarContainers() {
		TarifaPortuaria lTarifa = aTratarAponts.getTarifa(ConstantBILLEmap.CS_TABELA_I);
		Long lPagador = aTratarAponts.getViagem().getAgenciaId();// Pegando a agencia diretamente
		Long lClienteFin = aTratarAponts.getClienteFatFromPedidoByTabela(lTarifa, lPagador);//Nunca será null se o parametro for a Agencia(TABELA I)
		BigDecimal lTotalCC = aTratarAponts.getTotalMovimentadoPorTipoCarga(null, null, null, Arrays.asList( KDCarga.kdContainerCheio.ordinal() ));
		BigDecimal lTotalCV = aTratarAponts.getTotalMovimentadoPorTipoCarga(null, null, null, Arrays.asList( KDCarga.kdContainerVazio.ordinal() ));
		
		if(lTotalCC.intValue() > 0) {
			persistirApontamento(lClienteFin, lClienteFin, KDCarga.kdContainerCheio, null);
		}
		
		if(lTotalCV.intValue() > 0) {
			persistirApontamento(lClienteFin, lClienteFin, KDCarga.kdContainerVazio, null);			
		}
	}

	private void tratarGraneis() {
		if(aHasApont) return;
		
		List<KDCarga> lColCargas = Arrays.asList(KDCarga.kdGranelLiquido, KDCarga.kdGranelSolido);
		List<BigDecimal> lObjetos = aTratarAponts.getObjetosDeApontamento();

		for(BigDecimal lObjetoId : lObjetos) {
			for(KDCarga lCarga : lColCargas) {
				BigDecimal lTotalByCarga = aTratarAponts.getTotalPorParametroTab03(lObjetoId, Arrays.asList(lCarga.ordinal()));
				if(lTotalByCarga != null && lTotalByCarga.intValue() > 0) {
					Long lResponsavel = aTratarAponts.getResponsavel(lObjetoId.longValue());
					List<BigDecimal> lColClientes = aTratarAponts.getClienteFatByTipoCarga(lObjetoId.longValue(), lCarga, lResponsavel);
					persistirApontamento(lResponsavel, lColClientes.get(0).longValue(), lCarga, lObjetoId);											
				}
			}
		}
	}

	public void persistirApontamento(Long lResponsavel, Long lPagador, KDCarga lKdCarga, BigDecimal lGrupoMercadoriaId) {
		aHasApont = true;
		aApontamento.setId(null);
		aApontamento.setTransporteMovimentoId(aTransporteMovimento.getId());
		aApontamento.setServicoFinanceiroId(aServicoFinanceiro.getId());
		aApontamento.setOrganizacaoOperacionalIdOpe(lResponsavel);
		aApontamento.setOrganizacaoOperacionalIdFin(lPagador);
		aApontamento.setOperacaoModalId(aOperacaoModal.getId());
		aApontamento.setDiscriminador(lKdCarga.toString());
		
		if(lGrupoMercadoriaId != null)
			aApontamento.setGrupoMercadoriaId(lGrupoMercadoriaId.longValue());
		
		if (!aTaskManutenirApontamento.Do(aApontamento, KDPersistence.kdInsert)) {
			aCoMessageList.addAll(aTaskManutenirApontamento.aCoMessageList);
		}
	}

}