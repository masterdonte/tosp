package tosp.product.alm.management.exbillemap.kernel.aplicarformula.activity;

import java.math.BigDecimal;

import tosp.product.alm.management.bill.kernel.notacobranca.activity.AplicarFormulaCobrancaTaskActivity;

public class AplicarFormulaCS_TABELA_IITaskActivity extends AplicarFormulaCobrancaTaskActivity {

	private Double aValorTarifa = 0., aLoaNavio = 0., aTempoOcupacao = 0.;
	private String aAcordo;
	private Integer aDias, aFator = 1;
	private BigDecimal aHorasExtras;
	private Boolean isContraBordo;
	
	private void semCarregarDadosCalculo() {
		if (semContains("VLR_TABELAIIF")) {
			aValorTarifa = stringToDouble(acoPropriedades.get("VLR_TABELAIIF"));
			semAdicionarMemoriaCalculo("TABELA II", aDecimalFormat.format(aValorTarifa));
		}

		if (semContains("LOA_NAVIOD")) {
			aLoaNavio = stringToDouble(acoPropriedades.get("LOA_NAVIOD"));
			semAdicionarMemoriaCalculo("LOA(m)", aDecimalFormat.format(aLoaNavio));
		}

		if (semContains("TEMPO_OCUPACAO_NAVIOD")) {
			aTempoOcupacao = stringToDouble(acoPropriedades.get("TEMPO_OCUPACAO_NAVIOD"));
			semAdicionarMemoriaCalculo("HRS ATRACADO", aTempoOcupacao);
		}
		
		if (semContains("ACORDO_EMAPD")) {
			aAcordo = acoPropriedades.get("ACORDO_EMAPD").toString();
		}
		
		if (semContains("DIAS_EXTRASD")) {
			aDias = stringToInteger(acoPropriedades.get("DIAS_EXTRASD"));
			semAdicionarMemoriaCalculo("DIAS EXTRAS", aDias);
		}
		
		if (semContains("HORAS_EXTRAS_NAVIOD")) {
			aHorasExtras = new BigDecimal(acoPropriedades.get("HORAS_EXTRAS_NAVIOD").toString());
			semAdicionarMemoriaCalculo("HORAS EXTRAS", aHorasExtras);
		}
		
		if (semContains("CONTRABORDOD")) {													//NAO FUNCIONA O PARSE
			isContraBordo = Boolean.valueOf(acoPropriedades.get("CONTRABORDOD").toString());//Boolean.getBoolean(acoPropriedades.get("CONTRABORDOD").toString());
			semAdicionarMemoriaCalculo("CONTRABORDO", isContraBordo ? "SIM": "NÃO");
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

				if (aDias <= 0) aFator = 0;
				
				if(aAcordo.equals("1")) aDias = 0;
				
				Double lAux = aHorasExtras.doubleValue() * (2 + aDias) * aFator;				
				aValor = aValorTarifa * aLoaNavio * (aTempoOcupacao + lAux);					
			}

			break;
		}
		return !withError();
	}
}
