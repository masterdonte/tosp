package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class IPMGSSequenciamentoSpecification extends CoSpecification<IPMGSSequenciamento> {
    public IPMGSSequenciamentoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, IPMGSSequenciamento.class, prTransactionName);
    }

    @Override
    public List<IPMGSSequenciamento> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lipmGranelSolidoId = prCoQueryObjectDynamic.getAsLong(aFilter, "ipmGranelSolidoId");
        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.IPMGSSEQUENCIAMENTO where 1 = 1");

        if (lipmGranelSolidoId != null)
            lSql.append(" AND IPMGRANELSOLIDOID = :ipmGranelSolidoId");

        lSql.append(" order by fila asc, sequencia asc ");
        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (lipmGranelSolidoId != null)
            lQuery.setParameter("ipmGranelSolidoId", lipmGranelSolidoId);
        lQuery.addEntity(IPMGSSequenciamento.class);
        return lQuery.list();

    }

    public BigDecimal getPesoSequenciamento(Long prIPMGranelSolidoId) {
        StringBuilder lSql = new StringBuilder(
                "SELECT SUM(PESO) AS SOMAPESO FROM EMAP.IPMGSSEQUENCIAMENTO WHERE IPMGRANELSOLIDOID = :IPMGRANELSOLIDOID");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("IPMGRANELSOLIDOID", prIPMGranelSolidoId == null ? 0L : prIPMGranelSolidoId);

        List<BigDecimal> list = lQuery.list();

        BigDecimal result = list.get(0);

        return (result != null) ? result : new BigDecimal(0);

    }

    public boolean existeSequenciaSemOperadorEFila(Long prPlanoMovimentacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT IPMSQ.* FROM EMAP.IPMGSSEQUENCIAMENTO IPMSQ "
                + " INNER JOIN EMAP.IPMGRANELSOLIDO IPMGS ON IPMGS.ID = IPMSQ.IPMGRANELSOLIDOID "
                + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IPM.ID = IPMGS.ID "
                + " WHERE IPM.PLANOMOVIMENTACAOID= :PLANOMOVIMENTACAOID AND (IPMSQ.OPERADORMODALID IS NULL or IPMSQ.FILA IS NULL)");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);

        return !lQuery.list().isEmpty();
    }

    public List<IPMGSSequenciamento> findTodasFilas(Long prPlanoMovimentacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.IPMGSSEQUENCIAMENTO IPMSQ "
                + " INNER JOIN EMAP.IPMGRANELSOLIDO IPMGS ON IPMGS.ID = IPMSQ.IPMGRANELSOLIDOID "
                + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IPM.ID = IPMGS.ID "
                + " WHERE IPM.PLANOMOVIMENTACAOID= :PLANOMOVIMENTACAOID  ORDER BY IPMSQ.FILA ASC, IPMSQ.SEQUENCIA ASC");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);
        lQuery.addEntity(IPMGSSequenciamento.class);
        return lQuery.list();
    }

    public List<IPMGSSequenciamento> findSequenciamento(Long prFila, Long prSequencia, Long prIPMGranelSolidoId,
            Long prIPMGSSequenciamentoId) {

        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.IPMGSSEQUENCIAMENTO IPMSQ  "
                + " INNER JOIN EMAP.IPMGRANELSOLIDO IPMGS1 ON IPMGS1.ID = IPMSQ.IPMGRANELSOLIDOID  "
                + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM1 ON IPM1.ID = IPMGS1.ID " + " WHERE IPM1.PLANOMOVIMENTACAOID in "
                + " (SELECT IPM.PLANOMOVIMENTACAOID from EMAP.IPMGRANELSOLIDO IPMGS "
                + " inner join EMAP.ITEMPLANOMOVIMENTACAO IPM ON IPM.ID = IPMGS.ID " + " where IPMGS.ID = :IPMGRANELSOLIDOID) ");

        lSql.append(" AND IPMSQ.id <> :IPMGSSEQUENCIAMENTOID ");
        if (prFila != null)
            lSql.append(" AND ipmsq.FILA = :FILA");
        if (prSequencia != null)
            lSql.append(" AND IPMSQ.SEQUENCIA = :SEQUENCIA");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("IPMGRANELSOLIDOID", prIPMGranelSolidoId);
        lQuery.setParameter("IPMGSSEQUENCIAMENTOID", prIPMGSSequenciamentoId);

        if (prFila != null)
            lQuery.setParameter("FILA", prFila);
        if (prSequencia != null)
            lQuery.setParameter("SEQUENCIA", prSequencia);

        lQuery.addEntity(IPMGSSequenciamento.class);
        return lQuery.list();
    }

    public boolean isTodosPreenchidos(Long prPlanoMovimentacaoId) {
        StringBuilder lSql = new StringBuilder(" SELECT *  FROM EMAP.IPMGSSEQUENCIAMENTO ipmseq "
                + " INNER JOIN EMAP.IPMGRANELSOLIDO ipgs ON ipgs.id = ipmseq.IPMGRANELSOLIDOID"
                + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO ipm ON ipm.id = ipgs.id "
                + " LEFT JOIN EMAP.IPMGSSEQUENCIAMENTOCLIENTE ipsqc ON ipmseq.ID = ipsqc.IPMGSSEQUENCIAMENTOID");

        lSql.append(" WHERE ipm.PLANOMOVIMENTACAOID = :PLANOMOVIMENTACAOID and ipsqc.CLIENTEID is null");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);

        lQuery.addEntity(IPMGSSequenciamentoCliente.class);

        return lQuery.list().isEmpty();
    }
}