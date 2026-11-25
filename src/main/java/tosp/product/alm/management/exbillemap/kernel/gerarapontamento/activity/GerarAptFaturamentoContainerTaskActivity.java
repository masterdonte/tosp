package tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.time.DateUtils;

import tosp.common.abm.generic.evento.model.PropriedadeEvento;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;//
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.product.alm.management.bill.generic.servicofinanceiro.model.ServicoFinanceiro;
import tosp.product.alm.management.bill.kernel.apontamento.activity.GerarApontamentoTaskActivity;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.cohesivemechanism.utils.IMensagemInstanciaFaturamento;
import tosp.product.alm.management.exbillemap.cohesivemechanism.utils.MensagemInstanciaFaturamentoContainer;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ClientesBillDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.InfoDocumentalMercadoriaDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TmvOpmDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModalidade;

public class GerarAptFaturamentoContainerTaskActivity extends GerarApontamentoTaskActivity {	

	private Date aDataFaturamento;	
	private List<Mercadoria> aMercadorias = null;
	private BillEmapSpecification aBillEmapSpec = null;
	private ServicoFinanceiro aServicoFinTabelaVII = null;	
	private HashMap<Long, List<String[]>> hashApontamentos = null;
	private final DateFormat aFormatter = new SimpleDateFormat("dd/MM/yyyy");

	public GerarAptFaturamentoContainerTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		hashApontamentos = new HashMap<Long, List<String[]>>();
		aBillEmapSpec = new BillEmapSpecification(prCoContextExecution, prTransactionName);			
	}

	@Override
	protected boolean preConditional() {
		if (!super.preConditional()) return false;
		
		aDataFaturamento = getDataParaProcessamento();
		Date lDataProcessFim = DateUtils.addMilliseconds(aDataFaturamento, 86399999);
		aMercadorias = aBillEmapSpec.findContainersSaidos(aDataFaturamento, lDataProcessFim);

		aServicoFinanceiro = aServicoFinanceiroSpecification.findByUniqueField("CONSTANTE", ConstantBILLEmap.CS_TABELA_V);
		if (aServicoFinanceiro == null) {
			aCoMessageList.add(aCoLocalization.getMessage("ErrorServicoFinanceiroNotFound", KDType.kdError));
		}

		aServicoFinTabelaVII = aServicoFinanceiroSpecification.findByUniqueField("CONSTANTE", ConstantBILLEmap.CS_TABELA_VII_CC);
		if (aServicoFinTabelaVII == null) {
			aCoMessageList.add(aCoLocalization.getMessage("ErrorServicoFinanceiroNotFound", KDType.kdError));
		}
				
		if(aMercadorias.size() == 0)
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdWarning, "Nenhum apontamento a ser gerado!"));
		
		return !aCoMessageList.withError();
	}

	@Override
	protected boolean semantic() {		
		for (int i = 0 ; i < aMercadorias.size() && i < 50 ; i ++) {									
			gerarTabelaV(aMercadorias.get(i));
			gerarTabelaVIICC(aMercadorias.get(i));
			if(withError()) break;			
		}
		return super.semantic();
	}
	
	@Override
	protected boolean posConditional() {
		if(aMercadorias.size() > 0) {
			int lTam = aMercadorias.size() > 50 ?  50 : aMercadorias.size();
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, "Foram gerados apontamentos de " + lTam + " mercadoria(s)."));
		}
		return super.posConditional();
	}

	private void gerarTabelaV(Mercadoria prMerc) {			
		int lPeriodo = getPeriodoArmaz(prMerc);
		if(lPeriodo <= 0) return; // checa se ta no freetime. Se tiver passa pro próximo;

		BigDecimal lValor= getValorTarifa(prMerc);

		int lCount = 0 ;
		if(lPeriodo > 1) {				
			persistirApontamentoTabelaV(prMerc, ++lCount, 1, lValor);
			lPeriodo --; // Diminuindo o periodo depois do primeiro.
		}
		persistirApontamentoTabelaV(prMerc, ++lCount, lPeriodo, lValor);
	}

	private void persistirApontamentoTabelaV(Mercadoria prMerc, int prNroPeriodo, Integer prQtdPeriodo, BigDecimal prValor){
		String lTipo = prNroPeriodo == 1 ? "PRIMEIRO PERIODO": "DEMAIS PERIODOS";		
		persistirApontamento(prMerc, aServicoFinanceiro.getId(), getDiscriminadorApontamento(prMerc, lTipo));		
		if(withError()) return;		
		persistirPropriedadeEvento("VLR_TABELAVD", prValor.toString());
		if(withError()) return;
		persistirPropriedadeEvento("PERIODOD", prQtdPeriodo.toString());
	}

	private void gerarTabelaVIICC(Mercadoria prMerc) {
		if(prMerc.getCarga().ordinal() != KDCarga.kdContainerCheio.ordinal()) return;		
		persistirApontamento(prMerc, aServicoFinTabelaVII.getId(), getDiscriminadorApontamento(prMerc, "PESAGEM"));
		if(withError()) return;
		persistirPropriedadeEvento("QTD_MOVIMENTADA_CCD", prMerc.getPlr().toString());
	}
	
	private String getDiscriminadorApontamento(Mercadoria prMercadoria, String tipo) {
		String lMod = prMercadoria.getModalidade().getView("bill");		
		String lCat = prMercadoria.getCategoria().getView("bill");
		String lCar = prMercadoria.getCarga().getView("bill");
		return lMod + " - " + lCat + " - " + tipo + " - " + prMercadoria.getNome() + " - " + lCar;
	}

	private void persistirApontamento(Mercadoria prMercadoria, Long prServicoFinanceiroId, String prDesc){		
		ClientesBillDTO lClientesBill = aBillEmapSpec.getClientesBillContainer(prMercadoria.getId());
		TmvOpmDTO lObjetoDTO = aBillEmapSpec.getTmvOpmFromMercadoria(prMercadoria.getId());
		aApontamento.setId(null);
		aApontamento.setTransporteMovimentoId(lObjetoDTO.getTmvId());
		aApontamento.setOperacaoModalId(lObjetoDTO.getOpmId());
		aApontamento.setServicoFinanceiroId(prServicoFinanceiroId);
		aApontamento.setMercadoriaId(prMercadoria.getId());
		aApontamento.setOrganizacaoOperacionalIdOpe(lClientesBill.getClienteId());		
		aApontamento.setOrganizacaoOperacionalIdFin(lClientesBill.getClienteFinId());
		aApontamento.setDiscriminador(prDesc);		
		if (!aTaskManutenirApontamento.Do(aApontamento, KDPersistence.kdInsert)) {			
			aCoMessageList.addAll(aTaskManutenirApontamento.aCoMessageList);			
		}
		prepareEmailApontamentos(prMercadoria, lClientesBill, prDesc);	
	}

	private void prepareEmailApontamentos(Mercadoria prMerc, ClientesBillDTO lClientes, String prDesc) {
		String lCarga = prMerc.getCarga().ordinal() == 0 ? "CTNR CHEIO" : "CTNR VAZIO";

		long lDiasArmz = TimeUnit.DAYS.convert(prMerc.getSaida().getTime() - prMerc.getEntrada().getTime(), TimeUnit.MILLISECONDS) + 1;

		List<String[]> lApontamentosList = new ArrayList<String[]>();
		if(hashApontamentos.containsKey(aApontamento.getOrganizacaoOperacionalIdFin())) {
			lApontamentosList = (ArrayList<String[]>) hashApontamentos.get(aApontamento.getOrganizacaoOperacionalIdFin());
		}

		InfoDocumentalMercadoriaDTO lInfoMerc = aBillEmapSpec.getInfoDocumentalMercadoria(prMerc);

		String[] line = { 
				aApontamento.getId().toString(), lClientes.getClienteFinIdoo() + " - " + lClientes.getClienteFinNome(), prMerc.getNome(), 
				lCarga, prDesc, String.valueOf(lDiasArmz), aFormatter.format(prMerc.getEntrada()), aFormatter.format(prMerc.getSaida()),
				prMerc.getModalidade().toString()
		};

		String[] helper = lInfoMerc != null ? lInfoMerc.getArray() : new String[] {"","","","",""};
		line = ArrayUtils.addAll(line, helper);

		lApontamentosList.add(line);
		hashApontamentos.put(aApontamento.getOrganizacaoOperacionalIdFin(), lApontamentosList);	
	}

	private Integer getPeriodoArmaz(Mercadoria prMerc) {
		boolean isDTA = aBillEmapSpec.isContainerDTA(prMerc.getId());
		int lFreeTime = isDTA ? 2 : prMerc.getCarga().ordinal() == 0 ? 15 : 5;

		Date lDataEntrada = DateUtils.truncate(prMerc.getEntrada(), Calendar.DAY_OF_MONTH); // Tirando as horas,minutos, segundos do dia		
		Date lDataSaida = DateUtils.truncate(prMerc.getSaida(), Calendar.DAY_OF_MONTH);		
		/*Exemplo 28/03/2022 a 12/04/2022 diferenca entre datas da 15, entretando ele ficou 16 dias... Entao ele deve ser taxado*/
		long lDias = TimeUnit.DAYS.convert(lDataSaida.getTime() - lDataEntrada.getTime(), TimeUnit.MILLISECONDS) - (lFreeTime - 1); // O dia de entrada conta
		//this.aDiasArmz = getDiasArmazenados(lDataEntrada, lDataSaida, prMerc.getCarga().ordinal() == 0);

		BigDecimal lDiasArm = new BigDecimal(lDias);
		BigDecimal lDezDias = new BigDecimal(10);		
		BigDecimal lResult = lDiasArm.divide(lDezDias, 0, RoundingMode.CEILING);				
		return lResult.intValue();		
	}
	
	private BigDecimal getValorTarifa(Mercadoria prMerc) {
		String lStrTarifa="";
		boolean isDTA = aBillEmapSpec.isContainerDTA(prMerc.getId());
		if(!isDTA) {
			int lIdxTarifa = prMerc.getModalidade().equals(KDModalidade.kdCabotagem) ? 2 : prMerc.getCategoria().ordinal();// categoria sempre vai ser 0 ou 1; KDCategoria => 0 - IMP, 1 - EXP; 2 - CBTAGM;
			lStrTarifa = ConstantBILLEmap.TARIFA_CONTAINER[prMerc.getCarga().ordinal()][lIdxTarifa]; // carga 0 - CC e 1 = CV
		}else {
			lStrTarifa = ConstantBILLEmap.TARIFA_CONTAINER[0][1]; //O valor de DTA será sempre o valor referente a EXP - LNG CURSO -- Paulo Vitor
		}
			
		return new BigDecimal(lStrTarifa);		
	}

	private void persistirPropriedadeEvento(String prChave, String prValor) {
		aPropriedadeEvento = new PropriedadeEvento();
		aPropriedadeEvento.setChave(prChave);
		aPropriedadeEvento.setValor(prValor);
		aPropriedadeEvento.setEventoId(aApontamento.getId());
		if (!aTaskPropriedadeEvento.Do(aPropriedadeEvento, KDPersistence.kdInsert)) {
			aCoMessageList.addAll(aTaskPropriedadeEvento.aCoMessageList);
		}
	}

	@Override
	protected void afterTask() {
		try {
			String lDataFat  = aFormatter.format(aDataFaturamento);
			IMensagemInstanciaFaturamento mensagemFaturamento = new MensagemInstanciaFaturamentoContainer(aCoContextExecution, aTransactionName, hashApontamentos, lDataFat);
			mensagemFaturamento.enviarNotificacao();
		}catch (Exception e) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, e.getMessage()));	
		}
	}

	public String getResult() {
		String lResult = super.getResult();
		return lResult;
	}

	private Date getDataParaProcessamento(){	
		Date lDateTemp = DateUtils.addDays(new Date(), -2);		
		Date lDataFaturamento = null;
		String lDataString = aParametros.getAsString(Object.class.getSimpleName(), "dataFaturamento");
		try {
			lDataFaturamento = aFormatter.parse(lDataString);			
		} catch (Exception e) {
			lDataFaturamento = null;			
		}
	
		Date lDataPadrao = (lDataFaturamento != null) ? lDataFaturamento: lDateTemp;
		return DateUtils.truncate(lDataPadrao, Calendar.DAY_OF_MONTH);
	}
	
}
