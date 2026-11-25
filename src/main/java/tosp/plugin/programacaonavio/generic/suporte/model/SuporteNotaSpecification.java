package tosp.plugin.programacaonavio.generic.suporte.model;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoRepository;

public class SuporteNotaSpecification extends CoRepository {

    private final String aFilter = NotaEmapDTO.class.getSimpleName();

	public SuporteNotaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
    	super(prCoContextExecution, prTransactionName); 
    }
	
	public NotaEmapDTO findNotaCobrancaById(CoQueryObjectDynamic prCQOD) {
		Long lNotaId = prCQOD.getAsLong(aFilter, "notaCobrancaId");
    	if (lNotaId == null) return null;
    	return findNotaCobrancaById(lNotaId);
	}
	
	public NotaEmapDTO findNotaCobrancaById(Long notaCobrancaId) {
        StringBuilder lSql = new StringBuilder("select nc.id as id, nc.notaespelhoid as notaEspelhoId, nc.numeronf as numeroNF, nc.estado as estado, ");
        lSql.append("nc.obscancelamento as observacao, ne.tags as erroErp from bill.notacobranca nc left join bill.notaespelho ne on ne.id = nc.notaespelhoid ");
        lSql.append("where nc.id = :notacobrancaid");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());        
		lQuery.setParameter("notacobrancaid", notaCobrancaId);
		lQuery.addScalar("id", StandardBasicTypes.LONG);
	    lQuery.addScalar("notaEspelhoId", StandardBasicTypes.LONG);
	    lQuery.addScalar("numeroNF", StandardBasicTypes.STRING);
	    lQuery.addScalar("estado", StandardBasicTypes.INTEGER);
	    lQuery.addScalar("observacao", StandardBasicTypes.STRING);
	    lQuery.addScalar("erroErp", StandardBasicTypes.STRING);
		lQuery.setResultTransformer(Transformers.aliasToBean(NotaEmapDTO.class));
		NotaEmapDTO lResult = (NotaEmapDTO) lQuery.uniqueResult();
		aSession.clear();
		return lResult;
	}
	
	public int cancelarNotaCobranca(Long lNotaId, String lMotivo, Long lUserId ) {
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.CANCELAR_NOTA_COBRANCA(:NOTAID, :USERID, :MOTIVO)");
        lQuery.setParameter("NOTAID", lNotaId);
        lQuery.setParameter("USERID", lUserId);
        lQuery.setParameter("MOTIVO", lMotivo.toUpperCase());
        return lQuery.executeUpdate();
	}
	
	public int desfazerIntegracaoNota(Long lNotaId, Long lUserId) {
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.DESFAZER_INTEGRACAO_NOTA(:NOTAID, :USERID)");
        lQuery.setParameter("NOTAID", lNotaId);
        lQuery.setParameter("USERID", lUserId);
        return lQuery.executeUpdate();
	}

	
    
}