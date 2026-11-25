package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings({"unchecked" })
public class EtiquetaViagemSpecification extends CoSpecification<EtiquetaViagem> {

    public EtiquetaViagemSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, EtiquetaViagem.class, prTransactionName);
    }

    @Override
    public List<EtiquetaViagem> findByFilter(CoQueryObjectDynamic prCQOD) {

        String lNomeNavio = prCQOD.getAsString(aFilter, "nomeNavio");
        Long lNavioId = prCQOD.getAsLong(aFilter, "navioId");

        Long lTremMovimentoId = prCQOD.getAsLong(aFilter, "tremMovimentoId");
        
        StringBuilder lSql = new StringBuilder("SELECT P.* FROM EMAP.ETIQUETAVIAGEM P");

        if (StringUtils.isNotBlank(lNomeNavio))
            lSql.append(" INNER JOIN NUCLEUS.TRANSPORTE T ON T.ID = P.NAVIOID AND T.NOME LIKE :nomeNavio");

        lSql.append(" WHERE 1 = 1");

        if (lNavioId != null)
            lSql.append(" AND P.NAVIOID = :navioId");

        if(lTremMovimentoId!=null) 
        	lSql.append(" AND P.TREMMOVIMENTOID = :tremMovimentoId");
        
        lSql.append(" ORDER BY P.ID DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lNavioId != null)
            lQuery.setParameter("navioId", lNavioId);

        if(lTremMovimentoId!=null) 
        	lQuery.setParameter("tremMovimentoId", lTremMovimentoId);
        
        lQuery.addEntity(EtiquetaViagem.class);
        return lQuery.list();
    }
}
