package tosp.plugin.hardware.kernel.produtodiversos.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class ProdutoDiversosSpecification extends CoSpecification<ProdutoDiversos> {

    public ProdutoDiversosSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ProdutoDiversos.class, prTransactionName);
    }
    
	@Override
    public List<ProdutoDiversos> findByFilter(CoQueryObjectDynamic prCoQuery) {
    	
    	Long lId = prCoQuery.getAsLong(aFilter, "id");
        String lDescricao = prCoQuery.getAsString(aFilter, "descricao");
       
        StringBuilder lSql = new StringBuilder("SELECT PA.* FROM EMAP.PRODUTODIVERSOS PA WHERE 1 = 1 ");
        
        if(lId != null) {
        	lSql.append("AND PA.ID = :ID ");
        }
        
        if (StringUtils.isNotBlank(lDescricao)) {
            lSql.append("AND PA.DESCRICAO LIKE :DESCRICAO ");
        }
      
        SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

        if(lId != null) {
        	lQuery.setParameter("ID", lId);
        }
        
        if (StringUtils.isNotBlank(lDescricao)) {
            lQuery.setParameter("DESCRICAO", lDescricao +  "%");
        }
        
        lQuery.addEntity(ProdutoDiversos.class);
        
        return lQuery.list();
    }    

}