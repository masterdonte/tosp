package tosp.product.alm.management.exbillemap.kernel.model.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServicoTospRm{		

	private Integer servicoTosId;
	private Integer servicoRmId;
	private String codServico;
	private String codClassFin;
	private String codTabOrc;
	private Integer dwtIni; // no construtor considerado como tonelada
	private Integer dwtFin; // no o porte(dwt) do navio esta em quilogramas
	private Integer tempo; // tempo atracado ou (0 para IMP e 1 EXP)  
	private String tipo; // LNGCRSO CBTAGM , mercado interno, entreposto, fomento
	private String cliente;
	private String carga;	
	private String descricao;
	
	public ServicoTospRm() {

	}

	public ServicoTospRm(Integer servicoTosId, Integer servicoRmId, String codServico, String codTabOrc, String codClassFin,
			Integer dwtIni, Integer dwtFin, Integer tempo, String tipo, String cliente, String carga,
			String descricao) {
		this.servicoTosId = servicoTosId;
		this.servicoRmId = servicoRmId;
		this.codServico = codServico;
		this.codClassFin = codClassFin;
		this.setCodTabOrc(codTabOrc);
		this.dwtIni = dwtIni;
		this.dwtFin = dwtFin;
		this.tempo = tempo;
		this.tipo = tipo;
		this.cliente = cliente;		
		this.carga = carga;
		this.descricao = descricao;
	}

	public Integer getServicoTosId() {
		return servicoTosId;
	}

	public void setServicoTosId(Integer servicoTosId) {
		this.servicoTosId = servicoTosId;
	}

	public Integer getServicoRmId() {
		return servicoRmId;
	}

	public void setServicoRmId(Integer servicoRmId) {
		this.servicoRmId = servicoRmId;
	}

	public String getCodServico() {
		return codServico;
	}

	public void setCodServico(String codServico) {
		this.codServico = codServico;
	}

	public String getCodClassFin() {
		return codClassFin;
	}

	public void setCodClassFin(String codClassFin) {
		this.codClassFin = codClassFin;
	}

	public Integer getDwtIni() {
		return dwtIni;
	}

	public void setDwtIni(Integer dwtIni) {
		this.dwtIni = dwtIni;
	}

	public Integer getDwtFin() {
		return dwtFin;
	}

	public void setDwtFin(Integer dwtFin) {
		this.dwtFin = dwtFin;
	}

	public Integer getTempo() {
		return tempo;
	}

	public void setTempo(Integer tempo) {
		this.tempo = tempo;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getCarga() {
		return carga;
	}

	public void setCarga(String carga) {
		this.carga = carga;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getCodTabOrc() {
		return codTabOrc;
	}

	public void setCodTabOrc(String codTabOrc) {
		this.codTabOrc = codTabOrc;
	}

	private List<ServicoTospRm> lista = new ArrayList<ServicoTospRm>();

	private void adiciona(Integer tosId, Integer rmId, String codigo, String codTabOrc, String classFin, Integer dwtIni, Integer dwtFin,
			Integer tempo, String tipo, String cliente, String carga, String desc) {
		lista.add(new ServicoTospRm(tosId, rmId, codigo, codTabOrc, classFin, dwtIni, dwtFin, tempo, tipo, cliente, carga, desc ));
	}	

	public List<ServicoTospRm> carregarServicos() {
		adiciona(152, 11337, "00.01.1134", "02.07.020", "1.11.0020",     0,  20099, null, "CBTAGM",  "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11338, "00.01.1135", "02.07.020", "1.11.0020", 20100,  40099, null, "CBTAGM",  "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11339, "00.01.1136", "02.07.020", "1.11.0020", 40100,  60099, null, "CBTAGM",  "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11340, "00.01.1137", "02.07.020", "1.11.0020", 60100,  80099, null, "CBTAGM",  "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11341, "00.01.1138", "02.07.020", "1.11.0020", 80100, 999999, null, "CBTAGM",  "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11342, "00.01.1139", "02.07.020", "1.11.0020",     0,  20099, null, "LNGCRSO", "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11343, "00.01.1140", "02.07.020", "1.11.0020", 20100,  40099, null, "LNGCRSO", "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11344, "00.01.1141", "02.07.020", "1.11.0020", 40100,  60099, null, "LNGCRSO", "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11345, "00.01.1142", "02.07.020", "1.11.0020", 60100,  80099, null, "LNGCRSO", "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11346, "00.01.1143", "02.07.020", "1.11.0020", 80100, 999999, null, "LNGCRSO", "SUZANO", "CG", "TARIFA I");
		adiciona(152, 11481, "00.01.1244", "02.07.020", "1.11.0020",     0,  20099, null, "CBTAGM",  "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11482, "00.01.1245", "02.07.020", "1.11.0020", 20100,  40099, null, "CBTAGM",  "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11483, "00.01.1246", "02.07.020", "1.11.0020", 40100,  60099, null, "CBTAGM",  "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11484, "00.01.1247", "02.07.020", "1.11.0020", 60100,  80099, null, "CBTAGM",  "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11485, "00.01.1248", "02.07.020", "1.11.0020", 80100, 999999, null, "CBTAGM",  "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11486, "00.01.1249", "02.07.020", "1.11.0020",     0,  20099, null, "LNGCRSO", "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11487, "00.01.1250", "02.07.020", "1.11.0020", 20100,  40099, null, "LNGCRSO", "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11488, "00.01.1251", "02.07.020", "1.11.0020", 40100,  60099, null, "LNGCRSO", "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11489, "00.01.1252", "02.07.020", "1.11.0020", 60100,  80099, null, "LNGCRSO", "SUZANO", "GL", "TARIFA I");
		adiciona(152, 11490, "00.01.1253", "02.07.020", "1.11.0020", 80100, 999999, null, "LNGCRSO", "SUZANO", "GL", "TARIFA I");                                                														
														
		adiciona(152, 11377, "00.01.1174", "02.07.007", "1.11.0007",     0,  20099, null, "CBTAGM",  "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11378, "00.01.1175", "02.07.007", "1.11.0007", 20100,  40099, null, "CBTAGM",  "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11379, "00.01.1176", "02.07.007", "1.11.0007", 40100,  60099, null, "CBTAGM",  "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11380, "00.01.1177", "02.07.007", "1.11.0007", 60100,  80099, null, "CBTAGM",  "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11381, "00.01.1178", "02.07.007", "1.11.0007", 80100, 999999, null, "CBTAGM",  "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11382, "00.01.1179", "02.07.007", "1.11.0007",     0,  20099, null, "LNGCRSO", "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11383, "00.01.1180", "02.07.007", "1.11.0007", 20100,  40099, null, "LNGCRSO", "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11384, "00.01.1181", "02.07.007", "1.11.0007", 40100,  60099, null, "LNGCRSO", "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11385, "00.01.1182", "02.07.007", "1.11.0007", 60100,  80099, null, "LNGCRSO", "TEGRAM", "GS", "TARIFA I");
		adiciona(152, 11386, "00.01.1183", "02.07.007", "1.11.0007", 80100, 999999, null, "LNGCRSO", "TEGRAM", "GS", "TARIFA I");
			                                                
		adiciona(152, 11415, "00.01.1194", "02.07.025", "1.11.0025",     0,  20099, null, "CBTAGM",  "VALE", "GS", "TARIFA I");
		adiciona(152, 11416, "00.01.1195", "02.07.025", "1.11.0025", 20100,  40099, null, "CBTAGM",  "VALE", "GS", "TARIFA I");
		adiciona(152, 11417, "00.01.1196", "02.07.025", "1.11.0025", 40100,  60099, null, "CBTAGM",  "VALE", "GS", "TARIFA I");
		adiciona(152, 11418, "00.01.1197", "02.07.025", "1.11.0025", 60100,  80099, null, "CBTAGM",  "VALE", "GS", "TARIFA I");
		adiciona(152, 11419, "00.01.1198", "02.07.025", "1.11.0025", 80100, 999999, null, "CBTAGM",  "VALE", "GS", "TARIFA I");
		adiciona(152, 11420, "00.01.1199", "02.07.025", "1.11.0025",     0,  20099, null, "LNGCRSO", "VALE", "GS", "TARIFA I");
		adiciona(152, 11421, "00.01.1200", "02.07.025", "1.11.0025", 20100,  40099, null, "LNGCRSO", "VALE", "GS", "TARIFA I");
		adiciona(152, 11422, "00.01.1201", "02.07.025", "1.11.0025", 40100,  60099, null, "LNGCRSO", "VALE", "GS", "TARIFA I");
		adiciona(152, 11423, "00.01.1202", "02.07.025", "1.11.0025", 60100,  80099, null, "LNGCRSO", "VALE", "GS", "TARIFA I");
		adiciona(152, 11424, "00.01.1203", "02.07.025", "1.11.0025", 80100, 999999, null, "LNGCRSO", "VALE", "GS", "TARIFA I");
		                                     										 
		adiciona(152, 11347, "00.01.1144", "02.07.001", "1.11.0001",     0,  20099, null, "CBTAGM",  "VALE", "CG", "TARIFA I");
		adiciona(152, 11348, "00.01.1145", "02.07.001", "1.11.0001", 20100,  40099, null, "CBTAGM",  "VALE", "CG", "TARIFA I");
		adiciona(152, 11349, "00.01.1146", "02.07.001", "1.11.0001", 40100,  60099, null, "CBTAGM",  "VALE", "CG", "TARIFA I");
		adiciona(152, 11350, "00.01.1147", "02.07.001", "1.11.0001", 60100,  80099, null, "CBTAGM",  "VALE", "CG", "TARIFA I");
		adiciona(152, 11351, "00.01.1148", "02.07.001", "1.11.0001", 80100, 999999, null, "CBTAGM",  "VALE", "CG", "TARIFA I");
		adiciona(152, 11352, "00.01.1149", "02.07.001", "1.11.0001",     0,  20099, null, "LNGCRSO", "VALE", "CG", "TARIFA I");
		adiciona(152, 11353, "00.01.1150", "02.07.001", "1.11.0001", 20100,  40099, null, "LNGCRSO", "VALE", "CG", "TARIFA I");
		adiciona(152, 11354, "00.01.1151", "02.07.001", "1.11.0001", 40100,  60099, null, "LNGCRSO", "VALE", "CG", "TARIFA I");
		adiciona(152, 11355, "00.01.1152", "02.07.001", "1.11.0001", 60100,  80099, null, "LNGCRSO", "VALE", "CG", "TARIFA I");
		adiciona(152, 11356, "00.01.1153", "02.07.001", "1.11.0001", 80100, 999999, null, "LNGCRSO", "VALE", "CG", "TARIFA I");
		                                           
		adiciona(152, 11357, "00.01.1154", "02.07.015", "1.11.0015",     0,  20099, null, "CBTAGM",  "VLI", "CG", "TARIFA I");
		adiciona(152, 11358, "00.01.1155", "02.07.015", "1.11.0015", 20100,  40099, null, "CBTAGM",  "VLI", "CG", "TARIFA I");
		adiciona(152, 11359, "00.01.1156", "02.07.015", "1.11.0015", 40100,  60099, null, "CBTAGM",  "VLI", "CG", "TARIFA I");
		adiciona(152, 11360, "00.01.1157", "02.07.015", "1.11.0015", 60100,  80099, null, "CBTAGM",  "VLI", "CG", "TARIFA I");
		adiciona(152, 11361, "00.01.1158", "02.07.015", "1.11.0015", 80100, 999999, null, "CBTAGM",  "VLI", "CG", "TARIFA I");
		adiciona(152, 11362, "00.01.1159", "02.07.015", "1.11.0015",     0,  20099, null, "LNGCRSO", "VLI", "CG", "TARIFA I");
		adiciona(152, 11363, "00.01.1160", "02.07.015", "1.11.0015", 20100,  40099, null, "LNGCRSO", "VLI", "CG", "TARIFA I");
		adiciona(152, 11364, "00.01.1161", "02.07.015", "1.11.0015", 40100,  60099, null, "LNGCRSO", "VLI", "CG", "TARIFA I");
		adiciona(152, 11365, "00.01.1162", "02.07.015", "1.11.0015", 60100,  80099, null, "LNGCRSO", "VLI", "CG", "TARIFA I");
		adiciona(152, 11366, "00.01.1163", "02.07.015", "1.11.0015", 80100, 999999, null, "LNGCRSO", "VLI", "CG", "TARIFA I");		
		                                                
		adiciona(152, 11387, "00.01.1184", "02.07.015", "1.11.0015",     0,  20099, null, "CBTAGM",  "VLI", "GS", "TARIFA I");
		adiciona(152, 11388, "00.01.1185", "02.07.015", "1.11.0015", 20100,  40099, null, "CBTAGM",  "VLI", "GS", "TARIFA I");
		adiciona(152, 11389, "00.01.1186", "02.07.015", "1.11.0015", 40100,  60099, null, "CBTAGM",  "VLI", "GS", "TARIFA I");
		adiciona(152, 11390, "00.01.1187", "02.07.015", "1.11.0015", 60100,  80099, null, "CBTAGM",  "VLI", "GS", "TARIFA I");
		adiciona(152, 11391, "00.01.1188", "02.07.015", "1.11.0015", 80100, 999999, null, "CBTAGM",  "VLI", "GS", "TARIFA I");
		adiciona(152, 11410, "00.01.1189", "02.07.015", "1.11.0015",     0,  20099, null, "LNGCRSO", "VLI", "GS", "TARIFA I");
		adiciona(152, 11411, "00.01.1190", "02.07.015", "1.11.0015", 20100,  40099, null, "LNGCRSO", "VLI", "GS", "TARIFA I");
		adiciona(152, 11412, "00.01.1191", "02.07.015", "1.11.0015", 40100,  60099, null, "LNGCRSO", "VLI", "GS", "TARIFA I");
		adiciona(152, 11413, "00.01.1192", "02.07.015", "1.11.0015", 60100,  80099, null, "LNGCRSO", "VLI", "GS", "TARIFA I");
		adiciona(152, 11414, "00.01.1193", "02.07.015", "1.11.0015", 80100, 999999, null, "LNGCRSO", "VLI", "GS", "TARIFA I");	
		                                                
		adiciona(152, 11367, "00.01.1164", "02.07.001", "1.11.0001",     0,  20099, null, "CBTAGM",  "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11368, "00.01.1165", "02.07.001", "1.11.0001", 20100,  40099, null, "CBTAGM",  "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11369, "00.01.1166", "02.07.001", "1.11.0001", 40100,  60099, null, "CBTAGM",  "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11370, "00.01.1167", "02.07.001", "1.11.0001", 60100,  80099, null, "CBTAGM",  "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11371, "00.01.1168", "02.07.001", "1.11.0001", 80100, 999999, null, "CBTAGM",  "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11372, "00.01.1169", "02.07.001", "1.11.0001",     0,  20099, null, "LNGCRSO", "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11373, "00.01.1170", "02.07.001", "1.11.0001", 20100,  40099, null, "LNGCRSO", "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11374, "00.01.1171", "02.07.001", "1.11.0001", 40100,  60099, null, "LNGCRSO", "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11375, "00.01.1172", "02.07.001", "1.11.0001", 60100,  80099, null, "LNGCRSO", "OUTROS", "GS", "TARIFA I");
		adiciona(152, 11376, "00.01.1173", "02.07.001", "1.11.0001", 80100, 999999, null, "LNGCRSO", "OUTROS", "GS", "TARIFA I");
		                                                
		adiciona(152, 11425, "00.01.1204", "02.07.011", "1.11.0011",     0,  20099, null, "CBTAGM",  "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11426, "00.01.1205", "02.07.011", "1.11.0011", 20100,  40099, null, "CBTAGM",  "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11427, "00.01.1206", "02.07.011", "1.11.0011", 40100,  60099, null, "CBTAGM",  "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11428, "00.01.1207", "02.07.011", "1.11.0011", 60100,  80099, null, "CBTAGM",  "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11429, "00.01.1208", "02.07.011", "1.11.0011", 80100, 999999, null, "CBTAGM",  "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11430, "00.01.1209", "02.07.011", "1.11.0011",     0,  20099, null, "LNGCRSO", "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11431, "00.01.1210", "02.07.011", "1.11.0011", 20100,  40099, null, "LNGCRSO", "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11432, "00.01.1211", "02.07.011", "1.11.0011", 40100,  60099, null, "LNGCRSO", "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11433, "00.01.1212", "02.07.011", "1.11.0011", 60100,  80099, null, "LNGCRSO", "OUTROS", "GL", "TARIFA I");
		adiciona(152, 11434, "00.01.1213", "02.07.011", "1.11.0011", 80100, 999999, null, "LNGCRSO", "OUTROS", "GL", "TARIFA I");
		            
		adiciona(152, 11323, "00.01.1124", "02.07.001", "1.11.0001",     0,  20099, null, "CBTAGM",  "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11324, "00.01.1125", "02.07.001", "1.11.0001", 20100,  40099, null, "CBTAGM",  "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11325, "00.01.1126", "02.07.001", "1.11.0001", 40100,  60099, null, "CBTAGM",  "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11326, "00.01.1127", "02.07.001", "1.11.0001", 60100,  80099, null, "CBTAGM",  "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11327, "00.01.1128", "02.07.001", "1.11.0001", 80100, 999999, null, "CBTAGM",  "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11328, "00.01.1129", "02.07.001", "1.11.0001",     0,  20099, null, "LNGCRSO", "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11333, "00.01.1130", "02.07.001", "1.11.0001", 20100,  40099, null, "LNGCRSO", "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11334, "00.01.1131", "02.07.001", "1.11.0001", 40100,  60099, null, "LNGCRSO", "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11335, "00.01.1132", "02.07.001", "1.11.0001", 60100,  80099, null, "LNGCRSO", "OUTROS", "CG", "TARIFA I");
		adiciona(152, 11336, "00.01.1133", "02.07.001", "1.11.0001", 80100, 999999, null, "LNGCRSO", "OUTROS", "CG", "TARIFA I");
														
		adiciona(152, 11471, "00.01.1234", "02.07.001", "1.11.0001",     0,  20099, null, "CBTAGM",  "OUTROS", "CT", "TARIFA I");// GL E SODA = CT (CARGA TOXICA)
		adiciona(152, 11472, "00.01.1235", "02.07.001", "1.11.0001", 20100,  40099, null, "CBTAGM",  "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11473, "00.01.1236", "02.07.001", "1.11.0001", 40100,  60099, null, "CBTAGM",  "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11474, "00.01.1237", "02.07.001", "1.11.0001", 60100,  80099, null, "CBTAGM",  "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11475, "00.01.1238", "02.07.001", "1.11.0001", 80100, 999999, null, "CBTAGM",  "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11476, "00.01.1239", "02.07.001", "1.11.0001",     0,  20099, null, "LNGCRSO", "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11477, "00.01.1240", "02.07.001", "1.11.0001", 20100,  40099, null, "LNGCRSO", "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11478, "00.01.1241", "02.07.001", "1.11.0001", 40100,  60099, null, "LNGCRSO", "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11479, "00.01.1242", "02.07.001", "1.11.0001", 60100,  80099, null, "LNGCRSO", "OUTROS", "CT", "TARIFA I");
		adiciona(152, 11480, "00.01.1243", "02.07.001", "1.11.0001", 80100, 999999, null, "LNGCRSO", "OUTROS", "CT", "TARIFA I");			    
        
		adiciona(152, 11856, "00.01.1375", "02.07.001", "1.11.0001", null, null, null, "CBTAGM",  "OUTROS", "CC", "TARIFA I");//container cheio
		adiciona(152, 11857, "00.01.1376", "02.07.001", "1.11.0001", null, null, null, "LNGCRSO", "OUTROS", "CC", "TARIFA I");// e
		adiciona(152, 11856, "00.01.1375", "02.07.001", "1.11.0001", null, null, null, "CBTAGM",  "OUTROS", "CV", "TARIFA I");//container vazio
		adiciona(152, 11857, "00.01.1376", "02.07.001", "1.11.0001", null, null, null, "LNGCRSO", "OUTROS", "CV", "TARIFA I");//tem codigos iguais
		
		adiciona(152, 11511, "00.01.1254", "02.07.001", "1.11.0001",     0,  20099, null, "CBTAGM",  "OUTROS", "SM", "TARIFA I");// SM - SEM MOVIMENTACAO
		adiciona(152, 11512, "00.01.1255", "02.07.001", "1.11.0001", 20100,  40099, null, "CBTAGM",  "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11513, "00.01.1256", "02.07.001", "1.11.0001", 40100,  60099, null, "CBTAGM",  "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11514, "00.01.1257", "02.07.001", "1.11.0001", 60100,  80099, null, "CBTAGM",  "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11515, "00.01.1258", "02.07.001", "1.11.0001", 80100, 999999, null, "CBTAGM",  "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11516, "00.01.1260", "02.07.001", "1.11.0001",     0,  20099, null, "LNGCRSO", "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11517, "00.01.1261", "02.07.001", "1.11.0001", 20100,  40099, null, "LNGCRSO", "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11518, "00.01.1262", "02.07.001", "1.11.0001", 40100,  60099, null, "LNGCRSO", "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11520, "00.01.1263", "02.07.001", "1.11.0001", 60100,  80099, null, "LNGCRSO", "OUTROS", "SM", "TARIFA I");
		adiciona(152, 11521, "00.01.1264", "02.07.001", "1.11.0001", 80100, 999999, null, "LNGCRSO", "OUTROS", "SM", "TARIFA I");
		adiciona(152, 12388, "00.01.1401", "02.07.001", "1.11.0001",  null,   null, null,      null, "COMPTM", "TM", "TARIFA I"); // COMPLEMENTO TAXA MINIMA
		                                                
		// TARIFA II                                    
		adiciona(130, 11526, "00.01.1269", "02.07.021", "1.11.0021", null, null, 48, "CBTAGM",  "SUZANO", "CG", "TARIFA II");
		adiciona(130, 11527, "00.01.1270", "02.07.021", "1.11.0021", null, null, 50, "CBTAGM",  "SUZANO", "CG", "TARIFA II");
		adiciona(130, 11528, "00.01.1271", "02.07.021", "1.11.0021", null, null, 48, "LNGCRSO", "SUZANO", "CG", "TARIFA II");
		adiciona(130, 11529, "00.01.1272", "02.07.021", "1.11.0021", null, null, 50, "LNGCRSO", "SUZANO", "CG", "TARIFA II");	
		adiciona(130, 11562, "00.01.1305", "02.07.021", "1.11.0021", null, null, 48, "CBTAGM",  "SUZANO", "GL", "TARIFA II");
		adiciona(130, 11563, "00.01.1306", "02.07.021", "1.11.0021", null, null, 50, "CBTAGM",  "SUZANO", "GL", "TARIFA II");
		adiciona(130, 11564, "00.01.1307", "02.07.021", "1.11.0021", null, null, 48, "LNGCRSO", "SUZANO", "GL", "TARIFA II");
		adiciona(130, 11565, "00.01.1308", "02.07.021", "1.11.0021", null, null, 50, "LNGCRSO", "SUZANO", "GL", "TARIFA II");
		adiciona(130, 11907, "00.01.1391", "02.07.021", "1.11.0021", null, null, 50, "CACORDO", "SUZANO", "CG", "TARIFA II");
		adiciona(130, 11908, "00.01.1392", "02.07.021", "1.11.0021", null, null, 50, "SACORDO", "SUZANO", "CG", "TARIFA II");
		adiciona(130, 11907, "00.01.1391", "02.07.021", "1.11.0021", null, null, 50, "CACORDO", "SUZANO", "GL", "TARIFA II");
		adiciona(130, 11908, "00.01.1392", "02.07.021", "1.11.0021", null, null, 50, "SACORDO", "SUZANO", "GL", "TARIFA II");

		adiciona(130, 11542, "00.01.1285", "02.07.008", "1.11.0008", null, null, 48, "CBTAGM",  "TEGRAM", "GS", "TARIFA II");
		adiciona(130, 11543, "00.01.1286", "02.07.008", "1.11.0008", null, null, 50, "CBTAGM",  "TEGRAM", "GS", "TARIFA II");
		adiciona(130, 11544, "00.01.1287", "02.07.008", "1.11.0008", null, null, 48, "LNGCRSO", "TEGRAM", "GS", "TARIFA II");
		adiciona(130, 11545, "00.01.1288", "02.07.008", "1.11.0008", null, null, 50, "LNGCRSO", "TEGRAM", "GS", "TARIFA II");
		adiciona(130, 11905, "00.01.1389", "02.07.008", "1.11.0008", null, null, 50, "CACORDO", "TEGRAM", "GS", "TARIFA II");
		adiciona(130, 11906, "00.01.1390", "02.07.008", "1.11.0008", null, null, 50, "SACORDO", "TEGRAM", "GS", "TARIFA II");
		
		adiciona(130, 11550, "00.01.1293", "02.07.026", "1.11.0026", null, null, 48, "CBTAGM",  "VALE",   "GS", "TARIFA II");
		adiciona(130, 11551, "00.01.1294", "02.07.026", "1.11.0026", null, null, 50, "CBTAGM",  "VALE",   "GS", "TARIFA II");
		adiciona(130, 11552, "00.01.1295", "02.07.026", "1.11.0026", null, null, 48, "LNGCRSO", "VALE",   "GS", "TARIFA II");
		adiciona(130, 11553, "00.01.1296", "02.07.026", "1.11.0026", null, null, 50, "LNGCRSO", "VALE",   "GS", "TARIFA II");
		adiciona(130, 11909, "00.01.1393", "02.07.026", "1.11.0026", null, null, 50, "CACORDO", "VALE",   "GS", "TARIFA II");
		adiciona(130, 11910, "00.01.1394", "02.07.026", "1.11.0026", null, null, 50, "SACORDO", "VALE",   "GS", "TARIFA II");
		
		adiciona(130, 11546, "00.01.1289", "02.07.016", "1.11.0016", null, null, 48, "CBTAGM",  "VLI",    "GS", "TARIFA II");
		adiciona(130, 11547, "00.01.1290", "02.07.016", "1.11.0016", null, null, 50, "CBTAGM",  "VLI",    "GS", "TARIFA II");
		adiciona(130, 11548, "00.01.1291", "02.07.016", "1.11.0016", null, null, 48, "LNGCRSO", "VLI",    "GS", "TARIFA II");
		adiciona(130, 11549, "00.01.1292", "02.07.016", "1.11.0016", null, null, 50, "LNGCRSO", "VLI",    "GS", "TARIFA II");
		adiciona(130, 11901, "00.01.1385", "02.07.016", "1.11.0016", null, null, 50, "CACORDO", "VLI",    "GS", "TARIFA II");
		adiciona(130, 11902, "00.01.1386", "02.07.016", "1.11.0016", null, null, 50, "SACORDO", "VLI",    "GS", "TARIFA II");
		
		adiciona(130, 11554, "00.01.1297", "02.07.012", "1.11.0012", null, null, 48, "CBTAGM",  "OUTROS", "GL", "TARIFA II");
		adiciona(130, 11555, "00.01.1298", "02.07.012", "1.11.0012", null, null, 50, "CBTAGM",  "OUTROS", "GL", "TARIFA II");
		adiciona(130, 11903, "00.01.1387", "02.07.012", "1.11.0012", null, null, 50, "CACORDO",  "OUTROS", "GL", "TARIFA II");
		adiciona(130, 11904, "00.01.1388", "02.07.012", "1.11.0012", null, null, 50, "SACORDO",  "OUTROS", "GL", "TARIFA II");
		
		adiciona(130, 11538, "00.01.1281", "02.07.002", "1.11.0002", null, null, 48, "CBTAGM",  "OUTROS", "GS", "TARIFA II");
		adiciona(130, 11539, "00.01.1282", "02.07.002", "1.11.0002", null, null, 50, "CBTAGM",  "OUTROS", "GS", "TARIFA II");
		adiciona(130, 11540, "00.01.1283", "02.07.002", "1.11.0002", null, null, 48, "LNGCRSO", "OUTROS", "GS", "TARIFA II");
		adiciona(130, 11541, "00.01.1284", "02.07.002", "1.11.0002", null, null, 50, "LNGCRSO", "OUTROS", "GS", "TARIFA II");
		
		adiciona(130, 11556, "00.01.1299", "02.07.012", "1.11.0012", null, null, 48, "LNGCRSO", "OUTROS", "GL", "TARIFA II");
		adiciona(130, 11557, "00.01.1300", "02.07.012", "1.11.0012", null, null, 50, "LNGCRSO", "OUTROS", "GL", "TARIFA II");
		adiciona(130, 11522, "00.01.1265", "02.07.002", "1.11.0002", null, null, 48, "CBTAGM",  "OUTROS", "CG", "TARIFA II");
		adiciona(130, 11523, "00.01.1266", "02.07.002", "1.11.0002", null, null, 50, "CBTAGM",  "OUTROS", "CG", "TARIFA II");
		adiciona(130, 11524, "00.01.1267", "02.07.002", "1.11.0002", null, null, 48, "LNGCRSO", "OUTROS", "CG", "TARIFA II");
		adiciona(130, 11525, "00.01.1268", "02.07.002", "1.11.0002", null, null, 50, "LNGCRSO", "OUTROS", "CG", "TARIFA II");
		adiciona(130, 11530, "00.01.1273", "02.07.002", "1.11.0002", null, null, 48, "CBTAGM",  "OUTROS", "C_", "TARIFA II");
		adiciona(130, 11531, "00.01.1274", "02.07.002", "1.11.0002", null, null, 50, "CBTAGM",  "OUTROS", "C_", "TARIFA II");
		adiciona(130, 11532, "00.01.1275", "02.07.002", "1.11.0002", null, null, 48, "LNGCRSO", "OUTROS", "C_", "TARIFA II");
		adiciona(130, 11533, "00.01.1276", "02.07.002", "1.11.0002", null, null, 50, "LNGCRSO", "OUTROS", "C_", "TARIFA II");
		adiciona(130, 11558, "00.01.1301", "02.07.002", "1.11.0002", null, null, 48, "CBTAGM",  "OUTROS", "CT", "TARIFA II");
		adiciona(130, 11559, "00.01.1302", "02.07.002", "1.11.0002", null, null, 50, "CBTAGM",  "OUTROS", "CT", "TARIFA II");
		adiciona(130, 11560, "00.01.1303", "02.07.002", "1.11.0002", null, null, 48, "LNGCRSO", "OUTROS", "CT", "TARIFA II");
		adiciona(130, 11561, "00.01.1304", "02.07.002", "1.11.0002", null, null, 50, "LNGCRSO", "OUTROS", "CT", "TARIFA II");
		adiciona(130, 11566, "00.01.1309", "02.07.002", "1.11.0002", null, null, 48, "CBTAGM",  "OUTROS", "SM", "TARIFA II");
		adiciona(130, 11567, "00.01.1310", "02.07.002", "1.11.0002", null, null, 50, "CBTAGM",  "OUTROS", "SM", "TARIFA II");
		adiciona(130, 11568, "00.01.1311", "02.07.002", "1.11.0002", null, null, 48, "LNGCRSO", "OUTROS", "SM", "TARIFA II");
		adiciona(130, 11569, "00.01.1312", "02.07.002", "1.11.0002", null, null, 50, "LNGCRSO", "OUTROS", "SM", "TARIFA II");
		
		adiciona(130, 11911, "00.01.1395", "02.07.002", "1.11.0002", null, null, 50, "CACORDO", "OUTROS", "XX", "TARIFA II");
		adiciona(130, 11912, "00.01.1396", "02.07.002", "1.11.0002", null, null, 50, "SACORDO", "OUTROS", "XX", "TARIFA II");
		adiciona(130, 12389, "00.01.1402", "02.07.002", "1.11.0002", null, null, 50, "COMPLTM", "COMPTM", "TM", "TARIFA II"); // COMPLEMENTO TAXA MINIMA
		                                                
		// TARIFA III                                   
		adiciona(153, 11581, "00.01.1324", "02.07.022", "1.11.0022", null, null, null,   null, "SUZANO", "GL", "TARIFA III");
		adiciona(153, 11573, "00.01.1316", "02.07.022", "1.11.0022", null, null, null,   null, "SUZANO", "CG", "TARIFA III");
		adiciona(153, 11573, "00.01.1316", "02.07.022", "1.11.0022", null, null, null,   null, "SUZANO", "CS", "TARIFA III");
		adiciona(153, 11575, "00.01.1318", "02.07.009", "1.11.0009", null, null, null,   null, "TEGRAM", "GS", "TARIFA III");
		adiciona(153, 11571, "00.01.1314", "02.07.003", "1.11.0003", null, null, null,   null, "VALE",   "CG", "TARIFA III");
		adiciona(153, 11571, "00.01.1314", "02.07.003", "1.11.0003", null, null, null,   null, "VALE",   "CS", "TARIFA III");
		adiciona(153, 11577, "00.01.1320", "02.07.027", "1.11.0027", null, null, null,   null, "VALE",   "GS", "TARIFA III");		
		adiciona(153, 11572, "00.01.1315", "02.07.017", "1.11.0017", null, null, null,   null, "VLI", 	 "CG", "TARIFA III");
		adiciona(153, 11572, "00.01.1315", "02.07.017", "1.11.0017", null, null, null,   null, "VLI", 	 "CS", "TARIFA III");
		adiciona(153, 11576, "00.01.1319", "02.07.017", "1.11.0017", null, null, null,   null, "VLI", 	 "GS", "TARIFA III");
		adiciona(153, 11570, "00.01.1313", "02.07.003", "1.11.0003", null, null, null,   null, "OUTROS", "CG", "TARIFA III");
		adiciona(153, 11570, "00.01.1313", "02.07.003", "1.11.0003", null, null, null,   null, "OUTROS", "CS", "TARIFA III");
		adiciona(153, 11574, "00.01.1317", "02.07.003", "1.11.0003", null, null, null,   null, "OUTROS", "GS", "TARIFA III");
		adiciona(153, 11579, "00.01.1322", "02.07.013", "1.11.0013", null, null, null, "MERC", "OUTROS", "GL", "TARIFA III");
		adiciona(153, 11580, "00.01.1323", "02.07.013", "1.11.0013", null, null, null, "ENTP", "OUTROS", "GL", "TARIFA III");	
		adiciona(153, 11582, "00.01.1325", "02.07.003", "1.11.0003", null, null, null, "FOME", "OUTROS", "CC", "TARIFA III");
		adiciona(153, 11583, "00.01.1326", "02.07.003", "1.11.0003", null, null, null, "FOME", "OUTROS", "CV", "TARIFA III");	
		adiciona(153, 11584, "00.01.1327", "02.07.003", "1.11.0003", null, null, null, "SEML", "OUTROS", "CC", "TARIFA III");
		adiciona(153, 11585, "00.01.1328", "02.07.003", "1.11.0003", null, null, null, "SEML", "OUTROS", "CV", "TARIFA III");
		adiciona(153, 12390, "00.01.1403", "02.07.003", "1.11.0003", null, null, null,   null, "COMPTM", "TM", "TARIFA III"); // COMPLEMENTO TAXA MINIMA

		// TARIFA V => no campo tempo vai o KDCategoria => 0 - IMP, 1 - EXP; 2 - CBTAGM;                          
		adiciona(170, 11599, "00.01.1342", "02.08.001", "1.12.0001", null, null, 0, "LNGCRSO", "XXXX", "CC", "PRIMEIRO PERIODO");
		adiciona(170, 11600, "00.01.1343", "02.08.001", "1.12.0001", null, null, 1, "LNGCRSO", "XXXX", "CC", "PRIMEIRO PERIODO");
		adiciona(170, 11601, "00.01.1344", "02.08.001", "1.12.0001", null, null, 2, "CBTAGM",  "XXXX", "CC", "PRIMEIRO PERIODO");
		adiciona(170, 11602, "00.01.1345", "02.08.002", "1.12.0002", null, null, 0, "LNGCRSO", "XXXX", "CC", "DEMAIS PERIODOS");
		adiciona(170, 11603, "00.01.1346", "02.08.002", "1.12.0002", null, null, 1, "LNGCRSO", "XXXX", "CC", "DEMAIS PERIODOS");
		adiciona(170, 11604, "00.01.1347", "02.08.002", "1.12.0002", null, null, 2, "CBTAGM",  "XXXX", "CC", "DEMAIS PERIODOS");
		adiciona(170, 11605, "00.01.1348", "02.08.001", "1.12.0001", null, null, 0, "LNGCRSO", "XXXX", "CV", "PRIMEIRO PERIODO");
		adiciona(170, 11606, "00.01.1349", "02.08.001", "1.12.0001", null, null, 1, "LNGCRSO", "XXXX", "CV", "PRIMEIRO PERIODO");
		adiciona(170, 11607, "00.01.1350", "02.08.001", "1.12.0001", null, null, 2, "CBTAGM",  "XXXX", "CV", "PRIMEIRO PERIODO");
		adiciona(170, 11608, "00.01.1351", "02.08.002", "1.12.0002", null, null, 0, "LNGCRSO", "XXXX", "CV", "DEMAIS PERIODOS");
		adiciona(170, 11609, "00.01.1352", "02.08.002", "1.12.0002", null, null, 1, "LNGCRSO", "XXXX", "CV", "DEMAIS PERIODOS");
		adiciona(170, 11610, "00.01.1353", "02.08.002", "1.12.0002", null, null, 2, "CBTAGM",  "XXXX", "CV", "DEMAIS PERIODOS");
		adiciona(170, 12391, "00.01.1404", "02.08.001", "1.12.0001", null, null, null, null, "COMPTM", "TM", "TARIFA V"); // COMPLEMENTO TAXA MINIMA
		
		// TARIFA VII GS                                  
		adiciona(155, 11623, "00.01.1366", "02.07.005", "1.11.0005", null, null, null, null, "OUTROS", "GS", "TARIFA VII");
		adiciona(155, 12392, "00.01.1405", "02.07.004", "1.11.0004", null, null, null, null, "COMPTM", "TM", "TARIFA VII"); // COMPLEMENTO TAXA MINIMA
		
		// TARIFA VII CC
		adiciona(250, 11625, "00.01.1368", "02.07.005", "1.11.0005", null, null, null, null, "OUTROS", "CC", "TARIFA VII");
		adiciona(250, 12392, "00.01.1405", "02.07.004", "1.11.0004", null, null, null, null, "COMPTM", "TM", "TARIFA VII"); // COMPLEMENTO TAXA MINIMA
		                                                
		// TARIFA VII_AM                                
		adiciona(210, 11628, "00.01.1371", "02.07.006", "1.11.0006", null, null, null, null, "OUTROS", "XX", "TARIFA VII_AM");
		adiciona(210, 11896, "00.01.1380", "02.07.014", "1.11.0014", null, null, null, null, "OUTROS", "GL", "TARIFA VII_AM");
		adiciona(210, 11897, "00.01.1381", "02.07.019", "1.11.0019", null, null, null, null, "VLI",    "XX", "TARIFA VII_AM");
		adiciona(210, 11898, "00.01.1382", "02.07.029", "1.11.0029", null, null, null, null, "VALE",   "XX", "TARIFA VII_AM");
		adiciona(210, 11899, "00.01.1383", "02.07.024", "1.11.0024", null, null, null, null, "SUZANO", "XX", "TARIFA VII_AM");
		adiciona(210, 11900, "00.01.1384", "02.07.010", "1.11.0010", null, null, null, null, "TEGRAM", "XX", "TARIFA VII_AM");
	
		return Collections.unmodifiableList(lista);		
	}
	
	@Override
	public String toString() {
		return "ServicoTospRm [servicoTosId=" + servicoTosId + ", servicoRmId=" + servicoRmId + ", codServico="
				+ codServico + ", codClassFin=" + codClassFin + ", codTabOrc=" + codTabOrc + ", tipo=" + tipo
				+ ", cliente=" + cliente + ", carga=" + carga + ", descricao=" + descricao + "]";
	}
	
	
}
