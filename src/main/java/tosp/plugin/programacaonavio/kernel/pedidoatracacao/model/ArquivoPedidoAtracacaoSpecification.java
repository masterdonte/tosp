package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class ArquivoPedidoAtracacaoSpecification extends CoSpecification<ArquivoPedidoAtracacao> {

    public ArquivoPedidoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ArquivoPedidoAtracacao.class, prTransactionName);
    }

    @Override
    public List<ArquivoPedidoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        Long lClienteLogadoId = prCQOD.getAsLong(aFilter, "clienteLogadoId");

        StringBuilder lSql = new StringBuilder("select * from EMAP.ARQUIVOPEDIDOATRACACAO I");

        lSql.append(" WHERE 1 = 1 ");

        if (lPedidoAtracacaoId != null)
            lSql.append(" AND I.PEDIDOATRACACAOID = :PEDIDOATRACACAOID ");
        
        if (lClienteLogadoId != null)
            lSql.append(" AND NVL(I.SIGILO, 0) = :SIGILO ");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);
        
        if (lClienteLogadoId != null)
        	lQuery.setParameter("SIGILO", ArquivoPedidoAtracacao.KDSigilo.kdPublico.ordinal());        	

        lQuery.addEntity(ArquivoPedidoAtracacao.class);

        return lQuery.list();
    }
}
