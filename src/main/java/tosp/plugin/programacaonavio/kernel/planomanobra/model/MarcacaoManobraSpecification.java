package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.transform.ResultTransformer;
import org.hibernate.type.DateType;
import org.hibernate.type.DoubleType;
import org.hibernate.type.LongType;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;

@SuppressWarnings({ "unchecked" })
public class MarcacaoManobraSpecification extends CoSpecification<MarcacaoManobra> {

    public MarcacaoManobraSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, MarcacaoManobra.class, prTransactionName);
    }

    @Override
    public List<MarcacaoManobra> findByFilter(CoQueryObjectDynamic prCQOD) {

        Long lPedidoAtracacaoId = prCQOD.getAsLong(aFilter, "pedidoAtracacaoId");
        Long lManobraAtualId = prCQOD.getAsLong(aFilter, "manobraAtualId");
        Integer lTipoManobra = prCQOD.getAsInteger(aFilter, "tipoManobra");
        Integer lEstado = prCQOD.getAsInteger(aFilter, "estado");
        Integer lEstadoDiferenteDe = prCQOD.getAsInteger(aFilter, "estadoDiferenteDe");
        Date lCriadoIni = prCQOD.getAsDateTime(aFilter, "criadoIni", getCoSessionLocale());
        Date lCriadoFim = prCQOD.getAsDateTime(aFilter, "criadoFim", getCoSessionLocale());

        StringBuilder lSql = new StringBuilder("SELECT MM.* FROM EMAP.MARCACAOMANOBRA MM WHERE 1 = 1 ");
        if (lPedidoAtracacaoId != null)
            lSql.append(" AND MM.PEDIDOATRACACAOID = :PEDIDOATRACACAOID ");
        if (lTipoManobra != null)
            lSql.append(" AND MM.TIPOMANOBRA = :TIPOMANOBRA ");
        if (lEstado != null)
            lSql.append(" AND MM.ESTADO = :ESTADO ");
        if (lEstadoDiferenteDe != null)
            lSql.append(" AND MM.ESTADO <> :ESTADODIFERENTEDE ");
        if (lCriadoIni != null)
        	lSql.append("AND CREATED >= :CRIADOINI ");
        if (lCriadoFim != null)
        	lSql.append("AND CREATED <= :CRIADOFIM ");
        if (lManobraAtualId != null)
        	lSql.append("AND MM.ID <> :MANOBRAATUALID ");

        // necessario para o marcacao manobra desatracacao
        lSql.append("ORDER BY MM.ID DESC");

        SQLQuery lQuery = createSQLQuery(prCQOD, aFilter, lSql.toString());

        if (lPedidoAtracacaoId != null)
            lQuery.setParameter("PEDIDOATRACACAOID", lPedidoAtracacaoId);
        if (lTipoManobra != null)
            lQuery.setParameter("TIPOMANOBRA", lTipoManobra);
        if (lEstado != null)
            lQuery.setParameter("ESTADO", lEstado);
        if (lEstadoDiferenteDe != null)
            lQuery.setParameter("ESTADODIFERENTEDE", lEstadoDiferenteDe);
        if (lCriadoIni != null)
        	lQuery.setParameter("CRIADOINI", lCriadoIni);
        if (lCriadoFim != null)
        	lQuery.setParameter("CRIADOFIM", lCriadoFim);
        if (lManobraAtualId != null)
        	lQuery.setParameter("MANOBRAATUALID", lManobraAtualId);

        lQuery.addEntity(MarcacaoManobra.class);
        return lQuery.list();
    }
    
    public MarcacaoManobra findLastManobraByPedido(Long prPedidoId) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.addFilterField(aFilter, "pedidoAtracacaoId", prPedidoId);
        lCoQueryObjectDynamic.addFilterField(aFilter, "estadoDiferenteDe", MarcacaoManobra.KDEstado.kdCancelado.ordinal());
        List<MarcacaoManobra> lList = findByFilter(lCoQueryObjectDynamic);
        MarcacaoManobra lManobra = null;
        if (lList.size() > 0)
        	lManobra = lList.get(0);
        aSession.clear();
        return lManobra;
    }
    
    public MarcacaoManobra findUltimoShiftEfetuado(Long prPedidoAtracacao) {
        StringBuilder lSql = new StringBuilder("SELECT MM.* FROM EMAP.MARCACAOMANOBRA MM ");
        lSql.append(
                "WHERE MM.PEDIDOATRACACAOID = :PEDIDOATRACACAOID AND MM.TIPOMANOBRA = :TIPOMANOBRA AND MM.ESTADO = :ESTADO ORDER BY MM.ID DESC");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacao);
        lQuery.setParameter("TIPOMANOBRA", MarcacaoManobra.KDTipoManobra.kdPermutacao.ordinal());
        lQuery.setParameter("ESTADO", MarcacaoManobra.KDEstado.kdEfetivado.ordinal());
        lQuery.addEntity(MarcacaoManobra.class);

        List<MarcacaoManobra> result = lQuery.list();

        if (result == null || result.isEmpty())
            return null;
        else
            return result.get(0);
    }
    
    public void atualizarDatasAtracacao(MarcacaoManobra prManobra){
        SQLQuery lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.OPERACAONAVIO SET CALADOIN = :CALADOENT, PRATICOABORDO = :POB, POSICAOATRACACAO = :POSICAO WHERE ID = :OPERMODALID");
        lQuery.setParameter("CALADOENT", prManobra.getCaladoEntrada());
        lQuery.setParameter("POB", prManobra.getAbordoPOB(), DateType.INSTANCE);
        lQuery.setParameter("POSICAO", prManobra.getBordo().ordinal());
        lQuery.setParameter("OPERMODALID", prManobra.getOperacaoNavioId());
        lQuery.executeUpdate();
        
        lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.OPERACAOMODAL SET ATRACACAO = :ATRACACAO WHERE ID = :OPERMODALID");
        lQuery.setParameter("ATRACACAO", prManobra.getEfetivacaoManobra(), DateType.INSTANCE);
        lQuery.setParameter("OPERMODALID", prManobra.getOperacaoNavioId());
        lQuery.executeUpdate();
        
        if(!prManobra.isManobraFundeio()) {
        	lQuery = aSession.createSQLQuery("UPDATE EMAP.PEDIDOATRACACAO SET ATRACACAO = :ATRACACAO WHERE ID = :PEDIDOID");
            lQuery.setParameter("ATRACACAO", prManobra.getEfetivacaoManobra(), DateType.INSTANCE);
            lQuery.setParameter("PEDIDOID", prManobra.getPedidoAtracacaoId());
            lQuery.executeUpdate();
        }
    }
    
    public void atualizarDatasDesatracacao(MarcacaoManobra prManobra, Long prViagemId, Double lTempo) {
    	SQLQuery lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.OPERACAONAVIO SET CALADOOUT = :CALADOSAI, POSICAOATRACACAO = :POSICAO WHERE ID = :OPERMODALID");
        lQuery.setParameter("CALADOSAI", prManobra.getCaladoSaida());
        lQuery.setParameter("POSICAO", prManobra.getBordo().ordinal());
        lQuery.setParameter("OPERMODALID", prManobra.getOperacaoNavioId());
        lQuery.executeUpdate();
        
        lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.OPERACAOMODAL SET DESATRACACAO = :DESATRACACAO WHERE ID = :OPERMODALID");
        lQuery.setParameter("DESATRACACAO", prManobra.getEfetivacaoManobra(), DateType.INSTANCE);
        lQuery.setParameter("OPERMODALID", prManobra.getOperacaoNavioId());
        lQuery.executeUpdate();
        
        Date lEfetivacao;
        Date lSaida;
        PedidoAtracacao.KDEstado estadoPedido;
        TransporteMovimento.KDEstado estadoViagem;
        
        if(prManobra.isManobraFundeio()){
        	lEfetivacao = lSaida = null;
        	estadoPedido = PedidoAtracacao.KDEstado.kdLiberado;
        	estadoViagem = TransporteMovimento.KDEstado.kdEmOperacao;
        }else{
        	lEfetivacao = prManobra.getEfetivacaoManobra();
        	lSaida = CoDateUtils.addMinutes(prManobra.getEfetivacaoManobra(), +1);
        	estadoPedido = PedidoAtracacao.KDEstado.kdEncerrado;
        	estadoViagem = TransporteMovimento.KDEstado.kdFechado;
        }        
       
    	lQuery = aSession.createSQLQuery("UPDATE EMAP.PEDIDOATRACACAO SET SAIDA = :SAIDA, ESTADO = :ESTADO, TEMPO = :TEMPO WHERE ID = :PEDIDOID");
        lQuery.setParameter("SAIDA", lEfetivacao, DateType.INSTANCE);
        lQuery.setParameter("ESTADO", estadoPedido.ordinal());
        lQuery.setParameter("TEMPO", lTempo, DoubleType.INSTANCE);
        lQuery.setParameter("PEDIDOID", prManobra.getPedidoAtracacaoId());
        lQuery.executeUpdate();
        
        lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.TRANSPORTEMOVIMENTO SET SAIDA = :SAIDA, ESTADO = :ESTADO WHERE ID = :VIAGEM");
        lQuery.setParameter("SAIDA", lSaida, DateType.INSTANCE);
        lQuery.setParameter("ESTADO", estadoViagem.ordinal());
        lQuery.setParameter("VIAGEM", prViagemId);
        lQuery.executeUpdate();
    }
    
    public void atualizarBercoPedidoAtracacao(Long prPedidoId, Long prFluxoGrupoId) {
    	SQLQuery lQuery = aSession.createSQLQuery("UPDATE EMAP.PEDIDOATRACACAO SET FLUXOGRUPOID = :FLUXOGRUPOID WHERE ID = :PEDIDOID");
        lQuery.setParameter("FLUXOGRUPOID", prFluxoGrupoId, LongType.INSTANCE);
        lQuery.setParameter("PEDIDOID", prPedidoId);
        lQuery.executeUpdate();
	}
    
    public List<TipoCancelamento> findTipoCancelamento(Long prTipoCancelamentoId) {
		StringBuilder lSql = new StringBuilder("SELECT T.* FROM EMAP.TIPOCANCELAMENTO T WHERE 1 = 1 ");

		if (prTipoCancelamentoId != null)
			lSql.append("AND T.ID = :FILAID");

		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

		if (prTipoCancelamentoId != null)
			lQuery.setParameter("FILAID", prTipoCancelamentoId);

		lQuery.setResultTransformer(new ResultTransformer() {

			private static final long serialVersionUID = 1L;

			@Override
			public Object transformTuple(Object[] tuple, String[] aliases) {
				int index = 0;
				TipoCancelamento objeto = new TipoCancelamento();
				objeto.setId((BigDecimal) tuple[index++]);
				objeto.setNome((String) tuple[index++]);
				return objeto;
			}

			@SuppressWarnings("rawtypes")
			@Override
			public List transformList( List collection) {
				return collection;
			}			

		});
		return lQuery.list();
	}
    
    /* //funcao substituida por findLastManobraByPedido
    public MarcacaoManobra findLastMarcacaoManobraDoPedido(Long prPedidoAtracacao) {
        StringBuilder lSql = new StringBuilder("SELECT MM.* FROM EMAP.MARCACAOMANOBRA MM ");
        lSql.append("WHERE MM.PEDIDOATRACACAOID = :PEDIDOATRACACAOID AND MM.ESTADO <> :ESTADOCANCELADO ORDER BY MM.ID DESC");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacao);
        lQuery.setParameter("ESTADOCANCELADO", MarcacaoManobra.KDEstado.kdCancelado.ordinal());
        lQuery.addEntity(MarcacaoManobra.class);

        List<MarcacaoManobra> result = lQuery.list();

        if (result == null || result.isEmpty())
            return null;
        else
            return result.get(0);
    }

    public boolean existeManobraAposDesatracaoFundeio(Long marcacaoManobraId, Long prPedidoAtracacao) {
    	StringBuilder lSql = new StringBuilder("SELECT MM.* FROM EMAP.MARCACAOMANOBRA MM ");
    	lSql.append( "WHERE MM.PEDIDOATRACACAOID = :PEDIDOATRACACAOID AND MM.ESTADO <> 6 AND MM.ID > :ID");
    	SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
    	lQuery.setParameter("PEDIDOATRACACAOID", prPedidoAtracacao);
    	lQuery.setParameter("ID", marcacaoManobraId);
    	lQuery.addEntity(MarcacaoManobra.class);
    	List<MarcacaoManobra> result = lQuery.list();
    	return result.size() > 0;
    }
     * */
}
