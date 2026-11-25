package tosp.plugin.hardware.kernel.fluxos.model.transformer;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.transform.ResultTransformer;

import tosp.plugin.hardware.kernel.fluxos.model.BilhetePesagem;

public class BilhetePesagemTransformer implements ResultTransformer{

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
		BilhetePesagem objeto = new BilhetePesagem();
		objeto.setId((BigDecimal) tuple[index++]);
		objeto.setVeiculoId((BigDecimal) tuple[index++]);
		objeto.setNavioMovimentoId((BigDecimal) tuple[index++]);
		objeto.setMotoristaId((BigDecimal) tuple[index++]);
		objeto.setClienteId((BigDecimal) tuple[index++]);				
		objeto.setProdutoId((BigDecimal) tuple[index++]);		
		objeto.setPlaca((String) tuple[index++]);
		objeto.setNavio((String) tuple[index++]);
		objeto.setCliente((String) tuple[index++]);
		objeto.setMotorista((String) tuple[index++]);
		objeto.setProduto((String) tuple[index++]);		
		objeto.setPesoTara((BigDecimal) tuple[index++]);				
		objeto.setDataTara(getDataHoraFormatada((Date) tuple[index++]));		
		objeto.setPesoBruto((BigDecimal) tuple[index++]);
		Date lDataPeso = (Date) tuple[index++];
		objeto.setDataPeso(getDataHoraFormatada(lDataPeso));		
		objeto.setPesoLiquido((BigDecimal) tuple[index++]);							
		objeto.setBalanca((String) tuple[index++]);
		objeto.setNroEixos((BigDecimal) tuple[index++]);
		objeto.setFluxo((String) tuple[index++]);		
		objeto.setTicket((BigDecimal) tuple[index++]);
		objeto.setPesagemConjuntoId(((BigDecimal) tuple[index++]).longValue());
		objeto.setDocumento((String) tuple[index++]);
		objeto.setColetor((String) tuple[index++]);	
		return objeto;
	}
	
	private String getDataHoraFormatada(Date date){
		return formatador.format(date);
	}
	
	@SuppressWarnings("unused")
	private String getTicket(BigDecimal prTicket, Date prData){				
		Calendar lCal = Calendar.getInstance();		
        lCal.setTime(prData);        
        return String.format("%09d", prTicket.longValue()) + "/" + lCal.get(Calendar.YEAR);
	}

}
