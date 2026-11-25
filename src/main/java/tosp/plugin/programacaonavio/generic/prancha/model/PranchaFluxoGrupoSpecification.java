package tosp.plugin.programacaonavio.generic.prancha.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class PranchaFluxoGrupoSpecification extends CoSpecification<PranchaFluxoGrupo> {

    public PranchaFluxoGrupoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, PranchaFluxoGrupo.class, prTransactionName);
    }

    @Override
    public List<PranchaFluxoGrupo> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lpranchaId = prCoQueryObjectDynamic.getAsLong(aFilter, "pranchaId");

        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.PRANCHAFLUXOGRUPO p");

        lSql.append(" where 1=1");
        lSql.append(" AND p.pranchaid = :pranchaid");

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());
        lQuery.addEntity(PranchaFluxoGrupo.class);

        lQuery.setParameter("pranchaid", lpranchaId);

        // System.out.println("Select da busca" + lSql.toString());

        return lQuery.list();
    }

}