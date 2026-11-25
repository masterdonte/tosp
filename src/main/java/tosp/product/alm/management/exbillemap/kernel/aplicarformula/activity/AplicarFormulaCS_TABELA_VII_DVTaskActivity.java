package tosp.product.alm.management.exbillemap.kernel.aplicarformula.activity;

import tosp.product.alm.management.bill.kernel.notacobranca.activity.AplicarFormulaCobrancaTaskActivity;

public class AplicarFormulaCS_TABELA_VII_DVTaskActivity extends AplicarFormulaCobrancaTaskActivity {
	
	private Double aValorTarifa = 0., aQtdMovCC = 0.;
	
	private void semCarregarDadosCalculo() {
	
		if (semContains("VLR_TABELAVII_PSGF")) {
			aValorTarifa = stringToDouble(acoPropriedades.get("VLR_TABELAVII_PSGF"));
			semAdicionarMemoriaCalculo("TABELA VII - PESAGEM CONTAINER", aDecimalFormat.format(aValorTarifa));
		}
	
		if (acoPropriedades.get("QTD_MOVIMENTADA_CCD") != null) {
			aQtdMovCC = stringToDouble(acoPropriedades.get("QTD_MOVIMENTADA_CCD")) / 1000;
			semAdicionarMemoriaCalculo("TONS (CC)", aDecimalFormat.format(aQtdMovCC));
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
				aValor = aValorTarifa * aQtdMovCC;				
			}
			break;
		}
		return !withError();
	}	
}
