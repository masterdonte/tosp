package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class AcessoServicoBordoSpecification extends CoSpecification<AcessoServicoBordo> {

	public AcessoServicoBordoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, AcessoServicoBordo.class, prTransactionName);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<AcessoServicoBordo> findByFilter(CoQueryObjectDynamic prCoQuery) {
	   String lServicoBordoId = prCoQuery.getAsString(aFilter, "servicoBordoId");

       StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.ACESSOSERVICOBORDO E WHERE 1 = 1");
       if (StringUtils.isNotBlank(lServicoBordoId))
           lSql.append(" AND E.SERVICOBORDOID = :SERVICOBORDOID");

       lSql.append(" ORDER BY E.ID DESC");
       
       SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

       if (StringUtils.isNotBlank(lServicoBordoId))
           lQuery.setParameter("SERVICOBORDOID", lServicoBordoId);

       lQuery.addEntity(AcessoServicoBordo.class);
       return lQuery.list();
    }
    
    @SuppressWarnings("unchecked")
    public List<AcessoServicoBordo> findAcessoSemSaida(Long servicoBordoId) {
       StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.ACESSOSERVICOBORDO A WHERE A.ENTRADA IS NOT NULL AND A.SAIDA IS NULL AND A.SERVICOBORDOID = :SERVICOBORDOID ");
       lSql.append(" AND A.SERVICOBORDOID = :SERVICOBORDOID");
       
       SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

       lQuery.setParameter("SERVICOBORDOID", servicoBordoId);

       lQuery.addEntity(AcessoServicoBordo.class);
       return lQuery.list();
    }
}
