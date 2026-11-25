package tosp.plugin.programacaonavio.generic.prancha.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;

@SuppressWarnings("unchecked")
public class PranchaSpecification extends CoSpecification<Prancha> {

    private CoSettingSpecification aCoSettingSpecification;

    public PranchaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, Prancha.class, prTransactionName);
        aCoSettingSpecification = new CoSettingSpecification(prCoContextExecution, prTransactionName);
    }

    @Override
    public List<Prancha> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lNCM = prCoQueryObjectDynamic.getAsLong(aFilter, "ncmId");
        Long lOperadorModal = prCoQueryObjectDynamic.getAsLong(aFilter, "operadorModalId");
        Long lTipoMovimento = prCoQueryObjectDynamic.getAsLong(aFilter, "tipoMovimentoId");
        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.PRANCHA p");

        lSql.append(" where 1=1");

        if (lNCM != null)
            lSql.append(" AND p.ncmid = :ncmid");

        if (lTipoMovimento != null)
            lSql.append(" AND p.tipomovimentoid = :tipomovimentoid");

        if (lOperadorModal != null)
            lSql.append(" AND p.operadormodalid = :operadormodalid");

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());
        lQuery.addEntity(Prancha.class);

        if (lTipoMovimento != null) {
            lQuery.setParameter("tipomovimentoid", lTipoMovimento);
        }
        if (lOperadorModal != null)
            lQuery.setParameter("operadormodalid", lOperadorModal);

        if (lNCM != null)
            lQuery.setParameter("ncmid", lNCM);

        // System.out.println("Select da busca" + lSql.toString());

        return lQuery.list();
    }

    public List<Prancha> findByEspecializado(Long prTipoMovimentoid, Long prNcmId, Long prOperadorModalId) {

        if (prTipoMovimentoid == null)
            return new ArrayList<>();

        StringBuilder lSql = new StringBuilder(" SELECT PRA.* FROM EMAP.PRANCHA PRA ");

        boolean lP1 = prTipoMovimentoid != null && prNcmId != null && prOperadorModalId != null;
        boolean lP2 = prTipoMovimentoid != null && prNcmId == null && prOperadorModalId != null;
        boolean lP3 = prTipoMovimentoid != null && prNcmId != null && prOperadorModalId == null;

        StringBuilder lLeftP1 = new StringBuilder(
                " LEFT JOIN EMAP.PRANCHA P1 ON (P1.TIPOMOVIMENTOID = :tipoMovimento AND P1.NCMID = :ncm AND P1.OPERADORMODALID = :operadorModal ) ");

        StringBuilder lLeftP2 = new StringBuilder(
                " LEFT JOIN EMAP.PRANCHA P2 ON (P2.TIPOMOVIMENTOID = :tipoMovimento AND P2.OPERADORMODALID = :operadorModal and P2.ncmid is null ");

        StringBuilder lLeftP3 = new StringBuilder(
                " LEFT JOIN EMAP.PRANCHA P3 ON (P3.TIPOMOVIMENTOID = :tipoMovimento AND P3.NCMID = :ncm and P3.operadormodalid is null ");

        StringBuilder lLeftP4 = new StringBuilder(
                " LEFT JOIN EMAP.PRANCHA P4 ON (P4.TIPOMOVIMENTOID = :tipoMovimento and P4.ncmid is null and P4.operadormodalid is null ");
        StringBuilder lWhere = new StringBuilder(" WHERE ");

        if (lP1) {
            lLeftP2.append(" AND P1.ID IS NULL  ");
            lLeftP3.append(" AND P1.ID IS NULL AND P2.ID IS NULL  ");
            lLeftP4.append(" AND P1.ID IS NULL  ");
            lWhere.append(" PRA.ID = P1.ID OR ");
            lSql.append(lLeftP1);
        }
        if (lP2 || lP1) {
            lLeftP2.append(" ) ");
            lLeftP4.append(" AND P2.ID IS NULL  ");
            lWhere.append(" PRA.ID = P2.ID OR ");
            lSql.append(lLeftP2);
        }
        if (lP3 || lP1) {
            lLeftP3.append(" ) ");
            lLeftP4.append(" AND P3.ID IS NULL ");
            lWhere.append(" PRA.ID = P3.ID OR");
            lSql.append(lLeftP3);
        }

        lLeftP4.append(" ) ");
        lWhere.append(" PRA.ID = P4.ID ");
        lSql.append(lLeftP4).append(lWhere);

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.addEntity(Prancha.class);

        lQuery.setParameter("tipoMovimento", prTipoMovimentoid);

        if (lP1 || lP2)
            lQuery.setParameter("ncm", prNcmId);
        if (lP1 || lP3)
            lQuery.setParameter("operadorModal", prOperadorModalId);

        return lQuery.list();
    }

    public Double getLinepUpDeltaNaFila() {
        CoSetting lCoSetting = aCoSettingSpecification.findByModuleKey("PROGNAV", "LINEUP_DELTA_NAFILA");
        Double resultado = (lCoSetting == null) ? null : Double.valueOf(lCoSetting.getValue());
        return resultado;
    }

}