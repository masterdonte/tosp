package tosp.product.alm.management.exbillemap.kernel.aplicarformula.activity;

import tosp.product.alm.management.bill.kernel.notacobranca.activity.AplicarFormulaCobrancaTaskActivity;

public class AplicarFormulaCS_TABELA_VTaskActivity extends AplicarFormulaCobrancaTaskActivity {

private Double aValorTarifa = 0., aPeriodos = 0.;
	
	private void semCarregarDadosCalculo() {
				
		if (semContains("VLR_TABELAVD")) {
			aValorTarifa = stringToDouble(acoPropriedades.get("VLR_TABELAVD"));
			semAdicionarMemoriaCalculo("TABELA V", aDecimalFormat.format(aValorTarifa));
		}

		if (acoPropriedades.get("PERIODOD") != null) {
			aPeriodos = stringToDouble(acoPropriedades.get("PERIODOD"));
			semAdicionarMemoriaCalculo("PERIODOS", aDecimalFormat.format(aPeriodos));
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
				aValor = aValorTarifa * aPeriodos;			
			}
			break;
		}
		return !withError();
	}	


}
