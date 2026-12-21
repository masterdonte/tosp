package tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections.CollectionUtils;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import tosp.common.abm.generic.evento.model.TipoEvento;
import tosp.common.abm.generic.evento.model.TipoEventoSpecification;
import tosp.common.abm.kernel.mensagem.activity.TratadorEventoTaskActivity;
import tosp.common.amm.generic.template.model.TemplateMensagem;
import tosp.common.amm.generic.template.model.TemplateMensagemSpecification;
import tosp.common.amm.kernel.mensagem.activity.GerarMensagemInstanciaTaskActivity;
import tosp.common.amm.kernel.mensagem.model.MensagemInstancia;
import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.management.bill.kernel.notacobranca.model.ItemCobranca;
import tosp.product.alm.management.bill.kernel.notacobranca.model.NotaCobranca;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ClusterServicoRm;
import tosp.product.alm.management.exbillemap.kernel.model.utils.HelperUtils;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ModeloRM;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ModeloRM.Titmmov;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ModeloRM.Titmmovratccu;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ModeloRM.Tmov;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ModeloRM.Tmovratccu;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ServicoTospRm;

@SuppressWarnings("unchecked")
public class TEBillValidarNotaTaskActivity extends TratadorEventoTaskActivity {

	private final BigDecimal VALOR_MINIMO = new BigDecimal(250);	
	private String aCentroCustoRM;
	private String aUrlValidarNota;	
	private CoSettingSpecification aCoSettingSpecification;
	private ExValidarNotaEmapTaskActivity aExValidarNotasTask;
	private NotaCobranca aNotaCobranca;
	private Long aNotaEspelhoId;
	private String aResult;
	private boolean aEnvioEmailCriacao = false;
	private int aCodTabValMin = 0;

	private List<Titmmov> itens = new ArrayList<Titmmov>();
	private List<Titmmovratccu> itensCusteio = new ArrayList<Titmmovratccu>();

	public TEBillValidarNotaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aCoSettingSpecification = new CoSettingSpecification(prCoContextExecution, prTransactionName);
		aExValidarNotasTask = new ExValidarNotaEmapTaskActivity(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		CoSetting lCoSetting = aCoSettingSpecification.findByModuleKey("BILL", ConstantBILLEmap.EMAP_URL_KEY_VALIDARNF);
			
		if (lCoSetting == null)
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Constante de URL não encontrada"));
		
		aUrlValidarNota = lCoSetting.getValue();
		
		lCoSetting = aCoSettingSpecification.findByModuleKey("BILL", ConstantBILLEmap.EMAP_CENTRO_CUSTO_RM);
		
		if (lCoSetting == null)
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Centro de custo não cadastrado"));
		
		aCentroCustoRM = lCoSetting.getValue();

		String lParametros = aMensagem.getParametros() == null ? aMensagem.getParametrosExtensao() : aMensagem.getParametros();

		try {
			HashMap<?, ?> lMap = new ObjectMapper().readValue(lParametros, HashMap.class);
			Integer object = (Integer) lMap.get("entityId");
			aNotaEspelhoId = Long.valueOf(object);
			if (aNotaEspelhoId == null)
				throw new Exception();
		} catch (Exception e) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Modelo de JSON inválido."));
		}

