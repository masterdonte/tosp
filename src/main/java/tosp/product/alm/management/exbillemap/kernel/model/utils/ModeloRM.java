package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.thoughtworks.xstream.XStream;

public class ModeloRM {

	private Tmov tmov;
	private Tmovratccu tmovratccu;	
	private List<Titmmov> itens;
	private List<Titmmovratccu> itensCusteio;
	
	public ModeloRM() {
	}
	
	public ModeloRM(Tmov tmov, Tmovratccu tmovratccu, List<Titmmov> itens, List<Titmmovratccu> itensCusteio) {
		this.tmov = tmov;
		this.tmovratccu = tmovratccu;
		this.itens = itens;
		this.itensCusteio = itensCusteio;
	}

	public Tmov getTmov() {
		return tmov;
	}

	public void setTmov(Tmov tmov) {
		this.tmov = tmov;
	}

	public Tmovratccu getTmovratccu() {
		return tmovratccu;
	}

	public void setTmovratccu(Tmovratccu tmovratccu) {
		this.tmovratccu = tmovratccu;
	}

	public List<Titmmov> getItens() {
		return itens;
	}

	public void setItens(List<Titmmov> itens) {
		this.itens = itens;
	}

	public List<Titmmovratccu> getItensCusteio() {
		return itensCusteio;
	}

	public void setItensCusteio(List<Titmmovratccu> itensCusteio) {
		this.itensCusteio = itensCusteio;
	}
	
	public String toXML() {
		XStream xstream = new XStream();
		xstream.alias("movmovimento", ModeloRM.class);	
		xstream.alias("tmov", Tmov.class);	
		xstream.alias("tmovratccu", Tmovratccu.class);	
		xstream.alias("titmmov", Titmmov.class);	
		xstream.alias("titmmovratccu", Titmmovratccu.class);					
		xstream.addImplicitCollection(ModeloRM.class, "itens");
		xstream.addImplicitCollection(ModeloRM.class, "itensCusteio");		
		return xstream.toXML(this);
	}
	
	public static class Titmmov {

		private int codcoligada;
		private int idmov;
		private int nseqitmmov;
		private int codfilial;
		private int numerosequencial;
		private int idprd;
		private int idnat;
		private int codcoltborcamento;
		private String codtb2fat;
		private String codtb4flx;
		private String codtborcamento;
		private String codloc;
		private String codmunservico;
		private String codetdmunserv;
		private String codigoservico;
		private String codnaturezaitem;
		
		private BigDecimal quantidade;
		private BigDecimal precounitario;
		private BigDecimal quantidadeareceber;
		private BigDecimal quantidadeoriginal;
		private BigDecimal valorbrutoitem;
		private BigDecimal valortotalitem;
		private BigDecimal valorliquido;
		private BigDecimal valorbrutoitemorig;
		private BigDecimal quantidadetotal;
		
