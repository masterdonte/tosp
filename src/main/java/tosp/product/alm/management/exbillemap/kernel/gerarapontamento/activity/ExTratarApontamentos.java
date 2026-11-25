package tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria.KDParametroTarifa;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuariaSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TotalClienteDTO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;

public class ExTratarApontamentos{
	
	private NavioMovimentoSpecification aNavioMovSpec;
	private TarifaPortuariaSpecification aTarifaPortuariaSpec;
	private BillEmapSpecification aBillEmapSpecification;
	
	private NavioMovimento aViagem;
	
	private TarifaPortuaria aTarifa;
	
	private OperacaoModal aOperacaoModal;
	
	public ExTratarApontamentos(CoContextExecution prCoContextExecution, String prTransactionName, String prConstante, OperacaoModal prOperacaoModal, Long prViagemId) {
		aTarifaPortuariaSpec = new TarifaPortuariaSpecification(prCoContextExecution, prTransactionName);
		aBillEmapSpecification = new BillEmapSpecification(prCoContextExecution, prTransactionName);
		aNavioMovSpec = new NavioMovimentoSpecification(prCoContextExecution, prTransactionName);	
		aTarifa = aTarifaPortuariaSpec.findByUniqueField("constante", prConstante);
		aViagem = aNavioMovSpec.findById(prViagemId);
		aOperacaoModal = prOperacaoModal;
	}
	
	public TarifaPortuaria getTarifa(String prConstante) {
		return aTarifaPortuariaSpec.findByUniqueField("constante", prConstante);
	}
	
	public TarifaPortuaria getTarifa() {
		return aTarifa;
	}
	
	public KDParametroTarifa getParametroTarifa() {
		return aTarifa.getParametroTarifa();
	}
	
	public kdPerfilOO getRespDefault() {
		return aTarifa.getResponsavelDefault();
	}
	
	public NavioMovimento getViagem() {
		return aViagem;
	}
	
