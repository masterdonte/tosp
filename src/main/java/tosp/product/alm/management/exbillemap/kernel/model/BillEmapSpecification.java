package tosp.product.alm.management.exbillemap.kernel.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;

import tosp.common.abm.generic.evento.model.PropriedadeEvento;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoRepository;
import tosp.product.alm.management.bill.kernel.apontamento.model.Apontamento;
import tosp.product.alm.management.bill.kernel.notacobranca.model.ItemCobranca;
import tosp.product.alm.management.bill.kernel.notacobranca.model.NotaCobranca;
import tosp.product.alm.management.bill.kernel.notaespelho.model.NotaEspelho;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ClientesBillDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.ConfigServicoComercialDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.InfoDocumentalMercadoriaDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.PlanoAtracacaoDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TmvOpmDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TotalClienteDTO;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TotalServicoDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;

@SuppressWarnings({"unchecked", "rawtypes"})
public class BillEmapSpecification extends CoRepository{

	public BillEmapSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}
	
	public Long getClienteFromGM(Long prGMId) {		
        StringBuilder lSql = new StringBuilder("SELECT GM.CLIENTEID FROM NUCLEUS.GRUPOMERCADORIA GM WHERE GM.ID = :GMID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("GMID", prGMId);
        Long lClienteId = Long.parseLong(lQuery.uniqueResult().toString());
        return lClienteId;
    }
	
	public Long getOperadorFromGM(Long prGMId) {		
        StringBuilder lSql = new StringBuilder("SELECT OJ.OPERADORMODALID FROM NUCLEUS.OPERACAOJANELA OJ WHERE OJ.GRUPOMERCADORIAID = :GMID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("GMID", prGMId);
        lQuery.setMaxResults(1);
        Long lOperadorId = Long.parseLong(lQuery.uniqueResult().toString());
        return lOperadorId;
    }

	public List<BigDecimal> getGruposMercadoriaDaViagem(Long prViagemId) {		
        StringBuilder lSql = new StringBuilder("SELECT GM.ID FROM NUCLEUS.GRUPOMERCADORIA GM WHERE GM.TRANSPORTEMOVIMENTOID = :VIAGEMID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("VIAGEMID", prViagemId);
        return lQuery.list();
    }
	
	public List<BigDecimal> getClientesDaViagem(Long prViagemId) {		
        StringBuilder lSql = new StringBuilder("SELECT DISTINCT GM.CLIENTEID FROM NUCLEUS.GRUPOMERCADORIA GM WHERE GM.TRANSPORTEMOVIMENTOID = :TRANSPMOVID");  
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("TRANSPMOVID", prViagemId);
        return lQuery.list();
    }
	
	public List<BigDecimal> getOperadoresDaViagem(Long prViagemId, Long prClienteId) {		
        StringBuilder lSql = new StringBuilder("SELECT DISTINCT OJ.OPERADORMODALID FROM NUCLEUS.OPERACAOJANELA OJ ");
        lSql.append("INNER JOIN NUCLEUS.OPERACAOMODAL OP ON OP.ID = OJ.OPERACAOMODALID WHERE OP.TRANSPORTEMOVIMENTOID = :VIAGEMID ");
        
        if(prClienteId != null) {
        	lSql.append("AND OJ.CLIENTEID = :CLIENTEID ");
        }
        
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("VIAGEMID", prViagemId);
        
        if(prClienteId != null) {
        	lQuery.setParameter("CLIENTEID", prClienteId);
        }
        
        return lQuery.list();
    }

	public BigDecimal getArqueacaoLiquidaNavio(Long prTransporteId) {		
        StringBuilder lSql = new StringBuilder("SELECT N.VPARQUEACAOLIQUIDA FROM NUCLEUS.NAVIO N WHERE N.ID = :TRANSPORTEID");  
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());        
        lQuery.setParameter("TRANSPORTEID", prTransporteId);        
        List<BigDecimal> list = lQuery.list();
        BigDecimal lResult = BigDecimal.ZERO;        
        if(list.size() > 0)
        	lResult = list.get(0);
        return lResult;
    }
	
	public List<TotalClienteDTO> getTotalCargaGeralPorCliente(Long prOperacaoModalId, Integer prCarga, Long prClienteId) {
		StringBuilder lSqInnerQuery = new StringBuilder("SELECT MER.ID AS MERCADORIAID, CASE WHEN (MER.CARGA=0 OR MER.CARGA=1) THEN FME.QTD ");
		lSqInnerQuery.append("WHEN (MER.CARGA=4 OR MER.CARGA=5) THEN FME.QTD*(MER.PBM/MER.QTDP) ");
		lSqInnerQuery.append("WHEN (MER.CARGA=2 OR MER.CARGA=3) THEN FME.QTD END AS PLR ");//AQUI
		lSqInnerQuery.append("FROM NUCLEUS.OPERACAOMODAL OM ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.OPERACAOJANELA OJ ON OJ.OPERACAOMODALID = OM.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOES FES ON FES.OPERACAOJANELAID = OJ.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOANALISE FAS ON FAS.FLUXOESID = FES.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOMERCADORIA FME ON FME.ID = FAS.FLUXOMERCADORIAID AND FME.TIPOES=OJ.TIPOES ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.MERCADORIA MER ON MER.ID=FME.MERCADORIAID ");
		lSqInnerQuery.append("WHERE OM.ID = :OPERACAOMODALID AND MER.CARGA =:CARGA ");
		lSqInnerQuery.append("AND ( NOT (MER.CARGA =2 OR MER.CARGA=3) OR ( (MER.CARGA =2 OR MER.CARGA=3) AND FES.TRANSPORTEMOVIMENTOIDTRA IS NULL)) ");
				
		StringBuilder lSqlOutterQuery = new StringBuilder("SELECT C.CLIENTEIDFIN AS clienteId, SUM(PLR) as total FROM (" + lSqInnerQuery.toString() + ") A ");
		// B.MERCADORIAID = A.MERCADORIAID Retirado e colocado apos o on a clausula abaixo pra trazer apenas o ultimo documental vinculado
		lSqlOutterQuery.append("INNER JOIN NUCLEUS.DOCUMENTALM B ON B.ID = (SELECT MAX(D.ID) FROM NUCLEUS.DOCUMENTALM D WHERE D.MERCADORIAID = A.MERCADORIAID) ");			
		lSqlOutterQuery.append("INNER JOIN NUCLEUS.DOCUMENTAL C ON C.ID = B.DOCUMENTALID ");
		
		if(prClienteId != null)
			lSqlOutterQuery.append("WHERE C.CLIENTEIDFIN = :CLIENTEID ");
		
		lSqlOutterQuery.append("GROUP BY C.CLIENTEIDFIN ");

        SQLQuery lQuery = aSession.createSQLQuery(lSqlOutterQuery.toString());       
       
        if(prClienteId != null)
        	lQuery.setParameter("CLIENTEID", prClienteId);
        
        lQuery.setParameter("OPERACAOMODALID", prOperacaoModalId);
        lQuery.setParameter("CARGA", prCarga);
        
        lQuery.addScalar("clienteId");
        lQuery.addScalar("total");
        lQuery.setResultTransformer(Transformers.aliasToBean(TotalClienteDTO.class));

        return lQuery.list();
    }
		
	public BigDecimal getTotalMovimentadoPorTipoCarga(Long prOperacaoModalId, Long prClienteId, Long prOperadorId, Long prGMId, List<Integer> prCargas) {
		
		StringBuilder lSqInnerQuery = new StringBuilder("SELECT MER.ID AS MERCADORIAID, CASE WHEN (MER.CARGA=0 OR MER.CARGA=1) THEN FME.QTD ");
		lSqInnerQuery.append("WHEN (MER.CARGA=4 OR MER.CARGA=5) THEN FME.QTD*(MER.PBM/MER.QTDP) ");
		lSqInnerQuery.append("WHEN (MER.CARGA=2 OR MER.CARGA=3) THEN FME.QTD END AS PLR ");//AQUI
		lSqInnerQuery.append("FROM NUCLEUS.OPERACAOMODAL OM ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.OPERACAOJANELA OJ ON OJ.OPERACAOMODALID = OM.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOES FES ON FES.OPERACAOJANELAID = OJ.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOANALISE FAS ON FAS.FLUXOESID = FES.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOMERCADORIA FME ON FME.ID = FAS.FLUXOMERCADORIAID AND FME.TIPOES=OJ.TIPOES ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.MERCADORIA MER ON MER.ID=FME.MERCADORIAID ");
		lSqInnerQuery.append("WHERE OM.ID = :OPERACAOMODALID AND MER.CARGA IN (:CARGAS) ");
		lSqInnerQuery.append("AND ( NOT (MER.CARGA =2 OR MER.CARGA=3) OR ( (MER.CARGA =2 OR MER.CARGA=3) AND FES.TRANSPORTEMOVIMENTOIDTRA IS NULL)) ");//AQUI
		lSqInnerQuery.append("UNION ALL ");
		lSqInnerQuery.append("SELECT MER.ID AS MERCADORIAID, CASE WHEN (MER.CARGA=2 OR MER.CARGA=3) THEN FME.QTD ELSE 0 END AS PLR ");
		lSqInnerQuery.append(" FROM NUCLEUS.OPERACAOMODAL OM  ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.OPERACAOJANELA OJ ON OJ.OPERACAOMODALID = OM.ID  ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOES FES ON FES.OPERACAOJANELAID = OJ.ID   ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOES FES_ROD ON FES_ROD.TRANSPORTEMOVIMENTOIDTRA = FES.TRANSPORTEMOVIMENTOIDTRA and fes_rod.mercadoriaid= fes.mercadoriaid  ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOANALISE FAS ON FAS.FLUXOESID = FES_ROD.ID   INNER JOIN NUCLEUS.FLUXOMERCADORIA FME ON FME.ID = FAS.FLUXOMERCADORIAID  ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.MERCADORIA MER ON MER.ID=FME.MERCADORIAID ");
		lSqInnerQuery.append("WHERE OM.ID = :OPERACAOMODALID AND MER.CARGA IN (:CARGAS) AND FME.TIPOES=1 ");
		lSqInnerQuery.append(" GROUP BY MER.ID, fme.id, CASE WHEN (MER.CARGA=2 OR MER.CARGA=3) THEN FME.QTD ELSE 0 END ");
		
		StringBuilder lSqlOutterQuery = new StringBuilder("SELECT SUM(PLR) AS TOTAL FROM (" + lSqInnerQuery.toString() + ") A ");
		StringBuilder lSqlOutterCond = new StringBuilder("WHERE 1 = 1 ");
		
		if(prClienteId != null || prOperadorId != null || prGMId != null) {
			lSqlOutterQuery.append("INNER JOIN NUCLEUS.GMM GMM ON GMM.MERCADORIAID = A.MERCADORIAID ");			
			lSqlOutterQuery.append("INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.ID = GMM.GRUPOMERCADORIAID ");
			
			if(prClienteId != null) {
				lSqlOutterCond.append("AND GM.CLIENTEID = :CLIENTEID ");
	        }
			
			if(prOperadorId != null) {
				lSqlOutterQuery.append("INNER JOIN NUCLEUS.OPERACAOJANELA OJ ON OJ.GRUPOMERCADORIAID = GM.ID ");
				lSqlOutterCond.append("AND OJ.OPERACAOMODALID = :OPERACAOMODALID AND OJ.OPERADORMODALID = :OPERADORID ");
	        }
			
			if(prGMId != null) {
				lSqlOutterCond.append("AND GM.ID = :GMID ");
	        }
		}

        SQLQuery lQuery = aSession.createSQLQuery(lSqlOutterQuery.toString() + lSqlOutterCond);       
       
        lQuery.setParameter("OPERACAOMODALID", prOperacaoModalId);
        lQuery.setParameterList("CARGAS", prCargas);
               
        if(prClienteId != null)
        	lQuery.setParameter("CLIENTEID", prClienteId);
    
        if(prOperadorId != null)
        	lQuery.setParameter("OPERADORID", prOperadorId);
    
        if(prGMId != null)
        	lQuery.setParameter("GMID", prGMId);
        
        BigDecimal lResult = (BigDecimal) lQuery.uniqueResult();
        
        if(lResult == null)
        	lResult = BigDecimal.ZERO;
        
        return lResult; 
    }
	
	public BigDecimal getNonMechanizedNetWeight(Long prOperacaoModalId, Long prClienteId, Long prGMId) {
		StringBuilder lSqInnerQuery = new StringBuilder("SELECT MER.ID AS MERCADORIAID, CASE WHEN MER.CARGA IN (2,3) THEN FME.QTD ELSE 0 END AS PLR ");
		lSqInnerQuery.append(" FROM NUCLEUS.OPERACAOMODAL OM ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.OPERACAOJANELA OJ ON OJ.OPERACAOMODALID = OM.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOES FES ON FES.OPERACAOJANELAID = OJ.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOES FES_ROD ON FES_ROD.TRANSPORTEMOVIMENTOIDTRA = FES.TRANSPORTEMOVIMENTOIDTRA AND FES_ROD.MERCADORIAID = FES.MERCADORIAID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOANALISE FAS ON FAS.FLUXOESID = FES_ROD.ID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.FLUXOMERCADORIA FME ON FME.ID = FAS.FLUXOMERCADORIAID ");
		lSqInnerQuery.append("  INNER JOIN NUCLEUS.MERCADORIA MER ON MER.ID=FME.MERCADORIAID ");
		lSqInnerQuery.append("WHERE OM.ID = :OPERACAOMODALID AND FME.TIPOES = 1 ");
		lSqInnerQuery.append(" GROUP BY MER.ID, FME.ID, CASE WHEN MER.CARGA IN (2,3) THEN FME.QTD ELSE 0 END ");
		
		StringBuilder lSqlOutterQuery = new StringBuilder("SELECT SUM(PLR) AS TOTAL FROM (" + lSqInnerQuery.toString() + ") A ");
		StringBuilder lSqlOutterCond = new StringBuilder("WHERE 1 = 1 ");
		if(prClienteId != null || prGMId != null) {
			lSqlOutterQuery.append("INNER JOIN NUCLEUS.GMM GMM ON GMM.MERCADORIAID = A.MERCADORIAID ");			
			lSqlOutterQuery.append("INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.ID = GMM.GRUPOMERCADORIAID ");
			if(prClienteId != null)
				lSqlOutterCond.append("AND GM.CLIENTEID = :CLIENTEID ");
			if(prGMId != null) 
				lSqlOutterCond.append("AND GM.ID = :GMID ");
		}

		SQLQuery lQuery = aSession.createSQLQuery(lSqlOutterQuery.toString() + lSqlOutterCond);
		lQuery.setParameter("OPERACAOMODALID", prOperacaoModalId);
			   
		if(prClienteId != null)
			lQuery.setParameter("CLIENTEID", prClienteId);

		if(prGMId != null)
			lQuery.setParameter("GMID", prGMId);
		
		BigDecimal lResult = (BigDecimal) lQuery.uniqueResult();
		
		if(lResult == null)
			lResult = BigDecimal.ZERO;
		
		return lResult; 
	}
	
	/**
	 * @deprecated Use {@link getNonMechanizedNetWeight()} instead.
	 */
	@Deprecated(since = "1.12.5")
	public BigDecimal getPesoLiquidoFromPesagens(Long prViagemId, Long prClienteId, Long prGMId, Date prAtracacao, Date prDesatracacao, Long prMercadoriaId) {		      
        StringBuilder lSql = new StringBuilder("SELECT SUM(B.PLIQUIDO) AS SOMA FROM EMAP.BILHETEPESAGEM B ");
        lSql.append("WHERE B.NAVIOMOVIMENTOID = :VIAGEMID AND B.DATACOLETOR BETWEEN :ATRACACAO AND :DESATRACACAO ");
        
        if(prClienteId != null) {
        	lSql.append("AND B.CLIENTEID = :CLIENTEID ");
        }
    
        if(prGMId != null) {
        	lSql.append("AND B.PRODUTOID = :GMID ");
        }
        
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        
        lQuery.setParameter("VIAGEMID", prViagemId);
        lQuery.setParameter("ATRACACAO", prAtracacao);
        lQuery.setParameter("DESATRACACAO", prDesatracacao);
        
        if(prClienteId != null) {
        	lQuery.setParameter("CLIENTEID", prClienteId);
        }
     
        if(prGMId != null) {
        	lQuery.setParameter("GMID", prGMId);
        }
        
        BigDecimal lResult = (BigDecimal)lQuery.uniqueResult();
              
        if(lResult == null)
        	lResult = BigDecimal.ZERO;
        
        return lResult;        
    }
		
	public List<BigDecimal> getClienteFatIdFromCargaGeralOuSolta(Long prGMId, Long prClientePagOldId) {		      
        StringBuilder lSql = new StringBuilder("SELECT E.CLIENTEIDFIN FROM NUCLEUS.DOCUMENTAL E WHERE E.ID = ");
        lSql.append("(SELECT MAX(A.ID) FROM NUCLEUS.DOCUMENTAL A INNER JOIN NUCLEUS.DOCUMENTALM B ON A.ID = B.DOCUMENTALID ");
        lSql.append("INNER JOIN NUCLEUS.MERCADORIA C ON C.ID = B.MERCADORIAID INNER JOIN NUCLEUS.GMM D ON D.MERCADORIAID = C.ID ");
        lSql.append("WHERE D.GRUPOMERCADORIAID = :GMID)");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("GMID", prGMId);        
        return lQuery.list();        
    }	

	public List<BigDecimal> getClienteFatIdFromGranelSolidoOuLiquido(Long prGMId, Long prClientePagOldId) {		      
        StringBuilder lSql = new StringBuilder("SELECT D.CLIENTEIDFIN FROM NUCLEUS.DOCUMENTAL D WHERE D.ID = ");
        lSql.append("(SELECT MAX(C.ID) FROM NUCLEUS.GRUPOMERCADORIA A INNER JOIN NUCLEUS.DOCUMENTALGM B ON A.ID = B.GRUPOMERCADORIAID ");
        lSql.append("INNER JOIN NUCLEUS.DOCUMENTAL C ON C.ID = B.DOCUMENTALID WHERE A.ID = :GMID)");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("GMID", prGMId);       
        return lQuery.list();        
    }
	
	public ClientesBillDTO getClientesBillContainer(Long prMercadoriaId) {		      
		StringBuilder lSql = new StringBuilder("SELECT D.CLIENTEID clienteId, F.ID clienteFinId, F.IDOO clienteFinIdoo, F.NOME clienteFinNome ");
        lSql.append("FROM NUCLEUS.DOCUMENTAL A INNER JOIN NUCLEUS.DOCUMENTALM B ON B.DOCUMENTALID = A.ID INNER JOIN NUCLEUS.GMM C ON C.MERCADORIAID = B.MERCADORIAID ");
        lSql.append("INNER JOIN NUCLEUS.GRUPOMERCADORIA D ON D.ID = C.GRUPOMERCADORIAID ");
        lSql.append("INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL F ON F.ID = A.CLIENTEIDFIN ");
        lSql.append("WHERE B.MERCADORIAID = :MERCID ORDER BY B.MERCADORIAID DESC");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("MERCID", prMercadoriaId);
        
        lQuery.addScalar("clienteId");
        lQuery.addScalar("clienteFinId");
        lQuery.addScalar("clienteFinIdoo");
        lQuery.addScalar("clienteFinNome");
        
        lQuery.setMaxResults(1);
        lQuery.setResultTransformer(Transformers.aliasToBean(ClientesBillDTO.class));
        ClientesBillDTO lResult = (ClientesBillDTO) lQuery.uniqueResult();       
        return lResult;             
    }

	public Long getClienteFatIdFromPedidoAtracacao(Long prViagemId, Long prTarifaId, Long prClienteId) {		      
        StringBuilder lSql = new StringBuilder("SELECT TPA.CLIENTEFATURAMENTOID FROM EMAP.TARIFAPEDIDOATRACACAO TPA ");
        lSql.append("INNER JOIN EMAP.PEDIDOATRACACAO PA ON PA.ID = TPA.PEDIDOATRACACAOID ");
        lSql.append("WHERE PA.NAVIOMOVIMENTOID = :VIAGEMID AND TPA.TARIFAPORTUARIAID = :TARIFAID AND TPA.CLIENTEID = :CLIENTEID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("VIAGEMID",  prViagemId); //332939 
        lQuery.setParameter("TARIFAID",  prTarifaId); //84
        lQuery.setParameter("CLIENTEID", prClienteId);//982
        lQuery.setMaxResults(1);
        Object lObject = lQuery.uniqueResult();
        Long lResult = (lObject == null)? prClienteId : Long.parseLong(lObject.toString()); 
        return lResult;        
    }	
	
	public List<Apontamento> findApontamentosFromNota(Long prNotaCobrancaId) {
        StringBuilder lSql = new StringBuilder("SELECT ap FROM Apontamento ap, ItemCobranca it ");
        lSql.append("where it.apontamentoId = ap.id and it.notaCobrancaId = :notaCobrancaId");       
        Query lQuery = aSession.createQuery(lSql.toString());
        lQuery.setParameter("notaCobrancaId", prNotaCobrancaId == null ? 0 : prNotaCobrancaId);       
        return lQuery.list();
    }
	
	public List<ItemCobranca> findItensCobrancaFromNota(Long prNotaCobrancaId) {
        StringBuilder lSql = new StringBuilder("SELECT I.* FROM BILL.ITEMCOBRANCA I ");
        lSql.append("INNER JOIN BILL.NOTACOBRANCA N ON N.ID = I.NOTACOBRANCAID WHERE N.ID = :NOTACOBRANCAID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("NOTACOBRANCAID", prNotaCobrancaId == null ? 0 : prNotaCobrancaId);
        lQuery.addEntity(ItemCobranca.class);
        return lQuery.list();
    }
	
	public NavioMovimento findTransporteMovimentoFromNota(Long prNotaCobrancaId) {
        StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("SELECT nm FROM NavioMovimento nm, Apontamento ap, ");
        lStrQuery.append("ItemCobranca it, NotaCobranca nt ");
        lStrQuery.append("where nm.id = ap.transporteMovimentoId and ap.id = it.apontamentoId ");
        lStrQuery.append("and nt.id = it.notaCobrancaId and nt.id = :notaCobrancaId");
        Query lQuery = aSession.createQuery(lStrQuery.toString());
        lQuery.setLong("notaCobrancaId", prNotaCobrancaId);
        List<NavioMovimento> lList = lQuery.list();
        NavioMovimento lResult = null; 
        if(lList.size() > 0)
        	lResult = lList.get(0);
        return lResult;
    }
	
	public FluxoGrupo findBercoFromViagem(Long prViagemId) {		
        StringBuilder lSql = new StringBuilder("SELECT F.* FROM NUCLEUS.FLUXOGRUPO F ");
        lSql.append("INNER JOIN NUCLEUS.OPERACAOMODAL O ON O.FLUXOGRUPOID = F.ID ");
        lSql.append("INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO T ON T.ID = O.TRANSPORTEMOVIMENTOID ");
        lSql.append("WHERE T.ID = :VIAGEMID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.addEntity(FluxoGrupo.class);
        lQuery.setParameter("VIAGEMID", prViagemId);        
        List<FluxoGrupo> list = lQuery.list();
        FluxoGrupo lResult = null;
        if(list.size() > 0)
        	lResult = list.get(0);        
        return lResult;
    }

	public String findGraneisFromViagem(Long prViagem) {	
        StringBuilder lSql = new StringBuilder("SELECT LISTAGG(TMP.MARCA, '/')  WITHIN GROUP (ORDER BY TMP.MARCA DESC) FROM ");
        lSql.append("(SELECT DISTINCT (UPPER(GR.MARCA)) AS MARCA FROM NUCLEUS.GMM GMM ");
        lSql.append("INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.ID = GMM.GRUPOMERCADORIAID ");
        lSql.append("INNER JOIN NUCLEUS.MERCADORIA M ON M.ID = GMM.MERCADORIAID ");
        lSql.append("INNER JOIN NUCLEUS.GRANEL GR ON GR.ID = M.ID ");
        lSql.append("WHERE GM.TRANSPORTEMOVIMENTOID = :VIAGEMID) TMP ");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());        
        lQuery.setParameter("VIAGEMID", prViagem);
        List<String> list = lQuery.list();
        if(list.size() > 0)
        	return list.get(0);
        return "";
    }
	
	public PropriedadeEvento findPropriedadeByEventoEChave(Long prApontamentoId, String prChave) {
        StringBuilder lSql = new StringBuilder("SELECT P.* FROM ABM.PROPRIEDADEEVENTO P WHERE P.VALOR <> '0' ");
        lSql.append("AND P.EVENTOID = :APONTAMENTOID AND P.CHAVE LIKE :CHAVE");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("APONTAMENTOID", prApontamentoId);
        lQuery.setParameter("CHAVE", prChave + "%");
        lQuery.addEntity(PropriedadeEvento.class);
        List<PropriedadeEvento> list = lQuery.list();
        PropriedadeEvento lResult = null;
        if(list.size() > 0)
        	lResult = list.get(0);        
        return lResult;
    }
		
	public boolean hasOperadorStartsWithParams(Long prViagemId, String prNome) {
        StringBuilder lSql = new StringBuilder("SELECT COUNT(0) FROM NUCLEUS.OPERACAOMODAL OPM ");
        lSql.append("INNER JOIN NUCLEUS.OPERACAOJANELA OPJ ON OPJ.OPERACAOMODALID = OPM.ID ");
        lSql.append("INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL OO ON OO.ID = OPJ.OPERADORMODALID ");
        lSql.append("WHERE OPM.TRANSPORTEMOVIMENTOID = :VIAGEMID AND UPPER(OO.NOME) LIKE :NOME");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("VIAGEMID", prViagemId);
        lQuery.setParameter("NOME", "%" +prNome + "%");
        Integer lCount = Integer.parseInt(lQuery.uniqueResult().toString());
        return lCount > 0;
    }
	
	public boolean isViagemDeContainer(Long prViagemId) {
        StringBuilder lSql = new StringBuilder("SELECT COUNT(0) FROM NUCLEUS.GRUPOMERCADORIA A ");
        lSql.append("INNER JOIN NUCLEUS.GMM B ON B.GRUPOMERCADORIAID = A.ID ");
        lSql.append("INNER JOIN NUCLEUS.MERCADORIA C ON C.ID = B.MERCADORIAID ");
        lSql.append("WHERE C.CARGA IN (0,1) AND A.TRANSPORTEMOVIMENTOID = :VIAGEMID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("VIAGEMID", prViagemId);
        Integer lCount = Integer.parseInt(lQuery.uniqueResult().toString());
        return lCount > 0;
    }
	
	public boolean hasViagemLinhaServico(Long prViagemId) {
        StringBuilder lSql = new StringBuilder("SELECT COUNT(0) FROM NUCLEUS.TRANSPORTEMOVIMENTO WHERE ID = :VIAGEMID AND LINHASERVICOID IS NOT NULL");       
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("VIAGEMID", prViagemId);
        Integer lCount = Integer.parseInt(lQuery.uniqueResult().toString());
        return lCount > 0;
    }
	
	public List<BigDecimal> getManobrasDaOperacao(Long prViagemId, Date prAtracacao, Date prDesatracacao) {      
        StringBuilder lSql = new StringBuilder("SELECT A.TIPOMANOBRA FROM EMAP.MARCACAOMANOBRA A INNER JOIN EMAP.PEDIDOATRACACAO B ON ");
        lSql.append("A.PEDIDOATRACACAOID = B.ID WHERE A.ESTADO = 5 AND B.NAVIOMOVIMENTOID = :VIAGEMID ");
        lSql.append("AND A.EFETIVACAOMANOBRA BETWEEN :ATRACACAO AND :DESATRACACAO ");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());              
        lQuery.setParameter("VIAGEMID", prViagemId);        
        lQuery.setParameter("ATRACACAO", prAtracacao);        
        lQuery.setParameter("DESATRACACAO", prDesatracacao);        
        return lQuery.list();        
    }
	
	public PlanoAtracacaoDTO getPlanoAtracacao(Long prOperacaoModalId) {
		StringBuilder lSql = new StringBuilder("SELECT PA.OPERACAOMODALID as operacaoId, PA.ACORDO as acordo, PA.MINPLANEJADOS as planejadas, ");
		lSql.append("NVL(PA.MINEXCLUDENTES,0) as excludentes FROM EMAP.PLANOATRACACAO PA WHERE PA.OPERACAOMODALID = :OPERACAOMODALID");
		
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());       
        lQuery.setParameter("OPERACAOMODALID", prOperacaoModalId);
     
        lQuery.addScalar("operacaoId");
        lQuery.addScalar("planejadas");
        lQuery.addScalar("excludentes");
        lQuery.addScalar("acordo");
        
        lQuery.setResultTransformer(Transformers.aliasToBean(PlanoAtracacaoDTO.class));        
        List list = lQuery.list();
        
        PlanoAtracacaoDTO lResult = null;        
        if(list.size() > 0)
        	lResult = (PlanoAtracacaoDTO) list.get(0);
        
        return lResult;
    }
	
	public List<Mercadoria> findContainersSaidos2(Date prDataIni, Date prDataFim) {		
		String lQueryCmd = "SELECT A.* FROM NUCLEUS.MERCADORIA A WHERE A.CARGA IN (0, 1) AND A.SAIDA BETWEEN :DATAINI AND :DATAFIM AND NOT EXISTS ";
		lQueryCmd += "(SELECT 1 FROM BILL.APONTAMENTO B WHERE B.SERVICOFINANCEIROID IN (170, 250) AND B.MERCADORIAID = A.ID) ORDER BY A.ENTRADA, A.CARGA ASC";				
		SQLQuery lQuery = aSession.createSQLQuery(lQueryCmd);
        lQuery.addEntity(Mercadoria.class);
        lQuery.setParameter("DATAINI", prDataIni);
        lQuery.setParameter("DATAFIM", prDataFim);       
        return lQuery.list();
	}
	
	public List<Mercadoria> findContainersSaidos(Date prDataIni, Date prDataFim) {		
		String lQueryCmd = "select m from nucleus.Mercadoria m where m.carga in (0, 1) and m.saida is not null and m.saida between :dataIni and :dataFim ";
		lQueryCmd += "and not exists (from Apontamento a where a.servicoFinanceiroId in (170, 250) and a.mercadoriaId = m.id and a.cancelamento is null) order by m.entrada, m.carga asc";
        Query lQuery = aSession.createQuery(lQueryCmd);
        lQuery.setParameter("dataIni", prDataIni);
        lQuery.setParameter("dataFim", prDataFim);       
        return lQuery.list();
	}
	
	public int getTipoCargaViagem(Long prViagemId) {			
        StringBuilder lSql = new StringBuilder("SELECT CASE M.CARGA WHEN 5 THEN 6 WHEN 4 THEN 5 WHEN 0 THEN 4 WHEN 1 THEN 3 WHEN 3 THEN 2 ELSE 1 END AS ORDEM ");
		lSql.append("FROM NUCLEUS.GMM GMM INNER JOIN NUCLEUS.GRUPOMERCADORIA GM ON GM.ID = GMM.GRUPOMERCADORIAID ");
		lSql.append("INNER JOIN NUCLEUS.MERCADORIA M ON M.ID = GMM.MERCADORIAID WHERE GM.TRANSPORTEMOVIMENTOID = :VIAGEMID ORDER BY 1 DESC");		
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("VIAGEMID", prViagemId);
        lQuery.setMaxResults(1);        
        Object lResult = lQuery.uniqueResult();   
        return lResult == null ? 0 : Integer.parseInt(lResult.toString());
    }
	
	public PropriedadeEvento findMercadoriaByApontamento(Long prApontamentoId, String prChave) {
        StringBuilder lSql = new StringBuilder("SELECT P.* FROM ABM.PROPRIEDADEEVENTO P WHERE P.VALOR <> '0' ");
        lSql.append("AND P.EVENTOID = :APONTAMENTOID AND P.CHAVE LIKE :CHAVE");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("APONTAMENTOID", prApontamentoId);
        lQuery.setParameter("CHAVE", prChave + "%");
        lQuery.addEntity(PropriedadeEvento.class);
        List<PropriedadeEvento> list = lQuery.list();
        PropriedadeEvento lResult = null;
        if(list.size() > 0)
        	lResult = list.get(0);        
        return lResult;
    }
	
	public boolean isMercadoriaTransbordo(Long prApontamentoId) {
        StringBuilder lSql = new StringBuilder("SELECT COUNT(0) FROM NUCLEUS.MERCADORIA A ");
        lSql.append("INNER JOIN NUCLEUS.GMM B ON B.MERCADORIAID = A.ID ");
        lSql.append("INNER JOIN BILL.APONTAMENTO C ON C.GRUPOMERCADORIAID = B.GRUPOMERCADORIAID ");
        lSql.append("INNER JOIN NUCLEUS.TIPOMOVIMENTO D ON D.ID = A.TIPOMOVIMENTOID ");
        lSql.append("WHERE D.SIGLA = 'TGL' AND C.ID = :APONTAMENTOID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("APONTAMENTOID", prApontamentoId);       
        Integer lCount = Integer.parseInt(lQuery.uniqueResult().toString());
        return lCount > 0;
    }
	
	public TmvOpmDTO getTmvOpmFromMercadoria(Long prMercId) {			
		StringBuilder lSql = new StringBuilder("SELECT NVL(B.ID, 8657) as opmId, A.TRANSPORTEMOVIMENTOID as tmvId FROM NUCLEUS.GRUPOMERCADORIA A ");
		lSql.append("LEFT JOIN NUCLEUS.OPERACAOMODAL B ON B.TRANSPORTEMOVIMENTOID = a.TRANSPORTEMOVIMENTOID ");
		lSql.append("INNER JOIN NUCLEUS.GMM C ON C.GRUPOMERCADORIAID = A.ID WHERE C.MERCADORIAID = :MERCID ORDER BY 2 DESC");
			
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("MERCID", prMercId);
        
        lQuery.addScalar("opmId");
        lQuery.addScalar("tmvId");
        lQuery.setResultTransformer(Transformers.aliasToBean(TmvOpmDTO.class));        
        lQuery.setMaxResults(1);
        
        TmvOpmDTO lResult = (TmvOpmDTO)lQuery.uniqueResult();
        return lResult;
    }
	
	public List<TotalServicoDTO> getTotalServicoFinanceiroPorOperacao(Long prOperacaoId) {
		StringBuilder lSql = new StringBuilder("SELECT B.SERVICOFINANCEIROID AS servicoId, SUM(A.VALOR) AS total ");
		lSql.append("FROM BILL.ITEMCOBRANCA A INNER JOIN BILL.APONTAMENTO B ON B.ID = A.APONTAMENTOID ");
		lSql.append("WHERE B.SERVICOFINANCEIROID NOT IN (155, 170, 250) AND B.OPERACAOMODALID = :OPERACAOMODALID GROUP BY B.SERVICOFINANCEIROID");
	    SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());               
        lQuery.setParameter("OPERACAOMODALID", prOperacaoId);        
        lQuery.addScalar("servicoId");
        lQuery.addScalar("total");
        lQuery.setResultTransformer(Transformers.aliasToBean(TotalServicoDTO.class));
        return lQuery.list();
    }
	
	public List<ConfigServicoComercialDTO> getConfigServicosComerciais() {

	    StringBuilder lSql = new StringBuilder("SELECT A.ID AS servicoComercialId, ");
	    lSql.append("A.SERVICOFINANCEIROID AS servicoFinanceiroId, B.CONSTANTE AS constante ");
	    lSql.append("FROM BILL.SERVICOCOMERCIAL A ");
	    lSql.append("INNER JOIN NUCLEUS.SERVICO B ON B.ID = A.SERVICOFINANCEIROID ");
	    lSql.append("INNER JOIN BILL.TABELACOMERCIAL C ON C.ID = A.TABELACOMERCIALID ");
	    lSql.append("WHERE C.ESTADO = 1");

	    SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

	    lQuery.addScalar("servicoComercialId");
	    lQuery.addScalar("servicoFinanceiroId");
	    lQuery.addScalar("constante");

	    lQuery.setResultTransformer(
	        Transformers.aliasToBean(ConfigServicoComercialDTO.class)
	    );

	    return lQuery.list();
	}
	
	public InfoDocumentalMercadoriaDTO getInfoDocumentalMercadoria(Mercadoria prMercadoria) {
		StringBuilder lSql = new StringBuilder();
		
			lSql.append("SELECT d.documento AS documental, des.id as despachanteId, des.nome AS despachante, ");
		lSql.append("cous.name AS usuarioCreated, navio.nome || ' - ' || tmn.nromovimp AS navioViagem, gm.nrogrupo AS grupoMercadoria ");		
		lSql.append(" FROM nucleus.documentalm dm ");
		lSql.append(" INNER join nucleus.documental d on d.id=dm.documentalid ");
		lSql.append(" INNER join ABM.processoocorrencia poc on poc.id=d.id ");
		lSql.append(" LEFT join NUCLEUS.organizacaooperacional des on des.id = d.despachanteid ");
		lSql.append(" INNER join core.couser cous on cous.id = poc.couseridcre ");
		lSql.append(" INNER join nucleus.gmm on gmm.mercadoriaid= dm.mercadoriaid ");
		lSql.append(" INNER join nucleus.grupomercadoria gm on gm.id= gmm.grupomercadoriaid ");
		lSql.append(" INNER join nucleus.transportemovimento tmn on tmn.id=gm.transportemovimentoid ");
		lSql.append(" INNER join nucleus.transporte navio on navio.id=tmn.transporteid ");
		lSql.append(" where dm.mercadoriaid= :MERCADORIAID");
		
	    SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());               
        lQuery.setParameter("MERCADORIAID", prMercadoria.getId());   
        lQuery.addScalar("documental");
        lQuery.addScalar("despachanteId");
        lQuery.addScalar("despachante");
        lQuery.addScalar("usuarioCreated");
        lQuery.addScalar("navioViagem");
        lQuery.addScalar("grupoMercadoria");
        lQuery.setResultTransformer(Transformers.aliasToBean(InfoDocumentalMercadoriaDTO.class));
        lQuery.setMaxResults(1);
        return (InfoDocumentalMercadoriaDTO) lQuery.uniqueResult();
    }
	
	public boolean updateNotaEspelho(NotaEspelho prNotaEspelho) {
        String lStrQuery = "UPDATE BILL.NOTAESPELHO SET NUMERONF = :NUMERONF, TAGS = :MSGERR, OBSERVACAO = :MSGERR";
        
        if(prNotaEspelho.getErroRetornoERP() != null) {
        	lStrQuery += ", ERRORETORNOERP = :DATAERRO";
        }else {
        	lStrQuery += ", ERRORETORNOERP = NULL";
        }
        
        lStrQuery += " WHERE ID = :ID";

        Query lQuery = aSession.createSQLQuery(lStrQuery);       
        lQuery.setParameter("NUMERONF", prNotaEspelho.getNumeroNF());      
        lQuery.setParameter("MSGERR",   prNotaEspelho.getTags());
        lQuery.setParameter("ID",       prNotaEspelho.getId());
   
        if(prNotaEspelho.getErroRetornoERP() != null)
        	lQuery.setParameter("DATAERRO", prNotaEspelho.getErroRetornoERP());
        
        updateProcessoOcorrencia(prNotaEspelho.getId(), prNotaEspelho.getErroRetornoERP() != null);
        
        return lQuery.executeUpdate() > 0;
    }
	
	public boolean updateProcessoOcorrencia(Long prId, boolean erro) {
		String lStrQuery = "UPDATE ABM.PROCESSOOCORRENCIA SET ESTADO = :ESTADO WHERE ID = :ID";
		Query lQuery = aSession.createSQLQuery(lStrQuery);
		lQuery.setParameter("ID", prId);
		lQuery.setParameter("ESTADO", erro ? NotaEspelho.KDEstado.kdCriticada.ordinal(): NotaEspelho.KDEstado.kdEmitida.ordinal());      
		return lQuery.executeUpdate() > 0;
	}

	public boolean updateNotaCobranca(NotaCobranca prNotaCobranca) {
        String lStrQuery = "UPDATE BILL.NOTACOBRANCA SET ESTADO = :ESTADO, NUMERONF = :NUMERONF, UPDATED = :UPDATED WHERE ID = :ID";
        Query lQuery = aSession.createSQLQuery(lStrQuery);
        lQuery.setParameter("ESTADO",   prNotaCobranca.getEstado().ordinal());
        lQuery.setParameter("NUMERONF", prNotaCobranca.getNumeroNF());
        lQuery.setParameter("UPDATED",  prNotaCobranca.getUpdated());       
        lQuery.setParameter("ID",       prNotaCobranca.getId());        
        return lQuery.executeUpdate() > 0;
    }
	
	public boolean isContainerDTA(Long prMercId) {			
        StringBuilder lSql = new StringBuilder("SELECT A.TRANSPORTEID FROM NUCLEUS.TRANSPORTEMOVIMENTO A ");
		lSql.append("INNER JOIN NUCLEUS.GRUPOMERCADORIA B ON B.TRANSPORTEMOVIMENTOID = A.ID ");
		lSql.append("INNER JOIN NUCLEUS.GMM C ON C.GRUPOMERCADORIAID = B.ID WHERE C.MERCADORIAID = :MERCID");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("MERCID", prMercId);
        lQuery.setMaxResults(1);        
        BigDecimal lResult = (BigDecimal)lQuery.uniqueResult();
        return lResult != null && lResult.longValue() == ConstantBILLEmap.DTA_TRANSPORTE_ID ;
    }
	
	public boolean isAtracacaoContraBordo(Long prOperacaoModalId) {
        StringBuilder lSql = new StringBuilder("SELECT COUNT(0) FROM NUCLEUS.OPERACAOMODAL OM ");
        lSql.append("INNER JOIN NUCLEUS.FLUXOGRUPO FG ON FG.ID = OM.FLUXOGRUPOID ");
        lSql.append("WHERE OM.ID = :OPERACAOMODALID AND FG.NOME LIKE 'B___B'");
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.setParameter("OPERACAOMODALID", prOperacaoModalId);
        Integer lCount = Integer.parseInt(lQuery.uniqueResult().toString());
        return lCount > 0;
    }
	
    public List<String> getDocumentosDaViagem(Long prNotaCobrancaId) {
		String lStrQuery = "SELECT D.SIGLA || ' - ' || LISTAGG(DISTINCT A.DOCUMENTO, ', ') "
				+ "WITHIN GROUP(ORDER BY A.ID, A.DOCUMENTO) AS DOCUMENTOS FROM NUCLEUS.DOCUMENTAL A "
				+ "INNER JOIN NUCLEUS.DOCUMENTALGM B ON B.DOCUMENTALID = A.ID "
				+ "INNER JOIN NUCLEUS.GRUPOMERCADORIA C ON C.ID = B.GRUPOMERCADORIAID "
				+ "INNER JOIN NUCLEUS.TIPODOCUMENTO D ON D.ID = A.TIPODOCUMENTOID "
				+ "INNER JOIN BILL.APONTAMENTO E ON E.TRANSPORTEMOVIMENTOID = C.TRANSPORTEMOVIMENTOID "
				+ "INNER JOIN BILL.ITEMCOBRANCA F ON F.APONTAMENTOID = E.ID "
				+ "WHERE F.NOTACOBRANCAID = :NOTAID GROUP BY D.SIGLA";
        Query lQuery = aSession.createSQLQuery(lStrQuery);
        lQuery.setParameter("NOTAID", prNotaCobrancaId);     
        List<String> lResult = lQuery.list();
        return lResult;
	}
	
}