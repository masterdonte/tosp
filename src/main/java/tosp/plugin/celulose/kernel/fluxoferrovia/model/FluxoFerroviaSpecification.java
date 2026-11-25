package tosp.plugin.celulose.kernel.fluxoferrovia.model;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporte;

@SuppressWarnings("unchecked")
public class FluxoFerroviaSpecification extends CoSpecification<ComposicaoTransporte> {

	public FluxoFerroviaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, ComposicaoTransporte.class, prTransactionName);
	}

	public List<ComposicaoTransporte> findByComposicao(CoQueryObjectDynamic prCQOD) {	
		Long lComposicaoId = prCQOD.getAsLong(aFilter, "composicaoId");
		Boolean lIsEntrada = prCQOD.getAsType(aFilter, "tipoes");

		StringBuilder lSql = new StringBuilder("SELECT CT.* FROM NUCLEUS.COMPOSICAOTRANSPORTE CT ");
		lSql.append(" INNER JOIN NUCLEUS.COMPOSICAO CP ON CP.ID = CT.COMPOSICAOID ");
		lSql.append(" INNER JOIN NUCLEUS.TRANSPORTE TRP ON TRP.ID = CT.TRANSPORTEID ");
		lSql.append(" WHERE CT.COMPOSICAOID = :COMPOSICAOID ");
		//lSql.append(" AND upper(TRP.NOME) LIKE upper(:IDENTIFICADORVAGAO) ");
		if (lIsEntrada) {
			lSql.append(" AND CT.TRANSPORTEID NOT IN (SELECT TM.TRANSPORTEID FROM NUCLEUS.TRANSPORTEMOVIMENTO TM "
					+ " INNER JOIN NUCLEUS.TREMMOVIMENTO TRM ON (TRM.ID = TM.ID AND TRM.TREMMOVIMENTOIDLOC = CP.TRANSPORTEMOVIMENTOID) "
					+ " WHERE TM.CHEGADA is NOT NULL ) ");
		} else {
			lSql.append(" AND CT.TRANSPORTEID IN (SELECT TM.TRANSPORTEID FROM NUCLEUS.TRANSPORTEMOVIMENTO TM "
					+ " INNER JOIN NUCLEUS.TREMMOVIMENTO TRM ON (TRM.ID = TM.ID AND TRM.TREMMOVIMENTOIDLOC = CP.TRANSPORTEMOVIMENTOID) "
					+ " WHERE TM.CHEGADA IS NOT NULL and tm.SAIDA is null) ");
		}
		lSql.append("ORDER BY TRP.NOME desc");

		//SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
		lQuery.setParameter("COMPOSICAOID", lComposicaoId);
		//lQuery.setParameter("IDENTIFICADORVAGAO", prIdentificadorVagao + "%");
		lQuery.addEntity(ComposicaoTransporte.class);
		return lQuery.list();
	}

	public boolean todosVagoesSairam(Long prComposicaoId) {

		StringBuilder lSql = new StringBuilder("SELECT CT.* FROM NUCLEUS.COMPOSICAOTRANSPORTE CT ");
		lSql.append(" INNER JOIN NUCLEUS.COMPOSICAO CP ON CP.ID = CT.COMPOSICAOID ");
		lSql.append(" INNER JOIN NUCLEUS.TRANSPORTE TRP ON TRP.ID = CT.TRANSPORTEID ");
		lSql.append(" WHERE CT.COMPOSICAOID = :COMPOSICAOID ");

		lSql.append(" AND CT.TRANSPORTEID NOT IN (SELECT TM.TRANSPORTEID FROM NUCLEUS.TRANSPORTEMOVIMENTO TM "
				+ " INNER JOIN NUCLEUS.TREMMOVIMENTO TRM ON (TRM.ID = TM.ID AND TRM.TREMMOVIMENTOIDLOC = CP.TRANSPORTEMOVIMENTOID) "
				+ " WHERE TM.CHEGADA IS NOT NULL and tm.SAIDA IS NOT NULL"
				+ " AND tm.id = (select max(tm2.id) from nucleus.transportemovimento tm2, nucleus.tremmovimento trm2 "
				+ "				  where tm2.id=trm2.id and trm2.tremmovimentoidloc= trm.tremmovimentoidloc " + 
				"                 and tm2.transporteid=tm.transporteid) "
				+ ") ");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
		lQuery.setParameter("COMPOSICAOID", prComposicaoId);
		lQuery.addEntity(ComposicaoTransporte.class);

		return lQuery.list().isEmpty();
	}

	public int getTotalVagoes(Long prComposicaoId) {
		StringBuilder lSql = new StringBuilder(
				"SELECT COUNT(CT.ID) AS TOTAL FROM NUCLEUS.COMPOSICAOTRANSPORTE CT WHERE CT.COMPOSICAOID = :COMPOSICAOID");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
		lQuery.setParameter("COMPOSICAOID", prComposicaoId == null ? 0L : prComposicaoId);
		List<BigDecimal> list = lQuery.list();
		BigDecimal lResult = list.get(0);
		int lTotal = lResult.intValue() == 0 ? -1 : lResult.intValue();
		return lTotal;
	}

	public boolean fecharLocomotiva(Long prTremMovId) {
		String lStrQuery = "UPDATE NUCLEUS.TRANSPORTEMOVIMENTO SET ESTADO = 1, SAIDA = SYSDATE WHERE ID = :ID";
		Query lQuery = aSession.createSQLQuery(lStrQuery);
		lQuery.setParameter("ID", prTremMovId);        
		return lQuery.executeUpdate() > 0;
	}

}
