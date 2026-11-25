package tosp.product.alm.management.exbillemap.cohesivemechanism.constant;

import java.util.HashMap;
import java.util.Map;

public abstract class ConstantBILLEmap {
	//TODO Pegar esses valores dinamicamente                                         
	public static final int COD_TAB_I   = 152;       //codigo do servico financeio  equivalente
	public static final int COD_TAB_II  = 130;       //codigo do servico financeio  equivalente
	public static final int COD_TAB_III = 153;       //codigo do servico financeio  equivalente
	public static final int COD_TAB_V   = 170;       //codigo do servico financeio  equivalente
	public static final int COD_TAB_VII = 155;       //codigo do servico financeio  equivalente
	public static final int COD_TAB_VII_AM = 210;    //codigo do servico financeio  equivalente
	public static final int COD_TAB_VII_CC = 250;    //codigo do servico financeio  equivalente
	public static final int COD_TAB_VII_DV = 290;    //codigo do servico financeio  equivalente
	
	public static final int SER_COM_II     = 8661;    // select a.id, a.servicofinanceiroid, b.nome from bill.servicocomercial a
	public static final int SER_COM_I      = 8662;    // inner join nucleus.servico b on b.id = a.servicofinanceiroid where tabelacomercialid = 82;
	public static final int SER_COM_III    = 8663;    // codigo da tabela comercial equivalente
	public static final int SER_COM_VII    = 8664;    // codigo da tabela comercial equivalente
	public static final int SER_COM_V      = 8665;    // codigo da tabela comercial equivalente
	public static final int SER_COM_VII_AM = 8666;    // codigo da tabela comercial equivalente
	public static final int SER_COM_VII_CC = 8667;    // codigo da tabela comercial equivalente
	public static final int SER_COM_VII_DV = 8668;    // codigo da tabela comercial equivalente

	public static final String CS_TABELA_I      = "CS_TABELA_I";
	public static final String CS_TABELA_II     = "CS_TABELA_II";
	public static final String CS_TABELA_III    = "CS_TABELA_III";
	public static final String CS_TABELA_V      = "CS_TABELA_V";
	public static final String CS_TABELA_VII    = "CS_TABELA_VII";
	public static final String CS_TABELA_VII_AM = "CS_TABELA_VII_AM";
	public static final String CS_TABELA_VII_CC = "CS_TABELA_VII_CC";
	public static final String CS_TABELA_VII_DV = "CS_TABELA_VII_DV";
	
	public static final String EV_FECHAR_OPERACAO = "EV_FecharOperacaoModal";
	public static final String EV_FATURAMENTO_CONTAINER = "EV_FaturamentoContainer";
	public static final String EV_FATURAMENTO_DIVERSOS  = "EV_FaturamentoDiversos";
	
	public static final Long TOS_PROVIDER = 25L;
	
	public static final long DTA_TRANSPORTE_ID = 9795;
	
	public static final String EMAP_EV_GERAR_APONTS_TABELAV = "EV_GERAR_APONTS_TABELAV";
	public static final String EMAP_URL_KEY_VALIDARNF = "VALIDARNF";
	public final static String HIST_LONGO = "NAVIO: %s; COMPRIMENTO: %s; "
			+ "DATA ATRAC: %s;  DATA DESAT: %s; TOTAL HORAS: %s;\n"
			+ "BERCO: %s; AGENCIA: %s; %s;"
			+ "CARGA: %s;\n"
			+ "%s" // Itens memória de cálculo
			+ "%s" // Documentos da Viagem
			+ "VENCIMENTO: %s; "
			+ "(JUROS DE MORA DE 1.0%% MENSAL (0,033%% ao dia); MULTA DE 2.0%% APÓS O VENCIMENTO";
	
	public final static String [] DYNPROPS = {"QTD_MOVIMENTADA_CCD", "QTD_MOVIMENTADA_CVD", "QTD_MOVIMENTADA_GLD", "QTD_MOVIMENTADA_GSD", "QTD_MOVIMENTADA_CGD", "QTD_MOVIMENTADA_CSD", "ARQ_LIQUIDA_NAVIOD"};

	public final static Map<String, String> MAPCODTBORC = new HashMap<String, String>() {
		private static final long serialVersionUID = 1L;
		{
			put("BXXX"  ,"02.01.001");
			put("B105"  ,"02.02.001");
			put("SUZANO","02.03.001");
			put("TEGRAM","02.04.001");
		}
	};
	
	public final static String [][] TARIFA_CONTAINER =  {
			{"63.40","61.62","49.29"},  // CC => LNGCSO IMP - LNGCSO EXP - CABTGM
			{"31.70","30.81","24.65"},  // CV => LNGCSO IMP - LNGCSO EXP - CABTGM
	};
	
	public final static Map<Integer, String> MAP_OPERACAO_PROPERTIES = new HashMap<Integer, String>() {
		private static final long serialVersionUID = 1L;
		{
			put(130, "TarifaAtracacao");
			put(152, "InfraEstruturaAquaviaria");
			put(153, "InfraEstruturaTerrestre");			
			put(210, "Amarracao");
			// put(155, "Pesagem");
		}
	};
}
