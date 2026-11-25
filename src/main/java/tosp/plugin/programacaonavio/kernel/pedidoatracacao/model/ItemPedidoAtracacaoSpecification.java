package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class ItemPedidoAtracacaoSpecification extends CoSpecification<ItemPedidoAtracacao> {

    public ItemPedidoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ItemPedidoAtracacao.class, prTransactionName);
    }

    @Override
    public List<ItemPedidoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        String lCliente = prCQOD.getAsString(aFilter, "nomeCliente");
        String lOperador = prCQOD.getAsString(aFilter, "nomeOperadorModal");
        Long lClienteLogadoId = prCQOD.getAsLong(aFilter, "clienteLogadoId");
        Long lOperadorModalId = prCQOD.getAsLong(aFilter, "operadorModalId");
        Long lNCMId = prCQOD.getAsLong(aFilter, "NCMId");
        String lMarca = prCQOD.getAsString(aFilter, "marca");

        StringBuilder lSql = new StringBuilder("SELECT I.* FROM EMAP.ITEMPEDIDOATRACACAO I ");
        lSql.append("INNER JOIN EMAP.PEDIDOATRACACAO P ON P.ID = I.PEDIDOATRACACAOID ");
        StringBuilder lCondition = new StringBuilder("WHERE 1 = 1 ");
        
        if (lPedidoAtracacaoId != null)
        	lCondition.append("AND P.ID = :PEDIDOATRACACAOID ");
        
        if (lOperadorModalId != null)
        	lCondition.append("AND I.OPERADORMODALID = :OPERADORMODALID ");
        
        if (lNCMId != null)
        	lCondition.append("AND I.NCMID = :NCMID ");
        
        if (lMarca != null)
        	lCondition.append("AND I.MARCA = :MARCA ");

        if (StringUtils.isNotBlank(lCliente)) {
            lSql.append("INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL OC ON OC.ID = I.CLIENTEID ");
            lCondition.append("AND OC.NOME LIKE :CLIENTE ");
        }

        if (StringUtils.isNotBlank(lOperador)) {
            lSql.append("INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL OO ON OO.ID = I.OPERADORMODALID ");
            lCondition.append("AND OO.NOME LIKE :OPERADOR ");
        }

        if (lClienteLogadoId != null) {
        	lCondition.append("AND ( ");
        	lCondition.append("(I.OPERADORMODALID = :clienteLogadoId OR I.OPERADORMODALID IN (SELECT ID FROM NUCLEUS.CLIENTE C WHERE C.CLIENTEIDMAT = :clienteLogadoId)) ");
        	lCondition.append("OR ");
        	lCondition.append("(I.CLIENTEID = :clienteLogadoId OR I.CLIENTEID IN (SELECT ID FROM NUCLEUS.CLIENTE C WHERE C.CLIENTEIDMAT = :clienteLogadoId)) ");
        	lCondition.append("OR ");
        	lCondition.append("P.AGENCIAID = :clienteLogadoId ");
        	lCondition.append(")");                
        }
                   
        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString() + lCondition.toString());

        if (StringUtils.isNotBlank(lCliente))
            lQuery.setParameter("CLIENTE", "%" + lCliente + "%");

        if (StringUtils.isNotBlank(lOperador))
            lQuery.setParameter("OPERADOR", "%" + lOperador + "%");

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);

        if (lClienteLogadoId != null)
            lQuery.setParameter("clienteLogadoId", lClienteLogadoId);

        if (lOperadorModalId != null)
            lQuery.setParameter("OPERADORMODALID", lOperadorModalId);
        
        if (lNCMId != null)
            lQuery.setParameter("NCMID", lNCMId);
        
        if (lMarca != null)
            lQuery.setParameter("MARCA", lMarca);

        lQuery.addEntity(ItemPedidoAtracacao.class);

        return lQuery.list();
    }

    public List<Object[]> getPesoPorNCM(Long prPedidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder("  select  it.NCMID, sum(peso) from EMAP.ITEMPEDIDOATRACACAO it "
                + " WHERE it.PEDIDOATRACACAOID =:PEDIDOATRACACAOID" + " group by it.NCMID ");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacaoId);
        return lQuery.list();
    }

    public BigDecimal findTempoItensPedido(Long prPedidoAtracacaoId, Long prItemPedidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT SUM(TEMPO) from EMAP.ITEMPEDIDOATRACACAO");
        lSql.append(" WHERE PEDIDOATRACACAOID = :PEDIDOATRACACAOID and ID != :ITEMPEDIDOATRACACAOID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacaoId);
        lQuery.setParameter("ITEMPEDIDOATRACACAOID", prItemPedidoAtracacaoId);
        List<BigDecimal> list = lQuery.list();
        BigDecimal result = list.get(0);
        return (result != null) ? result : new BigDecimal(0);
    }

}
