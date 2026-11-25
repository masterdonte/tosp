package tosp.plugin.comun.generic.piclub.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class PIClubSpecification extends CoSpecification<PIClub> {

    public PIClubSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, PIClub.class, prTransactionName);
    }

    @Override
    public List<PIClub> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        String lnome = prCoQueryObjectDynamic.getAsString(aFilter, "nome");

        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.PICLUB  where 1=1");

        if (StringUtils.isNotBlank(lnome)) {

            lSql.append(" and nome like :nome");

        }

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lnome)) {

            lQuery.setParameter("nome", "%" + lnome + "%");
        }

        lQuery.addEntity(PIClub.class);

        return lQuery.list();

    }

    public boolean findByMesmoNome(String nome) {

        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.PICLUB WHERE NOME = :NOME");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("NOME", nome);

        lQuery.addEntity(PIClub.class);

        return !lQuery.list().isEmpty();

    }

}
