package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class DocumentoServicoBordoSpecification extends CoSpecification<DocumentoServicoBordo> {

    public DocumentoServicoBordoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, DocumentoServicoBordo.class, prTransactionName);
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<DocumentoServicoBordo> findByFilter(CoQueryObjectDynamic prCoQuery) {
	   String lServicoBordoId = prCoQuery.getAsString(aFilter, "servicoBordoId");

       StringBuilder lSql = new StringBuilder("select * from emap.documentoservicobordo e where 1 = 1");
       if (StringUtils.isNotBlank(lServicoBordoId))
           lSql.append(" AND e.servicobordoid = :servicobordoid");

       SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

       if (StringUtils.isNotBlank(lServicoBordoId))
           lQuery.setParameter("servicobordoid", lServicoBordoId);

       lQuery.addEntity(DocumentoServicoBordo.class);
       return lQuery.list();
    }
}
