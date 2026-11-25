package tosp.plugin.programacaonavio.kernel.lineup.model;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;

public class LineUpSpecification extends CoSpecification<LineUp> {

    public LineUpSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, LineUp.class, prTransactionName);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<LineUp> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Integer lId = prCoQueryObjectDynamic.getAsInteger(aFilter, "id");
        Integer lSituacao = prCoQueryObjectDynamic.getAsInteger(aFilter, "situacao");
        Integer lTipo = prCoQueryObjectDynamic.getAsInteger(aFilter, "tipo");
        Long lFluxoGrupoId = prCoQueryObjectDynamic.getAsLong(aFilter, "fluxoGrupoId");

        Long lAgenciaId = prCoQueryObjectDynamic.getAsLong(aFilter, "agenciaId");
        Long lOperadorModalId = prCoQueryObjectDynamic.getAsLong(aFilter, "operadorModalId");
        Long lClienteId = prCoQueryObjectDynamic.getAsLong(aFilter, "clienteId");
        Long lNavioId = prCoQueryObjectDynamic.getAsLong(aFilter, "navioId");

        StringBuilder lSql = new StringBuilder(" select distinct lup.* from emap.lineup lup ");

        if (lAgenciaId != null || lOperadorModalId != null || lClienteId != null || lNavioId != null)
            lSql.append(" inner join emap.pedidoAtracacao pat on pat.id = Lup.Pedidoatracacaoid ");

        if (lOperadorModalId != null || lClienteId != null)
            lSql.append(" inner join EMAP.Itempedidoatracacao ipa on Ipa.Pedidoatracacaoid = pat.id ");

        lSql.append(" where 1 = 1 ");

        if (lId != null) {
            lSql.append(" and lup.id = :id ");
        }

        if (lSituacao != null)
            lSql.append(" and lup.situacao = :situacao ");

        if (lTipo != null) {
            lSql.append(" and lup.tipo = :tipo ");
        }

        if (lFluxoGrupoId != null)
            lSql.append(" and lup.fluxoGrupoidAut = :fluxoGrupoId ");

        if (lAgenciaId != null)
            lSql.append(" and Pat.Agenciaid = :agenciaId ");

        if (lOperadorModalId != null)
            lSql.append(" and Ipa.Operadormodalid = :operadorModalId ");

        if (lClienteId != null)
            lSql.append(" and Ipa.Clienteid = :clienteId ");

        if (lNavioId != null)
            lSql.append(" and pat.navioId = :navioId ");

        lSql.append(
                " and to_char(geracao, 'DD/MM/YYYY HH24:MI:SS') = to_char((select max(lup2.geracao) from emap.lineup lup2), 'DD/MM/YYYY HH24:MI:SS') ");
        lSql.append(" order by  lup.fluxoGrupoIdAut asc, lup.aAtracacao asc ");
        SQLQuery lSqlQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());
        lSqlQuery.addEntity(LineUp.class);

        if (lId != null)
            lSqlQuery.setParameter("id", lId);

        if (lSituacao != null)
            lSqlQuery.setParameter("situacao", lSituacao);

        if (lTipo != null) {
            lSqlQuery.setParameter("tipo", lTipo);
        }

        if (lFluxoGrupoId != null) {
            lSqlQuery.setParameter("fluxoGrupoId", lFluxoGrupoId);
        }
        if (lAgenciaId != null)
            lSqlQuery.setParameter("agenciaId", lAgenciaId);

        if (lOperadorModalId != null)
            lSqlQuery.setParameter("operadorModalId", lOperadorModalId);

        if (lClienteId != null)
            lSqlQuery.setParameter("clienteId", lClienteId);

        if (lNavioId != null)
            lSqlQuery.setParameter("navioId", lNavioId);

        return lSqlQuery.list();
    }

    public LineUp findByUltimo(Long prId) {
        StringBuilder lSql = new StringBuilder();
        lSql.append(" select * from (select * from emap.lineup ");
        lSql.append(" where Pedidoatracacaoid = :pedidoAtracacaoId order by geracao desc) ultimo where rownum = 1 ");

        SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString());
        lSqlQuery.addEntity(LineUp.class);

        lSqlQuery.setParameter("pedidoAtracacaoId", prId);

        return (LineUp) lSqlQuery.uniqueResult();
    }

    public boolean isTopPedidoDoBercoOld(Long prPerdidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder();
        lSql.append(" select * from (select * from emap.lineup l2 ");
        lSql.append(
                " where to_char(l2.geracao, 'DD/MM/YYYY HH24:MI:SS') = to_char((select max(lup.geracao) from emap.lineup lup), 'DD/MM/YYYY HH24:MI:SS') ");
        lSql.append(" and fluxoGrupoIdAut = (select FLUXOGRUPOIDAUT from emap.lineup l1 where l1.pedidoAtracacaoId = :pedidoAtracacaoId "
                + "and to_char(l1.geracao, 'DD/MM/YYYY HH24:MI:SS') = to_char(l2.geracao, 'DD/MM/YYYY HH24:MI:SS') )");
        lSql.append(" order by situacao asc, aAtracacao asc) where rownum=1 ");

        SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString());
        lSqlQuery.addEntity(LineUp.class);

        lSqlQuery.setParameter("pedidoAtracacaoId", prPerdidoAtracacaoId);

        LineUp ultimoLineup = (LineUp) lSqlQuery.uniqueResult();
        if (ultimoLineup != null && ultimoLineup.getPedidoAtracacaoId().equals(prPerdidoAtracacaoId)) {
            return true;
        } else {
            return false;
        }

    }
        
    public boolean hasNavioAtracadoNoBercoDoPedido(Long prPerdidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder();
        lSql.append("SELECT COUNT(0) FROM NUCLEUS.OPERACAOMODAL O WHERE O.FLUXOGRUPOID = (");
        lSql.append("	SELECT A.FLUXOGRUPOID FROM EMAP.PEDIDOATRACACAO A WHERE A.ID = :PEDIDOID");
        lSql.append(") AND O.ESTADO = :ESTADO");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PEDIDOID", prPerdidoAtracacaoId);
        lQuery.setParameter("ESTADO", OperacaoModal.KDEstado.kdEmOperacao.ordinal());
        BigDecimal lResult = (BigDecimal)lQuery.uniqueResult();
        return lResult.compareTo(BigDecimal.ZERO) > 0;
    }

}
