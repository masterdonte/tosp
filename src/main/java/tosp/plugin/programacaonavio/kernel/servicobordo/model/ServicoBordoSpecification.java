package tosp.plugin.programacaonavio.kernel.servicobordo.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.ResultTransformer;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo.KDEstadoServicoBordo;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;

public class ServicoBordoSpecification extends CoSpecification<ServicoBordo> {

	public ServicoBordoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, ServicoBordo.class, prTransactionName);
	}

	@Override
	@SuppressWarnings("unchecked")
	public List<ServicoBordo> findByFilter(CoQueryObjectDynamic prCoQuery) {
		Integer lNavioId                    = prCoQuery.getAsInteger(aFilter, "navioId");
		Integer lPedidoAtracacaoId          = prCoQuery.getAsInteger(aFilter, "pedidoAtracacaoId");
		Integer lEstado                     = prCoQuery.getAsInteger(aFilter, "estado");
		Date LDataInicio                    = prCoQuery.getAsDateTime(aFilter, "dataEntrada", getCoSessionLocale());
		Date LDataFim                       = prCoQuery.getAsDateTime(aFilter, "dataSaida", getCoSessionLocale());
		Integer lClinteId          			= prCoQuery.getAsInteger(aFilter, "clienteId");
		Integer lEmpresaExecutanteLogadoId  = prCoQuery.getAsInteger(aFilter, "empresaExecutanteLogadoId");

		StringBuilder lSql = new StringBuilder("select * from emap.servicobordo e left join emap.pedidoatracacao p on p.id = e.pedidoatracacaoid where 1 = 1 ");
		
		if (lNavioId != null)
			lSql.append("AND (e.navioid = :navioid or p.navioid = :navioid) ");
		if (lPedidoAtracacaoId != null)
			lSql.append("AND e.pedidoAtracacaoId = :pedidoAtracacaoId ");
		if (lEstado != null)
			lSql.append("AND e.estado = :estado ");
		if (LDataInicio != null)
			lSql.append("AND e.data >= :dataInicio ");
		if (LDataFim != null)
			lSql.append("AND e.data <= :dataFim ");
		
		if (lClinteId != null) {
			lSql.append("AND e.clienteId = :clienteId ");
		} else if(lEmpresaExecutanteLogadoId != null){
			lSql.append("AND e.empresaExecutanteId = :empresaExecutanteId ");
		}
		
		lSql.append("ORDER BY e.id desc");
		
		SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());

		if (lNavioId != null)
			lQuery.setParameter("navioid", lNavioId);
		if (lPedidoAtracacaoId != null)
			lQuery.setParameter("pedidoAtracacaoId", lPedidoAtracacaoId);
		if (lEstado != null)
			lQuery.setParameter("estado", lEstado);
		if (LDataInicio != null)
			lQuery.setParameter("dataInicio", LDataInicio);
		if (LDataFim != null)
			lQuery.setParameter("dataFim", LDataFim);
		if (lClinteId != null) {
			lQuery.setParameter("clienteId", lClinteId);
		} else if (lEmpresaExecutanteLogadoId != null) {
			lQuery.setParameter("empresaExecutanteId", lEmpresaExecutanteLogadoId);
		}			

		lQuery.addEntity(ServicoBordo.class);
		return lQuery.list();
	}
	
	public void updateEstado(Long id, KDEstadoServicoBordo estado) {
        StringBuilder lSql = new StringBuilder("UPDATE EMAP.SERVICOBORDO SET ESTADO = :ESTADO WHERE ID = :ID");

        SQLQuery lSqlQuery = aSession.createSQLQuery(lSql.toString());
        
        lSqlQuery.setParameter("ID", id);
        lSqlQuery.setParameter("ESTADO", estado.ordinal());
        lSqlQuery.executeUpdate();
	}
	
	public List<?> findMotoristasParaServicoBordo(CoQueryObjectDynamic prCQOD) {
		String lFilter = OrganizacaoOperacional.class.getSimpleName();
		String lNome = prCQOD.getAsString(lFilter, "nome");

		StringBuilder lSql = new StringBuilder("SELECT DISTINCT OO.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL OO");        
		lSql.append(" WHERE BITAND(OO.PERFIL, 25632 ) > 0");

		if (StringUtils.isNotBlank(lNome))
			lSql.append(" AND UPPER(OO.NOME) LIKE UPPER(:CONDUTOR)");

		SQLQuery lQuery = createSQLQuery(prCQOD, lFilter, lSql.toString());

		if (StringUtils.isNotBlank(lNome))
			lQuery.setParameter("CONDUTOR", "%" + lNome + "%");

		lQuery.addEntity(OrganizacaoOperacional.class);

		return lQuery.list();
	}
	
	@SuppressWarnings({"rawtypes", "unchecked"})
	public List<AtividadeBordo> findAtividadeBordo(Long prAtividadeId) {
		StringBuilder lSql = new StringBuilder("SELECT A.* FROM EMAP.ATIVIDADEBORDO A WHERE 1 = 1 ");

		if (prAtividadeId != null)
			lSql.append("AND A.ID = :ATIVIDADEID");

		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

		if (prAtividadeId != null)
			lQuery.setParameter("ATIVIDADEID", prAtividadeId);

		lQuery.setResultTransformer(new ResultTransformer() {

			@Override
			public Object transformTuple(Object[] tuple, String[] aliases) {
				int index = 0;
				AtividadeBordo objeto = new AtividadeBordo();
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
