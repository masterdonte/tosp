package tosp.plugin.comun.generic.vistoriaemap.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoria;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap.KDEstado;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio;
import tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivo;

@SuppressWarnings("unchecked")
public class VistoriaEmapSpecification extends CoSpecification<VistoriaEmap> {

    public VistoriaEmapSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, VistoriaEmap.class, prTransactionName);
    }
 
	@Override
    public List<VistoriaEmap> findByFilter(CoQueryObjectDynamic prCQOD) {    	
        Long lVeiculoId = prCQOD.getAsLong(aFilter, "transporteId");
        Integer lEstado = prCQOD.getAsInteger(aFilter, "estado");
        
        Date lValidadeIni = prCQOD.getAsDateTime(aFilter, "validadeIni", getCoSessionLocale());
        Date lValidadeFim = prCQOD.getAsDateTime(aFilter, "validadeFim", getCoSessionLocale());
        Date lCriadoIni = prCQOD.getAsDateTime(aFilter, "criadoIni", getCoSessionLocale());
        Date lCriadoFim = prCQOD.getAsDateTime(aFilter, "criadoFim", getCoSessionLocale());
        
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.VISTORIA WHERE 1=1 ");
        
        if (lVeiculoId != null)
            lSql.append("AND TRANSPORTEID = :VEICULOID ");
        if (lEstado != null)
            lSql.append("AND ESTADO = :ESTADO ");
        if (lCriadoIni != null)
        	lSql.append("AND CREATED >= :CRIADOINI ");
        if (lCriadoFim != null)
        	lSql.append("AND CREATED <= :CRIADOFIM ");
        if (lValidadeIni != null)
        	lSql.append("AND VALIDADE >= :VALIDADEINI ");
        if (lValidadeFim != null)
        	lSql.append("AND VALIDADE <= :VALIDADEFIM ");
        
        lSql.append("ORDER BY ID DESC");
        
        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());
        
        if (lVeiculoId != null)   
            lQuery.setParameter("VEICULOID", lVeiculoId);
        if (lEstado != null)
        	lQuery.setParameter("ESTADO", lEstado);
        if (lCriadoIni != null)
        	lQuery.setParameter("CRIADOINI", lCriadoIni);
        if (lCriadoFim != null)
        	lQuery.setParameter("CRIADOFIM", lCriadoFim);
        if (lValidadeIni != null)
        	lQuery.setParameter("VALIDADEINI", lValidadeIni);
        if (lValidadeFim != null)
        	lQuery.setParameter("VALIDADEFIM", lValidadeFim);
      
   
        lQuery.addEntity(VistoriaEmap.class);
        return lQuery.list();
    }
	
	public List<ItemChecklistVistoria> findItensAtivosByChecklist(Long prChecklistId) {
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.ITEMCHECKLISTVISTORIA WHERE CHECKLISTVISTORIAID = :PCHEKCLIST AND ESTADO = 1 ORDER BY ORDEM DESC");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PCHEKCLIST", prChecklistId);
        lQuery.addEntity(ItemChecklistVistoria.class);
        return lQuery.list();
    }

	public boolean existeVistoriaEmAnalise(Long prVeiculoId, Long prChecklistId) {		
		StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.VISTORIA WHERE ESTADO = :ESTADO AND CHECKLISTVISTORIAID = :CHECKLISTID AND TRANSPORTEID = :VEICULOID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("ESTADO", KDEstado.kdEmAnalise.ordinal());
        lQuery.setParameter("VEICULOID", prVeiculoId);
        lQuery.setParameter("CHECKLISTID", prChecklistId);
        lQuery.addEntity(VistoriaEmap.class);
        List<VistoriaEmap> list = lQuery.list();
        return !list.isEmpty();
	}
	
	public List<BigDecimal> findByVeiculosParaBloqueio(Long prBloqueioMotivoId) {
		String lSql = "SELECT T.ID " +
			          "FROM NUCLEUS.TRANSPORTE T " +
			          "LEFT JOIN EMAP.VISTORIA V ON V.ID = ( " +
			          "    SELECT MAX(V2.ID) " +
			          "    FROM EMAP.VISTORIA V2 " +
			          "    INNER JOIN EMAP.CHECKLISTVISTORIA C ON C.ID = V2.CHECKLISTVISTORIAID " +
			          "    WHERE V2.TRANSPORTEID = T.ID AND C.BLOQUEIOMOTIVOID = :BLOQUEIOMOTIVOID " +
			          ") " +
			          "WHERE T.MODAL = 0 " +
			          "  AND (V.ID IS NULL OR V.ESTADO <> 1 OR V.VALIDADE < SYSDATE) " +
			          "  AND NOT EXISTS ( " +
			          "      SELECT 1 FROM NUCLEUS.BLOQUEIO B " +
			          "      WHERE B.ENTIDADEID = T.ID AND B.ENTIDADE = 7 " +
			          "        AND B.BLOQUEIOMOTIVOID = :BLOQUEIOMOTIVOID " +
			          "        AND B.BLOQUEIO IS NOT NULL AND B.DESBLOQUEIO IS NULL " +
			          ")";

	    SQLQuery lQuery = aSession.createSQLQuery(lSql);
	    lQuery.setParameter("BLOQUEIOMOTIVOID", prBloqueioMotivoId);
	    return lQuery.list();
	}
   
	public List<BigDecimal> findByVeiculosParaDesbloqueio(Long prBloqueioMotivoId) {
        // veiculos com vistoria validada com bloqueio
        String lSql = "SELECT T.ID FROM NUCLEUS.TRANSPORTE T " +
                      "INNER JOIN EMAP.VISTORIA V ON V.ID = (" + 
					  "    SELECT MAX(V2.ID) FROM EMAP.VISTORIA V2 " +
					  "    INNER JOIN EMAP.CHECKLISTVISTORIA C ON C.ID = V2.CHECKLISTVISTORIAID " +
					  "    WHERE V2.TRANSPORTEID = T.ID AND C.BLOQUEIOMOTIVOID = :BLOQUEIOMOTIVOID " +
					  ") " +
					  "WHERE V.VALIDADE > SYSDATE AND V.ESTADO = 1 AND EXISTS ( " +
					  "  SELECT 1 FROM NUCLEUS.BLOQUEIO B WHERE B.ENTIDADEID = T.ID AND B.ENTIDADE = 7 " +
					  "  AND B.BLOQUEIOMOTIVOID = :BLOQUEIOMOTIVOID AND B.BLOQUEIO IS NOT NULL AND B.DESBLOQUEIO IS NULL" +
					  ")";        

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("BLOQUEIOMOTIVOID", prBloqueioMotivoId);
        return lQuery.list();
    }

    public Bloqueio findBloqueioAtivoTransporte(Long prTransporteId, Long prBloqueioMotivoId) {
        
        StringBuilder lSql = new StringBuilder(" SELECT B.* "); // Pega todos os veiculos com vistoria validada com bloqueio
        lSql.append(" FROM NUCLEUS.BLOQUEIO B ");
        lSql.append(" WHERE B.BLOQUEIOMOTIVOID = :bloqueioMotivoId ");
        lSql.append(" AND B.DESBLOQUEIO is null ");
        lSql.append(" AND B.ENTIDADEID = :transporteId ");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("transporteId", prTransporteId);
        lQuery.setParameter("bloqueioMotivoId", prBloqueioMotivoId);
        lQuery.addEntity(Bloqueio.class);

        List<Bloqueio> lList = lQuery.list();
        Bloqueio lBloqueio = null;
        if (!lList.isEmpty()) {
            lBloqueio = lList.get(0);
        }
        return lBloqueio;
    }

    public BloqueioMotivo findBloqueioMotivo() {
        // retorna o motivo bloqueio com a constante BLO_VISTORIA_VENCIDA
        StringBuilder lSql = new StringBuilder("select BM.* from NUCLEUS.BLOQUEIOMOTIVO BM where constante = 'BLO_VISTORIA_VENCIDA'");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.addEntity(BloqueioMotivo.class);
        List<BloqueioMotivo> lList = lQuery.list();
        BloqueioMotivo lBloqueioMotivo = null;
        if (!lList.isEmpty()) {
            lBloqueioMotivo = lList.get(0);
        }
        return lBloqueioMotivo;
    }
}