	public List<BigDecimal> getObjetosDeApontamento() {
		List<BigDecimal> lResult = null;
		
		kdPerfilOO lResponsavel = aTarifa.getResponsavelDefault();
		
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdNavio)) {
			if(lResponsavel.equals(kdPerfilOO.AGENCIA) || lResponsavel.equals(kdPerfilOO.CARRIER)) {
				Long lOOId = getAgenteOrCarrierFromViagem();
				lResult = Arrays.asList(new BigDecimal(lOOId));
			}
			if(lResponsavel.equals(kdPerfilOO.CLIENTE)) {
				lResult = aBillEmapSpecification.getClientesDaViagem(aViagem.getId()).subList(0, 1);
			}
			
			if(lResponsavel.equals(kdPerfilOO.OPERADORMODAL)) {
				lResult = aBillEmapSpecification.getOperadoresDaViagem(aViagem.getId(), null).subList(0, 1);
			}
		}
		
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdCliente)) {
			lResult = aBillEmapSpecification.getClientesDaViagem(aViagem.getId());
		}
		
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdMercadoria)) {
			lResult = aBillEmapSpecification.getGruposMercadoriaDaViagem(aViagem.getId());
		}
		
		return lResult;
	}
	
	public Long getResponsavel(Long prObjetoId) {
		Long lResult = null;
		
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdNavio)) {
			lResult = prObjetoId;
		}
		
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdCliente)) {
			if(aTarifa.getResponsavelDefault().equals(kdPerfilOO.AGENCIA) || aTarifa.getResponsavelDefault().equals(kdPerfilOO.CARRIER)) {
				lResult = getAgenteOrCarrierFromViagem();
			}
			
			if(aTarifa.getResponsavelDefault().equals(kdPerfilOO.CLIENTE)) {
				lResult = prObjetoId;
			}
			
			if(aTarifa.getResponsavelDefault().equals(kdPerfilOO.OPERADORMODAL)) {
				// prObjetoId é o id do cliente carregados em getObjetosDeApontamentos
				List<BigDecimal> lOperadores = aBillEmapSpecification.getOperadoresDaViagem(aViagem.getId(), prObjetoId);
				lResult = lOperadores.get(0).longValue();
			}
		}
		
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdMercadoria)) {
			if(aTarifa.getResponsavelDefault().equals(kdPerfilOO.AGENCIA) || aTarifa.getResponsavelDefault().equals(kdPerfilOO.CARRIER)) {
				lResult = getAgenteOrCarrierFromViagem();
			}
			
			if(aTarifa.getResponsavelDefault().equals(kdPerfilOO.CLIENTE)) {
				lResult = aBillEmapSpecification.getClienteFromGM(prObjetoId); 
			}
			
			if(aTarifa.getResponsavelDefault().equals(kdPerfilOO.OPERADORMODAL)) {
				lResult = aBillEmapSpecification.getOperadorFromGM(prObjetoId);
			}
		}
		
		return lResult;
	}
	
	public String getArqueacaoLiquidaNavio() {
		BigDecimal lArqLiq = aBillEmapSpecification.getArqueacaoLiquidaNavio(aViagem.getTransporteId());
		return lArqLiq.toString();
	}
	
	public Long getAgenteOrCarrierFromViagem(){
		return aTarifa.getResponsavelDefault().equals(kdPerfilOO.AGENCIA) ? aViagem.getAgenciaId(): aViagem.getCarrierId();
	}
	
	//Usado em GerarApontamentoAquaviarioTaskActivity e InfraEstruturaTerrestre
	public BigDecimal getTotalMovimentadoPorTipoCarga(Long prClienteId, Long prOperadorId, Long prGMId, List<Integer> prCargas){
		return aBillEmapSpecification.getTotalMovimentadoPorTipoCarga(aOperacaoModal.getId(), prClienteId, prOperadorId, prGMId, prCargas);
	}
	
	public BigDecimal getTotalPorParametroTab01(BigDecimal prObjetoId, List<Integer> prCargas) {
		BigDecimal lResult = null;
		KDParametroTarifa lParamTaf = aTarifa.getParametroTarifa();
		kdPerfilOO lRespDefault = aTarifa.getResponsavelDefault();
		
		if(lParamTaf.equals(KDParametroTarifa.kdNavio)) {
			lResult = getTotalMovimentadoPorTipoCarga(null, null, null, prCargas);
		}
		
		if(lParamTaf.equals(KDParametroTarifa.kdCliente)) {
			if(lRespDefault.equals(kdPerfilOO.AGENCIA) || lRespDefault.equals(kdPerfilOO.CARRIER)) {
				lResult = getTotalMovimentadoPorTipoCarga(null, null, null, prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.CLIENTE)) {
				lResult = getTotalMovimentadoPorTipoCarga(prObjetoId.longValue(), null, null, prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.OPERADORMODAL)){
				lResult = getTotalMovimentadoPorTipoCarga(null, prObjetoId.longValue(), null, prCargas);
			}
		}
		
		if(lParamTaf.equals(KDParametroTarifa.kdMercadoria)) {
			if(lRespDefault.equals(kdPerfilOO.AGENCIA) || lRespDefault.equals(kdPerfilOO.CARRIER)) {
				lResult = getTotalMovimentadoPorTipoCarga(null, null, prObjetoId.longValue(), prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.CLIENTE)) {
				Long lClienteId = aBillEmapSpecification.getClienteFromGM(prObjetoId.longValue());
				lResult = getTotalMovimentadoPorTipoCarga(lClienteId, null, prObjetoId.longValue(), prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.OPERADORMODAL)){
				Long lOperadorId = aBillEmapSpecification.getOperadorFromGM(prObjetoId.longValue());
				lResult = getTotalMovimentadoPorTipoCarga(null, lOperadorId, prObjetoId.longValue(), prCargas);
			}
		}
		
		return lResult;
	}
	
	public BigDecimal getTotalPorParametroTab03(BigDecimal prObjetoId, List<Integer> prCargas) {
		BigDecimal lResult = null;
		KDParametroTarifa lParamTaf = aTarifa.getParametroTarifa();
		kdPerfilOO lRespDefault = aTarifa.getResponsavelDefault();
		
		if(lParamTaf.equals(KDParametroTarifa.kdNavio)) {
			lResult = getTotalMovimentadoPorTipoCarga(null, null, null, prCargas);
		}
		
		if(lParamTaf.equals(KDParametroTarifa.kdCliente)) {
			if(lRespDefault.equals(kdPerfilOO.AGENCIA) || lRespDefault.equals(kdPerfilOO.CARRIER)) {
				lResult = getTotalMovimentadoPorTipoCarga(null, null, null, prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.CLIENTE)) {
				lResult = getTotalMovimentadoPorTipoCarga(prObjetoId.longValue(), null, null, prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.OPERADORMODAL)){
				lResult = getTotalMovimentadoPorTipoCarga(null, prObjetoId.longValue(), null, prCargas);
			}
		}
		
		if(lParamTaf.equals(KDParametroTarifa.kdMercadoria)) {
			if(lRespDefault.equals(kdPerfilOO.AGENCIA) || lRespDefault.equals(kdPerfilOO.CARRIER)) {
				lResult = getTotalMovimentadoPorTipoCarga(null, null, prObjetoId.longValue(), prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.CLIENTE)) {
				Long lClienteId = aBillEmapSpecification.getClienteFromGM(prObjetoId.longValue());
				lResult = getTotalMovimentadoPorTipoCarga(lClienteId, null, prObjetoId.longValue(), prCargas);
			}
			
			if(lRespDefault.equals(kdPerfilOO.OPERADORMODAL)){
				Long lOperadorId = aBillEmapSpecification.getOperadorFromGM(prObjetoId.longValue());
				lResult = getTotalMovimentadoPorTipoCarga(null, lOperadorId, prObjetoId.longValue(), prCargas);
			}
		}
		
		return lResult;
	}
	
	public List<TotalClienteDTO> getTotalCargaGeralPorCliente(Integer prCarga) {
		return aBillEmapSpecification.getTotalCargaGeralPorCliente(aOperacaoModal.getId(), prCarga, null);
	}
	
	public Long getClienteFatFromPedidoByTabela(TarifaPortuaria lTarifa, Long prResponsavelId) {
		return aBillEmapSpecification.getClienteFatIdFromPedidoAtracacao(aViagem.getId(), lTarifa.getId(), prResponsavelId);
	}
	
	public List<BigDecimal> getClienteFatByTipoCarga(Long prGMId, KDCarga prCarga, Long prResponsavelId) {
		List<BigDecimal> lResult = new ArrayList<BigDecimal>();
		if(prCarga.equals(KDCarga.kdGranelSolido) || prCarga.equals(KDCarga.kdGranelLiquido) ) {
			lResult = aBillEmapSpecification.getClienteFatIdFromGranelSolidoOuLiquido(prGMId, prResponsavelId);
		}
		if(prCarga.equals(KDCarga.kdCargaGeral) || prCarga.equals(KDCarga.kdCargaSolta) ) {
			lResult = aBillEmapSpecification.getClienteFatIdFromCargaGeralOuSolta(prGMId, prResponsavelId);
		}
		return lResult;
	}
	
	public BigDecimal getTotalPorParametroTabela07(Long prObjetoId) {
		Long lGMId = null;
		Long lClienteId = null;
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdCliente)) 	lClienteId = prObjetoId;
		if(aTarifa.getParametroTarifa().equals(KDParametroTarifa.kdMercadoria)) lGMId 	 = prObjetoId;
		return aBillEmapSpecification.getNonMechanizedNetWeight(aOperacaoModal.getId(), lClienteId, lGMId);
	}
}
