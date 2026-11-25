package tosp.plugin.programacaonavio.segregated.asm.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoRepository;
import tosp.product.alm.management.age.kernel.transportebuffer.model.TransporteBuffer;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDEntidade;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio;
import tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivo;

@SuppressWarnings({"unchecked"})
public class JobsEmapSpecification extends CoRepository {

    public JobsEmapSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
    }

    public List<BigDecimal> findMotoristasParaBloqueio(Long prBloMotId, Date dataInicio, Date dataFim) {
        StringBuilder lSql = new StringBuilder("SELECT DISTINCT TM.CONDUTORID FROM NUCLEUS.TRANSPORTEMOVIMENTO TM ");
        lSql.append("INNER JOIN NUCLEUS.TRANSPORTE T ON T.ID = TM.TRANSPORTEID AND T.MODAL = 0 ");
        lSql.append("WHERE TM.AREAID = 44 AND TM.CHEGADA >= :DATAINICIO AND TM.CHEGADA <= :DATAFIM ");//Verificando agora somente na área primária
        lSql.append("AND TM.CONDUTORIDTRO IS NULL AND NOT EXISTS ( ");
        lSql.append("	SELECT 1 FROM NUCLEUS.BLOQUEIO B WHERE TM.CONDUTORID = B.ENTIDADEID AND B.ENTIDADE = :ENTIDADE ");
        lSql.append("	AND BLOQUEIOMOTIVOID = :BLOMOTID AND B.BLOQUEIO IS NOT NULL AND B.DESBLOQUEIO IS NULL  ) ");
//      Esta parte verifica se o motorista está dentro da área, mas segundo a Athenas, o bloqueio nao deve impedir o motorista de sair e sim somente de entrar
//      lSql.append("AND NOT EXISTS ( ");
//      lSql.append("	SELECT 1 FROM NUCLEUS.TRANSPORTEMOVIMENTO TM2 WHERE TM2.CONDUTORID = TM.CONDUTORID ");
//      lSql.append("	AND TM2.CHEGADA IS NOT NULL AND TM2.SAIDA IS NULL )");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        
        lQuery.setParameter("ENTIDADE", KDEntidade.kdMotorista.ordinal());
        lQuery.setParameter("BLOMOTID", prBloMotId);
        lQuery.setParameter("DATAINICIO", dataInicio);
        lQuery.setParameter("DATAFIM", dataFim);
        
        return lQuery.list();
    }

    public List<Bloqueio> findMotoristasParaDesbloqueio(Long prBloMotId, Date prTempoRef) {
        StringBuilder lSql = new StringBuilder("SELECT B.* FROM NUCLEUS.BLOQUEIO B WHERE B.BLOQUEIOMOTIVOID = :BLOMOTID ");
        lSql.append("AND B.ENTIDADE = :ENTIDADE AND B.BLOQUEIO < :TEMPOREF AND B.DESBLOQUEIO IS NULL ");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.addEntity(Bloqueio.class);
        
        lQuery.setParameter("ENTIDADE", KDEntidade.kdMotorista.ordinal());
        lQuery.setParameter("BLOMOTID", prBloMotId);
        lQuery.setParameter("TEMPOREF", prTempoRef);

        return lQuery.list();
    }

    public BloqueioMotivo findBloqueioMotivo() {
        StringBuilder lSql = new StringBuilder("SELECT BM.* FROM NUCLEUS.BLOQUEIOMOTIVO BM WHERE CONSTANTE = 'BLO_TURNO_MOTORISTA'");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.addEntity(BloqueioMotivo.class);
        BloqueioMotivo lBloqueioMotivo = (BloqueioMotivo) lQuery.uniqueResult();
        return lBloqueioMotivo;
    }
    
    public List<TransporteBuffer> findTransporteBufferParaCancelar(Long prTime) {        
    	StringBuilder lStrQuery = new StringBuilder("select * from AGE.transportebuffer tb ");
        lStrQuery.append("inner join NUCLEUS.transportemovimento tm on tb.id = tm.id ");
        lStrQuery.append("where tb.puxada is not null and tb.cancelado is null and tm.saida is null ");
        lStrQuery.append("and tm.tara is null ");
        if(prTime != null)
        	lStrQuery.append("and (sysdate - cast(tb.puxada as date)) > (:tempo / 1440) ");
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString()).addEntity(TransporteBuffer.class);
        if(prTime != null)
        	lQuery.setLong("tempo", prTime);
        
        return lQuery.list();
    }  

	public boolean isVeiculoBloqueado(Long prTransporteId) {
	    StringBuilder lSql = new StringBuilder("SELECT COUNT(0) FROM NUCLEUS.BLOQUEIO B ");
	    lSql.append("WHERE B.ENTIDADE = :ENTIDADE AND B.ENTIDADEID = :ENTIDADEID AND B.BLOQUEIO IS NOT NULL AND B.DESBLOQUEIO IS NULL ");
	
	    SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
	    lQuery.setParameter("ENTIDADE", KDEntidade.kdTransporte.ordinal());
	    lQuery.setParameter("ENTIDADEID", prTransporteId) ;
	    Integer lCount = Integer.parseInt(lQuery.uniqueResult().toString());
	    return lCount > 0;
	}

}
