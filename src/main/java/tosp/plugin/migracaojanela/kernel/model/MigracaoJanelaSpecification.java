package tosp.plugin.migracaojanela.kernel.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBuffer;

@SuppressWarnings({ "unchecked" })
public class MigracaoJanelaSpecification extends CoSpecification<MigracaoJanela> {

    public MigracaoJanelaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, MigracaoJanela.class, prTransactionName);
    }

    @Override
    public List<MigracaoJanela> findByFilter(CoQueryObjectDynamic prCQOD) {
        Long lTransporteMovimentoId = prCQOD.getAsLong(aFilter, "transporteMovimentoId");

        StringBuilder lSql = new StringBuilder("SELECT M.* FROM EMAP.MIGRACAOJANELA M");

        lSql.append(" WHERE 1 = 1");

        if (lTransporteMovimentoId != null)
            lSql.append(" AND M.TRANSPORTEMOVIMENTOID = :transporteMovimentoId");

        lSql.append(" ORDER BY M.CREATED DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lTransporteMovimentoId != null)
            lQuery.setParameter("transporteMovimentoId", lTransporteMovimentoId);

        lQuery.addEntity(MigracaoJanela.class);
        return lQuery.list();
    }
    
    public List<TransporteBuffer> findVeiculosByJanela(CoQueryObjectDynamic prCQOD) {

    	if (!prCQOD.exists(aFilter)) {
            return new ArrayList<TransporteBuffer>();
        }
    	
        StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("SELECT TB.*, TMV.* FROM NUCLEUS.VEICULOMOVIMENTO VM "
        		+ "INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO TMV ON TMV.ID = VM.ID "
        		+ "INNER JOIN AGE.TRANSPORTEBUFFER TB ON TB.TRANSPORTEMOVIMENTOID = TMV.ID "
        		+ "INNER JOIN AGE.JANELAPLANO JP ON JP.ID = TB.JANELAPLANOID "
        		+ "INNER JOIN AGE.JANELAMODAL JM ON JM.ID = JP.ID "
        		+ "LEFT JOIN NUCLEUS.MOVIMENTACAO M ON M.ENDERECOBASE = '1IN' AND M.TRANSPORTEMOVIMENTOID = TMV.ID "
        		+ "WHERE TMV.CHEGADA IS NOT NULL AND TMV.SAIDA IS NULL AND M.ID IS NULL ");
        
        Long lOperacaoJanelaId = prCQOD.getAsLong(aFilter, "operacaoJanelaId");

        if (lOperacaoJanelaId != null) {
        	lStrQuery.append("AND JM.OPERACAOJANELAID = :OPERACAOJANELAID ");
        }
        
        lStrQuery.append("ORDER BY TMV.NOMETRANSPORTE ASC");
        
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());  
        
        if (lOperacaoJanelaId != null) {
            lQuery.setLong("OPERACAOJANELAID", lOperacaoJanelaId);
        }
        
        lQuery.addEntity(TransporteBuffer.class);
        
        List<TransporteBuffer> lList = lQuery.list();
        aSession.clear();
        return lList;
    }
    
    /*
    public List<TransporteBuffer> findVeiculosByJanela(CoQueryObjectDynamic prCQOD) {

    	if (!prCQOD.exists(aFilter)) {
            return new ArrayList<TransporteBuffer>();
        }
    	
        StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("SELECT tb FROM VeiculoMovimento vm, TransporteMovimento tmv, TransporteBuffer tb, JanelaPlano jp, age.JanelaModal jm ");
        lStrQuery.append("WHERE tmv.id = vm.id AND tb.transporteMovimentoId = tmv.id AND jp.id = tb.janelaPlanoId AND jm.id = jp.id ");
        lStrQuery.append("AND tmv.areaId = 44 and tmv.chegada IS NOT NULL AND tmv.saida IS NULL ");
        
        Long lOperacaoJanelaId = prCQOD.getAsLong(aFilter, "operacaoJanelaId");

        if (lOperacaoJanelaId != null) {
        	lStrQuery.append("AND jm.operacaoJanelaId = :operacaoJanelaId ");
        }
        
        lStrQuery.append("ORDER BY tmv.nomeTransporte ASC");
        
        Query lQuery = aSession.createQuery(lStrQuery.toString());  
        
        if (lOperacaoJanelaId != null) {
            lQuery.setLong("operacaoJanelaId", lOperacaoJanelaId);
        }
       
        List<TransporteBuffer> lList = lQuery.list();
        aSession.clear();
        return lList;
    }*/
    
    

}
