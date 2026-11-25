package tosp.plugin.celulose.kernel.passagemnivel.model;

import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class TremPassagemNivelSpecification extends CoSpecification<TremPassagemNivel> {

	public TremPassagemNivelSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, TremPassagemNivel.class, prTransactionName);
	}

	@Override
	public List<TremPassagemNivel> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		String lTremAutorizacaoAcessoId = prCoQueryObjectDynamic.getAsString(aFilter, "tremAutorizacaoAcessoId");

		StringBuilder lSql = new StringBuilder("SELECT T.* FROM EMAP.TREMPASSAGEMNIVEL T WHERE 1=1");

		if (lTremAutorizacaoAcessoId != null && !lTremAutorizacaoAcessoId.isEmpty()) {
			lSql.append(" AND T.tremAutorizacaoAcessoId = :TREMAUTORIZACAOACESSOID");
		}

		lSql.append(" ORDER BY T.ID DESC");

		SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

		if (lTremAutorizacaoAcessoId != null && !lTremAutorizacaoAcessoId.isEmpty()) {
			lQuery.setParameter("TREMAUTORIZACAOACESSOID", lTremAutorizacaoAcessoId);
		}

		lQuery.addEntity(TremPassagemNivel.class);

		return lQuery.list();
	}
}
