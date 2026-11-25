package tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity;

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
import tosp.product.alm.management.bill.kernel.apontamento.activity.GerarApontamentoTaskActivity;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ClientesBillDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.InfoDocumentalMercadoriaDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TmvOpmDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;

public class GerarAptFaturamentoDiversosTaskActivity extends GerarApontamentoTaskActivity {	

	private Date aDataFaturamento;	
	private List<Mercadoria> aMercadorias = null;
	private BillEmapSpecification aBillEmapSpec = null;
	private HashMap<Long, List<String[]>> hashApontamentos = null;
	private final DateFormat aFormatter = new SimpleDateFormat("dd/MM/yyyy");

	public GerarAptFaturamentoDiversosTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		hashApontamentos = new HashMap<Long, List<String[]>>();
		aBillEmapSpec = new BillEmapSpecification(prCoContextExecution, prTransactionName);			
	}
	
	// Realizar as devidas modificacoes uma vez que a classe foi copiada inteiramente do faturamento de containers

	@Override
	protected boolean preConditional() {
		if (!super.preConditional()) return false;
		
		aDataFaturamento = getDataParaProcessamento();
		Date lDataProcessFim = DateUtils.addMilliseconds(aDataFaturamento, 86399999);
		aMercadorias = aBillEmapSpec.findContainersSaidos(aDataFaturamento, lDataProcessFim);

		aServicoFinanceiro = aServicoFinanceiroSpecification.findByUniqueField("CONSTANTE", ConstantBILLEmap.CS_TABELA_VII_DV);
		if (aServicoFinanceiro == null) {
			aCoMessageList.add(aCoLocalization.getMessage("ErrorServicoFinanceiroNotFound", KDType.kdError));
		}
		
		//aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Erro gerado manualmente"));
		if(aMercadorias.size() == 0)
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdWarning, "Nenhum apontamento a ser gerado!"));
		
		return !aCoMessageList.withError();
	}

	@Override
	protected boolean semantic() {		
		for (int i = 0 ; i < aMercadorias.size() && i < 50 ; i ++) {									
			gerarTabela(aMercadorias.get(i));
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

	private void gerarTabela(Mercadoria prMerc) {
		if(prMerc.getCarga().ordinal() != KDCarga.kdContainerCheio.ordinal()) return;		
		persistirApontamento(prMerc, aServicoFinanceiro.getId(), getDiscriminadorApontamento(prMerc, "PESAGEM"));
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

	private void persistirPropriedadeEvento(String prChave, String prValor) {
		aPropriedadeEvento = new PropriedadeEvento();
		aPropriedadeEvento.setChave(prChave);
		aPropriedadeEvento.setValor(prValor);
		aPropriedadeEvento.setEventoId(aApontamento.getId());
		if (!aTaskPropriedadeEvento.Do(aPropriedadeEvento, KDPersistence.kdInsert)) {
			aCoMessageList.addAll(aTaskPropriedadeEvento.aCoMessageList);
		}
	}

	public String getResult() {
		String lResult = super.getResult();
		return lResult;
	}

	private Date getDataParaProcessamento() {
		//Date lDataFaturamento = aParametros.getAsDate(Object.class.getSimpleName(), "dataFaturamento", getLocale()); 19/10/2022 nao funciona
		//Calendar cal = Calendar.getInstance();
		//cal.set(Calendar.DAY_OF_MONTH, 13);
		//Date lDateTemp = cal.getTime();		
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
