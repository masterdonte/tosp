package tosp.plugin.comun.generic.suportelog.model;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class SuporteLogSpecification extends CoSpecification<SuporteLog> {

    public SuporteLogSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, SuporteLog.class, prTransactionName);   
    }

    @Override
    public List<SuporteLog> findByFilter(CoQueryObjectDynamic prCoQuery) {
    	
        String lDescricao = prCoQuery.getAsString(aFilter, "descricao");    
        Date lDataIni = prCoQuery.getAsDateTime(aFilter, "dataIni", getCoSessionLocale());
		Date lDataFim = prCoQuery.getAsDateTime(aFilter, "dataFim", getCoSessionLocale());
              
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.SUPORTELOG SL WHERE 1 = 1 ");              
       
        if (StringUtils.isNotBlank(lDescricao))
            lSql.append("AND SL.DESCRICAO LIKE :DESCRICAO ");
        
        if (lDataIni != null)
			lSql.append("AND SL.CREATED >= :DATAINI ");
        
		if (lDataFim != null)
			lSql.append("AND SL.CREATED <= :DATAFIM ");
               
        lSql.append("ORDER BY SL.ID DESC");
        
        SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());
           
        if (StringUtils.isNotBlank(lDescricao))
        	lQuery.setParameter("DESCRICAO", "%" + lDescricao + "%");
        
        if (lDataIni != null)
			lQuery.setParameter("DATAINI", lDataIni);
        
		if (lDataFim != null)
			lQuery.setParameter("DATAFIM", lDataFim);
        
        lQuery.addEntity(SuporteLog.class);
        return lQuery.list();
    }

}