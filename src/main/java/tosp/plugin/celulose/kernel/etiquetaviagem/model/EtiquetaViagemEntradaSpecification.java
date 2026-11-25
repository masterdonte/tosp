package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class EtiquetaViagemEntradaSpecification extends CoSpecification<EtiquetaViagemEntrada> {

    public EtiquetaViagemEntradaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, EtiquetaViagemEntrada.class, prTransactionName);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<EtiquetaViagemEntrada> findByFilter(CoQueryObjectDynamic prCQOD) {

        Long lEtiquetaViagemId = prCQOD.getAsLong(aFilter, "etiquetaViagemId");
        StringBuilder lSql = new StringBuilder("SELECT P.* FROM EMAP.ETIQUETAVIAGEMENTRADA P");

        lSql.append(" WHERE 1 = 1");

        if (lEtiquetaViagemId != null)
            lSql.append(" AND P.ETIQUETAVIAGEMID = :etiquetaViagemId");

        lSql.append(" ORDER BY P.ID DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lEtiquetaViagemId != null)
            lQuery.setParameter("etiquetaViagemId", lEtiquetaViagemId);

        lQuery.addEntity(EtiquetaViagemEntrada.class);
        return lQuery.list();
    }
}
