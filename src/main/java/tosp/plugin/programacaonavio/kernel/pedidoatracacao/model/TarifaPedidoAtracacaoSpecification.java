package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class TarifaPedidoAtracacaoSpecification extends CoSpecification<TarifaPedidoAtracacao> {

    public TarifaPedidoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, TarifaPedidoAtracacao.class, prTransactionName);
    }

    @Override
    public List<TarifaPedidoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        Long lItemPedidoAtracId = prCQOD.getAsLong(aFilter, "itemPedidoAtracacaoId");
        Long lClienteId = prCQOD.getAsLong(aFilter, "clienteId");
        
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.TARIFAPEDIDOATRACACAO T ");
        StringBuilder lCondition = new StringBuilder("WHERE 1 = 1 ");

        if (lPedidoAtracacaoId != null)
            lCondition.append("AND T.PEDIDOATRACACAOID = :PEDIDOID ");
        
        if (lItemPedidoAtracId != null)
        	lCondition.append("AND T.ITEMPEDIDOATRACACAOID = :ITEMPEDIDOID ");
        
        if (lClienteId != null)
        	lCondition.append("AND (T.CLIENTEID = :CLIENTEID OR T.CLIENTEID IN (SELECT ID FROM NUCLEUS.CLIENTE C WHERE C.CLIENTEIDMAT = :CLIENTEID)) ");     


        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString() + lCondition.toString());

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOID", lPedidoAtracacaoId);
        
        if (lItemPedidoAtracId != null)
            lQuery.setParameter("ITEMPEDIDOID", lItemPedidoAtracId);
        
        if (lClienteId != null)
            lQuery.setParameter("CLIENTEID", lClienteId);	

        lQuery.addEntity(TarifaPedidoAtracacao.class);
        return lQuery.list();
    }

    public List<TarifaPedidoAtracacao> findByPedidoAtracacao(Long prPedidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.TARIFAPEDIDOATRACACAO T WHERE 1 = 1 ");
        if (prPedidoAtracacaoId != null) {
        	lSql.append("AND T.PEDIDOATRACACAOID = :PEDIDOID ");
        }

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        
        if (prPedidoAtracacaoId != null) {
        	lQuery.setParameter("PEDIDOID", prPedidoAtracacaoId);
        }
        
        lQuery.addEntity(TarifaPedidoAtracacao.class);
        return lQuery.list();
    }
    
    public void deleteTarifasPedidoByIds(List<Long> prListIds) {
    	if(prListIds.isEmpty()) return;
        String lStrQuery = "DELETE FROM EMAP.TARIFAPEDIDOATRACACAO WHERE ID IN (:IDS)";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        lQuery.setParameterList("IDS", prListIds);
        lQuery.executeUpdate();
    }

}
