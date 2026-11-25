package tosp.plugin.hardware.kernel.relatorios.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoRepository;
import tosp.product.alm.nucleus.generic.padroes.codigoiso.model.CodigoISO.KDGrupoISO;

public class RelatorioMovContainerSpecification extends CoRepository {
	
	public RelatorioMovContainerSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}
	
	@SuppressWarnings("unchecked")
	public List<RelatorioMovContainer> findByFilter(CoQueryObjectDynamic prCQOD) {
		
		String lFilter 		= RelatorioMovContainer.class.getSimpleName();

	    String lNavioMovimentoId    = prCQOD.getAsString(lFilter, "navioMovimentoId");
	    String lClienteId 	        = prCQOD.getAsString(lFilter, "clienteId");
	    String lClienteIdFin 	    = prCQOD.getAsString(lFilter, "clienteIdFin");
	    String lGrupoMercadoriaId 	= prCQOD.getAsString(lFilter, "grupoMercadoriaId");
		String lCodigoIsoId 	    = prCQOD.getAsString(lFilter, "codigoIsoId");
		String lModalidadeGm	   	= prCQOD.getAsString(lFilter, "modalidadeGm");
		String lCategoria	    	= prCQOD.getAsString(lFilter, "categoria");
		String lEstado	    		= prCQOD.getAsString(lFilter, "estado");
		String lNroContainer	    = prCQOD.getAsString(lFilter, "nroContainer");
		String lChave	    		= prCQOD.getAsString(lFilter, "chave");
		String lCheioVazio	    	= prCQOD.getAsString(lFilter, "cheioVazio");
		String lRegime	    	    = prCQOD.getAsString(lFilter, "regime");
		String lKdDB	    		= prCQOD.getAsString(lFilter, "kdDB");
		String lKdFR	    		= prCQOD.getAsString(lFilter, "kdFR");
		String lKdHB	    		= prCQOD.getAsString(lFilter, "kdHB");
		String lKdOT	    		= prCQOD.getAsString(lFilter, "kdOT");
		String lKdPL	    		= prCQOD.getAsString(lFilter, "kdPL");
		String lKdRE	    		= prCQOD.getAsString(lFilter, "kdRE");
		String lKdTA	    		= prCQOD.getAsString(lFilter, "kdTA");
		//Boolean lKdFreeTime			= prCQOD.getAsType(lFilter, "kdFT");
		Date lDataEntradaInicio     = prCQOD.getAsDateTime(lFilter, "dataEntradaInicio", new Locale("pt_BR"));
		Date lDataEntradaFim   		= prCQOD.getAsDateTime(lFilter, "dataEntradaFim", new Locale("pt_BR"));
		Date lDataSaidaInicio    	= prCQOD.getAsDateTime(lFilter, "dataSaidaInicio", new Locale("pt_BR"));
		Date lDataSaidaFim    		= prCQOD.getAsDateTime(lFilter, "dataSaidaFim", new Locale("pt_BR"));
		
		// Implementar o codigo do freeTime e descomentar a linha da variavel lKdFreeTime que ja pega o parametro da view
		
		StringBuilder lSql = new StringBuilder(""
				+ "SELECT "
				+ "CMV.ID, "
				+ "TR.NOME AS NAVIO, "
				+ "DECODE(NVM.MODALIDADE, 0, 'LONGO CURSO', 1, 'MERCOSUL', 2, 'CABOTAGEM') AS MODALIDADENAVIO, "
				+ "CN.NROCONTAINER AS CONTAINER, "
				+ "DECODE(gm.categoria, 0, 'IMPORTAÇÃO', 1, 'EXPORTAÇÃO', 2, 'TRANSBORDO', 3, 'ARMAZENAGEM', 4, 'OPERADOR', 5, 'TRANSITO') AS CATEGORIA, "
				+ "DECODE(gm.MODALIDADE, 0, 'LONGO CURSO', 1, 'MERCOSUL', 2, 'CABOTAGEM') AS MODALIDADEGM, "
				+ "LISTAGG(GM.NROGRUPO || ', ') WITHIN GROUP (ORDER BY CN.NROCONTAINER) AS NROGRUPO, "
				+ "CI.CODIGO || ' / ' || DECODE(MER.CARGA, 0, 'CHEIO', 1, 'VAZIO') AS DETALHE, "
				+ "LISTAGG( CLI.NOME || ' - ' || CLI.IDOO || ', ' ) WITHIN GROUP (ORDER BY CN.NROCONTAINER) AS CLIENTE, "
				+ "CLIFIN.NOME || ' - ' || CLIFIN.IDOO AS CLIENTEFIN, "
				+ "CN.TARA AS TARACONTAINER, "
				+ "MER.PBM AS PESOMANIFESTADOMERCADORIA, "
				+ "MER.PLR AS PESOLIQUID0MERCADORIA, "
				+ "MER.ENTRADA AS DATAENTRADA, "
				+ "MER.SAIDA AS DATASAIDA, "
				+ "FM.NOME AS FORMATO "				
				+ "FROM NUCLEUS.CONTAINERMOVIMENTO CMV "
				+ "INNER JOIN NUCLEUS.MERCADORIA MER ON MER.ID = CMV.ID "
				+ "INNER JOIN NUCLEUS.CONTAINER CN ON CN.ID = CMV.CONTAINERID "
				+ "INNER JOIN NUCLEUS.CODIGOISO CI ON CI.ID = CN.CODIGOISOID "
				+ "INNER JOIN NUCLEUS.FORMATO FM ON FM.ID = CI.FORMATOID "
				+ "INNER JOIN NUCLEUS.GMM GMM ON GMM.MERCADORIAID = CMV.ID "
				+ "INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.ID = GMM.GRUPOMERCADORIAID "
				+ "LEFT  JOIN NUCLEUS.GMIMPORTACAO GMI ON GMI.id= GM.ID "
				+ "INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL CLI ON CLI.ID= GM.CLIENTEID "
				+ "INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO TMN ON TMN.ID = GM.TRANSPORTEMOVIMENTOID "
				+ "INNER JOIN NUCLEUS.NAVIOMOVIMENTO NVM ON NVM.ID = TMN.ID "
				+ "INNER JOIN NUCLEUS.TRANSPORTE TR ON TR.ID = TMN.TRANSPORTEID "
				+ "LEFT JOIN NUCLEUS.DOCUMENTALM DM ON DM.ID = (SELECT MAX(DM1.ID) FROM NUCLEUS.DOCUMENTALM DM1 WHERE DM1.MERCADORIAID = MER.ID)  "
				+ "LEFT JOIN NUCLEUS.DOCUMENTAL DC ON DC.ID = DM.DOCUMENTALID "
				+ "LEFT JOIN NUCLEUS.ORGANIZACAOOPERACIONAL CLIFIN ON CLIFIN.ID = DC.CLIENTEIDFIN "
				+ "WHERE 1 = 1 ");
		
		
		if (lNavioMovimentoId != null && !lNavioMovimentoId.isEmpty())
			lSql.append("AND TMN.ID = :NAVIOMOVIMENTOID ");	

		if (lClienteId != null && !lClienteId.isEmpty())
			lSql.append("AND CLI.ID = :CLIENTEID ");	
		
		if (lClienteIdFin != null && !lClienteIdFin.isEmpty())
			lSql.append("AND DC.CLIENTEIDFIN = :CLIENTEIDFIN ");	

		if (lGrupoMercadoriaId != null && !lGrupoMercadoriaId.isEmpty())
			lSql.append("AND GM.ID = :GRUPOMERCADORIAID ");

		if (lCodigoIsoId != null && !lCodigoIsoId.isEmpty())
			lSql.append("AND CI.ID = :CODIGOISOID ");
		
		if (lModalidadeGm != null && !lModalidadeGm.trim().isEmpty())
			lSql.append("AND GM.MODALIDADE = :MODALIDADEGM ");

		if (lCategoria != null && !lCategoria.trim().isEmpty())
			lSql.append("AND GM.CATEGORIA = :CATEGORIA ");
		
		if (lEstado != null && !lEstado.trim().isEmpty())
			lSql.append("AND ( (:ESTADO = 3 AND MER.ESTADO IN (1,2)) OR MER.ESTADO = NVL(:ESTADO,  MER.ESTADO)) ");
		
		if (lNroContainer != null && !lNroContainer.trim().isEmpty())
			lSql.append("AND CN.NROCONTAINER = TRIM(:NROCONTAINER) ");
		
		if (lChave != null && !lChave.trim().trim().isEmpty())
			lSql.append("AND GM.CHAVE = TRIM(:CHAVE) ");

		if (lCheioVazio != null && !lCheioVazio.trim().isEmpty())
			lSql.append("AND MER.CARGA = :CHEIOVAZIO ");
		
		if (lRegime != null && !lRegime.trim().isEmpty())
			lSql.append("AND (:REGIME is null or GMI.REGIME = NVL(:REGIME, GMI.REGIME)) ");

		if (lDataEntradaInicio != null)
			lSql.append("AND to_char(MER.ENTRADA, 'YYYYMMDDHH24MISS') >= :DATAENTRADAINICIO ");

		if (lDataEntradaFim != null)
			lSql.append("AND to_char(MER.ENTRADA, 'YYYYMMDDHH24MISS') <= :DATAENTRADAFIM ");

		if (lDataSaidaInicio != null)
			lSql.append("AND to_char(MER.SAIDA, 'YYYYMMDDHH24MISS') >= :DATASAIDAINICIO ");

		if (lDataSaidaFim != null)
			lSql.append("AND to_char(MER.SAIDA, 'YYYYMMDDHH24MISS') <= :DATASAIDAFIM ");
		
        CoEnumWord<KDGrupoISO> lCoEnumWord = new CoEnumWord<KDGrupoISO>(KDGrupoISO.kdDB, KDGrupoISO.values().length);

        if ("true".equals(lKdDB))
            lCoEnumWord.setEnumEnabled(KDGrupoISO.kdDB);
        else
            lCoEnumWord.setEnumDisabled(KDGrupoISO.kdDB);

        if ("true".equals(lKdHB))
            lCoEnumWord.setEnumEnabled(KDGrupoISO.kdHB);
        else
            lCoEnumWord.setEnumDisabled(KDGrupoISO.kdHB);

        if ("true".equals(lKdRE))
            lCoEnumWord.setEnumEnabled(KDGrupoISO.kdRE);
        else
            lCoEnumWord.setEnumDisabled(KDGrupoISO.kdRE);

        if ("true".equals(lKdOT))
            lCoEnumWord.setEnumEnabled(KDGrupoISO.kdOT);
        else
            lCoEnumWord.setEnumDisabled(KDGrupoISO.kdOT);

        if ("true".equals(lKdFR))
            lCoEnumWord.setEnumEnabled(KDGrupoISO.kdFR);
        else
            lCoEnumWord.setEnumDisabled(KDGrupoISO.kdFR);

        if ("true".equals(lKdPL))
            lCoEnumWord.setEnumEnabled(KDGrupoISO.kdPL);
        else
            lCoEnumWord.setEnumDisabled(KDGrupoISO.kdPL);

        if ("true".equals(lKdTA))
            lCoEnumWord.setEnumEnabled(KDGrupoISO.kdTA);
        else
            lCoEnumWord.setEnumDisabled(KDGrupoISO.kdTA);

        Integer lGrupoISO = lCoEnumWord.getInteger();

        if (lGrupoISO != 0) {
        	lSql.append(" AND bitand(CI.GRUPOISO,:GRUPOISO) > 0 ");
        }
        
        lSql.append(" GROUP BY CMV.ID, TR.NOME, GM.CATEGORIA, NVM.MODALIDADE, CN.NROCONTAINER, GM.MODALIDADE,CN.TARA, CI.CODIGO, MER.CARGA, MER.PBM, MER.PBM, MER.PLR, MER.ENTRADA, MER.SAIDA, FM.NOME, ");
        lSql.append("CLIFIN.NOME || ' - ' || CLIFIN.IDOO ORDER BY CN.NROCONTAINER ASC");
        
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());	

		
		if (lNavioMovimentoId != null && !lNavioMovimentoId.isEmpty())
			lQuery.setParameter("NAVIOMOVIMENTOID", lNavioMovimentoId);	

		if (lClienteId != null && !lClienteId.isEmpty())
			lQuery.setParameter("CLIENTEID", lClienteId);
		
		if (lClienteIdFin != null && !lClienteIdFin.isEmpty())
			lQuery.setParameter("CLIENTEIDFIN", lClienteIdFin);	

		if (lGrupoMercadoriaId != null && !lGrupoMercadoriaId.isEmpty())
			lQuery.setParameter("GRUPOMERCADORIAID", lGrupoMercadoriaId);	

		if (lCodigoIsoId != null && !lCodigoIsoId.isEmpty())
			lQuery.setParameter("CODIGOISOID", lCodigoIsoId);
		
		if (lModalidadeGm != null && !lModalidadeGm.trim().isEmpty())
			lQuery.setParameter("MODALIDADEGM", lModalidadeGm);

		if (lCategoria != null && !lCategoria.trim().isEmpty())
			lQuery.setParameter("CATEGORIA", lCategoria);
		
		if (lEstado != null && !lEstado.trim().isEmpty())
			lQuery.setParameter("ESTADO", lEstado);
		
		if (lNroContainer != null && !lNroContainer.trim().isEmpty())
			lQuery.setParameter("NROCONTAINER", lNroContainer);
		
		if (lChave != null && !lChave.trim().isEmpty())
			lQuery.setParameter("CHAVE", lChave);

		if (lCheioVazio != null && !lCheioVazio.trim().isEmpty())
			lQuery.setParameter("CHEIOVAZIO", lCheioVazio);
		
		if (lRegime != null && !lRegime.trim().isEmpty())
			lQuery.setParameter("REGIME", lRegime);
		
		if (lDataEntradaInicio != null)
			lQuery.setParameter("DATAENTRADAINICIO", new SimpleDateFormat("yyyyMMddHHmmss").format(lDataEntradaInicio));

		if (lDataEntradaFim != null)
			lQuery.setParameter("DATAENTRADAFIM", new SimpleDateFormat("yyyyMMddHHmmss").format(lDataEntradaFim));

		if (lDataSaidaInicio != null)
			lQuery.setParameter("DATASAIDAINICIO",  new SimpleDateFormat("yyyyMMddHHmmss").format(lDataSaidaInicio));

		if (lDataSaidaFim != null)
			lQuery.setParameter("DATASAIDAFIM", new SimpleDateFormat("yyyyMMddHHmmss").format(lDataSaidaFim));
        
		if (lGrupoISO != 0) {
			lQuery.setParameter("GRUPOISO", lGrupoISO);
		}
		
		if (prCQOD.exists(lFilter, "page")) {
			Integer lPage = prCQOD.getAsInteger(lFilter, "page");
			if (lPage != null) {
				lQuery.setFirstResult(lPage * CoConstant.PAGE_SIZE);
				lQuery.setMaxResults(CoConstant.PAGE_SIZE);
			}
		}
		
		lQuery.setResultTransformer(new RelatorioMovContainerTransformer());
		
		List<RelatorioMovContainer> lList = lQuery.list();
		//System.out.println(lList.size());
		return lList;
	}
}
