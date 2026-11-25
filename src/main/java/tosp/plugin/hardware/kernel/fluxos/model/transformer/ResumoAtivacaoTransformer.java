package tosp.plugin.hardware.kernel.fluxos.model.transformer;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.hibernate.transform.ResultTransformer;

import tosp.plugin.hardware.kernel.fluxos.model.ResumoAtivacao;

public class ResumoAtivacaoTransformer implements ResultTransformer{
	
	private static final long serialVersionUID = 1L;
	
	private SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	@Override
	@SuppressWarnings("rawtypes")
	public List transformList(List collection) {
		return collection;
	}

	@Override
	public Object transformTuple(Object[] tuple, String[] arg1) {				
		int index = 0;
		ResumoAtivacao objeto = new ResumoAtivacao();		
		objeto.setId((BigDecimal) tuple[index++]);	
		objeto.setDispositivoId((BigDecimal) tuple[index++]);
		objeto.setEstado(((BigDecimal) tuple[index++]).intValue());
		objeto.setOccurrence((Date) tuple[index++]);
		objeto.setOcorrencia(getDataHoraFormatada(objeto.getOccurrence()));
		objeto.setErro((String) tuple[index++]);
		objeto.setJsonPlaca((String) tuple[index++]);
		objeto.setJsonCpf((String) tuple[index++]);
		objeto.setJsonPeso((String) tuple[index++]);
		objeto.setUserIdCre((BigDecimal) tuple[index++]);	
		return objeto;
	}
	
	private String getDataHoraFormatada(Date date){
		return formatador.format(date);
	}

}