		public int getCodcoligada() {
			return codcoligada;
		}
		public void setCodcoligada(int codcoligada) {
			this.codcoligada = codcoligada;
		}
		public int getIdmov() {
			return idmov;
		}
		public void setIdmov(int idmov) {
			this.idmov = idmov;
		}
		public int getNseqitmmov() {
			return nseqitmmov;
		}
		public void setNseqitmmov(int nseqitmmov) {
			this.nseqitmmov = nseqitmmov;
		}
		public int getCodfilial() {
			return codfilial;
		}
		public void setCodfilial(int codfilial) {
			this.codfilial = codfilial;
		}
		public int getNumerosequencial() {
			return numerosequencial;
		}
		public void setNumerosequencial(int numerosequencial) {
			this.numerosequencial = numerosequencial;
		}
		public int getIdprd() {
			return idprd;
		}
		public void setIdprd(int idprd) {
			this.idprd = idprd;
		}
		public String getCodtb2fat() {
			return codtb2fat;
		}
		public void setCodtb2fat(String codtb2fat) {
			this.codtb2fat = codtb2fat;
		}
		public String getCodtb4flx() {
			return codtb4flx;
		}
		public void setCodtb4flx(String codtb4flx) {
			this.codtb4flx = codtb4flx;
		}
		public int getIdnat() {
			return idnat;
		}
		public void setIdnat(int idnat) {
			this.idnat = idnat;
		}
		public String getCodtborcamento() {
			return codtborcamento;
		}
		public void setCodtborcamento(String codtborcamento) {
			this.codtborcamento = codtborcamento;
		}
		public int getCodcoltborcamento() {
			return codcoltborcamento;
		}
		public void setCodcoltborcamento(int codcoltborcamento) {
			this.codcoltborcamento = codcoltborcamento;
		}
		public String getCodloc() {
			return codloc;
		}
		public void setCodloc(String codloc) {
			this.codloc = codloc;
		}
		public String getCodmunservico() {
			return codmunservico;
		}
		public void setCodmunservico(String codmunservico) {
			this.codmunservico = codmunservico;
		}
		public String getCodetdmunserv() {
			return codetdmunserv;
		}
		public void setCodetdmunserv(String codetdmunserv) {
			this.codetdmunserv = codetdmunserv;
		}
		public String getCodigoservico() {
			return codigoservico;
		}
		public void setCodigoservico(String codigoservico) {
			this.codigoservico = codigoservico;
		}
		public String getCodnaturezaitem() {
			return codnaturezaitem;
		}
		public void setCodnaturezaitem(String codnaturezaitem) {
			this.codnaturezaitem = codnaturezaitem;
		}
		public BigDecimal getQuantidade() {
			return quantidade;
		}
		public void setQuantidade(BigDecimal quantidade) {
			this.quantidade = quantidade;
		}
		public BigDecimal getPrecounitario() {
			return precounitario;
		}
		public void setPrecounitario(BigDecimal precounitario) {
			this.precounitario = precounitario;
		}
		public BigDecimal getQuantidadeareceber() {
			return quantidadeareceber;
		}
		public void setQuantidadeareceber(BigDecimal quantidadeareceber) {
			this.quantidadeareceber = quantidadeareceber;
		}
		public BigDecimal getQuantidadeoriginal() {
			return quantidadeoriginal;
		}
		public void setQuantidadeoriginal(BigDecimal quantidadeoriginal) {
			this.quantidadeoriginal = quantidadeoriginal;
		}
		public BigDecimal getValorbrutoitem() {
			return valorbrutoitem;
		}
		public void setValorbrutoitem(BigDecimal valorbrutoitem) {
			this.valorbrutoitem = valorbrutoitem;
		}
		public BigDecimal getValortotalitem() {
			return valortotalitem;
		}
		public void setValortotalitem(BigDecimal valortotalitem) {
			this.valortotalitem = valortotalitem;
		}
		public BigDecimal getValorliquido() {
			return valorliquido;
		}
		public void setValorliquido(BigDecimal valorliquido) {
			this.valorliquido = valorliquido;
		}
		public BigDecimal getValorbrutoitemorig() {
			return valorbrutoitemorig;
		}
		public void setValorbrutoitemorig(BigDecimal valorbrutoitemorig) {
			this.valorbrutoitemorig = valorbrutoitemorig;
		}
		public BigDecimal getQuantidadetotal() {
			return quantidadetotal;
		}
		public void setQuantidadetotal(BigDecimal quantidadetotal) {
			this.quantidadetotal = quantidadetotal;
		}
	
	}
	
	public static class Tmov {
		
		private int codcoligada;
		private int idmov;
		private int codfilial;
		private int codcolcfo;
		private int idnat;
		private int idmovcfo;
		private String codloc;
		private String codcfo;
		private String numeromov;
		private String codtmv;
		private String tipo;
		private String status;
		private String codcpg;
		private String codtb4flx;
		private String codmunservico;
		private String codetdmunserv;
		private String codigoservico;
		private String historicolongo;

		private Date dataemissao;
		private Date datasaida;
		private Date datamovimento;
		
		private BigDecimal valorbruto;
		private BigDecimal valorliquido;
		private BigDecimal valoroutros;
		private BigDecimal valorbrutointerno;
		private BigDecimal valorbrutoorig;
		private BigDecimal valorliquidoorig;
		private BigDecimal valoroutrosorig;
			
		public Tmov() {
		}

		public int getIdmov() {
			return idmov;
		}

		public void setIdmov(int idmov) {
			this.idmov = idmov;
		}

		public int getCodcoligada() {
			return codcoligada;
		}

		public void setCodcoligada(int codcoligada) {
			this.codcoligada = codcoligada;
		}

		public int getCodfilial() {
			return codfilial;
		}

		public void setCodfilial(int codfilial) {
			this.codfilial = codfilial;
		}

		public String getCodloc() {
			return codloc;
		}

		public void setCodloc(String codloc) {
			this.codloc = codloc;
		}

		public String getCodcfo() {
			return codcfo;
		}

		public void setCodcfo(String codcfo) {
			this.codcfo = codcfo;
		}

		public String getNumeromov() {
			return numeromov;
		}

		public void setNumeromov(String numeromov) {
			this.numeromov = numeromov;
		}

		public String getCodtmv() {
			return codtmv;
		}

		public void setCodtmv(String codtmv) {
			this.codtmv = codtmv;
		}

		public String getTipo() {
			return tipo;
		}

