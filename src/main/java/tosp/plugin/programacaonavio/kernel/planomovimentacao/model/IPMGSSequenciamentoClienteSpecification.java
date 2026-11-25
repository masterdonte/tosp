package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class IPMGSSequenciamentoClienteSpecification extends CoSpecification<IPMGSSequenciamentoCliente> {

    public IPMGSSequenciamentoClienteSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, IPMGSSequenciamentoCliente.class, prTransactionName);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<IPMGSSequenciamentoCliente> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lIpmgsSequenciamentoId = prCoQueryObjectDynamic.getAsLong(aFilter, "ipmgsSequenciamentoId");
        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.IPMGSSEQUENCIAMENTOCLIENTE where 1 = 1");

        if (lIpmgsSequenciamentoId != null)
            lSql.append(" AND IPMGSSEQUENCIAMENTOID = :ipmgsSequenciamentoId");

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (lIpmgsSequenciamentoId != null)
            lQuery.setParameter("ipmgsSequenciamentoId", lIpmgsSequenciamentoId);

        lQuery.addEntity(IPMGSSequenciamentoCliente.class);

        return lQuery.list();

    }

    public Long getPesoSomadoSequenciamentoCliente(Long prIPGMSSequenciamento) {
        StringBuilder lSql = new StringBuilder(
                " SELECT nvl(sum(IPSQC.peso), 0)  FROM EMAP.IPMGSSEQUENCIAMENTOCLIENTE IPSQC " + " WHERE 1 = 1");

        lSql.append(" AND IPSQC.IPMGSSEQUENCIAMENTOID = :IPMGMSSEQUENCIAMENTO");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("IPMGMSSEQUENCIAMENTO", prIPGMSSequenciamento);

        Long pesoSomado = Long.parseLong(lQuery.uniqueResult().toString());

        return pesoSomado;

    }

}
