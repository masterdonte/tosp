package tosp.plugin.migracaojanela.kernel.model;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class MigracaoJanelaTransporteSpecification extends CoSpecification<MigracaoJanelaTransporte> {

    public MigracaoJanelaTransporteSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, MigracaoJanelaTransporte.class, prTransactionName);
    }
    
    @Override
    @SuppressWarnings("unchecked")	
    public List<MigracaoJanelaTransporte> findByFilter(CoQueryObjectDynamic prCQOD) {
        Long lMigracaoJanelaId = prCQOD.getAsLong(aFilter, "migracaoJanelaId");
        
        StringBuilder lSql = new StringBuilder("SELECT MT.* FROM EMAP.MIGRACAOJANELATRANSPORTE MT WHERE 1 = 1 ");

        if (lMigracaoJanelaId != null)
            lSql.append("AND MT.MIGRACAOJANELAID = :MIGRACAOJANELAID ");
       
        lSql.append("ORDER BY MT.ID");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lMigracaoJanelaId != null)
            lQuery.setParameter("MIGRACAOJANELAID", lMigracaoJanelaId);
       
        lQuery.addEntity(MigracaoJanelaTransporte.class);
        return lQuery.list();
    }    
    
    public void migrarVeiculo(Long prTransporteBufferId, Long prMercadoriaId, Long prJanelaPlanoId, Long prClienteDestinoId) {
        String lStrQuery = "update TransporteBuffer set mercadoriaId = :mercadoriaId, janelaPlanoId = :janelaPlanoId, clienteId = :clienteId where id = :transporteBufferId";
        Query lQuery = aSession.createQuery(lStrQuery);
        lQuery.setParameter("mercadoriaId", prMercadoriaId);
        lQuery.setParameter("janelaPlanoId", prJanelaPlanoId);
        lQuery.setParameter("clienteId", prClienteDestinoId);
        lQuery.setParameter("transporteBufferId", prTransporteBufferId);
        lQuery.executeUpdate();
    }

}
