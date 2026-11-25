package tosp.plugin.hardware.kernel.fluxocargageral.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;

@SuppressWarnings("unchecked")
public class FluxoCargaGeralSpecification extends CoSpecification<FluxoCargaGeral> {

	public FluxoCargaGeralSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, FluxoCargaGeral.class, prTransactionName);
	}
	
	@Override
	public List<FluxoCargaGeral> findByFilter(CoQueryObjectDynamic prCoQuery) {
		Long lTransporteMovimento = prCoQuery.getAsLong(aFilter, "transporteMovimentoId");
		Integer lEstado = prCoQuery.getAsInteger(aFilter, "estado");
		
		StringBuilder lSql = new StringBuilder("SELECT FCG.* FROM EMAP.FLUXOCARGAGERAL FCG INNER JOIN NUCLEUS.COMPOSICAO C ON C.ID = FCG.COMPOSICAOID WHERE C.MODAL = :MODAL");

		if (lTransporteMovimento != null) {
			lSql.append(" AND FCG.TRANSPORTEMOVIMENTOID = :TRANSPORTEMOVIMENTOID");
		}
		
		if (lEstado != null) {
			lSql.append(" AND C.ESTADO = :ESTADO");
		}
		
		SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());
		lQuery.setParameter("MODAL", KDModal.kdPortuario.ordinal());
		
		if (lTransporteMovimento != null) {
			lQuery.setParameter("TRANSPORTEMOVIMENTOID", lTransporteMovimento);
		}
		
		if (lEstado != null) {
			lQuery.setParameter("ESTADO", lEstado);
		}
		
		lQuery.addEntity(FluxoCargaGeral.class);
		return lQuery.list();
	}	
}