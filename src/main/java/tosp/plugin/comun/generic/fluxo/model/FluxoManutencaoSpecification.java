package tosp.plugin.comun.generic.fluxo.model;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class FluxoManutencaoSpecification extends CoSpecification<FluxoManutencao> {

    public FluxoManutencaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, FluxoManutencao.class, prTransactionName);
    }

    @Override
    public List<FluxoManutencao> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        Long lfluxoGrupoId = prCoQueryObjectDynamic.getAsLong(aFilter, "fluxoGrupoId");

        Date linicio = prCoQueryObjectDynamic.getAsDateTime(aFilter, "inicio", getCoSessionLocale());

        Date ltermino = prCoQueryObjectDynamic.getAsDateTime(aFilter, "termino", getCoSessionLocale());

        Date lterminoPrevisto = prCoQueryObjectDynamic.getAsDateTime(aFilter, "terminoPrevisto", getCoSessionLocale());

        String lmotivo = prCoQueryObjectDynamic.getAsString(aFilter, "motivo");

        StringBuilder lSql = new StringBuilder("SELECT * from EMAP.FLUXOMANUTENCAO ");

        lSql.append(" where 1=1 ");

        if (lfluxoGrupoId != null) {

            lSql.append(" and fluxogrupoid = :fluxogrupoid ");

        }

        if (linicio != null) {

            lSql.append(" and inicio >= :inicio ");

        }

        if (ltermino != null) {

            lSql.append(" and termino <= :termino ");

        }

        if (lterminoPrevisto != null) {

            lSql.append(" and terminoprevisto <= :terminoprevisto ");

        }

        if (StringUtils.isNotBlank(lmotivo)) {

            lSql.append(" and motivo like :motivo ");

        }

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (lfluxoGrupoId != null) {

            lQuery.setParameter("fluxogrupoid", lfluxoGrupoId);
        }

        if (linicio != null) {

            lQuery.setParameter("inicio", linicio);
        }

        if (ltermino != null) {

            lQuery.setParameter("termino", ltermino);
        }

        if (lterminoPrevisto != null) {

            lQuery.setParameter("terminoprevisto", lterminoPrevisto);
        }

        if (StringUtils.isNotBlank(lmotivo)) {

            lQuery.setParameter("motivo", "%" + lmotivo + "%");
        }

        lQuery.addEntity(FluxoManutencao.class);

        return lQuery.list();

    }

    public List<FluxoManutencao> findByConflitoDatas(Long prGrupoFluxoId, Date prInicio, Date prTermino) {

        StringBuilder lSql = new StringBuilder("SELECT * FROM");
        lSql.append(" ( ");
        lSql.append("SELECT * FROM EMAP.FLUXOMANUTENCAO WHERE FLUXOGRUPOID = :grupofluxoid");
        lSql.append(" AND ( :inicio BETWEEN INICIO AND NVL(TERMINO, TERMINOPREVISTO) )");
        lSql.append(" UNION ALL ");
        lSql.append(" SELECT * FROM EMAP.FLUXOMANUTENCAO WHERE FLUXOGRUPOID = :grupofluxoid");
        lSql.append(" AND ( :termino BETWEEN INICIO AND NVL(TERMINO, TERMINOPREVISTO) )");
        lSql.append(" UNION ALL ");
        lSql.append(" SELECT * FROM EMAP.FLUXOMANUTENCAO M WHERE M.FLUXOGRUPOID = :grupofluxoid ");
        lSql.append(" AND ( :inicio < INICIO AND :termino > NVL(M.TERMINO, M.TERMINOPREVISTO) )");
        lSql.append(" ) ");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("grupofluxoid", prGrupoFluxoId);
        lQuery.setParameter("inicio", prInicio);
        lQuery.setParameter("termino", prTermino);

        lQuery.addEntity(FluxoManutencao.class);

        return lQuery.list();
    }

    public boolean findByJaComecou(Long prId) {

        FluxoManutencao lFluxoManutencao = this.findById(prId);

        Date agora = new Date();

        return agora.after(lFluxoManutencao.getInicio());

    }

}
