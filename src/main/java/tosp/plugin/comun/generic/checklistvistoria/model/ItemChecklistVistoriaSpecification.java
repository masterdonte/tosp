package tosp.plugin.comun.generic.checklistvistoria.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class ItemChecklistVistoriaSpecification extends CoSpecification<ItemChecklistVistoria> {

    public ItemChecklistVistoriaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ItemChecklistVistoria.class, prTransactionName);
    }
       
	@Override
    public List<ItemChecklistVistoria> findByFilter(CoQueryObjectDynamic prCQOD) {    	
    	Long lChecklistVistoriaId = prCQOD.getAsLong(aFilter, "checklistVistoriaId");
      
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.ITEMCHECKLISTVISTORIA IV WHERE 1 = 1 ");
        
        if (lChecklistVistoriaId != null)
            lSql.append("AND IV.CHECKLISTVISTORIAID = :CHECKLISTVISTORIAID ");                
        
        lSql.append("ORDER BY IV.ORDEM ASC");
        
        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());
        
        if (lChecklistVistoriaId != null)   
            lQuery.setParameter("CHECKLISTVISTORIAID", lChecklistVistoriaId);                          
   
        lQuery.addEntity(ItemChecklistVistoria.class);
        return lQuery.list();
    }     

}
