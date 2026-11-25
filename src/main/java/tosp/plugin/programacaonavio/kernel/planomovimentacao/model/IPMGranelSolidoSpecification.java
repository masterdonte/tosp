package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDOperacaoModal;

@SuppressWarnings("unchecked")
public class IPMGranelSolidoSpecification extends CoSpecification<IPMGranelSolido> {

    public IPMGranelSolidoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, IPMGranelSolido.class, prTransactionName);
    }

    @Override
    public List<IPMGranelSolido> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lPlanoMovimentacaoId = prCoQueryObjectDynamic.getAsLong(aFilter, "planoMovimentacaoId");
        Long lAgenciaId = prCoQueryObjectDynamic.getAsLong(aFilter, "agenciaId");
        Long lPedidoAtracacaoId = prCoQueryObjectDynamic.getAsLong(aFilter, "pedidoAtracacaoId");
        StringBuilder lSql = new StringBuilder(
                "SELECT * from EMAP.IPMGRANELSOLIDO IPMGS " + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IPM.ID = IPMGS.ID "
                        + " INNER JOIN EMAP.PLANOMOVIMENTACAO PM ON PM.ID = IPM.PLANOMOVIMENTACAOID "
                        + " INNER JOIN EMAP.PEDIDOATRACACAO PA ON PA.ID = PM.PEDIDOATRACACAOID " + " WHERE 1=1 ");

        // lSql.append(" INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IPMGS.ID = IPM.ID");

        if (lPlanoMovimentacaoId != null)
            lSql.append(" AND IPM.planomovimentacaoid = :PLANOMOVIMENTACAOID");

        if (lPedidoAtracacaoId != null)
            lSql.append(" AND PM.pedidoatracacaoid = :PEDIDOATRACACAOID");

        if (lAgenciaId != null)
            lSql.append(" AND PA.AGENCIAID = :AGENCIAID");

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());
        lQuery.addEntity(IPMGranelSolido.class);

        if (lPlanoMovimentacaoId != null)
            lQuery.setParameter("PLANOMOVIMENTACAOID", lPlanoMovimentacaoId);
        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);
        if (lAgenciaId != null)
            lQuery.setParameter("AGENCIAID", lAgenciaId);

        return lQuery.list();
    }

    public List<IPMGranelSolido> findByPlanoMovimentacao(Long prPlanoMovimentacaoId) {

        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.IPMGRANELSOLIDO IPMGS "
                + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IPM.ID = IPMGS.ID " + " WHERE 1=1 ");

        // lSql.append(" INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IPMGS.ID = IPM.ID");

        if (prPlanoMovimentacaoId != null)
            lSql.append(" AND IPM.planomovimentacaoid = :PLANOMOVIMENTACAOID");

        lSql.append(" order BY IPMGS.PORAO asc");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        if (prPlanoMovimentacaoId != null)
            lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);

        lQuery.addEntity(IPMGranelSolido.class);
        return lQuery.list();
    }

    public boolean hasPlanoMovimentacaoPoraoSaved(Long prPlanoMovimentacaoId, KDOperacaoModal prOperadorModal, String porao,
            Long lIPMGranelSolidoId) {
        StringBuilder lSql = new StringBuilder(
                "SELECT * FROM EMAP.IPMGRANELSOLIDO IGS INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IGS.ID = IPM.ID "
                        + " INNER JOIN EMAP.PLANOMOVIMENTACAO PM ON PM.ID = IPM.PLANOMOVIMENTACAOID" + " WHERE 1 = 1");

        if (prPlanoMovimentacaoId != null)
            lSql.append(" AND PM.ID = :PLANOMOVIMENTACAOID");

        if (prOperadorModal != null)
            lSql.append(" AND IPM.OPERACAOMODAL = :OPERACAOMODAL");

        if (porao != null)
            lSql.append(" AND IGS.PORAO = :PORAO");

        if (lIPMGranelSolidoId != null)
            lSql.append(" AND IGS.ID <> :IPMGRANELSOLIDOID");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        if (prPlanoMovimentacaoId != null)
            lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);

        if (prOperadorModal != null)
            lQuery.setParameter("OPERACAOMODAL", prOperadorModal.ordinal());

        if (porao != null)
            lQuery.setParameter("PORAO", porao);

        if (lIPMGranelSolidoId != null)
            lQuery.setParameter("IPMGRANELSOLIDOID", lIPMGranelSolidoId);

        lQuery.addEntity(IPMGranelSolido.class);

        return !lQuery.list().isEmpty();
    }

    public boolean hasNcmMarcaSaved(Long prPlanoMovimentacaoId, Long prNCM, String prMarca) {
        StringBuilder lSql = new StringBuilder(
                " SELECT ITEMP.* from EMAP.PLANOMOVIMENTACAO PM " + "  INNER JOIN EMAP.PEDIDOATRACACAO PA ON PA.ID = PM.PEDIDOATRACACAOID "
                        + "  INNER JOIN EMAP.ITEMPEDIDOATRACACAO ITEMP ON ITEMP.PEDIDOATRACACAOID = PA.ID " + "  WHERE 1 = 1 ");

        lSql.append(" AND PM.ID = :PLANOMOVIMENTACAOID");
        lSql.append(" AND ITEMP.NCMID = :NCMID");
        lSql.append(" AND ITEMP.MARCA = :MARCA");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);

        lQuery.setParameter("NCMID", prNCM);

        lQuery.setParameter("MARCA", prMarca);

        return !lQuery.list().isEmpty();
    }

    public List<Object[]> getPesoPMGSPorNcm(Long prPlanoMovimentacaoId) {

        StringBuilder lSql = new StringBuilder(" select IPMGS.NCMID, sum(peso)  from EMAP.IPMGranelSolido IPMGS "
                + " inner join EMAP.ITEMPLANOMOVIMENTACAO IPM on IPMGS.ID = IPM.ID"
                + " inner join EMAP.PLANOMOVIMENTACAO PM on IPM.PLANOMOVIMENTACAOID = PM.id" + " WHERE PM.id =:PLANOMOVIMENTACAOID"
                + " group by IPMGS.NCMID ");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);

        return lQuery.list();

    }

    public List<IPMGranelSolido> findIPMGSByPlanoMovimentacao(Long prPlanoMovimentacaoId) {
        StringBuilder lSql = new StringBuilder(
                " select *  from EMAP.IPMGranelSolido IPMGS  inner join EMAP.ITEMPLANOMOVIMENTACAO IPM on IPMGS.ID = IPM.ID"
                        + " WHERE IPM.PLANOMOVIMENTACAOID = :PLANOMOVIMENTACAOID ");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PLANOMOVIMENTACAOID", prPlanoMovimentacaoId);

        lQuery.addEntity(IPMGranelSolido.class);
        return lQuery.list();
    }

    public boolean isOperacaoModalCorreto(Long lPlanoMovimentacaoId, KDOperacaoModal operacaoModal) {
        StringBuilder lSql = new StringBuilder(" SELECT case WHEN max(IPM.OPERACAOMODAL) <> :OPERACAOMODAL THEN 'N' ELSE 'S' END  "
                + " FROM EMAP.IPMGRANELSOLIDO IGS " + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IGS.ID = IPM.ID " + " WHERE 1 = 1");

        lSql.append(" AND IPM.PLANOMOVIMENTACAOID = :PLANOMOVIMENTACAOID");
        lSql.append(" GROUP BY IPM.PLANOMOVIMENTACAOID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PLANOMOVIMENTACAOID", lPlanoMovimentacaoId);

        lQuery.setParameter("OPERACAOMODAL", operacaoModal.ordinal());

        String retorno = String.valueOf(lQuery.uniqueResult());
        return (retorno.equals("null") || retorno.equals("S"));
    }

    public Object getPedidoAtracaoId(Long prIpmGranelSolidoId) {
        StringBuilder lSql = new StringBuilder(" SELECT PM.PEDIDOATRACACAOID FROM EMAP.IPMGRANELSOLIDO IGS "
                + " INNER JOIN EMAP.ITEMPLANOMOVIMENTACAO IPM ON IGS.ID = IPM.ID "
                + " INNER JOIN EMAP.PLANOMOVIMENTACAO PM ON PM.ID = IPM.PLANOMOVIMENTACAOID WHERE 1 = 1");

        lSql.append(" AND IGS.ID = :IPMGRANELSOLIDOID");
        lSql.append(" GROUP BY PM.PEDIDOATRACACAOID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("IPMGRANELSOLIDOID", prIpmGranelSolidoId);

        Long pedidoAtracacaoId = Long.parseLong(lQuery.uniqueResult().toString());

        return pedidoAtracacaoId;

    }
}
