package tosp.plugin.comun.generic.empresa.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo;
import tosp.plugin.comun.generic.parametrizacao.util.EmapUtil;

public class EmpresaSpecification extends CoSpecification<Empresa> {

    public EmpresaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, Empresa.class, prTransactionName);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Empresa> findByFilter(CoQueryObjectDynamic prCoQuery) {
        String lNome = prCoQuery.getAsString(aFilter, "nome");
        String lCnpj = prCoQuery.getAsString(aFilter, "cnpj");
        Integer lTipo = prCoQuery.getAsInteger(aFilter, "tipo");

        StringBuilder lSql = new StringBuilder("select * from emap.empresa e where 1 = 1");
        if (StringUtils.isNotBlank(lNome))
            lSql.append(" AND e.nome like :nome");
        if (StringUtils.isNotBlank(lCnpj))
            lSql.append(" AND e.cnpj = :cnpj");
        if (lTipo != null)
            lSql.append(" AND bitand(e.tipo, :tipoDecimal ) = :tipoDecimal");

        SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lNome))
            lQuery.setParameter("nome", "%" + lNome + "%");
        if (StringUtils.isNotBlank(lCnpj))
            lQuery.setParameter("cnpj", EmapUtil.removeMascaraNumericos(lCnpj));
        if (lTipo != null)
            lQuery.setParameter("tipoDecimal", getTipoDecimalEnum(lTipo));

        lQuery.addEntity(Empresa.class);
        return lQuery.list();
    }

    private Integer getTipoDecimalEnum(Integer tipo) {
        KDTipo kdTipo = KDTipo.values()[tipo];
        return (int) Math.pow(2, kdTipo.ordinal());
    }
}