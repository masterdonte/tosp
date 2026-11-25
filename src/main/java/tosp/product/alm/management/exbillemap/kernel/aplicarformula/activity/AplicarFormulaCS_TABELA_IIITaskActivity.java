package tosp.product.alm.management.exbillemap.kernel.aplicarformula.activity;

import tosp.product.alm.management.bill.kernel.notacobranca.activity.AplicarFormulaCobrancaTaskActivity;

public class AplicarFormulaCS_TABELA_IIITaskActivity extends AplicarFormulaCobrancaTaskActivity {

	private Double [][] aValoresVar = new Double [6][2]; // aValoresVar[i][0] => guarda o valor da tabela ; aValoresVar[i][1] => guarda o valor da qtd mov 
	private String [][] aNomesVar = {
			  	{"VLR_TABELAIII_CCF", "QTD_MOVIMENTADA_CCD", "TABELA III (CC)", "QTD (CC)"},
			  	{"VLR_TABELAIII_CVF", "QTD_MOVIMENTADA_CVD", "TABELA III (CV)", "QTD (CV)"},
			  	{"VLR_TABELAIII_GLF", "QTD_MOVIMENTADA_GLD", "TABELA III (GL)", "TONS (GL)"},
			  	{"VLR_TABELAIII_GSF", "QTD_MOVIMENTADA_GSD", "TABELA III (GS)", "TONS (GS)"},
			  	{"VLR_TABELAIII_CGF", "QTD_MOVIMENTADA_CGD", "TABELA III (CG)", "TONS (CG)"},
			  	{"VLR_TABELAIII_CSF", "QTD_MOVIMENTADA_CSD", "TABELA III (CS)", "TONS (CS)"}
			 };
	
	private void semCarregarDadosCalculo() {
		int isLinhaServico = 0;
		
		if (semContains("LINHA_SERVICOD")) {
			isLinhaServico  = stringToInteger(acoPropriedades.get("LINHA_SERVICOD"));			
		}
		
		if(isLinhaServico == 1) {
			aNomesVar[0] = new String[] {"VLR_TABELAIII_FCF", "QTD_MOVIMENTADA_CCD", "TABELA III (CC-FOMENTO)", "QTD (CC)"};
			aNomesVar[1] = new String[] {"VLR_TABELAIII_FVF", "QTD_MOVIMENTADA_CVD", "TABELA III (CV-FOMENTO)", "QTD (CV)"};
		}
		
		for(int i = 0 ; i < aNomesVar.length ; i ++) {
			aValoresVar[i][0] = aValoresVar[i][1] = .0;
			
			if(acoPropriedades.get(aNomesVar[i][1]) != null){
				aValoresVar[i][1] = stringToDouble(acoPropriedades.get(aNomesVar[i][1]));				
				
				if(i > 1) aValoresVar[i][1] = aValoresVar[i][1] / 1000;// Se nao for container
				
				if(aValoresVar[i][1] > 0.0) {
					aValoresVar[i][0] = stringToDouble(acoPropriedades.get(aNomesVar[i][0]));
					semAdicionarMemoriaCalculo(aNomesVar[i][2], aDecimalFormat.format(aValoresVar[i][0]));
					semAdicionarMemoriaCalculo(aNomesVar[i][3], aDecimalFormat.format(aValoresVar[i][1]));									
				}
			}
		}

	}

	@Override
	protected boolean semantic() {
		if (!super.semantic()) {
			return Boolean.FALSE;
		}
		switch (aVersaoCalculo) {
		case "1.0":
			if (!withError()) {
				semCarregarDadosCalculo();
				aValor = .0;
				for(int i = 0 ; i < aNomesVar.length ; i ++){								
					aValor += aValoresVar[i][0] * aValoresVar[i][1];
				}				
			}
			break;
		}
		return !withError();
	}	
}
