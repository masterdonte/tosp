package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class BloqueioPedidoAtracacaoSpecification extends CoSpecification<BloqueioPedidoAtracacao> {

    public BloqueioPedidoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, BloqueioPedidoAtracacao.class, prTransactionName);
    }

    @Override
    public List<BloqueioPedidoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");

        StringBuilder lSql = new StringBuilder("select B.* from EMAP.BLOQUEIOPEDIDOATRACACAO B WHERE 1 = 1");

        if (lPedidoAtracacaoId != null)
            lSql.append(" AND B.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");

        lSql.append(" ORDER BY B.ID");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);

        lQuery.addEntity(BloqueioPedidoAtracacao.class);
        return lQuery.list();
    }

    public boolean existeItemBloqueioPedidoBloqueado(Long prPedidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT B.* from EMAP.BLOQUEIOPEDIDOATRACACAO B WHERE B.DESBLOQUEIO IS NULL");

        if (prPedidoAtracacaoId != null)
            lSql.append(" AND B.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        if (prPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacaoId);

        lQuery.addEntity(BloqueioPedidoAtracacao.class);
        return !lQuery.list().isEmpty();
    }

}
