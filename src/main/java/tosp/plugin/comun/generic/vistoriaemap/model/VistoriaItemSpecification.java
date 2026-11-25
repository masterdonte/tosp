package tosp.plugin.comun.generic.vistoriaemap.model;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class VistoriaItemSpecification extends CoSpecification<VistoriaItem> {

    public VistoriaItemSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, VistoriaItem.class, prTransactionName);
    }

    @Override
    public List<VistoriaItem> findByFilter(CoQueryObjectDynamic prCQOD) {
        Integer lvistoriaId = prCQOD.getAsInteger(aFilter, "vistoriaId");
        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.VISTORIAITEM where 1 = 1 ");               
        if (lvistoriaId != null) {
            lSql.append("AND VISTORIAID = :VISTORIAID ");
        }
        
        lSql.append("ORDER BY ID ASC");
        
        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());
        
        if (lvistoriaId != null) {
        	lQuery.setParameter("VISTORIAID", lvistoriaId);
        }
        lQuery.addEntity(VistoriaItem.class);
        return lQuery.list();

    }

	public void updateAll(Long prVistoriaId, Integer prEstado) {
        String lStrQuery = "update EMAP.VistoriaItem set estado = :estado where vistoriaId = :vistoriaId";
        Query lQuery = aSession.createQuery(lStrQuery);
        lQuery.setParameter("estado", prEstado);
        lQuery.setParameter("vistoriaId", prVistoriaId);
        lQuery.executeUpdate();
    }
}
