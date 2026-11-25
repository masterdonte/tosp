package tosp.plugin.hardware.kernel.fluxocargageral.model;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;

@SuppressWarnings("unchecked")
public class NotaFluxoCargaGeralSpecification extends CoSpecification<NotaFluxoCargaGeral> {

	public NotaFluxoCargaGeralSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, NotaFluxoCargaGeral.class, prTransactionName);
	}
	
	@Override
	public List<NotaFluxoCargaGeral> findByFilter(CoQueryObjectDynamic prCoQuery) {
		Long lFluxoCGId = prCoQuery.getAsLong(aFilter, "fluxoCargaGeralId");
		Integer lTurno  = prCoQuery.getAsInteger(aFilter, "turno");
		Date lOccurr    = prCoQuery.getAsDate(aFilter, "ocorrencia",  getCoSessionLocale());
		String lNroNota = prCoQuery.getAsString(aFilter, "nroNota");
		
		StringBuilder lQueryString = new StringBuilder("SELECT NFC.* FROM EMAP.NOTAFLUXOCARGAGERAL NFC ");
		        
        StringBuilder lCondition = new StringBuilder("WHERE 1 = 1 ");   
       

		if (lFluxoCGId != null) {
			lCondition.append("AND NFC.FLUXOCARGAGERALID = :FLUXOCARGAGERALID ");
		}
		
		if (lTurno != null) {
			lCondition.append("AND NFC.TURNO = :TURNO ");
		}
		
		if (lOccurr != null) {
			lCondition.append("AND NFC.OCORRENCIA = :OCORRENCIA ");
		}
		
		if (StringUtils.isNotBlank(lNroNota)) {
			lQueryString.append("INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.ID = NFC.NOTAFISCALID ");
			lCondition.append("AND GM.NROGRUPO LIKE :NRONOTA ");
		}
        		
		SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lQueryString.toString() + lCondition.toString());
		
		if (lFluxoCGId != null) {
			lQuery.setParameter("FLUXOCARGAGERALID", lFluxoCGId);
		}
		
		if (lTurno != null) {
			lQuery.setParameter("TURNO", lTurno);
		}
		
		if (lOccurr != null) {
			lQuery.setParameter("OCORRENCIA", lOccurr);
		}
		
		if (StringUtils.isNotBlank(lNroNota)) {
			lQuery.setParameter("NRONOTA", lNroNota + "%");
		}
		
		lQuery.addEntity(NotaFluxoCargaGeral.class);
		return lQuery.list();
	}

	public List<NotaFiscal> findNotasNaoProcessadas(CoQueryObjectDynamic prCQD) {
		String lFilter = NotaFiscal.class.getSimpleName();
		
		Long lTransporteMovimentoId = prCQD.getAsLong(lFilter, "transporteMovimentoId");
		Long lFluxoCargaGeralId = prCQD.getAsLong(lFilter, "fluxoCargaGeralId");
		
		StringBuilder lQueryString = new StringBuilder("SELECT * FROM NUCLEUS.GRUPOMERCADORIA GM INNER JOIN NUCLEUS.NOTAFISCAL NF ON GM.ID = NF.ID ");        
        StringBuilder lCondition = new StringBuilder("WHERE 1 = 1 ");   
        
        if (lTransporteMovimentoId != null) {
            lCondition.append("AND GM.TRANSPORTEMOVIMENTOID = :TRANSPORTEMOVIMENTOID ");
        }
        
        if (lFluxoCargaGeralId != null) {
            lCondition.append("AND NOT EXISTS(SELECT 1 FROM EMAP.NOTAFLUXOCARGAGERAL NFG WHERE NFG.FLUXOCARGAGERALID = :FLUXOCARGAGERALID AND NFG.NOTAFISCALID = GM.ID) ");
        }
        
        lCondition.append("ORDER BY NF.ID ASC");
        
        SQLQuery lQuery = createSQLQuery(prCQD, lFilter, lQueryString.toString() + lCondition.toString());
        
        if (lTransporteMovimentoId != null) {
            lQuery.setParameter("TRANSPORTEMOVIMENTOID", lTransporteMovimentoId);
        }
        
        if (lFluxoCargaGeralId != null) {
            lQuery.setParameter("FLUXOCARGAGERALID", lFluxoCargaGeralId);
        }
        
        lQuery.addEntity(NotaFiscal.class);                     
        return lQuery.list();			
	}	
}