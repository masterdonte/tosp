package tosp.plugin.hardware.kernel.relatorios.model;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.hibernate.transform.ResultTransformer;

@SuppressWarnings("serial")
public class RelatorioPesagemContainerTransformer implements ResultTransformer {
	
	private SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	@Override
	public Object transformTuple(Object[] tuple, String[] aliases) {
		int index = 0;
		RelatorioPesagemContainer objeto = new RelatorioPesagemContainer();
		objeto.setId(((BigDecimal) tuple[index++]).longValue());
		objeto.setNavio((String) tuple[index++]);
		objeto.setNroContainer((String) tuple[index++]);
		objeto.setDetalhe((String) tuple[index++]);
		objeto.setClienteCarga( (String) tuple[index++]);
		objeto.setClienteFinanceiro((String) tuple[index++]);
		objeto.setPlaca((String) tuple[index++]);
		
		if (tuple[index] != null) {
			objeto.setTaraContainer(((BigDecimal)tuple[index++]).doubleValue());
		} else {
			index++;
		}

		if (tuple[index] != null) {
			Date lDataTara = (Date) tuple[index++];
			objeto.setDataTara(formatador.format(lDataTara));
		} else {
			index++;
		}
		

		if (tuple[index] != null) {
			objeto.setPesoTara(((BigDecimal)tuple[index++]).doubleValue());
		} else {
			index++;
		}

		if (tuple[index] != null) {
			Date lDataPesoCheio = (Date) tuple[index++];
			objeto.setDataPesoCheio(formatador.format(lDataPesoCheio));
		} else {
			index++;
		}

		if (tuple[index] != null) {
			objeto.setPesoCheio(((BigDecimal)tuple[index++]).doubleValue());
		} else {
			index++;
		}

		if (tuple[index] != null) {
			Date lDataPesoLiquido = (Date) tuple[index++];
			objeto.setDataPesoLiquido(formatador.format(lDataPesoLiquido));
		} else {
			index++;
		}

		if (tuple[index] != null) {
			objeto.setPesoLiquido(((BigDecimal)tuple[index++]).doubleValue());
		} else {
			index++;
		}
		
		objeto.setPesagemConjuntoId(((BigDecimal) tuple[index++]).longValue());

		return objeto;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public List transformList(List collection) {
		return collection;
	}

}
