package tosp.plugin.programacaonavio.kernel.reatracacaonavio.model;

import java.util.Date;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.type.DateType;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;

@SuppressWarnings("unchecked")
public class ReatracacaoNavioSpecification extends CoSpecification<ReatracacaoNavio> {

    public ReatracacaoNavioSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ReatracacaoNavio.class, prTransactionName);
    }

    public List<ReatracacaoNavio> findByFilter(CoQueryObjectDynamic prCQOD) {

    	Long lViagemId = prCQOD.getAsLong(aFilter, "viagemId");
    	Long lOperacaoId = prCQOD.getAsLong(aFilter, "operacaoId"); 
        Integer lSituacao = prCQOD.getAsInteger(aFilter, "situacao");
        Date lCriadoIni = prCQOD.getAsDateTime(aFilter, "criadoIni", getCoSessionLocale());
        Date lCriadoFim = prCQOD.getAsDateTime(aFilter, "criadoFim", getCoSessionLocale());

        StringBuilder lSql = new StringBuilder("SELECT R.* FROM EMAP.REATRACACAONAVIO R WHERE 1 = 1 ");
        
        if (lOperacaoId != null)
        	lSql.append("AND R.OPERACAOID = :OPERACAOID ");
        if (lViagemId != null)
        	lSql.append("AND R.VIAGEMID = :VIAGEMID ");
        if (lSituacao != null)
        	lSql.append("AND R.SITUACAO = :SITUACAO ");
        if (lCriadoIni != null)
        	lSql.append("AND R.CREATED >= :CRIADOINI ");
        if (lCriadoFim != null)
        	lSql.append("AND R.CREATED <= :CRIADOFIM ");
               
        lSql.append("ORDER BY R.CREATED DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lOperacaoId != null)
            lQuery.setParameter("OPERACAOID", lOperacaoId);   
        if (lViagemId != null)
            lQuery.setParameter("VIAGEMID", lViagemId);
        if (lSituacao != null)
            lQuery.setParameter("SITUACAO", lSituacao);
        if (lCriadoIni != null)
            lQuery.setParameter("CRIADOINI", lCriadoIni);
        if (lCriadoFim != null)
            lQuery.setParameter("CRIADOFIM", lCriadoFim);

        lQuery.addEntity(ReatracacaoNavio.class);
        return lQuery.list();
    }
       
	public List<ReaberturaJanela> findJanelasReabertas(Long prReatracacaoNavioId) {
        StringBuilder lSql = new StringBuilder("SELECT R.* FROM EMAP.REABERTURAJANELA R WHERE R.REATRACACAONAVIOID = :REATRACACAONAVIOID");      
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("REATRACACAONAVIOID", prReatracacaoNavioId);
        lQuery.addEntity(ReaberturaJanela.class);
        return lQuery.list();
    }

	public void atualizarOperacaoModal(OperacaoModal prOperacaoModal) {
		String lStrQuery = "UPDATE NUCLEUS.OPERACAOMODAL SET TERMINO = :TERMINO, DESATRACACAO = :DESATRACACAO, ESTADO = :ESTADO, ENCERRADO = :ENCERRADO WHERE ID = :OPERACAOMODALID";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        lQuery.setParameter("ESTADO", prOperacaoModal.getEstado().ordinal());
        lQuery.setParameter("TERMINO", prOperacaoModal.getTermino(), DateType.INSTANCE);
        lQuery.setParameter("ENCERRADO", prOperacaoModal.getEncerrado(), DateType.INSTANCE);
        lQuery.setParameter("DESATRACACAO", prOperacaoModal.getDesatracacao(), DateType.INSTANCE);
        lQuery.setParameter("OPERACAOMODALID", prOperacaoModal.getId());
        lQuery.executeUpdate();
	}

	public void atualizarViagem(TransporteMovimento prViagem) {		
		String lStrQuery = "UPDATE NUCLEUS.TRANSPORTEMOVIMENTO SET SAIDA = :SAIDA, ESTADO = :ESTADO WHERE ID = :VIAGEMID";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        lQuery.setParameter("SAIDA", prViagem.getSaida(), DateType.INSTANCE);
        lQuery.setParameter("ESTADO", prViagem.getEstado().ordinal());
        lQuery.setParameter("VIAGEMID", prViagem.getId());
        lQuery.executeUpdate();
	}
}
