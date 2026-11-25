package tosp.plugin.programacaonavio.kernel.lineup.model;

import java.util.Date;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class LineUpTemporarySpecification extends CoSpecification<LineUpTemporary> {

    public LineUpTemporarySpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, LineUpTemporary.class, prTransactionName);
    }

    public void clean() {
        SQLQuery lSqlQuery = aSession.createSQLQuery("DELETE FROM EMAP.LINEUPTEMPORARY");
        lSqlQuery.executeUpdate();
    }

    /*
     * public void ordenar() { StringBuilder lSql = new StringBuilder(" update Emap.LineUpTemporary lut set sequencia = "); lSql.append(
     * " (select rnum from ( select id, row_number() over (order by situacao asc, " +
     * " CASE WHEN  dataManual = 1 and referencia < sysdate+ (1/24*12) THEN sysdate " +
     * " WHEN dataManual = 1 and referencia >= sysdate+ (1/24*12) then referencia " +
     * " WHEN liberado = 0 and referencia < sysdate  THEN sysdate + (1/24*12) " +
     * " WHEN liberado = 0 and referencia < sysdate + (1/24*12) then referencia + (1/24*12)" +
     * " WHEN liberado = 1 and referencia < sysdate + (1/24*12) then sysdate " + " ELSE referencia end asc, " +
     * " dataManual desc, referencia asc, prioridade asc" + " ) "); lSql.append(
     * " rnum from EMAP.Lineuptemporary) luty where luty.id = lut.id) ");
     * 
     * SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString()); lSqlQuery.executeUpdate(); }
     */

    /*
     * public void acumular() { StringBuilder lSql = new StringBuilder(" update EMAP.LineUpTemporary lut set lut.acumulado = ");
     * lSql.append(" (select nvl(sum(Tempo),0) from EMAP.LineUpTemporary luty where luty.pedidoAtracacaoId!=lut.pedidoAtracacaoId ");
     * lSql.append(" and lut.FluxoGrupoId=luty.FluxoGrupoId and luty.sequencia < lut.sequencia) ");
     * 
     * SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString()); lSqlQuery.executeUpdate(); }
     */

    /*
     * public int minimizar() { StringBuilder lSql = new StringBuilder();
     * 
     * lSql.append(" delete from Emap.LineUpTemporary lut2 where (lut2.pedidoAtracacaoId, lut2.sequencia) NOT IN ( " +
     * "       select lut.pedidoAtracacaoId, min(lut.sequencia) from Emap.LineUpTemporary lut where " +
     * "       (lut.pedidoAtracacaoId, lut.acumulado) IN  (SELECT pedidoAtracacaoId, MIN(acumulado) " +
     * "       FROM Emap.LineUpTemporary luty GROUP BY luty.pedidoAtracacaoId) group by lut.pedidoAtracacaoId )"); lSql.append("  ");
     * 
     * SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString()); return lSqlQuery.executeUpdate(); }
     */

    public int minimizar(Long prPedidoAtracaoId) {
        StringBuilder lSql = new StringBuilder();

        lSql.append(
                " delete from Emap.LineUpTemporary lut where lut.pedidoAtracacaoId = :PEDIDOATRACACAOID and (lut.pedidoAtracacaoId, lut.sequencia) NOT IN ( ");
        lSql.append("       select lut.pedidoAtracacaoId, min(lut.sequencia) from Emap.LineUpTemporary lut where ");
        lSql.append("             (lut.pedidoAtracacaoId, lut.calado, lut.acumulado) IN ");
        lSql.append("                         (select lutCalado.pedidoAtracacaoId, min(lutCalado.calado), min(lutCalado.acumulado)   ");
        lSql.append(
                "                              from Emap.LineUpTemporary lutCalado WHERE  (lutCalado.pedidoAtracacaoId, lutCalado.acumulado) IN  (");
        lSql.append(
                "                                                     SELECT lutAcumulado.pedidoAtracacaoId, MIN(lutAcumulado.acumulado) ");
        lSql.append(
                "                                                     FROM Emap.LineUpTemporary lutAcumulado where lutAcumulado.pedidoAtracacaoId = :PEDIDOATRACACAOID GROUP BY lutAcumulado.pedidoAtracacaoId)");
        lSql.append("                          GROUP BY lutCalado.pedidoAtracacaoId ) ");
        lSql.append("group by lut.pedidoAtracacaoId )");
        lSql.append("  ");

        // lSql.append(" delete from Emap.LineUpTemporary lut2 where lut2.pedidoAtracacaoId = :PEDIDOATRACACAOID AND"
        // + " (lut2.pedidoAtracacaoId, lut2.sequencia) NOT IN ( "
        // + " select lut.pedidoAtracacaoId, min(lut.sequencia) from Emap.LineUpTemporary lut where "
        // + " (lut.pedidoAtracacaoId, lut.acumulado) IN (SELECT pedidoAtracacaoId, MIN(acumulado) "
        // + " FROM Emap.LineUpTemporary luty GROUP BY luty.pedidoAtracacaoId) group by lut.pedidoAtracacaoId )");
        // lSql.append(
        // " delete from Emap.LineUpTemporary lut where (lut.pedidoAtracacaoId, lut.acumulado, sequencia) NOT IN (select pedidoAtracacaoId,
        // min(acumulado), min(sequencia) ");
        // lSql.append(" from Emap.LineUpTemporary luty where luty.pedidoAtracacaoId = :PEDIDOATRACACAOID group by pedidoAtracacaoId) ");

        SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString());
        lSqlQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracaoId);
        return lSqlQuery.executeUpdate();
    }

    @SuppressWarnings("unchecked")
	public List<LineUpTemporary> findByOrdenado() {
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.LINEUPTEMPORARY ORDER BY FLUXOGRUPOID, SEQUENCIA");
        SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString());
        lSqlQuery.addEntity(LineUpTemporary.class);
        return lSqlQuery.list();
    }

    public LineUpTemporary findById(Long prPedidoAtracaoId) {
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.LINEUPTEMPORARY where pedidoAtracacaoId = :PEDIDOATRACACAOID");
        SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString());
        lSqlQuery.addEntity(LineUpTemporary.class);

        lSqlQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracaoId);
        return (LineUpTemporary) lSqlQuery.uniqueResult();
    }

    public void atualizarReferencia(Long sequencia, Long fluxoGrupoId, Date referencia) {
        StringBuilder lSql = new StringBuilder(" update EMAP.LineUpTemporary lut set lut.referencia = ");
        lSql.append(" where lut.dataManual =0 and lut.referencia < :referencia ");
        lSql.append(" and lut.sequencia > :sequencia and lut.fluxoGrupoId = :fluxoGrupoId ");
        // lSql.append(" and lut.FluxoGrupoId=luty.FluxoGrupoId and luty.sequencia < lut.sequencia) ");

        SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString());
        lSqlQuery.executeUpdate();
    }
}
