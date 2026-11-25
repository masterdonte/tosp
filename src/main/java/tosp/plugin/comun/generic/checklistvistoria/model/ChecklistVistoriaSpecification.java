package tosp.plugin.comun.generic.checklistvistoria.model;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio;

@SuppressWarnings("unchecked")
public class ChecklistVistoriaSpecification extends CoSpecification<ChecklistVistoria> {

    public ChecklistVistoriaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ChecklistVistoria.class, prTransactionName);
    }
 
    @Override
    public List<ChecklistVistoria> findByFilter(CoQueryObjectDynamic prCQOD) {    	
    	Long lBloqMotivoId = prCQOD.getAsLong(aFilter, "bloqueioMotivoId");
        String lNome = prCQOD.getAsString(aFilter, "nome");
        
        StringBuilder lSql = new StringBuilder("SELECT * FROM CHECKLISTVISTORIA WHERE 1 = 1 ");
        
        if (lBloqMotivoId != null)
            lSql.append("AND BLOQUEIOMOTIVOID = :BLOQUEIOMOTIVOID ");
        
        if (StringUtils.isNotBlank(lNome))
            lSql.append("AND NOME LIKE :NOME ");
        
        lSql.append("ORDER BY ID DESC");
        
        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());
        
        if (lBloqMotivoId != null)   
            lQuery.setParameter("BLOQUEIOMOTIVOID", lBloqMotivoId);
        
        if (StringUtils.isNotBlank(lNome))
        	lQuery.setParameter("NOME", "%" + lNome + "%");                 
   
        lQuery.addEntity(ChecklistVistoria.class);
        return lQuery.list();
    }
      
    public boolean isChecklistDeInspecaoAleatoria(Long prChecklistId) {
        String lSql = "SELECT 1 FROM EMAP.CHECKLISTVISTORIA A INNER JOIN NUCLEUS.BLOQUEIOMOTIVO B ON B.ID = A.BLOQUEIOMOTIVOID WHERE B.CONSTANTE = 'BLO_INSPEC_ALEATORIA'";
        lSql += " AND A.ID = :CHECKLISTID";
        SQLQuery lQuery = aSession.createSQLQuery(lSql);
        lQuery.setParameter("CHECKLISTID", prChecklistId);
        lQuery.setMaxResults(1);
        return !lQuery.list().isEmpty();
    }
    
    public List<Bloqueio> findBloqueioInspecaoAleatoria(Long prTransporteId) {
        String lSql = "SELECT A.* FROM NUCLEUS.BLOQUEIO A INNER JOIN NUCLEUS.BLOQUEIOMOTIVO B ON B.ID = A.BLOQUEIOMOTIVOID " +
               "WHERE B.CONSTANTE = 'BLO_INSPEC_ALEATORIA' AND A.ENTIDADE = 7 AND A.DESBLOQUEIO IS NULL AND A.ENTIDADEID = :TRANSPORTEID";       
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("TRANSPORTEID", prTransporteId);
        lQuery.addEntity(Bloqueio.class);
        return lQuery.list();
    }
    
}
