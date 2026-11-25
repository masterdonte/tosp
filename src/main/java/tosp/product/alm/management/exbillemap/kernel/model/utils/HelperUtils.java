package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.collections.Predicate;

import tosp.product.alm.management.bill.kernel.apontamento.model.Apontamento;
import tosp.product.alm.management.bill.kernel.notacobranca.model.ItemCobranca;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;

public class HelperUtils {

	public static BigDecimal getTotalHoras(Date inicio, Date fim) {
		inicio = (inicio == null)? new Date() : inicio;
		fim = (fim == null)? new Date() : fim;
		long lDiffMillis = fim.getTime() - inicio.getTime();
		double lDiff = (double)(lDiffMillis)/(1000 * 60 * 60);
		return new BigDecimal(lDiff);
	}

	public static BigDecimal getTotalDias(Date inicio, Date fim) {
		long lDiffMillis = fim.getTime() - inicio.getTime();
		double lDiff = (double)(lDiffMillis)/(1000 * 60 * 60 * 24);
		return new BigDecimal(lDiff);
	}

	public static String getDataFormatada(Date date, boolean full) {
		String formato = "dd-MM-yyyy";
		if(full)formato +=" HH:mm:ss";
		DateFormat dateFormat = new SimpleDateFormat(formato);
		if(date == null) return null;
		return dateFormat.format(date);
	}

	public static String getValorFormatado(BigDecimal valor) {
		return valor.setScale(2, RoundingMode.HALF_EVEN).toString().replace('.', ',');
	}

	public static class PredicadoByCodigo implements Predicate{
		private int codigo;
		public PredicadoByCodigo(int codigo) {
			this.codigo = codigo;
		}
		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getServicoTosId() == codigo;
		}
	}
	
	public static class PredicadoByCodigoAndCarga implements Predicate{
		private int codigo;
		private String carga;
		public PredicadoByCodigoAndCarga(int codigo, String carga) {
			this.codigo = codigo;
			this.carga = carga;
		}
		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getServicoTosId() == codigo && servico.getCarga().equals(carga);
		}
	}

	public static class PredicadoByCargaAndModalidade implements Predicate{
		private String tipo;
		private String carga;		
		public PredicadoByCargaAndModalidade(String carga, String tipo) {
			this.carga = carga;
			this.tipo = tipo;
		}	
		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getCarga().equals(carga) && servico.getTipo().equals(tipo); 
		}
	}

	public static class PredicadoByClienteAndCarga implements Predicate{
		private String cliente;
		private String carga;	

		public PredicadoByClienteAndCarga(String cliente, String carga) {
			this.cliente = cliente;			
			this.carga = carga;
		}

		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getCliente().equals(cliente) && servico.getCarga().equals(carga); 
		}
	}

	public static class PredicadoByDWT implements Predicate {
		private Integer dwt;
		public PredicadoByDWT(Integer dwt) {
			this.dwt = dwt;
		}	
		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getDwtIni() <= dwt && dwt <= servico.getDwtFin();
		}
	}

	public static class PredicadoByModalidade implements Predicate{
		private String tipo;	
		public PredicadoByModalidade(String tipo) {
			this.tipo = tipo;
		}	
		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getTipo().equals(tipo);
		}
	}

	public static class PredicadoByDesc implements Predicate{
		private String desc;
		public PredicadoByDesc(String desc) {
			this.desc = desc;
		}	
		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getDescricao().contains(desc);
		}
	}

	public static class PredicadoByModalidadeAndTempo implements Predicate {
		private String tipo;
		private int tempo;	

		public PredicadoByModalidadeAndTempo(String tipo, int tempo) {
			this.tipo = tipo;
			this.tempo = tempo;
		}

		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getTipo().equals(tipo) && servico.getTempo() == tempo; 
		}
	}

	public static class PredicadoByCategoriaAndCargaAndDesc implements Predicate{
		private int tipo;
		private String carga;
		private String desc;

		public PredicadoByCategoriaAndCargaAndDesc(int tipo, String carga, String desc) {
			this.tipo = tipo;
			this.carga = carga;
			this.desc = desc;
		}	
		@Override
		public boolean evaluate(Object object) {
			ServicoTospRm servico = (ServicoTospRm) object;
			return servico.getTempo() == tipo && servico.getCarga().equals(carga) && desc.contains(servico.getDescricao());
		}
	}

	public static class PredicadoByPesagemContainerCheio implements Predicate{		
		@Override
		public boolean evaluate(Object object) {
			ItemCobranca item = (ItemCobranca) object;			
			return item.getServicoComercialId() == ConstantBILLEmap.SER_COM_VII_CC;
		}
	}
	
	public static class PredicadoByDemaisTabelas implements Predicate{		
		@Override
		public boolean evaluate(Object object) {
			ItemCobranca item = (ItemCobranca) object;			
			return  item.getServicoComercialId() == ConstantBILLEmap.SER_COM_I 
					|| item.getServicoComercialId() == ConstantBILLEmap.SER_COM_II
					|| item.getServicoComercialId() == ConstantBILLEmap.SER_COM_III
					|| item.getServicoComercialId() == ConstantBILLEmap.SER_COM_VII
					|| item.getServicoComercialId() == ConstantBILLEmap.SER_COM_VII_AM;
		}
	}
	
	public static class PredicadoByArmzContainer implements Predicate{
		@Override
		public boolean evaluate(Object object) {
			ItemCobranca item = (ItemCobranca) object;			
			return item.getServicoComercialId() == ConstantBILLEmap.SER_COM_V;
		}
	}
	
	public static class PredicadoByApontamentoId implements Predicate {
		long id;
		public PredicadoByApontamentoId(long id) {
			this.id = id;
		}
		@Override
		public boolean evaluate(Object object) {
			Apontamento apt = (Apontamento) object;			
			return apt.getId().longValue() == id;
		}
	}

}
