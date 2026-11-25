package tosp.product.alm.management.exbillemap.kernel.aplicarformula.activity;

import tosp.product.alm.management.bill.kernel.notacobranca.activity.AplicarFormulaCobrancaTaskActivity;

public class AplicarFormulaCS_TABELA_VII_AMTaskActivity extends AplicarFormulaCobrancaTaskActivity {
	
	private Double aValorTarifa = 0.;
	
	private void semCarregarDadosCalculo() {
		if (semContains("VLR_TABELAVII_AMF")) {
			aValorTarifa = stringToDouble(acoPropriedades.get("VLR_TABELAVII_AMF"));
			semAdicionarMemoriaCalculo("TABELA VII - MANOBRA", aDecimalFormat.format(aValorTarifa));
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
				aValor = aValorTarifa;				
			}
			break;
		}
		return !withError();
	}	
}
