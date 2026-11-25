package tosp.product.alm.management.exbillemap.cohesivemechanism.utils;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import org.beanio.stream.csv.CsvParserConfiguration;
import org.beanio.stream.csv.CsvWriter;

import tosp.common.abm.generic.evento.model.TipoEvento;
import tosp.common.abm.generic.evento.model.TipoEventoSpecification;
import tosp.common.amm.generic.template.model.TemplateMensagem;
import tosp.common.amm.generic.template.model.TemplateMensagemSpecification;
import tosp.common.amm.kernel.mensagem.activity.GerarMensagemInstanciaTaskActivity;
import tosp.common.amm.kernel.mensagem.model.MensagemInstancia;
import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;

public class MensagemInstanciaFaturamentoContainer extends CoTaskActivity implements IMensagemInstanciaFaturamento{

	private final String aCodigoTipoEvento = "CNTFAT";
	private final String aDataFaturamento;
	private HashMap<Long, List<String[]>> aHashMapApontamentos;
	private List<TemplateMensagem> aListTemplateMensagem;	
	private List<Usuario> aListDestinarios;
	private File aFileTemp = null;

	public MensagemInstanciaFaturamentoContainer(CoContextExecution prCoContextExecution, String prTransactionName, HashMap<Long, List<String[]>> prHashMapApontamentos, String prDataFat) {
		super(prCoContextExecution, prTransactionName);		
		aHashMapApontamentos= prHashMapApontamentos;
		aListTemplateMensagem = getListTemplateMensagem();	
		aDataFaturamento = prDataFat;
	}

	@Override
	public void enviarNotificacao() throws Exception {
		HashMap<String, String> lHashPrams = getParametros();
		if (aListTemplateMensagem != null && aListTemplateMensagem.size() > 0 && lHashPrams != null) {
			for (TemplateMensagem itemTemplateMensagem : aListTemplateMensagem) {
				enviarMensagemInstancia(itemTemplateMensagem, lHashPrams);
			}
		}		
	}

	@Override
	public void setDestinatarios(List<Usuario> prDestinatarios) {
		aListDestinarios= prDestinatarios;
	}

	private List<TemplateMensagem> getListTemplateMensagem() {
		TipoEventoSpecification lTipoEventoSpecification = new TipoEventoSpecification(aCoContextExecution, aTransactionName);
		TipoEvento lTipoEvento = lTipoEventoSpecification.findByUniqueField("codigo", aCodigoTipoEvento);

		List<TemplateMensagem> lCoTemplateMensagem = null;
		if (lTipoEvento != null) {
			aHashMap.clear();
			aHashMap.put("tipoEventoId", lTipoEvento.getId());
			TemplateMensagemSpecification lTemplateMensagemSpecification = new TemplateMensagemSpecification(aCoContextExecution, aTransactionName);
			lCoTemplateMensagem = lTemplateMensagemSpecification.findByFilter(aHashMap);

		}
		return lCoTemplateMensagem;
	}

	private boolean enviarMensagemInstancia(TemplateMensagem lTemplateMensagem, HashMap<String, String> prHashParametros) throws Exception {		
		MensagemInstancia lMensagemInstancia = new MensagemInstancia();
		lMensagemInstancia.setParametros(CoJSON.toJSONFast(prHashParametros));
		lMensagemInstancia.setTemplateMensagemId(lTemplateMensagem.getId());

		GerarMensagemInstanciaTaskActivity lGerarMensagemInstanciaTaskActivity = new GerarMensagemInstanciaTaskActivity(aCoContextExecution, aTransactionName);
		if (aListDestinarios != null) {
			lGerarMensagemInstanciaTaskActivity.Do(lMensagemInstancia, aListDestinarios);
		} else {
			lGerarMensagemInstanciaTaskActivity.Do(lMensagemInstancia);
		}

		if (lGerarMensagemInstanciaTaskActivity.aCoMessageList.withError()) {
			throw new Exception(lGerarMensagemInstanciaTaskActivity.aCoMessageList.getstMessage(";"));
		}

		if(aFileTemp != null) aFileTemp.delete();

		return !withError();
	}

	@Override
	public HashMap<String, String> getParametros() throws IOException {		
		if(!aCodigoTipoEvento.equals("CNTFAT") || aHashMapApontamentos.isEmpty()) return null;		
		String lFileName = gerarNomeAndArquivo();
		HashMap<String, String> lHashMap = new HashMap<>();	
		String lMsg = "Segue em anexo o arquivo com detalhes dos apontamentos gerados dos containers saídos no dia " + aDataFaturamento;
		lHashMap.put("detalheApontamentos", lMsg);
		lHashMap.put("peArquivos", lFileName);
		return lHashMap;
	}

	public String gerarNomeAndArquivo() throws IOException {
		String lFileName = "/var/arquivos_tos/repositorio_aft/bkp/email/CTNRS_" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + ".csv";		
		String[] lTitle = {"APONTAMENTO","CLIENTE FINANCEIRO","CONTAINER","CARGA","SERVICO","DIAS ARMZ","ENTRADA","SAIDA", "MODALIDADE", "CTAS/CTE", "DESPACHANTE", "USUARIO", "NAVIO-VIAGEM", "BL"};
		aFileTemp = new File(lFileName);			
		PrintWriter lWriter = new PrintWriter(aFileTemp, "ISO-8859-1");
				
		CsvParserConfiguration csvConfig = new CsvParserConfiguration();
		csvConfig.setDelimiter(';');
		
		CsvWriter lCsvWriter = new CsvWriter(lWriter, csvConfig);
		lCsvWriter.write(lTitle);
		
		for(Entry<Long, List<String[]>> entry: aHashMapApontamentos.entrySet()) {				
			for (String[] row: entry.getValue())
				lCsvWriter.write(row);
		}
		
		lCsvWriter.close();
		return lFileName;
	}

}

