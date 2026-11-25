package tosp.plugin.comun.generic.linha.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class LinhaSpecification extends CoSpecification<Linha> {

    public LinhaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, Linha.class, prTransactionName);
    }

    @Override
    public List<Linha> findByFilter(CoQueryObjectDynamic prCoQuery) {
        String lNome = prCoQuery.getAsString(aFilter, "nome");
        String lCodigo = prCoQuery.getAsString(aFilter, "codigo");
        Long lFluxoGrupoId = prCoQuery.getAsLong(aFilter, "fluxoGrupoId");
        Long lFluxoId = prCoQuery.getAsLong(aFilter, "fluxoId");

        StringBuilder lSql = new StringBuilder("SELECT DISTINCT L.* FROM EMAP.LINHA L ");
        StringBuilder lCondition = new StringBuilder("WHERE 1 = 1");
        
        if(StringUtils.isNotBlank(lNome))
        	lCondition.append("AND L.NOME LIKE :NOME ");
        if(StringUtils.isNotBlank(lCodigo))
        	lCondition.append("AND L.CODIGO = :CODIGO ");
        if(lFluxoGrupoId != null)
        	lCondition.append("AND L.FLUXOGRUPOID = :FLUXOGRUPOID ");
        if(lFluxoId != null) {
        	lSql.append("INNER JOIN NUCLEUS.FLUXO F ON F.FLUXOGRUPOID = L.FLUXOGRUPOID ");
        	lCondition.append("AND F.ID = :FLUXOID ");
        }

        SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString() + lCondition.toString());

        if (StringUtils.isNotBlank(lNome))
            lQuery.setParameter("NOME", "%" + lNome + "%");
        if (StringUtils.isNotBlank(lCodigo))
            lQuery.setParameter("CODIGO", lCodigo);
        if (lFluxoGrupoId != null)
            lQuery.setParameter("FLUXOGRUPOID", lFluxoGrupoId);
        if (lFluxoId != null)
            lQuery.setParameter("FLUXOID", lFluxoId);

        lQuery.addEntity(Linha.class);
        return lQuery.list();
    }

}