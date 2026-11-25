package tosp.plugin.hardware.kernel.relatorios.model;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.hibernate.transform.ResultTransformer;

@SuppressWarnings("serial")
public class RelatorioMovContainerTransformer implements ResultTransformer {
	
	private SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	
	@Override
	public Object transformTuple(Object[] tuple, String[] aliases) {
		int index = 0;
		RelatorioMovContainer objeto = new RelatorioMovContainer();
		objeto.setId(((BigDecimal) tuple[index++]).longValue());
		objeto.setNavio((String) tuple[index++]);
		objeto.setModalidadeNavio((String) tuple[index++]);
		objeto.setNroContainer((String) tuple[index++]);
		objeto.setCategoriaGm((String) tuple[index++]);
		objeto.setModalidadeGm((String) tuple[index++]);
		objeto.setNroGrupo((String) tuple[index++]);
		objeto.setDetalhe((String) tuple[index++]);
		objeto.setCliente((String)tuple[index++]);
		objeto.setClienteFin((String)tuple[index++]);
		
		if (tuple[index] != null) {
			objeto.setTaraContainer(((BigDecimal)tuple[index++]).doubleValue());
		} else {
			index++;
		}
		
		if (tuple[index] != null) {
			objeto.setPesoManifestadoMercadoria(((BigDecimal)tuple[index++]).doubleValue());
		} else {
			index++;
		}
		
		
		if (tuple[index] != null) {
			objeto.setPesoLiquidoMercadoria(((BigDecimal)tuple[index++]).doubleValue());
		} else {
			index++;
		}
		
		
		if (tuple[index] != null) {
			Date lDataEntrada = (Date) tuple[index++];
			objeto.setDataEntrada(formatador.format(lDataEntrada));
		} else {
			index++;
		}
		
		if (tuple[index] != null) {
			Date lDataSaida = (Date) tuple[index++];
			objeto.setDataSaida(formatador.format(lDataSaida));			
		} else {
			index++;
		}

		return objeto;
	}

	@SuppressWarnings("rawtypes")
	@Override
	public List transformList(List collection) {
		return collection;
	}

}
