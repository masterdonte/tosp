package tosp.plugin.hardware.kernel.flowmeter.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.type.StandardBasicTypes;

import tosp.common.aam.generic.dispositivo.model.DispositivoFisico;
import tosp.common.aam.generic.dispositivo.model.DispositivoFisicoSpecification;
import tosp.common.aam.generic.dispositivotipo.model.DispositivoTipo;
import tosp.common.aam.generic.dispositivotipo.model.DispositivoTipoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoSpecification;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.kernel.movimentacao.model.Movimentacao;

@SuppressWarnings("unchecked")
public class FlowMeterSpecification extends CoSpecification<FlowMeter> {

	private FluxoSpecification aFluxoSpecification = null;
	private DispositivoFisicoSpecification aDFSpecification = null;
	private DispositivoTipoSpecification aDFTipoSpecification = null;


	public FlowMeterSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, FlowMeter.class, prTransactionName);
		aFluxoSpecification = new FluxoSpecification(prCoContextExecution, prTransactionName );
		aDFSpecification = new DispositivoFisicoSpecification(prCoContextExecution, prTransactionName );
		aDFTipoSpecification = new DispositivoTipoSpecification(prCoContextExecution, prTransactionName );
	}

	@Override
	public List<FlowMeter> findByFilter(CoQueryObjectDynamic prCoQuery) {
		Long lViagemId = prCoQuery.getAsLong(aFilter, "viagemId");
		Long lMercadoriaId = prCoQuery.getAsLong(aFilter, "mercadoriaId");
		Long lGrupoMercadoriaId = prCoQuery.getAsLong(aFilter, "grupoMercadoriaId");
		Date lCreated = prCoQuery.getAsDateTime(aFilter, "created", getCoSessionLocale());

		StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.FLOWMETER FM WHERE 1 = 1");

		if (lViagemId != null) {
			lSql.append(" AND FM.NAVIOMOVIMENTOID = :VIAGEMID");
		}
		if (lCreated != null) {
			lSql.append(" AND TRUNC(FM.CREATED) = :CREATED");
		}
		if (lGrupoMercadoriaId != null) {
			lSql.append(" AND FM.GRUPOMERCADORIAID = :GRUPOMERCADORIAID");
		}
		if (lMercadoriaId != null) {
			lSql.append(" AND FM.MERCADORIAID = :MERCADORIAID");
		}
		lSql.append(" AND FM.UPDATED IS NULL ORDER BY FM.ID DESC");

		SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

		if (lViagemId != null) {
			lQuery.setParameter("VIAGEMID", lViagemId);
		}
		if (lCreated != null) {
			lQuery.setParameter("CREATED", lCreated);
		}
		if (lGrupoMercadoriaId != null) {
			lQuery.setParameter("GRUPOMERCADORIAID", lGrupoMercadoriaId);
		}
		if (lMercadoriaId != null) {
			lQuery.setParameter("MERCADORIAID", lMercadoriaId);
		}
		lQuery.addEntity(FlowMeter.class);
		return lQuery.list();
	}

	public List<DispositivoFisico> findDispositivosByFluxo(CoQueryObjectDynamic aCQOD) {
		List<DispositivoFisico> lResult = new ArrayList<>();

		Long lFluxoId = aCQOD.getAsLong(aFilter, "fluxoId");		
		Fluxo lFluxo = aFluxoSpecification.findById(lFluxoId);

		if (lFluxo.getDispositivoIdEnt() != null) {
			lResult.add(aDFSpecification.findById(lFluxo.getDispositivoIdEnt()));
		}

		if (lFluxo.getDispositivoIdSai() != null ) {
			if(lFluxo.getDispositivoIdEnt() == null || !lFluxo.getDispositivoIdSai().equals(lFluxo.getDispositivoIdEnt()))
				lResult.add(aDFSpecification.findById(lFluxo.getDispositivoIdSai()));
		}

		if(lResult.isEmpty()){			
			List<DispositivoTipo> lTipos = aDFTipoSpecification.findByField("tratador", "HBF");
			Long tipo = lTipos.isEmpty()? 0L:lTipos.get(0).getId();
			List<DispositivoFisico> lDevices = aDFSpecification.findByField("dispositivoTipoId", tipo);
			lResult.addAll(lDevices);
		}

		return lResult;

	}

	public int exclusaoDadosFlowMeter(Long prFlowMeterId) {
		Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.EXCLUIR_DADOS_FLOWMETER(:ID)").setParameter("ID", prFlowMeterId);
		return lQuery.executeUpdate();
	}

	public FluxoMercadoria getFluxoMercadoriaCorrelato(FlowMeter prFlowMeter, Integer prEntradaSaida, Long prFluxoId) {	
		StringBuilder lSql = new StringBuilder("SELECT F.* FROM NUCLEUS.FLUXOMERCADORIA F WHERE F.TRANSPORTEMOVIMENTOID = :NAVIOMOVIMENTOID AND F.QTD = :QTD ");
		lSql.append("AND F.MERCADORIAID = :MERCADORIAID AND F.COUSERIDCRE = :USERID AND F.DISPOSITIVOFISICOID = :DISPOSITIVO AND F.FLUXOID = :FLUXOID AND TIPOES = :TIPOES ");		
		lSql.append("AND F.CREATED > :DATAPESAGEM ORDER BY ID ASC FETCH FIRST 1 ROW ONLY");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
		lQuery.setParameter("NAVIOMOVIMENTOID", prFlowMeter.getViagemId(), StandardBasicTypes.LONG);
		lQuery.setParameter("QTD", prFlowMeter.getPeso().intValue(), StandardBasicTypes.INTEGER);
		lQuery.setParameter("MERCADORIAID", prFlowMeter.getMercadoriaId(), StandardBasicTypes.LONG);
		lQuery.setParameter("USERID", prFlowMeter.getUserId(), StandardBasicTypes.LONG);
		lQuery.setParameter("DISPOSITIVO", prFlowMeter.getDispositivoFisicoId(), StandardBasicTypes.LONG);
		lQuery.setParameter("FLUXOID", prFluxoId, StandardBasicTypes.LONG);
		lQuery.setParameter("TIPOES", prEntradaSaida, StandardBasicTypes.INTEGER);
		lQuery.setParameter("DATAPESAGEM", prFlowMeter.getOcorrencia(), StandardBasicTypes.DATE);
		lQuery.addEntity(FluxoMercadoria.class);
		FluxoMercadoria lResult = (FluxoMercadoria) lQuery.uniqueResult();
		return lResult == null ? new FluxoMercadoria() : lResult ;
	}

	public Movimentacao getMovimentacaoCorrelata(FlowMeter prFlowMeter, String prEndereco, Long prFluxoId) {
		
		StringBuilder lSql = new StringBuilder("SELECT M.* FROM NUCLEUS.MOVIMENTACAO M WHERE M.QTD = :QTD AND M.ENDERECO = :ENDERECO AND M.MERCADORIAID = :MERCADORIAID ");
		lSql.append("AND M.COUSERIDCRE = :USERID AND M.DISPOSITIVOFISICOID = :DISPOSITIVO AND M.FLUXOID = :FLUXOID ");		
		
		if(prEndereco.equals("1IN"))		
			lSql.append("AND M.CREATED < :DATAPESAGEM ORDER BY ID DESC FETCH FIRST 1 ROW ONLY");
		else
			lSql.append("AND M.CREATED > :DATAPESAGEM ORDER BY ID ASC FETCH FIRST 1 ROW ONLY");
		
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());        
		lQuery.setParameter("QTD", prFlowMeter.getPeso().intValue(), StandardBasicTypes.INTEGER);
		lQuery.setParameter("ENDERECO", prEndereco, StandardBasicTypes.STRING);        
		lQuery.setParameter("MERCADORIAID", prFlowMeter.getMercadoriaId(), StandardBasicTypes.LONG); 
		lQuery.setParameter("USERID", prFlowMeter.getUserId(), StandardBasicTypes.LONG);
		lQuery.setParameter("DISPOSITIVO", prFlowMeter.getDispositivoFisicoId(), StandardBasicTypes.LONG);
		lQuery.setParameter("FLUXOID", prFluxoId, StandardBasicTypes.LONG);
		lQuery.setParameter("DATAPESAGEM", prFlowMeter.getOcorrencia(), StandardBasicTypes.DATE);
		lQuery.addEntity(Movimentacao.class);
		Movimentacao lResult = (Movimentacao) lQuery.uniqueResult();
		return lResult == null ? new Movimentacao() : lResult ;
	}
	
	public BigDecimal getTotalMovimentadoMecanoviario(CoQueryObjectDynamic prCoQuery) {
		Long lViagemId = prCoQuery.getAsLong(aFilter, "viagemId");		
		StringBuilder lSql = new StringBuilder("SELECT SUM(FM.QTD) FROM NUCLEUS.FLUXOMERCADORIA FM WHERE FM.TRANSPORTEMOVIMENTOID = :NAVIOMOVIMENTOID AND FM.MODAL = :MODAL");		
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());        
		lQuery.setParameter("NAVIOMOVIMENTOID", lViagemId, StandardBasicTypes.LONG);
		lQuery.setParameter("MODAL", KDModal.kdMecanoviario.ordinal());        		
		BigDecimal lResult = (BigDecimal) lQuery.uniqueResult();        
        if(lResult == null)
        	lResult = BigDecimal.ZERO;        
        return lResult;		
	}
	
	public int deleteFluxoDocumental(List<BigDecimal> prFmeIds) {
		SQLQuery lQuery = aSession.createSQLQuery("DELETE FROM NUCLEUS.FLUXODOCUMENTAL WHERE FLUXOID IN (:FLUXOIDS)");
	    lQuery.setParameterList("FLUXOIDS", prFmeIds);
	    return lQuery.executeUpdate();
	}
}