package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class PlanoMovimentacaoSpecification extends CoSpecification<PlanoMovimentacao> {

    public PlanoMovimentacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, PlanoMovimentacao.class, prTransactionName);
    }

    @Override
    public List<PlanoMovimentacao> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lpedidoAtracacaoId = prCoQueryObjectDynamic.getAsLong(aFilter, "pedidoAtracacaoId");

        // StringBuilder lSql = new StringBuilder("SELECT PM.ID, PM.OPERACAOMODAL,PA.PEDIDOATRACACAOID ");
        StringBuilder lSql = new StringBuilder("SELECT PM.* ");
        lSql.append(" FROM EMAP.PLANOMOVIMENTACAO PM");
        lSql.append(" INNER JOIN EMAP.ITEMPLANOATRACACAO IP ON IP.ID =  PM.ID");
        lSql.append(" INNER JOIN EMAP.PLANOATRACACAO PA ON PA.ID =  IP.PLANOATRACACAOID");
        lSql.append(" WHERE 1 = 1");
        if (lpedidoAtracacaoId != null) {

            lSql.append(" AND PA.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");

        }

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (lpedidoAtracacaoId != null) {

            lQuery.setParameter("PEDIDOATRACACAOID", lpedidoAtracacaoId);
        }

        lQuery.addEntity(PlanoMovimentacao.class);
        return lQuery.list();
    }

    public boolean hasPlanoMovimentacao(Long prPedidoAtracacaoId, Long prPlanoMovimentacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT PM.* ");
        lSql.append(" FROM EMAP.PLANOMOVIMENTACAO PM");
        lSql.append(" WHERE 1 = 1");
        if (prPedidoAtracacaoId != null) {
            lSql.append(" AND PM.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");
        }
        if (prPlanoMovimentacaoId != null) {
            lSql.append(" AND PM.ID <> :PLANOMOVIMENTACAOID");
        }

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        if (prPedidoAtracacaoId != null) {

            lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacaoId);
        }

        if (prPlanoMovimentacaoId != null) {

            lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);
        }

        lQuery.addEntity(PlanoMovimentacao.class);

        return !lQuery.list().isEmpty();
    }

    public PlanoMovimentacao getPlanoMovimentacao(Long prPedidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT PM.* ");
        lSql.append(" FROM EMAP.PLANOMOVIMENTACAO PM");
        lSql.append(" WHERE 1 = 1");
        if (prPedidoAtracacaoId != null) {
            lSql.append(" AND PM.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");
        }

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        if (prPedidoAtracacaoId != null) {

            lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacaoId);
        }

        lQuery.addEntity(PlanoMovimentacao.class);

        return (PlanoMovimentacao) (!lQuery.list().isEmpty() ? lQuery.list().get(0) : null);
    }
}
