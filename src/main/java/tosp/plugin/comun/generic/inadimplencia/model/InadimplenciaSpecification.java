package tosp.plugin.comun.generic.inadimplencia.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class InadimplenciaSpecification extends CoSpecification<Inadimplencia>{

	public InadimplenciaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, Inadimplencia.class, prTransactionName);
	}


    @SuppressWarnings("unchecked")
	@Override
    public List<Inadimplencia> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        String lNumeroNF = prCoQueryObjectDynamic.getAsString(aFilter, "numeroNF");
        String lClienteId = prCoQueryObjectDynamic.getAsString(aFilter, "clienteId");
        
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.INADIMPLENCIA  WHERE 1=1 ");

        if (StringUtils.isNotBlank(lNumeroNF)) {

            lSql.append(" AND NUMERONF LIKE :numeronf");

        }

        if (StringUtils.isNotBlank(lClienteId)) {

            lSql.append(" AND CLIENTEID LIKE :clienteid");

        }
        
        lSql.append(" ORDER BY ID DESC");
        
        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lNumeroNF)) {

            lQuery.setParameter("numeronf", "%" + lNumeroNF + "%");
        }

        if (StringUtils.isNotBlank(lClienteId)) {

            lQuery.setParameter("clienteid", "%" + lClienteId + "%");
        }
        
        lQuery.addEntity(Inadimplencia.class);

        return lQuery.list();

    }
}
