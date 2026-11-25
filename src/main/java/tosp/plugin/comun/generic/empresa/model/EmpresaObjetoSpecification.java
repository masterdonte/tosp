package tosp.plugin.comun.generic.empresa.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class EmpresaObjetoSpecification extends CoSpecification<EmpresaObjeto> {

    public EmpresaObjetoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, EmpresaObjeto.class, prTransactionName);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<EmpresaObjeto> findByFilter(CoQueryObjectDynamic prCoQuery) {
        Long lEmpresaId = prCoQuery.getAsLong(aFilter, "empresaId");
        Long lTipo = prCoQuery.getAsLong(aFilter, "tipo");
        String lNome = prCoQuery.getAsString(aFilter, "nome");

        StringBuilder lSql = new StringBuilder("select * from emap.empresaobjeto eo where 1 = 1");

        if (StringUtils.isNotBlank(lNome))
            lSql.append(" AND upper(eo.nome) like upper(:nome)");

        if (lEmpresaId != null)
            lSql.append(" AND eo.empresaid = :empresaId");

        if (lTipo != null)
            lSql.append(" AND eo.tipo = :tipo");

        SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lNome))
            lQuery.setParameter("nome", "%" + lNome + "%");

        if (lEmpresaId != null)
            lQuery.setParameter("empresaId", lEmpresaId);

        if (lTipo != null)
            lQuery.setParameter("tipo", lTipo);

        lQuery.addEntity(EmpresaObjeto.class);
        return lQuery.list();
    }

}
