package tosp.plugin.hardware.kernel.fluxos.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class FluxoPainelSpecification extends CoSpecification<FluxoPainel> {

	public FluxoPainelSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, FluxoPainel.class, prTransactionName);
	}

	@Override
	public List<FluxoPainel> findByFilter(CoQueryObjectDynamic prCoQuery) {
		Long lDispositivoId = prCoQuery.getAsLong(FluxoPainelDTO.class.getSimpleName(), "dispositivoId");

		StringBuilder lSql = new StringBuilder("SELECT FP.* FROM EMAP.FLUXOPAINEL FP WHERE 1 = 1 ");

		if (lDispositivoId != null)
			lSql.append("AND FP.DISPOSITIVOID = :DISPOSITIVOID ");

		lSql.append("ORDER BY FP.ID DESC");

		SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

		lQuery.setMaxResults(30);

		if (lDispositivoId != null)
			lQuery.setParameter("DISPOSITIVOID", lDispositivoId);

		lQuery.addEntity(FluxoPainel.class);
		return lQuery.list();
	}

}