		return !withError();
	}

	@Override
	protected boolean preConditional() {
		aNotaCobranca = aExValidarNotasTask.getNotaCobrancaByNotaEspelho(aNotaEspelhoId);

		if (aNotaCobranca == null) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Nota Cobrança não encontrada"));
			return false;
		}

		try {
			aExValidarNotasTask.init(aNotaCobranca);
		} catch (Exception e) {			
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, e.getMessage()));
		}

		return !withError();
	}

	@Override
	protected boolean semantic() {
		try {
			ObjectMapper aMapper = new ObjectMapper();
			String jsonString = aMapper.writeValueAsString(criaMovimento());
			notificarPost(aUrlValidarNota, jsonString);			
		} catch (JsonProcessingException e) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Erro ao converter JSON"));
		}
		return !aCoMessageList.withError();
	}

	private ModeloRM criaMovimento() {
		Date dataAtual = new Date();
		
		Tmovratccu tmovratccu = new Tmovratccu();
		tmovratccu.setIdmovratccu(-1);
		tmovratccu.setCodcoligada(1);
		tmovratccu.setCodccusto(aCentroCustoRM); 
		tmovratccu.setPercentual("100");
		
		Tmov tmov = new Tmov();
		tmov.setIdmov(-1);
		tmov.setIdmovcfo(-1);
		tmov.setCodcoligada(1);
		tmov.setCodfilial(1);
		tmov.setCodloc("01");
		tmov.setNumeromov("-1");
		tmov.setCodtmv("2.1.03");
		tmov.setTipo("A");
		tmov.setStatus("A");
		tmov.setCodmunservico("11300");
		tmov.setCodetdmunserv("MA");
		tmov.setCodcolcfo(1);
		tmov.setCodigoservico("523110100");
		tmov.setCodcpg("015"); //10 dias úteis sempre -- Paulo vitor
		tmov.setIdnat(29);
		tmov.setCodtb4flx("1.01.0001");//PRECISA FAZER DE/PARA Cod classificacao finaneceira? 
		tmov.setCodcfo(aExValidarNotasTask.getClienteFin().getIdOO());// Adicionando o cnpj da empresa pra ser substituido la no integrador pelo codigo do rm		
		tmov.setDataemissao(dataAtual);//aNotaCobranca.getGerada()
		tmov.setDatasaida(dataAtual);//aNotaCobranca.getGerada()
		tmov.setDatamovimento(dataAtual);//aNotaCobranca.getGerada()
		tmov.setHistoricolongo(aExValidarNotasTask.getObservacaoNota());
		
		processarDemaisTabelas();
		processarPesagemContainer();
		processarArmazContainer();
		
		BigDecimal lValorNota = aNotaCobranca.getValor();
		if(aNotaCobranca.getValor().compareTo(VALOR_MINIMO) == -1 ) {
			lValorNota = VALOR_MINIMO;
			BigDecimal lPrecoUnit =  VALOR_MINIMO.subtract(aNotaCobranca.getValor()).setScale(2, RoundingMode.CEILING);
			ServicoTospRm lServico = aExValidarNotasTask.getServicoDiferencialPreco(aCodTabValMin);
			processarItensMovRm(itens.size(), lServico, lPrecoUnit, lPrecoUnit, BigDecimal.ONE);
		}
		
		tmov.setValorbrutointerno(lValorNota);
		tmov.setValorbruto(lValorNota);
		tmov.setValorliquido(lValorNota);
		tmov.setValoroutros(lValorNota);
		tmov.setValorbrutoorig(lValorNota);
		tmov.setValorliquidoorig(lValorNota);
		tmov.setValoroutrosorig(lValorNota);

		ModeloRM movimento = new ModeloRM(tmov, tmovratccu, itens, itensCusteio);
		return movimento;
	}
	
	private void processarArmazContainer() {
		HashMap<Integer, ClusterServicoRm> lClusterServicos = new HashMap<Integer, ClusterServicoRm>();
		
		List<ItemCobranca> lItens = (List<ItemCobranca>) CollectionUtils.select(aExValidarNotasTask.getItensNota(), new HelperUtils.PredicadoByServicoComercial(
		        aExValidarNotasTask.getConfigServicosComerciais(), "CS_TABELA_V"
		));
				
		for (ItemCobranca item : lItens) {			
			ServicoTospRm lServicoRm = aExValidarNotasTask.getServicoTabV(item);
			
			Map<?, BigDecimal> lMap = aExValidarNotasTask.getPrecoUnitAndQuantidade(item);			
			
			ClusterServicoRm tempServico = new ClusterServicoRm(lMap.get("precounit"), lServicoRm);
			
			if(lClusterServicos.containsKey(lServicoRm.getServicoRmId())) {
				tempServico = lClusterServicos.get(lServicoRm.getServicoRmId());
			}
			
			tempServico.acumulaValores(item.getValor(), lMap.get("movimentado"));
			lClusterServicos.put(lServicoRm.getServicoRmId(), tempServico);				
		}
		
		for(Entry<Integer, ClusterServicoRm> entry: lClusterServicos.entrySet()) {			
			ClusterServicoRm lCluster = entry.getValue();
			processarItensMovRm(itens.size(), lCluster.getServico(), lCluster.getPreco(), lCluster.getValor(), lCluster.getQtde());
		}
	}

	private void processarDemaisTabelas() {		
		List<ItemCobranca> lItens = (List<ItemCobranca>) CollectionUtils.select(aExValidarNotasTask.getItensNota(),new HelperUtils.PredicadoByServicoComercial(
			        aExValidarNotasTask.getConfigServicosComerciais(), "CS_TABELA_I", "CS_TABELA_II", "CS_TABELA_III", "CS_TABELA_VII", "CS_TABELA_VII_AM"
		));
		
		for (int i = 0; i < lItens.size(); i++) {
			ItemCobranca lItemCobranca = aExValidarNotasTask.getItensNota().get(i);
			ServicoTospRm lServicoRm = aExValidarNotasTask.getServicoRm(lItemCobranca); //Pegando a classificacao financeira e o codigo do produto
			Map<?, BigDecimal> lMap = aExValidarNotasTask.getPrecoUnitAndQuantidade(lItemCobranca);

			BigDecimal lPrecoUnit = lMap.get("precounit");
			BigDecimal lValor = lItemCobranca.getValor();
			BigDecimal lQuantidade = lMap.get("movimentado");
			processarItensMovRm(i, lServicoRm, lPrecoUnit, lValor, lQuantidade);
		}
	}
	
	private void processarPesagemContainer() {
		BigDecimal lValorTotal = new BigDecimal(0);
		BigDecimal lPrecoUnit = new BigDecimal(0);;
		BigDecimal lQtdTotal = new BigDecimal(0);
		ServicoTospRm lServicoRm = null;
				
		List<ItemCobranca> lItens = (List<ItemCobranca>) CollectionUtils.select(aExValidarNotasTask.getItensNota(), new HelperUtils.PredicadoByServicoComercial(
			        aExValidarNotasTask.getConfigServicosComerciais(), "CS_TABELA_VII_CC"
		));
		
		for (ItemCobranca item : lItens) {			
			Map<?, BigDecimal> lMap = aExValidarNotasTask.getPrecoUnitAndQuantidade(item);			
			
			if(lQtdTotal.compareTo(BigDecimal.ZERO) == 0) {
				lServicoRm = aExValidarNotasTask.getServicoRm(item);
				lPrecoUnit = lMap.get("precounit");
			}
			
			lValorTotal = lValorTotal.add(item.getValor());	
			lQtdTotal = lQtdTotal.add(lMap.get("movimentado"));			
		}
		
		if(lQtdTotal.compareTo(BigDecimal.ZERO) != 0) {
			processarItensMovRm(itens.size(), lServicoRm, lPrecoUnit, lValorTotal, lQtdTotal);
		}		
	}
	
	private void processarItensMovRm(int i, ServicoTospRm prServico, BigDecimal prPreco, BigDecimal prValor, BigDecimal prQtd) {

		Titmmov item = new Titmmov();
		item.setIdmov(-1);
		item.setCodcoligada(1);
		item.setCodfilial(1);
		item.setCodmunservico("11300");
		item.setCodetdmunserv("MA");
		item.setCodigoservico("523110100");

		item.setNseqitmmov(i + 1);
		item.setNumerosequencial(i + 1);

		item.setIdprd(prServico.getServicoRmId());
		item.setQuantidade(prQtd);
		item.setQuantidadeareceber(prQtd);
		item.setQuantidadeoriginal(prQtd);
		item.setQuantidadetotal(prQtd);
		item.setValorbrutoitem(prValor);
		item.setValortotalitem(prValor);
		item.setValorliquido(prValor);
		item.setValorbrutoitemorig(prValor);
		item.setPrecounitario(prPreco);

		item.setCodcoltborcamento(1);
		item.setCodloc("01");
		item.setIdnat(30);
		item.setCodtb2fat("02.01");
		item.setCodtborcamento(prServico.getCodTabOrc());

		item.setCodtb4flx(prServico.getCodClassFin());// Adicionando a classificacao financeirta no item;

		Titmmovratccu custItem = new Titmmovratccu();
		custItem.setIdmovratccu(-1);
		custItem.setIdmov(-1);
		custItem.setCodcoligada(1);
		custItem.setNseqitmmov(i + 1);
		custItem.setCodccusto(aCentroCustoRM);
		custItem.setPercentual("100");

		itens.add(item);
		itensCusteio.add(custItem);
		
		if(aCodTabValMin == 0) {
			aCodTabValMin = prServico.getServicoTosId();// pega o primeiro servico que tiver na notacobranca
		}
	}

	private boolean notificarPost(String url, String body) {
		try (CloseableHttpClient httpClient = buildHttpClient()) {
			HttpPost post = new HttpPost(url);
			StringEntity postingString = new StringEntity(body, "UTF-8");
			post.setEntity(postingString);
			post.setHeader("Content-type", "application/json");
			try (CloseableHttpResponse response = httpClient.execute(post)) {
				int statusCode = response.getStatusLine().getStatusCode();
				aResult = EntityUtils.toString(response.getEntity());
				if ((!(statusCode >= 200 && statusCode <= 299)) || !aResult.matches("1;\\d+"))
					throw new Exception(aResult);
				aResult = aResult.split(";")[1];
				aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdInformation, aResult));
				aEnvioEmailCriacao=true;
			}
		} catch (Exception e) {
			aResult = e.getMessage().substring(0, Math.min(e.getMessage().length(), 256));
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdWarning, aResult));
			enviarNotificacaoErroPedidoVenda();
		}
		aExValidarNotasTask.updateNotas(aEnvioEmailCriacao, aResult);
		return !withError();
	}

	private CloseableHttpClient buildHttpClient() {
		RequestConfig requestConfig = RequestConfig.custom().setConnectTimeout(5 * 1000).build();
		return HttpClientBuilder.create().setDefaultRequestConfig(requestConfig).build();
	}

	@Override
	protected void afterTask() {
		if (!withError() && aEnvioEmailCriacao) {
			enviarNotificacaoCriacaoPedidoVenda();	
		}		
		super.afterTask();
	}

	private void enviarNotificacaoErroPedidoVenda() {
		List<TemplateMensagem> lCoTemplateMensagem= getListTemplateMensagem("ERP_ER");
		if (lCoTemplateMensagem != null && lCoTemplateMensagem.size() > 0) {
			HashMap<String, String> lHashMap = getHashMapParametrosMensagem();
			for (TemplateMensagem itemTemplateMensagem : lCoTemplateMensagem) {
				enviarMensagemInstancia(itemTemplateMensagem, lHashMap, null);
			}
		}
	}
	private void enviarNotificacaoCriacaoPedidoVenda() {
		List<TemplateMensagem> lCoTemplateMensagem= getListTemplateMensagem("ERPVNF");				
		if (lCoTemplateMensagem != null && lCoTemplateMensagem.size() > 0) {
			HashMap<String, String> lHashMap = getHashMapParametrosMensagem();
			if (lHashMap.size()>0 && lHashMap.get("numeroNotaCobranca") !=null 
					&& !lHashMap.get("numeroNotaCobranca").isEmpty()) {
				for (TemplateMensagem itemTemplateMensagem : lCoTemplateMensagem) {
					enviarMensagemInstancia(itemTemplateMensagem, lHashMap, null);
				}	
			}

		}
	}

	private List<TemplateMensagem> getListTemplateMensagem(String codigoTipoEvento) {
		TipoEventoSpecification lTipoEventoSpecification = new TipoEventoSpecification(aCoContextExecution, aTransactionName);
		TipoEvento lTipoEvento = lTipoEventoSpecification.findByUniqueField("codigo", codigoTipoEvento);

		List<TemplateMensagem> lCoTemplateMensagem = null;
		if (lTipoEvento != null) {
			aHashMap.clear();
			aHashMap.put("tipoEventoId", lTipoEvento.getId());
			TemplateMensagemSpecification lTemplateMensagemSpecification = new TemplateMensagemSpecification(aCoContextExecution, aTransactionName);
			lCoTemplateMensagem = lTemplateMensagemSpecification.findByFilter(aHashMap);

		}
		return lCoTemplateMensagem;
	}

	private void enviarMensagemInstancia(TemplateMensagem lTemplateMensagem, HashMap<String, String> prHashMap,
			List<Usuario> prCoDestinatarios) {
		MensagemInstancia lMensagemInstancia = new MensagemInstancia();
		lMensagemInstancia.setParametros(CoJSON.toJSONFast(prHashMap));
		lMensagemInstancia.setTemplateMensagemId(lTemplateMensagem.getId());

		GerarMensagemInstanciaTaskActivity lGerarMensagemInstanciaTaskActivity = new GerarMensagemInstanciaTaskActivity(aCoContextExecution, ConstantEmap.TRANSACTION);
		if (prCoDestinatarios != null) {
			lGerarMensagemInstanciaTaskActivity.Do(lMensagemInstancia, prCoDestinatarios);
		} else {
			lGerarMensagemInstanciaTaskActivity.Do(lMensagemInstancia);
		}

		if (lGerarMensagemInstanciaTaskActivity.aCoMessageList.withError()) {
			aCoTrace.trace(new Exception(lGerarMensagemInstanciaTaskActivity.aCoMessageList.getstMessage(";")));
		}
	}

	private HashMap<String, String> getHashMapParametrosMensagem() {
		HashMap<String, String> lHashMap = new HashMap<>();
		lHashMap.put( withError() || aCoMessageList.withWarning() ? "erroRM" : "idMovimentoRM" , aResult);
		lHashMap.put("numeroNotaCobranca", aExValidarNotasTask.getNotaCobranca().getId().toString());

		lHashMap.put("agencia", aExValidarNotasTask.getAgencia().getNome());
		String navioPedidoAtracacao = aExValidarNotasTask.getNavio().getNome() + " (" + aExValidarNotasTask.getNavio().getIdentificador().toString() + ")";
		lHashMap.put("navioPedidoAtracacao", navioPedidoAtracacao);
		lHashMap.put("dataAtracacao", CoDateUtils.toDateTimeString(aExValidarNotasTask.getOperacaoModal().getAtracacao(), getLocale()));
		lHashMap.put("dataDesatracacao", CoDateUtils.toDateTimeString(aExValidarNotasTask.getOperacaoModal().getDesatracacao(), getLocale()));
		lHashMap.put("berco", aExValidarNotasTask.getBerco().getNome());
		lHashMap.put("nomeClienteFinanceiro", aExValidarNotasTask.getClienteFin().getNome());
		lHashMap.put("docClienteFinanceiro", aExValidarNotasTask.getClienteFin().getIdOO());

		return lHashMap;
	}

}