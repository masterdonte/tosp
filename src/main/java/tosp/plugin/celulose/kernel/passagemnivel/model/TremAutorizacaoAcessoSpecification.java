package tosp.plugin.celulose.kernel.passagemnivel.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class TremAutorizacaoAcessoSpecification extends CoSpecification<TremAutorizacaoAcesso> {

	public TremAutorizacaoAcessoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, TremAutorizacaoAcesso.class, prTransactionName);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<TremAutorizacaoAcesso> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		if (!prCoQueryObjectDynamic.containsKey(aFilter)) {
			return new ArrayList<>();
		}
		Locale lLocale = getCoSessionLocale();
		
		Long lTremMovimentoId = prCoQueryObjectDynamic.getAsLong(aFilter, "tremMovimentoId");
		Date lSolicitacaoDataIni = prCoQueryObjectDynamic.getAsDateTime(aFilter, "solicitacaoDataIni", lLocale);
		Date lSolicitacaoDataFim = prCoQueryObjectDynamic.getAsDateTime(aFilter, "solicitacaoDataFim", lLocale);
		Integer lEstado = prCoQueryObjectDynamic.getAsInteger(aFilter, "estado");
		Long lCarrierId = prCoQueryObjectDynamic.getAsLong(aFilter, "carrierId");
		Long lUsuarioId = prCoQueryObjectDynamic.getAsLong(aFilter, "usuarioId");
		

		StringBuilder lStrQuery = new StringBuilder("SELECT ta.* FROM EMAP.TREMAUTORIZACAOACESSO ta ");
		lStrQuery.append("INNER JOIN NUCLEUS.TREMMOVIMENTO TM ON TA.TREMMOVIMENTOID = TM.ID ");
		lStrQuery.append("INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO TT ON TM.ID = TT.ID ");

		StringBuilder lCondition = new StringBuilder("WHERE 1=1 ");

		if (lTremMovimentoId != null) {
			lCondition.append("AND TA.TREMMOVIMENTOID = :TREMMOVIMENTOID ");
		}

		if (lSolicitacaoDataIni != null) {
			lCondition.append("AND TA.SOLICITACAO >= :SOLICITACAODATAINI ");
		}

		if (lSolicitacaoDataFim != null) {
			lCondition.append("AND TA.SOLICITACAO <= :SOLICITACAODATAFIM ");
		}

		if (lCarrierId != null) {
            lCondition.append("AND TT.CARRIERID = :CARRIERID ");
        }
		
		if (lEstado != null) {
            lCondition.append("AND TA.ESTADO = :ESTADO ");
        }
		
		if (lUsuarioId != null) {
            lCondition.append("AND TA.COUSERIDCRE = :USUARIOID ");
        }
		
		lCondition.append("ORDER BY TA.SOLICITACAO DESC");
		
		SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lStrQuery+lCondition.toString());
        
        if (lTremMovimentoId != null) {
            lQuery.setLong("TREMMOVIMENTOID", lTremMovimentoId);
        }
        
        if (lSolicitacaoDataIni != null) {
            lQuery.setDate("SOLICITACAODATAINI", lSolicitacaoDataIni);
        }
        
        if (lSolicitacaoDataFim != null) {
            lQuery.setDate("SOLICITACAODATAFIM", lSolicitacaoDataFim);
        }
        
        if (lCarrierId != null) {
            lQuery.setLong("CARRIERID", lCarrierId);
        }
        
        if (lEstado != null) {
            lQuery.setParameter("ESTADO", lEstado);
        }
        
        if (lUsuarioId != null) {
        	lQuery.setParameter("USUARIOID", lUsuarioId);
        }
        
        lQuery.addEntity(TremAutorizacaoAcesso.class);
        
		return lQuery.list();
	}
	
	@SuppressWarnings("unchecked")
	public List<TremAutorizacaoAcesso> findRegistrosParaCancelamento(){
		SQLQuery lQuery = aSession.createSQLQuery("SELECT * FROM EMAP.TREMAUTORIZACAOACESSO WHERE PREVISAO < SYSDATE - 2/24 AND ESTADO IN (0,1)");
		lQuery.addEntity(TremAutorizacaoAcesso.class);
		
		return lQuery.list();
	}
	
}
