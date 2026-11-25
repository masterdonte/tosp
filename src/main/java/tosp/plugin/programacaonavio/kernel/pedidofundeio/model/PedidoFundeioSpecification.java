package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings({ "unchecked" })
public class PedidoFundeioSpecification extends CoSpecification<PedidoFundeio> {

    public PedidoFundeioSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, PedidoFundeio.class, prTransactionName);
    }

    @Override
    public List<PedidoFundeio> findByFilter(CoQueryObjectDynamic prCQOD) {

        String lNomeNavio = prCQOD.getAsString(aFilter, "nomeNavio");
        Long lNavioId = prCQOD.getAsLong(aFilter, "navioId");
        Long lAreaFundeio = prCQOD.getAsLong(aFilter, "areaFundeio");
        Long lAgenciaId = prCQOD.getAsLong(aFilter, "agenciaId");
        Date lInicio = prCQOD.getAsDateTime(aFilter, "inicio", getCoSessionLocale());
        Date lFim = prCQOD.getAsDateTime(aFilter, "fim", getCoSessionLocale());
        Date lCriadoIni = prCQOD.getAsDateTime(aFilter, "criadoIni", getCoSessionLocale());
        Date lCriadoFim = prCQOD.getAsDateTime(aFilter, "criadoFim", getCoSessionLocale());

        StringBuilder lSql = new StringBuilder("SELECT P.* FROM EMAP.PEDIDOFUNDEIO P");

        if (StringUtils.isNotBlank(lNomeNavio))
            lSql.append(" INNER JOIN NUCLEUS.TRANSPORTE T ON T.ID = P.NAVIOID AND T.NOME LIKE :nomeNavio");

        lSql.append(" WHERE 1 = 1");

        if (lNavioId != null)
            lSql.append(" AND P.NAVIOID = :navioId");
        if (lInicio != null)
            lSql.append(" AND P.CHEGADA >= :inicio");
        if (lFim != null)
            lSql.append(" AND P.PREVISAOSAIDA <= :fim");
        if (lCriadoIni != null)
            lSql.append(" AND P.CREATED >= :criadoIni");
        if (lCriadoFim != null)
            lSql.append(" AND P.CREATED <= :criadoFim");
        if (lAgenciaId != null)
            lSql.append(" AND P.AGENCIAID = :agenciaId");
        if (lAreaFundeio != null)
            lSql.append(" AND P.AREAFUNDEIO = :areaFundeio");

        lSql.append(" ORDER BY P.CHEGADA DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lNavioId != null)
            lQuery.setParameter("navioId", lNavioId);
        if (lInicio != null)
            lQuery.setParameter("inicio", lInicio);
        if (lFim != null)
            lQuery.setParameter("fim", lFim);
        if (lCriadoIni != null)
            lQuery.setParameter("criadoIni", lCriadoIni);
        if (lCriadoFim != null)
            lQuery.setParameter("criadoFim", lCriadoFim);
        if (lAgenciaId != null)
            lQuery.setParameter("agenciaId", lAgenciaId);
        if (lAreaFundeio != null)
            lQuery.setParameter("areaFundeio", lAreaFundeio);

        lQuery.addEntity(PedidoFundeio.class);
        return lQuery.list();
    }
}
