package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class ItemPlanoAtracacaoSpecification extends CoSpecification<ItemPlanoAtracacao> {

    public ItemPlanoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ItemPlanoAtracacao.class, prTransactionName);
    }
   
	@Override
    public List<ItemPlanoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {

        String lPlanoAtracacaoId = prCQOD.getAsString(aFilter, "planoAtracacaoId");
       
        // Date lCriadoFim = prCQOD.getAsDateTime(aFilter, "criadoFim", getCoSessionLocale());

        StringBuilder lSql = new StringBuilder("SELECT I.* FROM EMAP.ITEMPLANOATRACACAO I WHERE 1=1 ");

        if (lPlanoAtracacaoId != null)
            lSql.append("AND I.PLANOATRACACAOID = :PLANOATRACACAOID");
     
        lSql.append(" ORDER BY I.ID DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lPlanoAtracacaoId != null)
            lQuery.setParameter("PLANOATRACACAOID", lPlanoAtracacaoId);
        
        lQuery.addEntity(ItemPlanoAtracacao.class);
        
        return lQuery.list();
    }
}