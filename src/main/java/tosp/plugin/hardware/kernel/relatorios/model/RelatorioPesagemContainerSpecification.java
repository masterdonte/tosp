package tosp.plugin.hardware.kernel.relatorios.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoRepository;
import tosp.product.alm.nucleus.generic.padroes.codigoiso.model.CodigoISO.KDGrupoISO;

public class RelatorioPesagemContainerSpecification extends CoRepository {
	
	public RelatorioPesagemContainerSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}
	
	@SuppressWarnings("unchecked")
	public List<RelatorioPesagemContainer> findByFilter(CoQueryObjectDynamic prCQOD) {
		
		String lFilter 		= RelatorioPesagemContainer.class.getSimpleName();

	    String lNavioMovimentoId    = prCQOD.getAsString(lFilter, "navioMovimentoId");
	    String lClienteFinId 	    = prCQOD.getAsString(lFilter, "clienteFinId");
	    String lClienteCargaId 	    = prCQOD.getAsString(lFilter, "clienteCargaId");
	    String lGrupoMercadoriaId 	= prCQOD.getAsString(lFilter, "grupoMercadoriaId");
		String lCodigoIsoId 	    = prCQOD.getAsString(lFilter, "codigoIsoId");
		String lModalidadeGm	    = prCQOD.getAsString(lFilter, "modalidadeGm");
		String lEstado	    		= prCQOD.getAsString(lFilter, "estado");
		String lNroContainer	    = prCQOD.getAsString(lFilter, "nroContainer");
		String lPlaca	    		= prCQOD.getAsString(lFilter, "placa");
		String lCategoria	    	= prCQOD.getAsString(lFilter, "categoria");
		String lChave	    		= prCQOD.getAsString(lFilter, "chave");
		String lCheioVazio	    	= prCQOD.getAsString(lFilter, "cheioVazio");
		String lKdDB	    		= prCQOD.getAsString(lFilter, "kdDB");
		String lKdFR	    		= prCQOD.getAsString(lFilter, "kdFR");
		String lKdHB	    		= prCQOD.getAsString(lFilter, "kdHB");
		String lKdOT	    		= prCQOD.getAsString(lFilter, "kdOT");
		String lKdPL	    		= prCQOD.getAsString(lFilter, "kdPL");
		String lKdRE	    		= prCQOD.getAsString(lFilter, "kdRE");
		String lKdTA	    		= prCQOD.getAsString(lFilter, "kdTA");
		String lDataPesagemIni        = prCQOD.getAsString(lFilter, "dataPesagemIni");
		String lDataPesagemFim   		= prCQOD.getAsString(lFilter, "dataPesagemFim");
		
		StringBuilder lSql = new StringBuilder(""
				+ " SELECT "
				+ " CMV.ID, "
				+ " NV.NOME NAVIO, "
				+ " CONT.NROCONTAINER, "
				+ " CI.CODIGO || ' / ' || DECODE(MER.CARGA, 0, 'CHEIO', 1, 'VAZIO') AS DETALHE, "
				+ " regexp_replace(LISTAGG(CLICARGA.NOME || ' (' || CLICARGA.IDOO || ')' || ',' ) WITHIN GROUP (ORDER BY CLICARGA.NOME ),'([^,]+)(,\\1)*(,|$)', '\\1\\3') CLIENTE_CARGA, "
				+ " regexp_replace(LISTAGG(CLIFIN.NOME || ' (' || CLIFIN.IDOO || ')' || ',' ) WITHIN GROUP (ORDER BY CLIFIN.NOME ),'([^,]+)(,\\1)*(,|$)', '\\1\\3') CLIENTE_FINANCEIRO, "
				+ " VEIC.NOME AS PLACA, CONT.TARA AS TARA_CONTAINER, "
				+ " PGTARA.OCORRENCIA AS DATA_TARA, PGTARA.PESO AS PESO_TARA, "
				+ " PGCHEIA.OCORRENCIA AS DATA_PESO_CHEIO, "
				+ " PGCHEIA.PESO AS PESO_CHEIO, "
				+ " PGLIQ.OCORRENCIA AS DATA_LIQUIDO,  "
				+ " PGLIQ.PESO AS PESO_LIQUIDO, PGCON.ID AS PESAGEMCONJUNTOID "
				+ " FROM NUCLEUS.CONTAINERMOVIMENTO CMV "
				+ " INNER JOIN NUCLEUS.MERCADORIA MER ON MER.ID=CMV.ID "
				+ " INNER JOIN NUCLEUS.CONTAINER CONT ON CONT.ID= CMV.CONTAINERID "
				+ " INNER JOIN NUCLEUS.CODIGOISO CI ON CI.ID= CONT.CODIGOISOID  "
				+ " INNER JOIN NUCLEUS.GMM GMM ON GMM.MERCADORIAID=MER.ID "
				+ " INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.ID=GMM.GRUPOMERCADORIAID "
				+ " INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO TMN ON TMN.ID = GM.TRANSPORTEMOVIMENTOID "
				+ " INNER JOIN NUCLEUS.TRANSPORTE NV ON NV.ID=TMN.TRANSPORTEID "
				+ " INNER JOIN NUCLEUS.DOCUMENTALM DM ON DM.MERCADORIAID = MER.ID "
				+ " INNER JOIN NUCLEUS.DOCUMENTAL DOC ON DOC.ID= DM.DOCUMENTALID "
				+ " INNER JOIN NUCLEUS.TIPODOCUMENTO TPD ON TPD.ID = DOC.TIPODOCUMENTOID AND TPD.SIGLA != 'AEC' "
				+ " INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL CLIFIN ON CLIFIN.ID = DOC.CLIENTEIDFIN "
				+ " INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL CLICARGA ON CLICARGA.ID = GM.CLIENTEID "
				+ " INNER JOIN NUCLEUS.PESAGEMMERCADORIA PGMER ON PGMER.MERCADORIAID = MER.ID  AND PGMER.ID = (SELECT MAX(PGMER2.ID) FROM NUCLEUS.PESAGEMMERCADORIA PGMER2 WHERE PGMER2.MERCADORIAID=MER.ID) "
				+ " INNER JOIN NUCLEUS.PESAGEMCONJUNTO PGCON ON PGCON.ID = PGMER.PESAGEMCONJUNTOID "
				+ " INNER JOIN NUCLEUS.PESAGEMTRANSPORTE PGT ON PGT.ID = PGMER.PESAGEMTRANSPORTEID"
				+ " INNER JOIN NUCLEUS.PESAGEM PGTARA ON PGTARA.ID = PGT.ID"
				+ " INNER JOIN NUCLEUS.PESAGEM PGLIQ ON PGLIQ.ID = PGMER.ID "
				+ " INNER JOIN NUCLEUS.PESAGEM PGCHEIA ON PGCHEIA.ID = PGCON.ID"
				+ " INNER JOIN AAM.DISPOSITIVO DIS ON DIS.ID = PGCHEIA.DISPOSITIVOFISICOID"
				+ " INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO TMV ON TMV.ID=PGT.TRANSPORTEMOVIMENTOID "
				+ " INNER JOIN NUCLEUS.TRANSPORTE VEIC ON VEIC.ID=TMV.TRANSPORTEID "
				+ " WHERE 1 = 1 "
				+ " AND PGCHEIA.OCORRENCIA BETWEEN  to_DATE(:DATAPESAGEMINI, 'DD/MM/YYYY HH24:MI:SS') AND to_DATE(:DATAPESAGEMFIM, 'DD/MM/YYYY HH24:MI:SS')");
		
		
		if (lNavioMovimentoId != null && !lNavioMovimentoId.isEmpty())
			lSql.append("AND TMN.ID = :NAVIOMOVIMENTOID ");	

		if (lClienteFinId != null && !lClienteFinId.isEmpty())
			lSql.append("AND CLIFIN.ID = :CLIENTEFINID ");	

		if (lClienteCargaId != null && !lClienteCargaId.isEmpty())
			lSql.append("AND CLICARGA.ID = :CLIENTECARGAID ");	
		
		if (lGrupoMercadoriaId != null && !lGrupoMercadoriaId.isEmpty())
			lSql.append("AND GM.ID = :GRUPOMERCADORIAID ");

		if (lCodigoIsoId != null && !lCodigoIsoId.isEmpty())
			lSql.append("AND CI.ID = :CODIGOISOID ");
		
		if (lModalidadeGm != null && !lModalidadeGm.trim().isEmpty())
			lSql.append("AND GM.MODALIDADE = :MODALIDADEGM ");

		if (lCategoria != null && !lCategoria.trim().isEmpty())
			lSql.append("AND GM.CATEGORIA = :CATEGORIA ");
		
		if (lEstado != null && !lEstado.trim().isEmpty())
			lSql.append("AND MER.ESTADO = :ESTADO ");
		
		if (lNroContainer != null && !lNroContainer.trim().isEmpty())
			lSql.append("AND CONT.NROCONTAINER = TRIM(:NROCONTAINER) ");
		
		if (lChave != null && !lChave.trim().trim().isEmpty())
			lSql.append("AND GM.CHAVE = TRIM(:CHAVE) ");

		if (lCheioVazio != null && !lCheioVazio.trim().isEmpty())
			lSql.append("AND MER.CARGA = :CHEIOVAZIO ");

		if (lPlaca != null && !lPlaca.trim().isEmpty())
			lSql.append("AND VEIC.NOME = TRIM(:PLACA)");
		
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
        
        lSql.append(" GROUP BY CMV.ID, NV.NOME, CONT.NROCONTAINER, CI.CODIGO, MER.CARGA, VEIC.NOME, CONT.TARA, PGTARA.OCORRENCIA, PGTARA.PESO, PGCHEIA.OCORRENCIA, PGCHEIA.PESO, PGLIQ.OCORRENCIA, PGCHEIA.PESO, PGCHEIA.OCORRENCIA, PGLIQ.PESO, PGCON.ID ");
        lSql.append(" ORDER BY  PGCHEIA.OCORRENCIA ASC");
        
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());	

		
		if (lNavioMovimentoId != null && !lNavioMovimentoId.isEmpty())
			lQuery.setParameter("NAVIOMOVIMENTOID", lNavioMovimentoId);	

		if (lClienteFinId != null && !lClienteFinId.isEmpty())
			lQuery.setParameter("CLIENTEFINID", lClienteFinId);	

		if (lClienteCargaId != null && !lClienteCargaId.isEmpty())
			lQuery.setParameter("CLIENTECARGAID", lClienteCargaId);	
		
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

		if (lPlaca != null && !lPlaca.trim().isEmpty())
			lQuery.setParameter("PLACA", lPlaca);
		
		if (lDataPesagemIni != null)
			lQuery.setParameter("DATAPESAGEMINI", lDataPesagemIni);

		if (lDataPesagemFim != null)
			lQuery.setParameter("DATAPESAGEMFIM", lDataPesagemFim);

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
		
		lQuery.setResultTransformer(new RelatorioPesagemContainerTransformer());
		
		List<RelatorioPesagemContainer> lList = lQuery.list();
		//System.out.println(lList.size());
		return lList;
	}
}
