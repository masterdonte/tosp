package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings({ "unchecked" })
public class ServicoFundeioSpecification extends CoSpecification<ServicoFundeio> {

    public ServicoFundeioSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ServicoFundeio.class, prTransactionName);
    }

    @Override
    public List<ServicoFundeio> findByFilter(CoQueryObjectDynamic prCQOD) {

        Long lPedidoFundeioId = prCQOD.getAsLong(aFilter, "pedidoFundeioId");

        StringBuilder lSql = new StringBuilder("SELECT S.* FROM EMAP.SERVICOFUNDEIO S");

        lSql.append(" WHERE 1 = 1");

        if (lPedidoFundeioId != null)
            lSql.append(" AND S.PEDIDOFUNDEIOID = :pedidoFundeioId");

        lSql.append(" ORDER BY S.ID DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lPedidoFundeioId != null)
            lQuery.setParameter("pedidoFundeioId", lPedidoFundeioId);

        lQuery.addEntity(ServicoFundeio.class);
        return lQuery.list();
    }
}
