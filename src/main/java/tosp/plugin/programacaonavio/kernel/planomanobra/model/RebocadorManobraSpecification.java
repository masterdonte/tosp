package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class RebocadorManobraSpecification extends CoSpecification<RebocadorManobra> {

    public RebocadorManobraSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, RebocadorManobra.class, prTransactionName);
    }

    @Override
    public List<RebocadorManobra> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lMarcacaoManobraId = prCoQueryObjectDynamic.getAsLong(aFilter, "marcacaoManobraId");

        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.REBOCADORMANOBRA where 1 = 1");

        if (lMarcacaoManobraId != null)
            lSql.append(" AND MARCACAOMANOBRAID = :MARCACAOMANOBRAID");

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (lMarcacaoManobraId != null)
            lQuery.setParameter("MARCACAOMANOBRAID", lMarcacaoManobraId);

        lQuery.addEntity(RebocadorManobra.class);

        return lQuery.list();
    }

}