		public void setTipo(String tipo) {
			this.tipo = tipo;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getCodcpg() {
			return codcpg;
		}

		public void setCodcpg(String codcpg) {
			this.codcpg = codcpg;
		}

		public String getCodtb4flx() {
			return codtb4flx;
		}

		public void setCodtb4flx(String codtb4flx) {
			this.codtb4flx = codtb4flx;
		}
		
		public int getCodcolcfo() {
			return codcolcfo;
		}

		public void setCodcolcfo(int codcolcfo) {
			this.codcolcfo = codcolcfo;
		}

		public int getIdnat() {
			return idnat;
		}

		public void setIdnat(int idnat) {
			this.idnat = idnat;
		}

		public String getCodmunservico() {
			return codmunservico;
		}

		public void setCodmunservico(String codmunservico) {
			this.codmunservico = codmunservico;
		}

		public String getCodetdmunserv() {
			return codetdmunserv;
		}

		public void setCodetdmunserv(String codetdmunserv) {
			this.codetdmunserv = codetdmunserv;
		}

		public String getCodigoservico() {
			return codigoservico;
		}

		public void setCodigoservico(String codigoservico) {
			this.codigoservico = codigoservico;
		}

		public int getIdmovcfo() {
			return idmovcfo;
		}

		public void setIdmovcfo(int idmovcfo) {
			this.idmovcfo = idmovcfo;
		}
		
		public Date getDataemissao() {
			return dataemissao;
		}
		
		public Date getDatasaida() {
			return datasaida;
		}
		
		public Date getDatamovimento() {
			return datamovimento;
		}

		public void setDataemissao(Date dataemissao) {
			this.dataemissao = dataemissao;
		}

		public void setDatasaida(Date datasaida) {
			this.datasaida = datasaida;
		}

		public void setDatamovimento(Date datamovimento) {
			this.datamovimento = datamovimento;
		}
		
		public String getHistoricolongo() {
			return historicolongo;
		}
		
		public void setHistoricolongo(String historicolongo) {
			this.historicolongo = historicolongo;
		}

		public BigDecimal getValorbruto() {
			return valorbruto;
		}

		public void setValorbruto(BigDecimal valorbruto) {
			this.valorbruto = valorbruto;
		}

		public BigDecimal getValorliquido() {
			return valorliquido;
		}

		public void setValorliquido(BigDecimal valorliquido) {
			this.valorliquido = valorliquido;
		}

		public BigDecimal getValoroutros() {
			return valoroutros;
		}

		public void setValoroutros(BigDecimal valoroutros) {
			this.valoroutros = valoroutros;
		}

		public BigDecimal getValorbrutointerno() {
			return valorbrutointerno;
		}

		public void setValorbrutointerno(BigDecimal valorbrutointerno) {
			this.valorbrutointerno = valorbrutointerno;
		}

		public BigDecimal getValorbrutoorig() {
			return valorbrutoorig;
		}

		public void setValorbrutoorig(BigDecimal valorbrutoorig) {
			this.valorbrutoorig = valorbrutoorig;
		}

		public BigDecimal getValorliquidoorig() {
			return valorliquidoorig;
		}

		public void setValorliquidoorig(BigDecimal valorliquidoorig) {
			this.valorliquidoorig = valorliquidoorig;
		}

		public BigDecimal getValoroutrosorig() {
			return valoroutrosorig;
		}

		public void setValoroutrosorig(BigDecimal valoroutrosorig) {
			this.valoroutrosorig = valoroutrosorig;
		}

	}
	
	public static class Tmovratccu {
		
		private int codcoligada;
		private int idmovratccu;
		private String codccusto;
		private String percentual;
		
		public Tmovratccu() {
		}
		
		public int getIdmovratccu() {
			return idmovratccu;
		}
		
		public void setIdmovratccu(int idmovratccu) {
			this.idmovratccu = idmovratccu;
		}
		
		public int getCodcoligada() {
			return codcoligada;
		}
		
		public void setCodcoligada(int codcoligada) {
			this.codcoligada = codcoligada;
		}
		
		public String getCodccusto() {
			return codccusto;
		}
		
		public void setCodccusto(String codccusto) {
			this.codccusto = codccusto;
		}
		
		public String getPercentual() {
			return percentual;
		}

		public void setPercentual(String percent) {
			this.percentual = percent;
		}
	}
	
	public static class Titmmovratccu {
		
		private int idmovratccu;
		private int idmov;
		private int codcoligada;	
		private int nseqitmmov;
		private String codccusto;
		private String percentual;	
		
		public Titmmovratccu() {
		}

		public int getIdmovratccu() {
			return idmovratccu;
		}

		public void setIdmovratccu(int idmovratccu) {
			this.idmovratccu = idmovratccu;
		}

		public int getIdmov() {
			return idmov;
		}

		public void setIdmov(int idmov) {
			this.idmov = idmov;
		}

		public int getCodcoligada() {
			return codcoligada;
		}

		public void setCodcoligada(int codcoligada) {
			this.codcoligada = codcoligada;
		}

		public int getNseqitmmov() {
			return nseqitmmov;
		}

		public void setNseqitmmov(int nseqitmmov) {
			this.nseqitmmov = nseqitmmov;
		}

		public String getCodccusto() {
			return codccusto;
		}

		public void setCodccusto(String codccusto) {
			this.codccusto = codccusto;
		}

		public String getPercentual() {
			return percentual;
		}

		public void setPercentual(String percent) {
			this.percentual = percent;
		}
		
	}

}
