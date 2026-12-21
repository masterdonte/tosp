package tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import tosp.common.abm.generic.evento.model.PropriedadeEvento;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.product.alm.management.bill.kernel.apontamento.model.Apontamento;
import tosp.product.alm.management.bill.kernel.notacobranca.model.ItemCobranca;
import tosp.product.alm.management.bill.kernel.notacobranca.model.NotaCobranca;
import tosp.product.alm.management.bill.kernel.notacobranca.model.NotaCobrancaSpecification;
import tosp.product.alm.management.bill.kernel.notaespelho.model.NotaEspelho;
import tosp.product.alm.management.bill.kernel.notaespelho.model.NotaEspelhoSpecification;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ConfigServicoComercialDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.HelperUtils;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ServicoTospRm;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModalidade;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

@SuppressWarnings({"unchecked"})
public class ExValidarNotaEmapTaskActivity {

	private OperacaoModalSpecification aOperacaoModalSpec;
	private OrganizacaoOperacionalSpecification aOOSpec;
	private NotaCobrancaSpecification aNotaCobrancaSpec;
	private NotaEspelhoSpecification aNotaEspelhoSpec;
	private MercadoriaSpecification aMercadoriaSpec;
	private BillEmapSpecification aBillEmapSpec;
	private NavioSpecification aNavioSpec;

	private Navio aNavio;
	private FluxoGrupo aBerco;
	private NavioMovimento aViagem;
	private NotaEspelho aNotaEspelho;
	private NotaCobranca aNotaCobranca;
	private List<ItemCobranca> aListItens;
	private List<Apontamento> aListApts;
	private List<String> aDocumentos;
	private OrganizacaoOperacional aAgencia;
	private OrganizacaoOperacional aClienteFin;
	private OperacaoModal aOperacaoModal;
	private String aModalidade;
	private String aGraneisViagem;
	private boolean hasLinhaServico;

	private ServicoTospRm servicoTosRm = new ServicoTospRm();
	private final List<ServicoTospRm> aColServicoTospRm;
	private final List<ConfigServicoComercialDTO> aConfigServicosComerciais;
	private TipoCargaViagem aTipoCargaViagem;

	public enum TipoCargaViagem {SM, GL, GS, CV, CC, CG, CS};

