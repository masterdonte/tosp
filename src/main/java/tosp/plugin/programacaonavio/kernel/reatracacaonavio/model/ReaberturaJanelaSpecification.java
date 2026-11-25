package tosp.plugin.programacaonavio.kernel.reatracacaonavio.model;

import java.util.Date;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.type.DateType;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela.KDEstado;

public class ReaberturaJanelaSpecification extends CoSpecification<ReaberturaJanela> {

    public ReaberturaJanelaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ReaberturaJanela.class, prTransactionName);
    }

    @Override @SuppressWarnings({ "unchecked" })
    public List<ReaberturaJanela> findByFilter(CoQueryObjectDynamic prCQOD) {

    	Long lReatracacaoNavioId = prCQOD.getAsLong(aFilter, "reatracacaoNavioId");
    	Long lOperacaoJanelaId   = prCQOD.getAsLong(aFilter, "operacaoJanelaId");        
    	Integer lSituacao = prCQOD.getAsInteger(aFilter, "situacao");        
       
        StringBuilder lSql = new StringBuilder("SELECT R.* FROM EMAP.REABERTURAJANELA R WHERE 1 = 1 ");
        
        if (lReatracacaoNavioId != null)
        	lSql.append("AND R.REATRACACAONAVIOID = :REATRACACAONAVIOID ");
        
        if (lOperacaoJanelaId != null)
        	lSql.append("AND R.OPERACAOJANELAID = :OPERACAOJANELAID ");
        
        if (lSituacao != null)
        	lSql.append("AND R.SITUACAO = :SITUACAO ");
               
        lSql.append("ORDER BY R.ID DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lReatracacaoNavioId != null)
            lQuery.setParameter("REATRACACAONAVIOID", lReatracacaoNavioId);
        
        if (lOperacaoJanelaId != null)
            lQuery.setParameter("OPERACAOJANELAID", lOperacaoJanelaId);
        
        if (lSituacao != null)
            lQuery.setParameter("SITUACAO", lSituacao);
      
        lQuery.addEntity(ReaberturaJanela.class);
        return lQuery.list();
    }
    
	public void atualizarOperacaoJanela(OperacaoJanela prOperacao) {
		String lStrQuery = "UPDATE NUCLEUS.OPERACAOJANELA SET TERMINO = :TERMINO, ESTADO = :ESTADO WHERE ID = :OPERACAOJANELAID";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        lQuery.setParameter("ESTADO", prOperacao.getEstado().ordinal());
        lQuery.setParameter("TERMINO", prOperacao.getTermino(), DateType.INSTANCE);
        lQuery.setParameter("OPERACAOJANELAID", prOperacao.getId());
        lQuery.executeUpdate();
	}
	
	public void atualizarOperacaoJanela(Long prOperacaoJanelaId, Date prTermino, KDEstado prEstado) {
        String lStrQuery = "UPDATE NUCLEUS.OPERACAOJANELA SET TERMINO = :TERMINO, ESTADO = :ESTADO WHERE ID = :OPERACAOJANELAID";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        lQuery.setParameter("ESTADO", prEstado.ordinal());
        lQuery.setParameter("TERMINO", prTermino, DateType.INSTANCE);
        lQuery.setParameter("OPERACAOJANELAID", prOperacaoJanelaId);
        lQuery.executeUpdate();
    }
}
