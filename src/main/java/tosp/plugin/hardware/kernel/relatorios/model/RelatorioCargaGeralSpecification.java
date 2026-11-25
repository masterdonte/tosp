package tosp.plugin.hardware.kernel.relatorios.model;

import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoRepository;

public class RelatorioCargaGeralSpecification extends CoRepository {
	
	public RelatorioCargaGeralSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}
	
	@SuppressWarnings("unchecked")
	public List<RelatorioCargaGeral> findByFilter(CoQueryObjectDynamic prCQOD) {
		
		String lFilter 		= RelatorioCargaGeral.class.getSimpleName();

	    String lNavioMovimentoId    = prCQOD.getAsString(lFilter, "navioMovimentoId");
	    String lClienteIdFin 	    = prCQOD.getAsString(lFilter, "clienteIdFin");
	    String lGrupoMercadoriaId 	= prCQOD.getAsString(lFilter, "grupoMercadoriaId");
		String lModalidadeGm	   	= prCQOD.getAsString(lFilter, "modalidadeGm");
		String lCategoria	    	= prCQOD.getAsString(lFilter, "categoria");
		String lEstado	    		= prCQOD.getAsString(lFilter, "estado");
		String lCemercante	    	= prCQOD.getAsString(lFilter, "cemercante");
		String lRegime	    	    = prCQOD.getAsString(lFilter, "regime");
		String lMarca	    	    = prCQOD.getAsString(lFilter, "marca");
		String lDataEntradaInicio   = prCQOD.getAsString(lFilter, "dataEntradaInicio");
		String lDataEntradaFim   	= prCQOD.getAsString(lFilter, "dataEntradaFim");
		String lDataSaidaInicio    	= prCQOD.getAsString(lFilter, "dataSaidaInicio");
		String lDataSaidaFim    	= prCQOD.getAsString(lFilter, "dataSaidaFim");
				
		StringBuilder lSql = new StringBuilder("SELECT a.NAVIO, a.modalidade, a.categoria, a.nrogrupo, a.cemercante, a.detalhe, a.marca, a.cliente, a.pbm, a.qtdprevisto, "
				+ "a.QTDENTRADO, "
				+ "a.QTDSAIDO, "
				+ "a.SALDO, "
				+ "LISTAGG(a.clientefinanceiro) WITHIN GROUP (ORDER BY a.clientefinanceiro ) as CLIENTEFINANCEIRO  "
				+ "from(  "
				+ "SELECT  "
				+ "distinct  "
				+ "TR.NOME AS NAVIO,  "
				+ "DECODE(GM.MODALIDADE, 0, 'LONGO CURSO', 1, 'MERCOSUL', 2, 'CABOTAGEM') AS MODALIDADE, "
				+ "DECODE(GM.CATEGORIA, 0, 'IMPORTAÇÃO', 1, 'EXPORTAÇÃO', 2, 'TRANSBORDO', 3, 'ARMAZENAGEM', 4, 'OPERADOR', 5, 'TRÂNSITO') AS CATEGORIA, "
				+ "GM.NROGRUPO, "
				+ "GM.CHAVE AS CEMERCANTE, "
				+ "FM.NOME AS DETALHE, "
				+ "CA.MARCA AS MARCA, "
				+ "CLIENTE.NOME CLIENTE, " 
				+ "CLIFIN.NOME || ' - ' || CLIFIN.IDOO AS CLIENTEFINANCEIRO, "
				+ "ME.PBM AS PBM, "
				+ "ME.QTDP AS QTDPREVISTO, "
				+ "ME.QTDENTRADO AS QTDENTRADO, "
				+ "ME.QTDSAIDO AS QTDSAIDO, "
				+ "ME.QTD AS SALDO "
				+ "FROM NUCLEUS.TRANSPORTEMOVIMENTO TMV\r\n"
				+ "INNER JOIN NUCLEUS.NAVIOMOVIMENTO NMV ON NMV.ID = TMV.ID\r\n"
				+ "INNER JOIN NUCLEUS.TRANSPORTE TR ON TR.ID= TMV.TRANSPORTEID\r\n"
				+ "INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.TRANSPORTEMOVIMENTOID=TMV.ID\r\n"
				+ "INNER JOIN NUCLEUS.CARGA CA ON CA.GRUPOMERCADORIAID = GM.ID\r\n"
				+ "INNER JOIN NUCLEUS.MERCADORIA ME ON CA.ID =ME.ID\r\n"
				+ "LEFT JOIN NUCLEUS.FORMATO FM ON FM.ID=ME.FORMATOID\r\n"
				+ "INNER JOIN NUCLEUS.IDEMMERCADORIA IDMM ON IDMM.GRUPOMERCADORIAID = GM.ID\r\n"
				+ "INNER JOIN NUCLEUS.TIPOGM TGM ON TGM.ID = GM.TIPOGMID\r\n"
				+ "LEFT JOIN NUCLEUS.ORGANIZACAOOPERACIONAL CLIENTE ON CLIENTE.ID=GM.CLIENTEID\r\n"
				+ "LEFT JOIN NUCLEUS.DOCUMENTALM DM ON DM.MERCADORIAID = ME.ID\r\n"
				+ "LEFT JOIN NUCLEUS.DOCUMENTAL DOC ON DOC.ID= DM.DOCUMENTALID\r\n"
				+ "LEFT JOIN NUCLEUS.TIPODOCUMENTO TPD ON TPD.ID = DOC.TIPODOCUMENTOID\r\n"
				+ "LEFT JOIN NUCLEUS.ORGANIZACAOOPERACIONAL CLIFIN ON CLIFIN.ID = DOC.CLIENTEIDFIN\r\n"
				+ "LEFT JOIN NUCLEUS.GMIMPORTACAO GMI ON GMI.ID= GM.ID "
				+ "WHERE 1 = 1 ");
		
		
		if (StringUtils.isNotBlank(lNavioMovimentoId))
			lSql.append("AND NMV.ID = :NAVIOMOVIMENTOID ");	
		
		if (StringUtils.isNotBlank(lClienteIdFin))
			lSql.append("AND CLIFIN.ID = :CLIENTEIDFIN ");	

		if (StringUtils.isNotBlank(lGrupoMercadoriaId))
			lSql.append("AND GM.ID = :GRUPOMERCADORIAID ");
		
		if (StringUtils.isNotBlank(lModalidadeGm))
			lSql.append("AND GM.MODALIDADE = :MODALIDADEGM ");

		if (StringUtils.isNotBlank(lCategoria))
			lSql.append("AND GM.CATEGORIA = :CATEGORIA ");
		
		if (StringUtils.isNotBlank(lEstado))
			lSql.append("AND ( (:ESTADO = 3 AND ME.ESTADO IN (1,2)) OR ME.ESTADO = NVL(:ESTADO,  ME.ESTADO)) ");
		
		if (StringUtils.isNotBlank(lCemercante))
			lSql.append("AND GM.CHAVE = :CHAVE ");

		if (StringUtils.isNotBlank(lMarca))
			lSql.append("AND CA.MARCA = :MARCA ");
		
		if (StringUtils.isNotBlank(lRegime))
			lSql.append("AND (:REGIME is null or GMI.REGIME = NVL(:REGIME, GMI.REGIME)) ");

		if (StringUtils.isNotBlank(lDataEntradaInicio))
			lSql.append("AND ME.ENTRADA >= TO_DATE(:DATAENTRADAINICIO, 'DD/MM/YYYY HH24:MI') ");

		if (StringUtils.isNotBlank(lDataEntradaFim))
			lSql.append("AND ME.ENTRADA <= TO_DATE(:DATAENTRADAFIM, 'DD/MM/YYYY HH24:MI') ");

		if (StringUtils.isNotBlank(lDataSaidaInicio))
			lSql.append("AND ME.SAIDA >= TO_DATE(:DATASAIDAINICIO, 'DD/MM/YYYY HH24:MI') ");

		if (StringUtils.isNotBlank(lDataSaidaFim))
			lSql.append("AND ME.SAIDA <= TO_DATE(:DATASAIDAFIM, 'DD/MM/YYYY HH24:MI') ");
	
		lSql.append(") A ");
        lSql.append(" GROUP BY a.NAVIO, a.modalidade, a.categoria, a.nrogrupo, a.cemercante, a.detalhe, a.marca, a.cliente, a.pbm, a.qtdprevisto, a.qtdentrado, a.QTDSAIDO, a.SALDO");
        
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());	

		
		if (StringUtils.isNotBlank(lNavioMovimentoId))
			lQuery.setParameter("NAVIOMOVIMENTOID", lNavioMovimentoId);	
		
		if (StringUtils.isNotBlank(lClienteIdFin))
			lQuery.setParameter("CLIENTEIDFIN", lClienteIdFin);	

		if (StringUtils.isNotBlank(lGrupoMercadoriaId))
			lQuery.setParameter("GRUPOMERCADORIAID", lGrupoMercadoriaId);	

		
		if (StringUtils.isNotBlank(lModalidadeGm))
			lQuery.setParameter("MODALIDADEGM", lModalidadeGm);

		if (StringUtils.isNotBlank(lCategoria))
			lQuery.setParameter("CATEGORIA", lCategoria);
		
		if (StringUtils.isNotBlank(lEstado))
			lQuery.setParameter("ESTADO", lEstado);
		
		if (StringUtils.isNotBlank(lCemercante))
			lQuery.setParameter("CHAVE", lCemercante.trim());
	

		if (StringUtils.isNotBlank(lMarca))
			lQuery.setParameter("MARCA", lMarca.trim());
		
		if (StringUtils.isNotBlank(lRegime))
			lQuery.setParameter("REGIME", lRegime);

		
		if (StringUtils.isNotBlank(lDataEntradaInicio))
			lQuery.setParameter("DATAENTRADAINICIO", lDataEntradaInicio);

		if (StringUtils.isNotBlank(lDataEntradaFim))
			lQuery.setParameter("DATAENTRADAFIM", lDataEntradaFim);

		if (StringUtils.isNotBlank(lDataSaidaInicio))
			lQuery.setParameter("DATASAIDAINICIO",  lDataSaidaInicio);

		if (StringUtils.isNotBlank(lDataSaidaFim))
			lQuery.setParameter("DATASAIDAFIM", lDataSaidaFim);
        

		if (prCQOD.exists(lFilter, "page")) {
			Integer lPage = prCQOD.getAsInteger(lFilter, "page");
			if (lPage != null) {
				lQuery.setFirstResult(lPage * CoConstant.PAGE_SIZE);
				lQuery.setMaxResults(CoConstant.PAGE_SIZE);
			}
		}
		
		lQuery.addScalar("navio");
		lQuery.addScalar("modalidade");
		lQuery.addScalar("categoria");
		lQuery.addScalar("nroGrupo");
		lQuery.addScalar("cemercante");
		lQuery.addScalar("detalhe");
		lQuery.addScalar("marca");
		lQuery.addScalar("cliente");
		lQuery.addScalar("clienteFinanceiro");
		lQuery.addScalar("pbm");
		lQuery.addScalar("qtdPrevisto");
		lQuery.addScalar("qtdEntrado");
		lQuery.addScalar("qtdSaido");
		lQuery.addScalar("saldo");
		
		
		lQuery.setResultTransformer(Transformers.aliasToBean(RelatorioCargaGeral.class));
		List<RelatorioCargaGeral> lList = lQuery.list();
		return lList;
	}
}
