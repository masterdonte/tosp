package tosp.plugin.comun.generic.parametrizacao.constant;

import java.time.format.DateTimeFormatter;

public abstract class ConstantEmap {

    public static final String MODULE = "EMAP";
    public static final String SCHEMA = "EMAP";
    public static final String TRANSACTION = "TRANSACTION_EMAP";
    public static final String TRANSACTION_ACTIVATION = "TRANSACTION_ACTIVATION_EMAP";
    public static final String TASK_CANCELAR_PEDIDO = "TASK_CANCELAR_PEDIDO_ATRACACAO";
    public static final String TASK_ATUALIZAR_TEMPOOPERACAO = "TASK_ATUALIZAR_TEMPOOPERACAO";
    public static final String TASK_TRATAR_MANOBRA = "TASK_TRATAR_MARCACAO_MANOBRA";
    public static final String TASK_MANUTENIR_LINEUP = "TASK_MANUTENIR_LINEUP";
    public static final String TASK_ITEM_PEDIDO_ATUALIZADO = "TASK_ITEM_PEDIDO_ATUALIZADO";
    public static final String TASK_TRATAR_LIBERACAO = "TASK_TRATAR_LIBERACAO";
    public static final String TASK_PLANO_ATRACACAO_AUTO = "TASK_PLANO_ATRACACAO_AUTO";
    public static final String TASK_EXECUTAR_AJUSTEMOV = "TASK_EXECUTAR_AJUSTEMOV";
    public static final String TEMPLATE_PEDIDO_ATRACACAO    = "TMPTPA";
    public static final String TEMPLATE_ALERTA_NOVO_PRODUTO = "PAWRN";
    public static final String PRC_SAIDA_SV = "VSV60185";
    public static final String BALANCA_PRC_DF = "HBR0065";
    
    public static final String JB_CANCELAR_PUXADAS = "JB_CANCELAR_PUXADAS";
    public static final String JB_BLOQUEIO_VISTORIA = "JB_BLOQUEIO_VISTORIA";
    public static final String JB_FATURAMENTO_CONTAINER = "JB_FATURAMENTO_CONTAINER";
    public static final String JB_BLOQ_TURNO_TRABALHADO = "JB_BLOQ_TURNO_TRABALHADO";
    public static final String JB_CANCELAR_PASSAGEM_NIVEL = "JB_CANCELAR_PASSAGEM_NIVEL";
    public static final String JB_DESBLOQ_TURNO_TRABALHADO = "JB_DESBLOQ_TURNO_TRABALHADO";
    
    public static final String FILE_NAME = "fileName";
    public static final String URL_DEFAULT_PLATE 	= "URL_DEFAULT_PLATE";
    public static final String URL_MENSAGEM_PMV  = "URL_MENSAGEM_PMV";
    public static final String URL_MENSAGEM_CANC = "URL_MENSAGEM_CANC";
    public static final String GRP_EXC_FLOWMETER = "CURADOR_FLOWMETER";
    
    public static final Long TERMINAL_ID = 44L;
    public static final Long BRIQI_ID = 3311L;
    
    public static final int INTEGRADOR_ID = 5206;
	public static final String MSG_SUCCESS_AUT = "Ativação realizada com sucesso";
	public static final String MSG_SUCCESS_MAN = "Operação realizada manualmente";
	public static final int ATIVACAO_SEC_AGO = 60;
	public static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
}
