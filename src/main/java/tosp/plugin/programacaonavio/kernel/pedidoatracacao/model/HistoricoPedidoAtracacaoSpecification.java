package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class HistoricoPedidoAtracacaoSpecification extends CoSpecification<HistoricoPedidoAtracacao> {

    public HistoricoPedidoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, HistoricoPedidoAtracacao.class, prTransactionName);
    }

    @Override
    public List<HistoricoPedidoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {    	
    	Long lPedidoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");    	
    	StringBuilder lSql = new StringBuilder("SELECT H.* FROM EMAP.HISTORICOPEDIDOATRACACAO H WHERE 1 = 1");    	
    	if (lPedidoId != null)
            lSql.append(" AND H.PEDIDOATRACACAOID = :PEDIDOID");
    	lSql.append(" ORDER BY H.ID ASC");
    	SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());    	
    	if (lPedidoId != null)
            lQuery.setParameter("PEDIDOID", lPedidoId);    	
    	lQuery.addEntity(HistoricoPedidoAtracacao.class);
        return lQuery.list();    
    }
    
}
