package tosp.plugin.comun.generic.suportelog.model;

public enum KDAcaoSuporte {
	kdConsultaBilhete     (0,  "CONSULTA_BILHETE"),
	kdAlterarPesagem      (1,  "ALTERAR_PESAGEM"), 
	kdAlterarProduto      (2,  "ALTERAR_PRODUTO"), 
	kdExcluirPesagem      (3,  "EXCLUIR_PESAGEM"),
	kdCancelarNota        (4,  "CANCELAR NOTA COBRANÇA"), 
	kdADesfazerIntegracao (5,  "DESFAZER INTEGRAÇÃO"), 
	kdGerarApontamentos   (6,  "GERAR APONTAMENTOS"),
	kdIntegrarNotaEspelho (7,  "INTEGRAÇÃO NOTA ESPELHO NÃO EMITIDA"),
	kdFaturarContainer    (8,  "GERAR APONTAMENTOS CONTAINER"),
	kdConsultarMotorista  (9,  "CONSULTAR MOTORISTA"),
	kdReabrirComposicao   (10, "REABRIR COMPOSIÇÃO"),
	kdExcluirDocumental   (11, "EXCLUIR DOCUMENTAL"),
	kdAlterarGrupoMerc    (12, "ALTERAÇÃO GRUPO MERCADORIA"),
	kdAlterarDocumental   (13, "ALTERAÇÃO DOCUMENTAL"),
	kdExcluirFlowmeter    (14, "EXCLUSÃO FLOWMETER");
	
	Integer index;
    String  name;
    
    KDAcaoSuporte(Integer index, String name) {
        this.index = index;
        this.name = name;
    }
    
    @Override
    public String toString() {
    	return this.name;
    }
}