	public ExValidarNotaEmapTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		aOperacaoModalSpec = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
		aNotaEspelhoSpec = new NotaEspelhoSpecification(prCoContextExecution, prTransactionName);		
		aBillEmapSpec = new BillEmapSpecification(prCoContextExecution, prTransactionName);
		aNavioSpec = new NavioSpecification(prCoContextExecution, prTransactionName);
		aOOSpec = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
		aMercadoriaSpec = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
		aNotaCobrancaSpec = new NotaCobrancaSpecification(prCoContextExecution, prTransactionName);
		aConfigServicosComerciais = aBillEmapSpec.getConfigServicosComerciais();
		aColServicoTospRm = servicoTosRm.carregarServicos();
	}

	public void init(NotaCobranca prNotaCobranca) throws Exception {
		aNotaCobranca = prNotaCobranca;
		aNotaEspelho = aNotaEspelhoSpec.findById(aNotaCobranca.getNotaEspelhoId());	
		aViagem = aBillEmapSpec.findTransporteMovimentoFromNota(aNotaCobranca.getId());
		aNavio = aNavioSpec.findById(aViagem.getTransporteId());
		aBerco = aBillEmapSpec.findBercoFromViagem(aViagem.getId());
		aAgencia = aOOSpec.findById(aViagem.getAgenciaId());
		aClienteFin = aOOSpec.findById(aNotaEspelho.getClienteId());
		aListItens = aBillEmapSpec.findItensCobrancaFromNota(aNotaCobranca.getId());
		aDocumentos = aBillEmapSpec.getDocumentosDaViagem(aNotaCobranca.getId());
		aModalidade = aViagem.getModalidade().equals(KDModalidade.kdCabotagem) ? "CBTAGM" : "LNGCRSO";			
		hasLinhaServico = aViagem.getLinhaServicoId() != null;
		aGraneisViagem = aBillEmapSpec.findGraneisFromViagem(aViagem.getId());

		int index = aBillEmapSpec.getTipoCargaViagem(aViagem.getId());
		aTipoCargaViagem = TipoCargaViagem.values()[index];
		setOperacaoModal();
	}

	private String getMemoriaCalcItens() {
		String result = "";
		for(ItemCobranca item : aListItens) {
			result += item.getMemoriaCalculo() + ";\n";
		}
		result = result.replace("<b>", "").replace("</b>", "").replace("<h5>", "").replace("</h5>", "").replace("<br>", "");
		return result;
	}

	private String getDocumentosViagem() {
		String result = "";
		for(String linha: aDocumentos)
			result += linha + ";\n";
		return result;
	}

	public String getObservacaoNota() {
		ArrayList<String> lParams = new ArrayList<String>();

		BigDecimal lTotalHoras = HelperUtils.getTotalHoras(aOperacaoModal.getAtracacao(), aOperacaoModal.getDesatracacao());

		lParams.add(aNavio.getNome());
		lParams.add(HelperUtils.getValorFormatado(new BigDecimal(aNavio.getVpComprimento())));
		lParams.add(HelperUtils.getDataFormatada(aOperacaoModal.getAtracacao(), true));
		lParams.add(HelperUtils.getDataFormatada(aOperacaoModal.getDesatracacao(), true));
		lParams.add(HelperUtils.getValorFormatado(lTotalHoras));
		lParams.add(aBerco.getNome());
		lParams.add(aAgencia.getNome());
		lParams.add(aModalidade);		
		lParams.add(aGraneisViagem);
		lParams.add(getMemoriaCalcItens());
		lParams.add(getDocumentosViagem());
		lParams.add(HelperUtils.getDataFormatada(getDataVencimento(), false));

		Object[] lArray = lParams.toArray(new Object[lParams.size()]);
		String lObservacao = String.format(ConstantBILLEmap.HIST_LONGO, lArray);
		lObservacao += StringUtils.isNotBlank(aNotaCobranca.getObservacao()) ? ("\n" + aNotaCobranca.getObservacao()) : "";
		lObservacao = lObservacao.substring(0, Math.min(lObservacao.length(), 4000));
		return lObservacao.toUpperCase();
	}

	private ConfigServicoComercialDTO getConfigServicoComercial(Long prServicoComercialId) {
	    for (ConfigServicoComercialDTO lConfig : aConfigServicosComerciais) {
	        if (lConfig.getServicoComercialId().equals(prServicoComercialId)) {
	            return lConfig;
	        }
	    }
	    return null;
	}

	public ServicoTospRm getServicoRm(ItemCobranca item) {
		ConfigServicoComercialDTO lConfig = getConfigServicoComercial(item.getServicoComercialId());				
		if (lConfig == null)
	        return null;
		
		List<ServicoTospRm> lFiltered = (List<ServicoTospRm>) CollectionUtils.select(aColServicoTospRm, new HelperUtils.PredicadoByCodigo(lConfig.getServicoFinanceiroId().intValue()));
		switch (lConfig.getConstante()) {
			case "CS_TABELA_I": return getCodigoTabI(lFiltered);
			case "CS_TABELA_II": return getCodigoTabII(lFiltered, item);
			case "CS_TABELA_III": return getCodigoTabIII(lFiltered, item.getApontamentoId());
			case "CS_TABELA_VII": return getCodigoTabVII(lFiltered, "GS");
			case "CS_TABELA_VII_CC": return getCodigoTabVII(lFiltered, "CC");
			case "CS_TABELA_VII_AM": return getCodigoTabVIIAM(lFiltered);
			default: return null;
		}

	}

	private ServicoTospRm getCodigoTabI(List<ServicoTospRm> prList){		
		Integer lDtwTon = aNavio.getVpPorte().intValue();	// Alterado para o porte do navio estar em toneladas 03/01/2021	-- 20/05/2022 adding intValue()

		if(aClienteFin.getNome().toUpperCase().contains("SUZANO")){
			if(aTipoCargaViagem == TipoCargaViagem.CG) {
				List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("SUZANO", "CG"));				
				List<ServicoTospRm> lColByModalidade = (List<ServicoTospRm>) CollectionUtils.select(lColCliente, new HelperUtils.PredicadoByModalidade(aModalidade));
				ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lColByModalidade, new HelperUtils.PredicadoByDWT(lDtwTon));
				return lResult;						
			}

			if(aTipoCargaViagem == TipoCargaViagem.GL && aGraneisViagem.contains("SODA")) {
				List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("SUZANO", "GL"));
				List<ServicoTospRm> lColByModalidade = (List<ServicoTospRm>) CollectionUtils.select(lColCliente, new HelperUtils.PredicadoByModalidade(aModalidade));
				ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lColByModalidade, new HelperUtils.PredicadoByDWT(lDtwTon));
				return lResult;
			}			
		}

		if(aClienteFin.getNome().toUpperCase().contains("VALE")){
			if(aTipoCargaViagem == TipoCargaViagem.CG) {
				List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("VALE", "CG"));				
				List<ServicoTospRm> lColByModalidade = (List<ServicoTospRm>) CollectionUtils.select(lColCliente, new HelperUtils.PredicadoByModalidade(aModalidade));
				ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lColByModalidade, new HelperUtils.PredicadoByDWT(lDtwTon));
				return lResult;					
			}

			if(aTipoCargaViagem == TipoCargaViagem.GS && aGraneisViagem.contains("COBRE")) {
				List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("VALE", "GS"));
				List<ServicoTospRm> lColByModalidade = (List<ServicoTospRm>) CollectionUtils.select(lColCliente, new HelperUtils.PredicadoByModalidade(aModalidade));
				ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lColByModalidade, new HelperUtils.PredicadoByDWT(lDtwTon));
				return lResult;
			}			
		}

		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "TEGRAM") && aTipoCargaViagem == TipoCargaViagem.GS){			
			List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("TEGRAM", aTipoCargaViagem.name()));
			List<ServicoTospRm> lColByModalidade = (List<ServicoTospRm>) CollectionUtils.select(lColCliente, new HelperUtils.PredicadoByModalidade(aModalidade));
			ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lColByModalidade, new HelperUtils.PredicadoByDWT(lDtwTon));
			return lResult;
		}

		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "VLI")) {
			if(aTipoCargaViagem == TipoCargaViagem.CG || aTipoCargaViagem == TipoCargaViagem.GS) {
				List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("VLI", aTipoCargaViagem.name()));
				List<ServicoTospRm> lColByModalidade = (List<ServicoTospRm>) CollectionUtils.select(lColCliente, new HelperUtils.PredicadoByModalidade(aModalidade));
				ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lColByModalidade, new HelperUtils.PredicadoByDWT(lDtwTon));
				return lResult;
			}
		}

		String lTipoCarga = (aTipoCargaViagem == TipoCargaViagem.GL && aGraneisViagem.contains("SODA")) ? "CT" : aTipoCargaViagem.name();

		List<ServicoTospRm> lColOutros = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", lTipoCarga));
		List<ServicoTospRm> lColByModalidade = (List<ServicoTospRm>) CollectionUtils.select(lColOutros, new HelperUtils.PredicadoByModalidade(aModalidade));
		ServicoTospRm lResult;
		if (!lTipoCarga.equals("CC") && !lTipoCarga.equals("CV")) {
			lResult = (ServicoTospRm) CollectionUtils.find(lColByModalidade, new HelperUtils.PredicadoByDWT(lDtwTon));	
		}else {
			lResult = lColByModalidade.get(0);
		}

		return lResult;
	}

	private ServicoTospRm getCodigoTabII(List<ServicoTospRm> prList, ItemCobranca item) {
		PropriedadeEvento aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "HORAS_EXTRAS_NAVIOD");
		BigDecimal lTotalHoras= HelperUtils.getTotalHoras(aOperacaoModal.getAtracacao(), aOperacaoModal.getDesatracacao());

		int tempo = lTotalHoras.compareTo(new BigDecimal(48)) <= 0 ? 48 : 50;
		String lModalidade = aModalidade;

		if(aPropEvt != null) { //Se tem a propriedade, é porque é maior que zero e o acordo deve estar preenchido. Se acordo for 0, o metodo retorna null;
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "ACORDO_EMAPD");
			lModalidade = aPropEvt != null ? "CACORDO": "SACORDO";
			tempo = 50;
		}

		if(aClienteFin.getNome().toUpperCase().contains("SUZANO")){
			if(aTipoCargaViagem == TipoCargaViagem.CG) {				
				List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("SUZANO", "CG"));	
				ServicoTospRm lResult = (ServicoTospRm)CollectionUtils.find(lColCliente, new HelperUtils.PredicadoByModalidadeAndTempo(lModalidade, tempo));		
				return lResult;						
			}

			if(aTipoCargaViagem == TipoCargaViagem.GL && aGraneisViagem.contains("SODA")) {
				List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("SUZANO", "GL"));
				ServicoTospRm lResult = (ServicoTospRm)CollectionUtils.find(lColCliente, new HelperUtils.PredicadoByModalidadeAndTempo(lModalidade, tempo));		
				return lResult;						
			}			
		}

		if(aClienteFin.getNome().toUpperCase().contains("VALE") && aTipoCargaViagem == TipoCargaViagem.GS && aGraneisViagem.contains("COBRE")){
			List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("VALE", "GS"));
			ServicoTospRm lResult = (ServicoTospRm)CollectionUtils.find(lColCliente, new HelperUtils.PredicadoByModalidadeAndTempo(lModalidade, tempo));		
			return lResult;				
		}

		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "TEGRAM") && aTipoCargaViagem == TipoCargaViagem.GS){			
			List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("TEGRAM", aTipoCargaViagem.name()));
			ServicoTospRm lResult = (ServicoTospRm)CollectionUtils.find(lColCliente, new HelperUtils.PredicadoByModalidadeAndTempo(lModalidade, tempo));		
			return lResult;	
		}

		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "VLI") &&  aTipoCargaViagem == TipoCargaViagem.GS) {			
			List<ServicoTospRm> lColCliente = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("VLI", aTipoCargaViagem.name()));
			ServicoTospRm lResult = (ServicoTospRm)CollectionUtils.find(lColCliente, new HelperUtils.PredicadoByModalidadeAndTempo(lModalidade, tempo));		
			return lResult;					
		}

		String lTipoCarga = aTipoCargaViagem.name();		
		if(aTipoCargaViagem == TipoCargaViagem.GL && aGraneisViagem.contains("SODA"))
			lTipoCarga = "CT";
		if(aTipoCargaViagem == TipoCargaViagem.CV || aTipoCargaViagem == TipoCargaViagem.CC)
			lTipoCarga = "C_";		
		if(lModalidade.equals("SACORDO") || lModalidade.equals("CACORDO"))
			lTipoCarga= "XX";

		List<ServicoTospRm> lColOutros = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", lTipoCarga));
		ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lColOutros, new HelperUtils.PredicadoByModalidadeAndTempo(lModalidade, tempo));		
		return lResult;		
	}

	private ServicoTospRm getCodigoTabIII(List<ServicoTospRm> prList, Long prApontamentoId){		
		PropriedadeEvento aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(prApontamentoId, "QTD");
		String lChave = aPropEvt.getChave();
		String lCarga = lChave.substring(lChave.length() - 3, lChave.length() - 1); // PEGANDO O CC OU CV OU GS OU GL OU CG conforme tem la em ConstantBILLEmap.DYNPROPS
		TipoCargaViagem lTipoCarga = TipoCargaViagem.valueOf(lCarga);

		if(aClienteFin.getNome().toUpperCase().contains("SUZANO") && ( lTipoCarga == TipoCargaViagem.CG || lTipoCarga == TipoCargaViagem.GL || lTipoCarga == TipoCargaViagem.CS ) ){			
			ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("SUZANO", lTipoCarga.name()));			
			return lResult;
		}

		if(aClienteFin.getNome().toUpperCase().contains("VALE") && ( 
				( lTipoCarga == TipoCargaViagem.GS && aGraneisViagem.contains("COBRE") ) || (lTipoCarga == TipoCargaViagem.CG || lTipoCarga == TipoCargaViagem.CS) ) ){
			ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("VALE", lTipoCarga.name()));			
			return lResult;			
		}

		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "TEGRAM") && lTipoCarga == TipoCargaViagem.GS){			
			ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("TEGRAM", lTipoCarga.name()));	
			return lResult;	
		}

		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "VLI") && ( lTipoCarga == TipoCargaViagem.CG || lTipoCarga == TipoCargaViagem.GS || lTipoCarga == TipoCargaViagem.CS) ) {			
			ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("VLI", lTipoCarga.name()));	
			return lResult;			
		}

		if(lTipoCarga == TipoCargaViagem.GL) {
			List<ServicoTospRm> lColOutros = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", lTipoCarga.name()));
			String lModalidade = aBillEmapSpec.isMercadoriaTransbordo(prApontamentoId) ? "ENTP" : "MERC" ;
			ServicoTospRm lResult = (ServicoTospRm)CollectionUtils.find(lColOutros, new HelperUtils.PredicadoByModalidade(lModalidade));
			return lResult;
		}

		if(lTipoCarga == TipoCargaViagem.CC || lTipoCarga == TipoCargaViagem.CV ) {
			List<ServicoTospRm> lColOutros = (List<ServicoTospRm>) CollectionUtils.select(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", lTipoCarga.name()));
			String lModalidade = hasLinhaServico ? "FOME" : "SEML" ;
			ServicoTospRm lResult = (ServicoTospRm)CollectionUtils.find(lColOutros, new HelperUtils.PredicadoByModalidade(lModalidade));
			return lResult;
		}

		ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", lTipoCarga.name()));		
		return lResult;
	}

	public ServicoTospRm getServicoTabV(ItemCobranca item) {		
		Apontamento lApontamento = (Apontamento) CollectionUtils.find(aListApts, new HelperUtils.PredicadoByApontamentoId(item.getApontamentoId()));
		
		ConfigServicoComercialDTO lConfig = getConfigServicoComercial(item.getServicoComercialId());				
		if (lConfig == null)
	        return null;
		
		List<ServicoTospRm> lFiltered = (List<ServicoTospRm>) CollectionUtils.select(aColServicoTospRm, new HelperUtils.PredicadoByCodigo(lConfig.getServicoFinanceiroId().intValue()));		
		
		Mercadoria lMercadoria = aMercadoriaSpec.findById(lApontamento.getMercadoriaId());		
		int lCategoria = lMercadoria.getCategoria().ordinal();
		String lCarga = lMercadoria.getCarga().equals(KDCarga.kdContainerCheio) ? "CC" : "CV";		
		ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(lFiltered, new HelperUtils.PredicadoByCategoriaAndCargaAndDesc(lCategoria, lCarga , lApontamento.getDiscriminador()));		
		return lResult;
	}

	private ServicoTospRm getCodigoTabVII(List<ServicoTospRm> prList, String pTipoCarga){
		//String lTipoCarga = (aTipoCargaViagem == TipoCargaViagem.CC || aTipoCargaViagem == TipoCargaViagem.CV ) ? "C_" : "G_";		
		ServicoTospRm lResult = (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", pTipoCarga));	
		return lResult;
	}

	private ServicoTospRm getCodigoTabVIIAM(List<ServicoTospRm> prList) {

		if(aClienteFin.getNome().toUpperCase().contains("SUZANO") ){			
			return (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("SUZANO", "XX"));			
		}
		if(aClienteFin.getNome().toUpperCase().contains("VALE") && aGraneisViagem.contains("COBRE") ){
			return (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("VALE", "XX"));
		}
		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "TEGRAM")){			
			return (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("TEGRAM", "XX"));		
		}
		if(aBillEmapSpec.hasOperadorStartsWithParams(aViagem.getId(), "VLI")) {			
			return (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("VLI", "XX"));						
		}
		if(aTipoCargaViagem == TipoCargaViagem.GL) {
			return (ServicoTospRm)CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", "GL"));			
		}		
		return (ServicoTospRm) CollectionUtils.find(prList, new HelperUtils.PredicadoByClienteAndCarga("OUTROS", "XX"));		

	}	

	public Map<String, BigDecimal> getPrecoUnitAndQuantidade(ItemCobranca item) {		
		ConfigServicoComercialDTO lConfig = getConfigServicoComercial(item.getServicoComercialId());
		String lConstante = lConfig == null ? null : lConfig.getConstante();
		
		BigDecimal lPrecoUnit = BigDecimal.ZERO;
		BigDecimal lMovimentado = BigDecimal.ZERO;
		PropriedadeEvento aPropEvt = null;
		String lDescChave = null;

		if ("CS_TABELA_I".equals(lConstante)) {
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "VLR_TABELAID");
			lPrecoUnit =  new BigDecimal(aPropEvt.getValor());
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "DWT_NAVIOD");
			lMovimentado = new BigDecimal(aPropEvt.getValor());			
		}

		if ("CS_TABELA_VII_AM".equals(lConstante)) {
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "VLR_TABELAVII_AMF");
			lPrecoUnit =  new BigDecimal(aPropEvt.getValor());			
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "QTD_MANOBRASD");				
			lMovimentado = new BigDecimal(aPropEvt.getValor());
		}

		if ("CS_TABELA_II".equals(lConstante)) {
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "VLR_TABELAIIF");
			lPrecoUnit =  new BigDecimal(aPropEvt.getValor());
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "TEMPO_OCUPACAO_NAVIOD");
			BigDecimal lHorasOper = new BigDecimal(aPropEvt.getValor());
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "LOA_NAVIOD");
			BigDecimal lLoaNavio = new BigDecimal(aPropEvt.getValor());
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "HORAS_EXTRAS_NAVIOD");
			BigDecimal lHorasExtras = aPropEvt == null ? BigDecimal.ZERO :  new BigDecimal(aPropEvt.getValor());
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "DIAS_EXTRASD");
			Integer lDias = aPropEvt == null ? 0 : Integer.parseInt(aPropEvt.getValor());
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "ACORDO_EMAPD");
			Integer lHasAcordo = aPropEvt == null ? 0 : Integer.parseInt(aPropEvt.getValor());

			BigDecimal lFator = new BigDecimal(1);		
			if(lDias.intValue() <= 0)			    // aValorTotal =  aValorTarifa * aLoaNavio * aTempoOcupacao + aValorTarifa * aLoaNavio * aAuxTemp
				lFator = BigDecimal.ZERO;		    // aValorTotal =  aValorTarifa * aLoaNavio (aTempoOcupacao + aAuxTemp) => aAuxTemp = aHorasExtras * (2 + lDias) * lFator 
			// Como é aValorTotal = aValorTarifa * lMovimentado
			if(lHasAcordo == 1)					    // lMovimentado = aLoaNavio (aTempoOcupacao + aAuxTemp)
				lDias = 0;			
			lFator = lHorasExtras.multiply(new BigDecimal(2 + lDias)).multiply(lFator);			
			lFator = lHorasOper.add(lFator);			
			lMovimentado = lLoaNavio.multiply(lFator);			
		}

		if ("CS_TABELA_V".equals(lConstante)) {
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "VLR_TABELAVD");
			lPrecoUnit =  new BigDecimal(aPropEvt.getValor());
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "PERIODOD");
			lMovimentado = new BigDecimal(aPropEvt.getValor());				
		}

		if ("CS_TABELA_III".equals(lConstante)) {
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "QTD");
			lMovimentado = new BigDecimal(aPropEvt.getValor());			
			lDescChave = aPropEvt.getChave();
			if(lDescChave.equals("QTD_MOVIMENTADA_CCD") || lDescChave.equals("QTD_MOVIMENTADA_CVD")) lDescChave = null;// Para não dividir por mil (Conversao em tonelada) 
			String lChaveValor = getChaveTabelaIII(aPropEvt.getChave());			
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), lChaveValor);
			lPrecoUnit =  new BigDecimal(aPropEvt.getValor());
		}

		if ("CS_TABELA_VII".equals(lConstante) || "CS_TABELA_VII_CC".equals(lConstante)) {
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "VLR_TABELAVII_PSGF");
			lPrecoUnit =  new BigDecimal(aPropEvt.getValor());			
			aPropEvt = aBillEmapSpec.findPropriedadeByEventoEChave(item.getApontamentoId(), "QTD");
			lMovimentado = new BigDecimal(aPropEvt.getValor());
			lDescChave = aPropEvt.getChave();	
		}

		if(!StringUtils.isEmpty(lDescChave)) 
			lMovimentado = lMovimentado.divide(new BigDecimal(1000));			

		Map<String, BigDecimal> lMap = new HashMap<String, BigDecimal>();
		lMap.put("precounit", lPrecoUnit);
		lMap.put("movimentado", lMovimentado);
		return lMap;
	}

	public String getChaveTabelaIII(String prChave) {
		final String lVarCC = hasLinhaServico ? "VLR_TABELAIII_FCF" : "VLR_TABELAIII_CCF";
		final String lVarCV = hasLinhaServico ? "VLR_TABELAIII_FVF" : "VLR_TABELAIII_CVF";
		Map<String, String> lMap = new HashMap<String, String>() {			
			{
				put("QTD_MOVIMENTADA_CCD", lVarCC);
				put("QTD_MOVIMENTADA_CVD", lVarCV);
				put("QTD_MOVIMENTADA_GLD", "VLR_TABELAIII_GLF");
				put("QTD_MOVIMENTADA_GSD", "VLR_TABELAIII_GSF");
				put("QTD_MOVIMENTADA_CGD", "VLR_TABELAIII_CGF");
				put("QTD_MOVIMENTADA_CSD", "VLR_TABELAIII_CSF");
			}
		};

		return lMap.get(prChave);
	}

	public OrganizacaoOperacional getClienteFin() {
		return aClienteFin;
	}

	public void setClienteFin(OrganizacaoOperacional aClienteFin) {
		this.aClienteFin = aClienteFin;
	}

	private void setOperacaoModal() throws Exception {
		aOperacaoModal = null;
		aListApts = aBillEmapSpec.findApontamentosFromNota(aNotaCobranca.getId());
		if(aListApts == null || aListApts.size() == 0) return;
		Long lOperacaoModalId = aListApts.get(0).getOperacaoModalId();
		if(lOperacaoModalId == null) throw new Exception("Operacao modal nao encontrada");
		aOperacaoModal = aOperacaoModalSpec.findById(lOperacaoModalId);;
	}

	public Navio getNavio() {
		return aNavio;
	}

	public FluxoGrupo getBerco() {
		return aBerco;
	}

	public NotaCobranca getNotaCobranca() {
		return aNotaCobranca;
	}

	public NotaCobranca getNotaCobrancaByNotaEspelho(Long prNotaEspelhoId) {
		return aNotaCobrancaSpec.findByUniqueField("notaEspelhoId", prNotaEspelhoId);
	}

	public OrganizacaoOperacional getAgencia() {
		return aAgencia;
	}

	public OperacaoModal getOperacaoModal() {
		return aOperacaoModal;
	}

	public List<ItemCobranca> getItensNota() {
		return aListItens;
	}

	public List<Apontamento> getApontamentos() {
		return aListApts;
	}

	public List<ServicoTospRm> getServicosTospRm() {
		return aColServicoTospRm;
	}
	
	public List<ConfigServicoComercialDTO> getConfigServicosComerciais() {
		return aConfigServicosComerciais;
	}

	public ServicoTospRm getServicoDiferencialPreco(int prCodigoTabela) {
		return  (ServicoTospRm) CollectionUtils.find(aColServicoTospRm, new HelperUtils.PredicadoByCodigoAndCarga(prCodigoTabela, "TM"));
	}

	private Date getDataVencimento() {
		Calendar cal = Calendar.getInstance();
		//conta o dia util a partir do dia seguinte e como 10 dias úteis é como se fossem 14 dias corridos, então soma 15 dias
		cal.add(Calendar.DAY_OF_MONTH, hasLinhaServico ? 30 : 15); 

		if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY)
			cal.add(Calendar.DAY_OF_MONTH, 2);

		if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY)
			cal.add(Calendar.DAY_OF_MONTH, 1);

		return cal.getTime();
	}

	public boolean isLinhaServico() {
		return hasLinhaServico;
	}

	public void updateNotas(boolean flag, String prResult) {				

		aNotaEspelho.setErroRetornoERP(null);
		aNotaEspelho.setNumeroNF(prResult);
		aNotaEspelho.setTags(null);
		aNotaEspelho.setEstado(NotaEspelho.KDEstado.kdEmitida.ordinal());

		aNotaCobranca.setNumeroNF(prResult);
		aNotaCobranca.setUpdated(new Date());
		aNotaCobranca.setEstado(NotaCobranca.KDEstado.kdIntegrada);

		if(flag == false) {
			aNotaEspelho.setErroRetornoERP(new Date());
			aNotaEspelho.setNumeroNF(null);
			aNotaEspelho.setTags(prResult);
			aNotaEspelho.setObservacao(prResult);
			aNotaEspelho.setEstado(NotaEspelho.KDEstado.kdCriticada.ordinal());
			aNotaCobranca.setEstado(NotaCobranca.KDEstado.kdCriticada);
			aNotaCobranca.setNumeroNF(null);
		}

		aBillEmapSpec.updateNotaEspelho(aNotaEspelho);
		aBillEmapSpec.updateNotaCobranca(aNotaCobranca);
	}

}
