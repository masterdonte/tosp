package tosp.plugin.hardware.kernel.ajustemov.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.type.StandardBasicTypes;

import tosp.foundation.aut.generic.perfil.model.Perfil;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;

@SuppressWarnings("unchecked")
public class AjusteMovimentacaoSpecification extends CoSpecification<AjusteMovimentacao> {

    public AjusteMovimentacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, AjusteMovimentacao.class, prTransactionName);
    }

    @Override
    public List<AjusteMovimentacao> findByFilter(CoQueryObjectDynamic prCoQuery) {
        Long lViagemId = prCoQuery.getAsLong(aFilter, "navioMovimentoId");
        Long lMercadoriaId = prCoQuery.getAsLong(aFilter, "mercadoriaId");
        Long lGrupoMercadoriaId = prCoQuery.getAsLong(aFilter, "grupoMercadoriaId");
        Long lFluxoMercadoriaId = prCoQuery.getAsLong(aFilter, "fluxoMercadoriaId");
        Integer lEstado = prCoQuery.getAsInteger(aFilter, "estado");

        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.AJUSTEMOVIMENTACAO AM ");
        StringBuilder lCondition = new StringBuilder("WHERE 1 = 1 ");
        
        if (lGrupoMercadoriaId != null) {
        	lSql.append("INNER JOIN NUCLEUS.GMM GMM ON GMM.MERCADORIAID = AM.MERCADORIAID ");
        	lCondition.append("AND GMM.GRUPOMERCADORIAID = :GRUPOMERCADORIAID ");
        }

        if (lViagemId != null)
        	lCondition.append("AND AM.NAVIOMOVIMENTOID = :VIAGEMID ");
        
        if (lMercadoriaId != null)
        	lCondition.append("AND AM.MERCADORIAID = :MERCADORIAID ");
        
        if (lFluxoMercadoriaId != null)
        	lCondition.append("AND (AM.FLUXOMERCADORIAENTRADAID = :FLUXOMERCADORIAID OR AM.FLUXOMERCADORIASAIDAID = :FLUXOMERCADORIAID) ");

        if (lEstado != null)
        	lCondition.append("AND AM.ESTADO = :ESTADO ");
        
        lCondition.append("AND AM.CANCELADO IS NULL ORDER BY AM.NAVIOMOVIMENTOID DESC, AM.MERCADORIAID DESC, AM.CREATED DESC");

        SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString() + lCondition.toString());

        if (lGrupoMercadoriaId != null)
            lQuery.setParameter("GRUPOMERCADORIAID", lGrupoMercadoriaId);
        
        if (lViagemId != null)
            lQuery.setParameter("VIAGEMID", lViagemId);
        
        if (lMercadoriaId != null)
            lQuery.setParameter("MERCADORIAID", lMercadoriaId);
        
        if (lFluxoMercadoriaId != null)
            lQuery.setParameter("FLUXOMERCADORIAID", lFluxoMercadoriaId);

        if (lEstado != null)
            lQuery.setParameter("ESTADO", lEstado);
        
        lQuery.addEntity(AjusteMovimentacao.class);
        return lQuery.list();
    }
    
    public List<AjusteMovimentacao> findAjustePendente(Long prMercadoriaId) {
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.AJUSTEMOVIMENTACAO AM WHERE AM.MERCADORIAID = :MERCADORIAID AND AM.ESTADO = 0 ");
        lSql.append("AND AM.CANCELADO IS NULL");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString()).addEntity(AjusteMovimentacao.class);        
        if (prMercadoriaId != null)
            lQuery.setParameter("MERCADORIAID", prMercadoriaId);
        return lQuery.list();
    }

    public FluxoMercadoria getFluxoMercadoriaSaidaEquivalente(Long prNavioMovimentoId, Long prFluxoEntradaId) {
        if (prNavioMovimentoId == null || prFluxoEntradaId == null)
            return null;
        StringBuilder lSql = new StringBuilder("SELECT F.* FROM NUCLEUS.FLUXOMERCADORIA F WHERE F.ID = ");
        lSql.append(
                "(SELECT MIN(FS.ID) FROM NUCLEUS.FLUXOMERCADORIA FS WHERE FS.TIPOES = 1 AND FS.TRANSPORTEMOVIMENTOID = :NAVIOMOVIMENTOID AND FS.ID > :FLUXOID )");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("NAVIOMOVIMENTOID", prNavioMovimentoId);
        lQuery.setParameter("FLUXOID", prFluxoEntradaId);
        lQuery.addEntity(FluxoMercadoria.class);
        return (FluxoMercadoria) (lQuery.list().isEmpty() ? null : lQuery.list().get(0));
    }
    
    public FluxoMercadoria getFluxoMercadoriaEntradaEquivalente(Long prNavioMovimentoId, Long prFluxoEntradaId) {
        if (prNavioMovimentoId == null || prFluxoEntradaId == null)
            return null;
        StringBuilder lSql = new StringBuilder("SELECT F.* FROM NUCLEUS.FLUXOMERCADORIA F WHERE F.ID = ");
        lSql.append(
                "(SELECT MAX(FS.ID) FROM NUCLEUS.FLUXOMERCADORIA FS WHERE FS.TIPOES = 0 AND FS.TRANSPORTEMOVIMENTOID = :NAVIOMOVIMENTOID AND FS.ID < :FLUXOID )");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("NAVIOMOVIMENTOID", prNavioMovimentoId);
        lQuery.setParameter("FLUXOID", prFluxoEntradaId);
        lQuery.addEntity(FluxoMercadoria.class);
        return (FluxoMercadoria) (lQuery.list().isEmpty() ? null : lQuery.list().get(0));
    }
    
    public MotivoAjusteMov findByMotivoId(Long prMotivoId) {
    	if(prMotivoId == null) return null;
		StringBuilder lSqlQry = new StringBuilder("SELECT M.* FROM MOTIVOAJUSTEMOV M WHERE M.ID = :ID");
		SQLQuery lQuery = aSession.createSQLQuery(lSqlQry.toString()).addEntity(MotivoAjusteMov.class);
		lQuery.setParameter("ID", prMotivoId);
		MotivoAjusteMov lMotivo = (MotivoAjusteMov) lQuery.uniqueResult();
		aSession.clear();
		return lMotivo;
	}
    
    public List<MotivoAjusteMov> findAllMotivos() {
		StringBuilder lSqlQry = new StringBuilder("SELECT M.* FROM MOTIVOAJUSTEMOV M");
		SQLQuery lQuery = aSession.createSQLQuery(lSqlQry.toString()).addEntity(MotivoAjusteMov.class);
		return lQuery.list();
    }
    
    public AjusteMovimentacao getAjusteCorretoExclusao(Long prFluxoMercId) {
		StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.AJUSTEMOVIMENTACAO AM WHERE AM.FLUXOMERCADORIAENTRADAID = :FLUXOMERID ");
		lSql.append("AND AM.CANCELADO IS NULL ORDER BY AM.ID DESC FETCH FIRST 1 ROW ONLY");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
		lQuery.setParameter("FLUXOMERID", prFluxoMercId, StandardBasicTypes.LONG);
		lQuery.addEntity(AjusteMovimentacao.class);
		return (AjusteMovimentacao) lQuery.uniqueResult();
	}
    
    public List<FluxoMercadoria> findFluxoMercadoriaMecanoviario(CoQueryObjectDynamic prCoQueryDyn) {
    	Long lViagemId = prCoQueryDyn.getAsLong(aFilter, "transporteMovimentoId");
    	if(lViagemId == null) return new ArrayList<>();
		StringBuilder lSqlQry = new StringBuilder("SELECT FM.* FROM NUCLEUS.FLUXOMERCADORIA FM WHERE FM.MODAL = 4 ");
		lSqlQry.append("AND FM.TRANSPORTEMOVIMENTOID = :VIAGEMID ORDER BY FM.REALIZADO DESC");
		SQLQuery lQuery = aSession.createSQLQuery(lSqlQry.toString());
		lQuery.setParameter("VIAGEMID", lViagemId, StandardBasicTypes.LONG);
		lQuery.addEntity(FluxoMercadoria.class);
		return lQuery.list();
    }
    
    public List<Perfil> findPerfisByUserId(Long prUserId) {
        StringBuilder lSQL = new StringBuilder();
        lSQL.append("SELECT p.* ");
        lSQL.append("FROM AUT.Perfil p ");
        lSQL.append("         INNER JOIN AUT.PerfilGrupo pg ON p.id = pg.perfilid ");
        lSQL.append("         INNER JOIN CORE.cogrouping g ON g.cousergroupid = pg.cousergroupid ");
        lSQL.append("WHERE g.couserid = :userid");
        SQLQuery lQuery = createSQLQuery(new CoQueryObjectDynamic(), aFilter, lSQL.toString());
        lQuery.addEntity(Perfil.class);
        lQuery.setLong("userid", prUserId);
        List<Perfil> lList = lQuery.list();
        return lList;
    }
    
}