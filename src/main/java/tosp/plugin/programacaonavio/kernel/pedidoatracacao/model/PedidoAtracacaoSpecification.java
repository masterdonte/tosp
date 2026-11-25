package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.ResultTransformer;
import org.hibernate.type.LongType;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDEstado;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;

@SuppressWarnings({ "rawtypes", "unchecked" })
public class PedidoAtracacaoSpecification extends CoSpecification<PedidoAtracacao> {

    public PedidoAtracacaoSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, PedidoAtracacao.class, prTransactionName);
    }

    @Override
    public List<PedidoAtracacao> findByFilter(CoQueryObjectDynamic prCQOD) {

    	Long lPedidoId = prCQOD.getAsLong(aFilter, "id");
        Long lArmadorId = prCQOD.getAsLong(aFilter, "armadorId");
        Long lNavioId = prCQOD.getAsLong(aFilter, "navioId");
        Long lAgenciaId = prCQOD.getAsLong(aFilter, "agenciaId");
        Long lOperadorId = prCQOD.getAsLong(aFilter, "operadorId");        
        Long lClienteId = prCQOD.getAsLong(aFilter, "clienteLogadoId");
        Long lPortoIdOri = prCQOD.getAsLong(aFilter, "portoIdOri");
        Long lPortoIdPro = prCQOD.getAsLong(aFilter, "portoIdPro");        
        Date lEtainicio = prCQOD.getAsDateTime(aFilter, "etainicio", getCoSessionLocale());
        Date lEtafim = prCQOD.getAsDateTime(aFilter, "etafim", getCoSessionLocale());
        Date lCriadoIni = prCQOD.getAsDateTime(aFilter, "criadoIni", getCoSessionLocale());
        Date lCriadoFim = prCQOD.getAsDateTime(aFilter, "criadoFim", getCoSessionLocale());
        String lNomeNavio = prCQOD.getAsString(aFilter, "nomeNavio");
        Integer lEstado = prCQOD.getAsInteger(aFilter, "estado");
        Integer lEstadoDiferenteDe = prCQOD.getAsInteger(aFilter, "estadoDiferenteDe");
        Boolean lEstadoPAManobra = prCQOD.getAsType(aFilter, "estadoForManobra");

        StringBuilder lSql = new StringBuilder("SELECT DISTINCT P.* FROM EMAP.PEDIDOATRACACAO P ");
        StringBuilder lCondition = new StringBuilder("WHERE 1 = 1 ");
        
        if (lOperadorId != null || lClienteId != null) {
            lSql.append("LEFT JOIN EMAP.ITEMPEDIDOATRACACAO I ON I.PEDIDOATRACACAOID = P.ID ");
            lCondition.append("AND (");
        	lCondition.append("(I.PEDIDOATRACACAOID IS NULL AND P.AGENCIAID = :clienteId) ");// se for sa agencia e nao tiver item pedido
        	lCondition.append("OR I.OPERADORMODALID = :operadorId ");
        	lCondition.append("OR I.OPERADORMODALID = :clienteId ");
        	lCondition.append("OR I.CLIENTEID = :clienteId ");
        	lCondition.append("OR I.CLIENTEID IN (SELECT ID FROM NUCLEUS.CLIENTE C WHERE C.CLIENTEIDMAT = :clienteId) ");
        	lCondition.append("OR I.OPERADORMODALID IN (SELECT ID FROM NUCLEUS.CLIENTE C WHERE C.CLIENTEIDMAT = :clienteId) ");
        	lCondition.append("OR P.AGENCIAID  = :clienteId ");// se for da agencia e com item pedido
        	lCondition.append(")");
        }

        if (StringUtils.isNotBlank(lNomeNavio)) {
        	lSql.append("INNER JOIN NUCLEUS.TRANSPORTE T ON T.ID = P.NAVIOID ");
        	lCondition.append("AND T.NOME LIKE :nomeNavio ");
        }

        if (lPedidoId != null)
        	lCondition.append("AND P.ID = :id ");
        if (lAgenciaId != null)
        	lCondition.append("AND P.AGENCIAID = :agenciaId ");
        if (lNavioId != null)
        	lCondition.append("AND P.NAVIOID = :navioId ");
        if (lArmadorId != null)
        	lCondition.append("AND P.ARMADORID = :armadorId ");
        if (lPortoIdOri != null)
        	lCondition.append("AND P.PORTOIDORI = :portoIdOri ");
        if (lPortoIdPro!= null)
        	lCondition.append("AND P.PORTOIDPRO = :portoIdPro ");
        if (lCriadoIni != null)
        	lCondition.append("AND P.CREATED >= :criadoIni ");
        if (lCriadoFim != null)
        	lCondition.append("AND P.CREATED <= :criadoFim ");
        if (lEtainicio != null)
        	lCondition.append("AND P.ETA >= :etainicio ");
        if (lEtafim != null)
        	lCondition.append("AND P.ETA <= :etafim ");
        if (lEstado != null)
        	lCondition.append("AND P.ESTADO = :estado ");
        if (lEstadoDiferenteDe != null)
        	lCondition.append("AND P.ESTADO <> :estadoDiferenteDe ");
        if (BooleanUtils.isTrue(lEstadoPAManobra))
        	lCondition.append("AND P.ESTADO IN (:estadoPAManobra) ");
        
        lCondition.append("ORDER BY P.ETA DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString() + lCondition.toString());
        
        if (lPedidoId != null)
            lQuery.setParameter("id", lPedidoId);
        if (lAgenciaId != null)
            lQuery.setParameter("agenciaId", lAgenciaId);
        if (lOperadorId != null || lClienteId != null) {
        	lQuery.setParameter("clienteId", lClienteId, LongType.INSTANCE);
        	lQuery.setParameter("operadorId", lOperadorId, LongType.INSTANCE);
        }    
        if (lNavioId != null)
            lQuery.setParameter("navioId", lNavioId);
        if (lArmadorId != null)
            lQuery.setParameter("armadorId", lArmadorId);
        if (lPortoIdOri != null)
            lQuery.setParameter("portoIdOri", lPortoIdOri);
        if (lPortoIdPro != null)
            lQuery.setParameter("portoIdPro", lPortoIdPro);
        if (lCriadoIni != null)
            lQuery.setParameter("criadoIni", lCriadoIni);
        if (lCriadoFim != null)
            lQuery.setParameter("criadoFim", lCriadoFim);
        if (lEtainicio != null)
            lQuery.setParameter("etainicio", lEtainicio);
        if (lEtafim != null)
            lQuery.setParameter("etafim", lEtafim);
        if (StringUtils.isNotBlank(lNomeNavio))
            lQuery.setParameter("nomeNavio", "%" + lNomeNavio + "%");
        if (lEstado != null)
            lQuery.setParameter("estado", lEstado);
        if (lEstadoDiferenteDe != null)
            lQuery.setParameter("estadoDiferenteDe", lEstadoDiferenteDe);
        if (BooleanUtils.isTrue(lEstadoPAManobra))
            lQuery.setParameterList("estadoPAManobra", List.of(KDEstado.kdLiberado.ordinal(), KDEstado.kdEncerrado.ordinal()));
        
        lQuery.addEntity(PedidoAtracacao.class);
        return lQuery.list();
    }

    public PedidoAtracacao findPedidoAtracacaoByItem(Long prItemPedidoAtracacaoId) {
        StringBuilder lSql = new StringBuilder("SELECT P.* FROM EMAP.PEDIDOATRACACAO P");
        lSql.append(" INNER JOIN EMAP.ITEMPEDIDOATRACACAO I ON I.PEDIDOATRACACAOID = P.ID AND I.ID = :ITEMID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("ITEMID", prItemPedidoAtracacaoId == null ? 0 : prItemPedidoAtracacaoId);
        lQuery.addEntity(PedidoAtracacao.class);
        List list = lQuery.list();
        return (PedidoAtracacao) ((list.size() > 0) ? list.get(0) : null);
    }

    public List<OrganizacaoOperacional> findClientesItemPedido(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        String lCliente = prCQOD.getAsString(aFilter, "nomeCliente");

        StringBuilder lSql = new StringBuilder("SELECT DISTINCT OO.* FROM NUCLEUS.CLIENTE C");
        lSql.append(" INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL OO ON OO.ID = C.ID");
        lSql.append(" INNER JOIN EMAP.ITEMPEDIDOATRACACAO IT ON IT.CLIENTEID = C.ID");

        lSql.append(" WHERE 1 = 1");

        if (lPedidoAtracacaoId != null)
            lSql.append(" AND IT.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");

        if (StringUtils.isNotBlank(lCliente))
            lSql.append(" AND UPPER(OO.NOME) LIKE UPPER(:CLIENTE)");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lCliente))
            lQuery.setParameter("CLIENTE", "%" + lCliente + "%");

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);

        lQuery.addEntity(OrganizacaoOperacional.class);

        return lQuery.list();
    }

    public List<OrganizacaoOperacional> findOperadoresItemPedido(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        String lOperador = prCQOD.getAsString(aFilter, "nomeOperador");

        StringBuilder lSql = new StringBuilder("SELECT DISTINCT OO.* FROM NUCLEUS.OPERADORMODAL OM");
        lSql.append(" INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL OO ON OO.ID = OM.ID");
        lSql.append(" INNER JOIN EMAP.ITEMPEDIDOATRACACAO IT ON IT.OPERADORMODALID = OM.ID");

        lSql.append(" WHERE 1 = 1");

        if (lPedidoAtracacaoId != null)
            lSql.append(" AND IT.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");

        if (StringUtils.isNotBlank(lOperador))
            lSql.append(" AND UPPER(OO.NOME) LIKE UPPER(:OPERADOR)");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lOperador))
            lQuery.setParameter("OPERADOR", "%" + lOperador + "%");

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);

        lQuery.addEntity(OrganizacaoOperacional.class);
        return lQuery.list();
    }

    public List<ItemPedidoAtracacao> findItensDoPedidoAtracacao(Long prPedidoAtracacaoId, Integer prAtracacao) {
        StringBuilder lSql = new StringBuilder("SELECT I.* FROM EMAP.ITEMPEDIDOATRACACAO I");
        lSql.append(" WHERE I.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");
        
        if (prAtracacao != null)
            lSql.append(" AND I.ATRACACAO = :ATRACACAO");
        
        lSql.append(" ORDER BY I.CREATED ASC");
        
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacaoId);
        
        if (prAtracacao != null)
        	lQuery.setParameter("ATRACACAO", prAtracacao);
        
        lQuery.addEntity(ItemPedidoAtracacao.class);
        return lQuery.list();
    }

    public List<OrganizacaoOperacional> findClienteAndOperadorFromPedido(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        String lCliente = prCQOD.getAsString(aFilter, "nome");

        StringBuilder lSql = new StringBuilder("SELECT DISTINCT OO.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL OO ");
        // lSql.append(" INNER JOIN NUCLEUS.CLIENTE CI ON CI.ID = OO.ID");
        lSql.append(" INNER JOIN EMAP.ITEMPEDIDOATRACACAO IT ON OO.ID = IT.CLIENTEID OR OO.ID = IT.OPERADORMODALID");

        lSql.append(" WHERE 1 = 1");

        if (lPedidoAtracacaoId != null)
            lSql.append(" AND IT.PEDIDOATRACACAOID = :PEDIDOATRACACAOID");

        if (StringUtils.isNotBlank(lCliente))
            lSql.append(" AND OO.NOME LIKE :CLIENTE");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lCliente))
            lQuery.setParameter("CLIENTE", "%" + lCliente + "%");

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);

        lQuery.addEntity(OrganizacaoOperacional.class);
        return lQuery.list();
    }

    public List<OrganizacaoOperacional> findOrganizacaoFromPedidoByTarifa(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        Integer lResponsaveis = prCQOD.getAsInteger(aFilter, "responsaveisTarifa");
        // Long lResponsavelId = prCQOD.getAsLong(aFilter, "responsavelId");
        
        //Long lRespAuxId = null;
        
        String lNome = prCQOD.getAsString(aFilter, "nome");
        if(lPedidoAtracacaoId == null) return new ArrayList<OrganizacaoOperacional>();
        
        TarifaPortuaria tp = new TarifaPortuaria();
        tp.setResponsaveis(lResponsaveis);
        tp.getCoEnumWordTipo().setInteger(lResponsaveis);
       
        StringBuilder lSqlAgencia = new StringBuilder("");
        StringBuilder lSqlArmador = new StringBuilder("");
        StringBuilder lSqlOperador = new StringBuilder("");
        StringBuilder lSqlCliente = new StringBuilder("");
        
        for(kdPerfilOO perfil  : tp.getCoEnumWordTipo().getEnumsEnabled()) {
        	
        	if(perfil.equals(kdPerfilOO.AGENCIA)) {
        		lSqlAgencia.append(" SELECT OO1.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL OO1 ");
        		lSqlAgencia.append(" INNER JOIN EMAP.PEDIDOATRACACAO PA1 ON OO1.ID IN ( ");
        		lSqlAgencia.append("	SELECT C.ID FROM NUCLEUS.CLIENTE C WHERE C.ID = PA1.AGENCIAID OR C.CLIENTEIDMAT = PA1.AGENCIAID ");
        		lSqlAgencia.append("	OR C.CLIENTEIDMAT IN (SELECT C1.CLIENTEIDMAT FROM NUCLEUS.CLIENTE C1 WHERE C1.ID = PA1.AGENCIAID) ");
        		lSqlAgencia.append("	OR C.ID = (SELECT C1.CLIENTEIDMAT FROM NUCLEUS.CLIENTE C1 WHERE C1.ID = PA1.AGENCIAID)) ");
        		lSqlAgencia.append(" WHERE PA1.ID = :PEDIDOATRACACAOID ");
                if (StringUtils.isNotBlank(lNome))
                	lSqlAgencia.append(" AND UPPER(OO1.NOME) LIKE :NOME ");
        	}
        	
        	if(perfil.equals(kdPerfilOO.CARRIER)) {
        		lSqlArmador.append(" SELECT OO2.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL OO2 ");
        		lSqlArmador.append(" INNER JOIN EMAP.PEDIDOATRACACAO PA2 ON OO2.ID IN ( ");
        		lSqlArmador.append("	SELECT C.ID FROM NUCLEUS.CLIENTE C WHERE ");
        		lSqlArmador.append("	C.id=PA2.AFRETADORID OR C.CLIENTEIDMAT=PA2.AFRETADORID " );
        		lSqlArmador.append("	OR C.ID = PA2.ARMADORID OR C.CLIENTEIDMAT = PA2.ARMADORID ");
        		lSqlArmador.append("	OR C.CLIENTEIDMAT IN (SELECT C2.CLIENTEIDMAT FROM NUCLEUS.CLIENTE C2 WHERE C2.ID = PA2.ARMADORID or c2.id=PA2.AFRETADORID) ");
        		lSqlArmador.append("	OR C.ID = (SELECT C2.CLIENTEIDMAT FROM NUCLEUS.CLIENTE C2 WHERE C2.ID = PA2.ARMADORID) ");
        		lSqlArmador.append("	OR C.ID = (SELECT C2.CLIENTEIDMAT FROM NUCLEUS.CLIENTE C2 WHERE C2.ID = PA2.AFRETADORID)) ");
        		lSqlArmador.append(" WHERE PA2.ID = :PEDIDOATRACACAOID ");
        		if (StringUtils.isNotBlank(lNome))
        			lSqlArmador.append(" AND UPPER(OO2.NOME) LIKE :NOME ");
        	}
        	
        	if(perfil.equals(kdPerfilOO.OPERADORMODAL)) {
        		// lRespAuxId = lResponsavelId;
        		lSqlOperador.append(" SELECT OO3.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL OO3 ");
        		lSqlOperador.append(" where OO3.ID IN ( ");
        		lSqlOperador.append("		SELECT C.ID from NUCLEUS.CLIENTE C ");
        		lSqlOperador.append("			   INNER JOIN EMAP.ITEMPEDIDOATRACACAO IT3 ON IT3.PEDIDOATRACACAOID=:PEDIDOATRACACAOID AND ");
        		lSqlOperador.append("			  ( IT3.OPERADORMODALID = C.ID OR IT3.OPERADORMODALID=C.CLIENTEIDMAT ");
        		lSqlOperador.append("				OR C.ID  = (SELECT C3.CLIENTEIDMAT FROM NUCLEUS.CLIENTE C3 WHERE C3.ID = IT3.OPERADORMODALID)) ");
        		lSqlOperador.append(" WHERE IT3.PEDIDOATRACACAOID = :PEDIDOATRACACAOID ");
        		if (StringUtils.isNotBlank(lNome))
        			lSqlOperador.append(" AND UPPER(OO3.NOME) LIKE :NOME ");
        		
        		lSqlOperador.append(" ) ");
        	}
        	
        	if(perfil.equals(kdPerfilOO.CLIENTE)) {
        		// lRespAuxId = lResponsavelId;
        		lSqlCliente.append(" SELECT OO4.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL OO4 ");
        		lSqlCliente.append(" where OO4.ID IN ( ");
        		lSqlCliente.append("		SELECT C.ID from NUCLEUS.CLIENTE C ");
        		lSqlCliente.append("			   INNER JOIN EMAP.ITEMPEDIDOATRACACAO IT4 ON IT4.PEDIDOATRACACAOID=:PEDIDOATRACACAOID AND ");
        		lSqlCliente.append("			  ( IT4.CLIENTEID = C.ID OR IT4.CLIENTEID = C.CLIENTEIDMAT ");
        		lSqlCliente.append("				OR C.ID  = (SELECT C4.CLIENTEIDMAT FROM NUCLEUS.CLIENTE C4 WHERE C4.ID = IT4.CLIENTEID)) ");
        		lSqlCliente.append(" WHERE IT4.PEDIDOATRACACAOID = :PEDIDOATRACACAOID ");
        		if (StringUtils.isNotBlank(lNome))
        			lSqlCliente.append(" AND UPPER(OO4.NOME) LIKE :NOME");
        		lSqlCliente.append(" ) ");
        	}
        }
        
        boolean flag = false;
        
        StringBuilder lSql = new StringBuilder("");
        lSql.append(" SELECT DISTINCT A.* from ( ");
        
        if (lSqlAgencia.length() > 0) {
        	lSql.append(lSqlAgencia.toString());
        	flag = true;
        }
        
        if (lSqlArmador.length() > 0) {
        	if(flag) lSql.append(" UNION ALL ");
        	else flag = true;
        	lSql.append(lSqlArmador.toString());
        }
        
        if (lSqlOperador.length() > 0) {
        	if(flag) lSql.append(" UNION ALL ");
        	else flag = true;
        	lSql.append(lSqlOperador.toString());
        }
        
        if (lSqlCliente.length() > 0) {
        	if(flag) lSql.append(" UNION ALL ");
        	else flag = true;
        	lSql.append(lSqlCliente.toString());
        }
        
        if(flag == false) return new ArrayList<OrganizacaoOperacional>();

        lSql.append(" ) A");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);
        
       /* if (lRespAuxId != null)
        	lQuery.setParameter("CLIENTEID",lRespAuxId);*/
        
        if (StringUtils.isNotBlank(lNome))
            lQuery.setParameter("NOME", "%" + lNome.toUpperCase() + "%");

        lQuery.addEntity(OrganizacaoOperacional.class);
        return lQuery.list();
    }

    public List<PedidoAtracacao> findByEmLineUp() {
        StringBuilder lSql = new StringBuilder();

        lSql.append(" SELECT * FROM EMAP.PEDIDOATRACACAO pa WHERE pa.CATEGORIA IN (0, 1, 2) AND SAIDA IS NULL AND CANCELADO IS NULL AND "
                + " (SELECT COUNT(*) FROM EMAP.ITEMPEDIDOATRACACAO item WHERE  item.PEDIDOATRACACAOID = pa.id) > 0"
                + " ORDER BY pa.situacao asc, pa.eta asc");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.addEntity(PedidoAtracacao.class);

        return lQuery.list();
    }

    public List<ExMarcasNcmsGranel> findMarcasNCMsDoGranel(CoQueryObjectDynamic prCQOD) {
        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");

        if (lPedidoAtracacaoId == null) {
            return new ArrayList<ExMarcasNcmsGranel>();
        }

        StringBuilder lSql = new StringBuilder("SELECT NCM.ID, NCM.DESCRICAO, NCM.CODIGOCOMPLETO, GRL.MARCA FROM EMAP.PEDIDOATRACACAO PA ");
        lSql.append("LEFT JOIN NUCLEUS.TRANSPORTEMOVIMENTO TM ON TM.ID = PA.NAVIOMOVIMENTOID ");
        lSql.append("LEFT JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.TRANSPORTEMOVIMENTOID = TM.ID ");
        lSql.append("LEFT JOIN NUCLEUS.GMM GMM ON GMM.GRUPOMERCADORIAID = GM.ID ");
        lSql.append("LEFT JOIN NUCLEUS.MERCADORIA MERC ON MERC.ID = GMM.MERCADORIAID ");
        lSql.append("LEFT JOIN NUCLEUS.GRANEL GRL ON GRL.ID = MERC.ID ");
        lSql.append("LEFT JOIN NUCLEUS.NCM NCM ON NCM.ID = GRL.NCMID ");
        lSql.append("WHERE PA.ID = :PEDIDOATRACACAOID AND NCM.ID IS NOT NULL ");
        lSql.append("ORDER BY 2");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);
        lQuery.setResultTransformer(new ResultTransformer() {
            private static final long serialVersionUID = 1L;

            @Override
            public Object transformTuple(Object[] tuple, String[] aliases) {
                int index = 0;
                ExMarcasNcmsGranel o = new ExMarcasNcmsGranel();
                o.setNcmId((BigDecimal) tuple[index++]);
                o.setDescricao((String) tuple[index++]);
                o.setCodigo((String) tuple[index++]);
                o.setMarca((String) tuple[index++]);
                o.setView(o.getCodigo() + " - " + o.getDescricao());
                return o;
            }

            @Override
            public List transformList(List collection) {
                return collection;
            }
        });

        List<ExMarcasNcmsGranel> lista = lQuery.list();
        aSession.clear();
        return lista;
    }
    
    public List<TarifaPedidoAtracacao> findTarifasFromPedido(Long prPedidoAtracacaoId) {
        String lStrQuery = "SELECT TP.* FROM EMAP.TARIFAPEDIDOATRACACAO TP WHERE TP.PEDIDOATRACACAOID = :PEDIDOATRACACAOID";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery);
        lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacaoId);
        lQuery.addEntity(TarifaPedidoAtracacao.class);
        List<TarifaPedidoAtracacao> lResult = lQuery.list();
        return lResult;
    }
    
    public boolean existeTipoManobraDesatracacao(Long prPedidoAtracacao) {
        StringBuilder lSql = new StringBuilder("SELECT MM.* FROM EMAP.MARCACAOMANOBRA MM ");
        lSql.append("WHERE MM.PEDIDOATRACACAOID = :PEDIDOATRACACAOID AND MM.TIPOMANOBRA IN (:TIPOS) AND MM.ESTADO = :ESTADO");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacao);
        lQuery.setParameterList("TIPOS", Arrays.asList(1)); //kdDesatracacao - Somente desatracação definitiva
        lQuery.setParameter("ESTADO", MarcacaoManobra.KDEstado.kdEfetivado.ordinal());
        lQuery.addEntity(MarcacaoManobra.class);
        List<MarcacaoManobra> result = lQuery.list();
        return !result.isEmpty();
    }
    
    public boolean existeAlgumaAtracacao(Long prViagemId) {
		String lSql = "SELECT COUNT(0) FROM NUCLEUS.OPERACAOMODAL A WHERE A.TRANSPORTEMOVIMENTOID = :VIAGEMID AND ATRACACAO IS NOT NULL";
		SQLQuery lQuery = aSession.createSQLQuery(lSql);        
		lQuery.setParameter("VIAGEMID", prViagemId);
		BigDecimal lResult = (BigDecimal) lQuery.uniqueResult(); //lQuery.setMaxResults(1);
		aSession.clear();
		return lResult.longValue() > 0 ? true : false;
	}
    
    public List<OrganizacaoOperacional> findClientesMatrizes(CoQueryObjectDynamic prCQOD) {
    	String lFilter = Cliente.class.getSimpleName();
        String lCliente = prCQOD.getAsString(lFilter, "nome");

        StringBuilder lSql = new StringBuilder("SELECT DISTINCT OO.* FROM NUCLEUS.CLIENTE C");
        lSql.append(" INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL OO ON OO.ID = C.ID");
        lSql.append(" WHERE C.CLIENTEIDMAT IS NULL");

        if (StringUtils.isNotBlank(lCliente))
            lSql.append(" AND UPPER(OO.NOME) LIKE UPPER(:CLIENTE)");

        SQLQuery lQuery = createSQLQuery(prCQOD, lFilter, lSql.toString());

        if (StringUtils.isNotBlank(lCliente))
            lQuery.setParameter("CLIENTE", "%" + lCliente + "%");

        lQuery.addEntity(OrganizacaoOperacional.class);

        return lQuery.list();
    }

}
