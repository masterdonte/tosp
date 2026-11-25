package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.transform.ResultTransformer;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings({ "unchecked", "rawtypes" })
public class PlanoAtracacaoSpecification extends CoSpecification<PlanoAtracacao> {

	public PlanoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, PlanoAtracacao.class, prTransactionName);
	}

	@Override
	public List<PlanoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {
		Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
		Integer lNroAtracacao = prCQOD.getAsInteger(aFilter, "nroAtracacao");
		//Date lCriadoFim = prCQOD.getAsDateTime(aFilter, "criadoFim", getCoSessionLocale());

		StringBuilder lSql = new StringBuilder("SELECT P.* FROM EMAP.PLANOATRACACAO P WHERE 1 = 1 ");

		if (lPedidoAtracacaoId != null)
			lSql.append("AND P.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");

		if (lNroAtracacao != null)
			lSql.append(" AND P.NROATRACACAO = :NROATRACACAO");

		lSql.append(" ORDER BY P.ID DESC");

		SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

		if (lPedidoAtracacaoId != null)
			lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);

		if (lNroAtracacao != null)
			lQuery.setParameter("NROATRACACAO", lNroAtracacao);

		lQuery.addEntity(PlanoAtracacao.class);
		return lQuery.list();
	}

    
    public List<ItemPlanoAtracacao> findItensDoPlano(Long prPlanoId) {
        StringBuilder lSql = new StringBuilder("SELECT I.* FROM EMAP.ITEMPLANOATRACACAO I");
        lSql.append(" WHERE I.PLANOATRACACAOID = :PLANOATRACACAOID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PLANOATRACACAOID", prPlanoId);
        lQuery.addEntity(ItemPlanoAtracacao.class);
        return lQuery.list();
    }

	public void deleteItensPlanoAtracacao(Long prPlanoAtracacaoId) {    	
		String lStrQuery = "DELETE FROM EMAP.ITEMPLANOATRACACAO WHERE PLANOATRACACAOID = :PLANOID";
		SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
		lQuery.setParameter("PLANOID", prPlanoAtracacaoId);
		lQuery.executeUpdate();
	}
	
	public List<ClassificacaoFila> findFilas(Long prFilaId) {
		StringBuilder lSql = new StringBuilder("SELECT C.* FROM EMAP.CLASSIFICACAOFILA C WHERE 1 = 1 ");

		if (prFilaId != null)
			lSql.append("AND C.ID = :FILAID");

		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

		if (prFilaId != null)
			lQuery.setParameter("FILAID", prFilaId);

		lQuery.setResultTransformer(new ResultTransformer() {

			@Override
			public Object transformTuple(Object[] tuple, String[] aliases) {
				int index = 0;
				ClassificacaoFila objeto = new ClassificacaoFila();
				objeto.setId((BigDecimal) tuple[index++]);
				objeto.setNome((String) tuple[index++]);
				return objeto;
			}

			@Override
			public List transformList(List collection) {
				return collection;
			}			

		});
		return lQuery.list();
	}
}
