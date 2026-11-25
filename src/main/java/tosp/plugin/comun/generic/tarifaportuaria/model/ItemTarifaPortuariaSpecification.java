package tosp.plugin.comun.generic.tarifaportuaria.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class ItemTarifaPortuariaSpecification extends CoSpecification<ItemTarifaPortuaria> {

    public ItemTarifaPortuariaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, ItemTarifaPortuaria.class, prTransactionName);
    }

    @Override
    public List<ItemTarifaPortuaria> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        Long lTarifaPortuariaId = prCoQueryObjectDynamic.getAsLong(aFilter, "tarifaPortuariaId");
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.ITEMTARIFAPORTUARIA WHERE TARIFAPORTUARIAID = :TARIFAPORTUARIAID");
        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());
        lQuery.setParameter("TARIFAPORTUARIAID", lTarifaPortuariaId == null ? 0 : lTarifaPortuariaId);
        lQuery.addEntity(ItemTarifaPortuaria.class);
        return lQuery.list();
    }

}
