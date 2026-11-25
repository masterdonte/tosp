package tosp.plugin.celulose.kernel.vinculonotanavio.model;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.cohesivemechanism.constant.ConstantNUCLEUS;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;

@SuppressWarnings("unchecked")
public class VinculoNotaNavioSpecification extends CoSpecification<VinculoNotaNavio> {

	public VinculoNotaNavioSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, VinculoNotaNavio.class, prTransactionName);
	}
	    
	@Override
    public List<VinculoNotaNavio> findByFilter(CoQueryObjectDynamic prCQOD) {
		
        Long lTremMovimentoId = prCQOD.getAsLong(aFilter, "transporteMovimentoId");
        Long lNavioMovimentoId = prCQOD.getAsLong(aFilter, "navioMovimentoId");
        String lNroNota = prCQOD.getAsString(aFilter, "nroNota");
        StringBuilder lSql = new StringBuilder("SELECT VI.* FROM EMAP.VINCULONOTANAVIO VI WHERE 1=1 ");
        
        if (lTremMovimentoId != null) {
        	lSql.append("AND VI.TRANSPORTEMOVIMENTOID = :TREMMOVIMENTOID ");            
        }
        
        if (lNavioMovimentoId != null) {
        	lSql.append("AND VI.NAVIOMOVIMENTOID = :NAVIOMOVIMENTOID ");
        }
        
        if (StringUtils.isNotBlank(lNroNota)) { 
        	lSql.append("AND VI.NRONOTAFISCAL = :NRONOTA ");   
        }
        
        lSql.append(" ORDER BY VI.ID DESC");
        
        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());
        
        if (lTremMovimentoId != null) {
        	lQuery.setParameter("TREMMOVIMENTOID", lTremMovimentoId);
        }
        
        if (lNavioMovimentoId != null) {
        	lQuery.setParameter("NAVIOMOVIMENTOID", lNavioMovimentoId);          
        }
        
        if (StringUtils.isNotBlank(lNroNota)) { 
        	lQuery.setParameter("NRONOTA", lNroNota);  
        }

        lQuery.addEntity(VinculoNotaNavio.class);
       
        return lQuery.list();       
    }
	
	public List<NotaFiscal> findNotaComEntrada(String prNroNota) {
        if (StringUtils.isBlank(prNroNota)) return new ArrayList<NotaFiscal>();
        StringBuilder lQueryString = new StringBuilder(" SELECT * FROM " + ConstantNUCLEUS.SCHEMA + ".GrupoMercadoria gm ");
        lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".NotaFiscal nf ON gm.id = nf.id ");
        lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".CARGA car on car.grupomercadoriaid = gm.id ");
        lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".MERCADORIA mer on car.id = mer.id ");              
        StringBuilder lCondition = new StringBuilder(" WHERE upper(gm.nroGrupo) = upper(:nronota) and mer.estado = :estado");        
        SQLQuery lQuery = aSession.createSQLQuery(lQueryString.toString() + lCondition.toString());
        lQuery.addEntity(NotaFiscal.class);      
        lQuery.setParameter("nronota", prNroNota);
        lQuery.setParameter("estado", Mercadoria.KDEstado.kdEntrado.ordinal());	
        return lQuery.list();	
    }
	
	public boolean isNotaComEntrada(String prNroNota) {
        if (StringUtils.isBlank(prNroNota)) return false;
        StringBuilder lQueryString = new StringBuilder(" SELECT * FROM " + ConstantNUCLEUS.SCHEMA + ".GrupoMercadoria gm ");
        lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".NotaFiscal nf ON gm.id = nf.id ");
        lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".CARGA car on car.grupomercadoriaid = gm.id ");
        lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".MERCADORIA mer on car.id = mer.id ");              
        StringBuilder lCondition = new StringBuilder(" WHERE upper(gm.nroGrupo) = upper(:nronota) and mer.estado = :estado");        
        SQLQuery lQuery = aSession.createSQLQuery(lQueryString.toString() + lCondition.toString());
        lQuery.addEntity(NotaFiscal.class);      
        lQuery.setParameter("nronota", prNroNota);
        lQuery.setParameter("estado", Mercadoria.KDEstado.kdEntrado.ordinal());
		List<NotaFiscal> lResult = lQuery.list();		
        return !lResult.isEmpty();
    }
	
}
