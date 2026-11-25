package tosp.product.alm.management.exbillemap.kernel.aplicarformula.activity;

import tosp.product.alm.management.bill.kernel.notacobranca.activity.AplicarFormulaCobrancaTaskActivity;

public class AplicarFormulaCS_TABELA_ITaskActivity extends AplicarFormulaCobrancaTaskActivity {

	private Double aValorTarifa = 0., aDwtNavio = 0.;
	
	private void semCarregarDadosCalculo() {
		if (semContains("VLR_TABELAID")) {
			aValorTarifa = stringToDouble(acoPropriedades.get("VLR_TABELAID"));
			semAdicionarMemoriaCalculo("TABELA I", aDecimalFormat.format(aValorTarifa));
		}

		if (semContains("DWT_NAVIOD")) {
			aDwtNavio = stringToDouble(acoPropriedades.get("DWT_NAVIOD"));
			semAdicionarMemoriaCalculo("DWT (t)", aDecimalFormat.format(aDwtNavio));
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
				aValor = aValorTarifa * aDwtNavio;
			}
			break;
		}
		return !withError();
	}
	
}
