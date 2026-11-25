package tosp.plugin.programacaonavio.generic.getin.model;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoMovimento;

public class GetinSpecification extends CoSpecification<Getin>{
	
    private TransporteMovimento transporteMovimentoParaAtualizar = null;
    private TransporteMovimento transporteMovimentoSaidaEfetiva = null;

    public GetinSpecification(CoContextExecution prCoContextExecution,String prTransactionName) {
		super(prCoContextExecution, Getin.class, prTransactionName);
	}
	
	public Integer somaQtdGranel(CoQueryObjectDynamic prCQOD) {
		Long granelId = prCQOD.getAsLong(Getin.class.getSimpleName(), "granelId");
		Long qtd = prCQOD.getAsLong(Getin.class.getSimpleName(), "qtd");
		
        StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("update nucleus.mercadoria set qtd = qtd + :qtd, qtdentrado = qtdentrado + :qtd ");
        lStrQuery.append("where id = :granelId");

        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());

        lQuery.setParameter("granelId", granelId);
        lQuery.setParameter("qtd", qtd);

        return lQuery.executeUpdate();
	}
	
	public Integer corrigirEntradaDuplicadaPan(CoQueryObjectDynamic prCQOD) {
		//String nomeTransporte = prCQOD.getAsString(Getin.class.getSimpleName(), "nomeTransporte");
		
		String nomeTransporte = prCQOD.getAsString(aFilter, "nomeTransporte");
		
		StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("SELECT DISTINCT tm FROM TransporteMovimento tm, TransporteMovimento tm2 ");
        lStrQuery.append(" WHERE tm.nomeTransporte = tm2.nomeTransporte AND tm.chegada = tm2.chegada AND tm.id != tm2.id");
        lStrQuery.append(" AND (tm.saida IS NULL OR tm2.saida IS NULL) AND tm.nomeTransporte = :nomeTransporte");

        Query lQuery = aSession.createQuery(lStrQuery.toString());
        lQuery.setParameter("nomeTransporte", nomeTransporte);
      
        @SuppressWarnings("unchecked")
		List<TransporteMovimento> entradasDuplicada = lQuery.list();

        if (entradasDuplicada.size() != 2) {
        	return 0;
        }
        
        for (TransporteMovimento transp: entradasDuplicada) {        	
			if (transp.getSaida() != null) {
				transporteMovimentoSaidaEfetiva = transp;				
			} else {
				transporteMovimentoParaAtualizar = transp;
			}
		}
        
        if (transporteMovimentoSaidaEfetiva == null || transporteMovimentoParaAtualizar == null) {
        	return 0;
        }
        
        if (atualizarTransporteMovimento() > 0) {
        	return atualizarCarrierIdSai();      	
        }
        
        return 0;
	}
	
	private int atualizarTransporteMovimento() {
		
	 	StringBuilder lStrQuery2 = new StringBuilder();
        lStrQuery2.append("UPDATE nucleus.transportemovimento TM SET TM.ESTADO = ?, TM.SAIDA = ? WHERE TM.id = ?");

        SQLQuery lQuery2 = aSession.createSQLQuery(lStrQuery2.toString());
        
        lQuery2.setParameter(0, transporteMovimentoSaidaEfetiva.getEstado().ordinal());
        lQuery2.setParameter(1, transporteMovimentoSaidaEfetiva.getSaida());
        lQuery2.setParameter(2, transporteMovimentoParaAtualizar.getId());
        
        return lQuery2.executeUpdate();				
	}
	
	private int atualizarCarrierIdSai() {
        VeiculoMovimento veiculoMovimentoCarrierSaiPreenchido = getVeiculoMovimentoCarrierSaiPreenchido();
        
        if (veiculoMovimentoCarrierSaiPreenchido.getCarrierIdSai() == null) {
        	return 0;
        }
   
	 	StringBuilder lStrQuery2 = new StringBuilder();
        lStrQuery2.append("UPDATE nucleus.veiculomovimento VM SET VM.CARRIERIDSAI = ? WHERE VM.ID = ?");

        SQLQuery lQuery2 = aSession.createSQLQuery(lStrQuery2.toString());
     
        lQuery2.setParameter(0, veiculoMovimentoCarrierSaiPreenchido.getCarrierId());
        lQuery2.setParameter(1, transporteMovimentoParaAtualizar.getId());
		     
        return lQuery2.executeUpdate();		
	}
	
	private VeiculoMovimento getVeiculoMovimentoCarrierSaiPreenchido() {
     	StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("SELECT VM.* FROM NUCLEUS.VEICULOMOVIMENTO VM WHERE VM.ID = ?");
        
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        
        lQuery.setParameter(0, transporteMovimentoSaidaEfetiva.getId());
        lQuery.addEntity(VeiculoMovimento.class);
        
        VeiculoMovimento veiculoMovimento = (VeiculoMovimento) lQuery.uniqueResult();        
     	
        return veiculoMovimento;
	       
	}
	
	public int reabrirComposicao(CoQueryObjectDynamic prCQOD) {
		Long lComposicaoId = prCQOD.getAsLong(aFilter, "composicaoId");
        String lStrQuery = "UPDATE NUCLEUS.COMPOSICAO SET TERMINO = NULL, ESTADO = 1 WHERE ID = :COMPOSICAOID";        						  
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery);
        lQuery.setParameter("COMPOSICAOID", lComposicaoId);     
        return lQuery.executeUpdate();
    }
	
	public int reabrirLiberacao(CoQueryObjectDynamic prCQOD) {
		Long lLiberacaoId = prCQOD.getAsLong(aFilter, "liberacaoId"); 	
        
		String lStrQuery = "SELECT QTDPLANEJADO, QTDEXECUTADO FROM NUCLEUS.LIBERACAOES WHERE ID = :LIBERACAOID";        						  
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery);
        lQuery.setParameter("LIBERACAOID", lLiberacaoId);
        
        Object[] lTuple = (Object[]) lQuery.uniqueResult();
        BigDecimal lQtdPlanejado = new BigDecimal(lTuple[0].toString());
        BigDecimal lQtdExecutado = new BigDecimal(lTuple[1].toString());
        
        BigDecimal lResult = lQtdPlanejado.compareTo(lQtdExecutado) > 0 ? lQtdPlanejado : lQtdExecutado;
		
        lStrQuery = "UPDATE NUCLEUS.LIBERACAOES SET ESTADO = 2, ENCERRADO = NULL, QTDPLANEJADO = QTDPLANEJADO + :QTD WHERE ID = :LIBERACAOID";        						  
        lQuery = aSession.createSQLQuery(lStrQuery);
        
        lQuery.setParameter("LIBERACAOID", lLiberacaoId);
        lQuery.setParameter("QTD", lResult.intValue() + 10000);   
        return lQuery.executeUpdate();
    }
	
	@SuppressWarnings("unchecked")
	public String apagarNotasCobranca(CoQueryObjectDynamic prCQOD) {
		Long lOperacaoId = prCQOD.getAsLong(aFilter, "operacaoId");		
		
		StringBuilder lResult = new StringBuilder();
		int updateds = -1;
		
		SQLQuery lQuery = aSession.createSQLQuery("SELECT A.ID FROM BILL.APONTAMENTO A WHERE A.OPERACAOMODALID = :OPERACAOID");
        lQuery.setParameter("OPERACAOID", lOperacaoId);
        List<BigDecimal> lAptIds = lQuery.list();        
        lResult.append(lAptIds.size() + " APONTAMENTO(S) ENCONTRADO(S).<br/>");
        
        lQuery = aSession.createSQLQuery("SELECT DISTINCT C.NOTACOBRANCAID FROM BILL.ITEMCOBRANCA C WHERE C.APONTAMENTOID IN (:APTIDS)");
        lQuery.setParameterList("APTIDS", lAptIds);
        List<BigDecimal> lNotasIds = lQuery.list();  
        lResult.append(lNotasIds.size() + " NOTA(S) ENCONTRADA(S).<br/>");
                
        lQuery = aSession.createSQLQuery("DELETE FROM ABM.PROPRIEDADEEVENTO WHERE EVENTOID IN (:APTIDS)");
        lQuery.setParameterList("APTIDS", lAptIds);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM ABM.PROPRIEDADEEVENTO.<br/>");
        
        updateds = 0;
        if(!lNotasIds.isEmpty()) {
        	lQuery = aSession.createSQLQuery("DELETE FROM BILL.ITEMESPELHO WHERE NOTAESPELHOID IN (SELECT ID FROM BILL.NOTAESPELHO NE WHERE NE.NOTACOBRANCAID IN (:NOTAIDS))");
            lQuery.setParameterList("NOTAIDS", lNotasIds);
            updateds = lQuery.executeUpdate();	
        }        
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.ITEMESPELHO.<br/>");
        
        lQuery = aSession.createSQLQuery("DELETE FROM BILL.ITEMCOBRANCA WHERE APONTAMENTOID IN (:APTIDS)");
        lQuery.setParameterList("APTIDS", lAptIds);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.ITEMCOBRANCA.<br/>");
        
        updateds = 0;
        if(!lNotasIds.isEmpty()) {
        	lQuery = aSession.createSQLQuery("UPDATE BILL.NOTACOBRANCA SET NOTAESPELHOID = NULL WHERE ID IN (:NOTAIDS)");
        	lQuery.setParameterList("NOTAIDS", lNotasIds);
        	updateds = lQuery.executeUpdate();
        }
        lResult.append(updateds + " REGISTRO(S) ATUALIZADO(S) EM BILL.NOTACOBRANCA.<br/>");
        
        updateds = 0;
        if(!lNotasIds.isEmpty()) {
        	lQuery = aSession.createSQLQuery("DELETE FROM BILL.NOTAESPELHO WHERE NOTACOBRANCAID IN (:NOTAIDS)");
        	lQuery.setParameterList("NOTAIDS", lNotasIds);
        	updateds = lQuery.executeUpdate();
        }
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.NOTAESPELHO.<br/>");
        
        updateds = 0;
        if(!lNotasIds.isEmpty()) {
        	lQuery = aSession.createSQLQuery("DELETE FROM BILL.NOTACOBRANCA WHERE ID IN (:NOTAIDS)");
        	lQuery.setParameterList("NOTAIDS", lNotasIds);
        	updateds = lQuery.executeUpdate();
        }
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.NOTACOBRANCA.<br/>");
        
        lQuery = aSession.createSQLQuery("DELETE FROM BILL.APONTAMENTO WHERE ID IN (:APTIDS)");
        lQuery.setParameterList("APTIDS", lAptIds);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.APONTAMENTO.<br/>");
        
        lQuery = aSession.createSQLQuery("DELETE FROM ABM.EVENTO WHERE ID IN (:APTIDS)");
        lQuery.setParameterList("APTIDS", lAptIds);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM ABM.EVENTO.<br/>");
        
        return lResult.toString();
    }
	
	@SuppressWarnings("unchecked")
	public String apagarNotaCobrancaUnica(CoQueryObjectDynamic prCQOD) {
		Long lNotaCobrancaId = prCQOD.getAsLong(aFilter, "notaCobrancaId");
	
		StringBuilder lResult = new StringBuilder();
		int updateds = -1;
			
		SQLQuery lQuery = aSession.createSQLQuery("SELECT C.APONTAMENTOID FROM BILL.ITEMCOBRANCA C WHERE C.NOTACOBRANCAID = :NOTACOBRANCAID");
        lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        List<BigDecimal> lAptIds = lQuery.list();        
        lResult.append(lAptIds.size() + " APONTAMENTO(S) ENCONTRADO(S).<br/>");

        lQuery = aSession.createSQLQuery("DELETE FROM BILL.ITEMESPELHO WHERE NOTAESPELHOID IN (SELECT NE.ID FROM BILL.NOTAESPELHO NE WHERE NE.NOTACOBRANCAID = :NOTACOBRANCAID)");
        lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        updateds = lQuery.executeUpdate(); 
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.ITEMESPELHO.<br/>");
       
        lQuery = aSession.createSQLQuery("DELETE FROM BILL.ITEMCOBRANCA WHERE APONTAMENTOID IN (SELECT C.APONTAMENTOID FROM BILL.ITEMCOBRANCA C WHERE C.NOTACOBRANCAID = :NOTACOBRANCAID)");
        lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.ITEMCOBRANCA.<br/>");

    	lQuery = aSession.createSQLQuery("UPDATE BILL.NOTACOBRANCA SET NOTAESPELHOID = NULL WHERE ID = :NOTACOBRANCAID");
    	lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        updateds = lQuery.executeUpdate(); 
        lResult.append(updateds + " REGISTRO(S) ATUALIZADO(S) EM BILL.NOTACOBRANCA.<br/>");
	 
        lQuery = aSession.createSQLQuery("DELETE FROM BILL.NOTAESPELHO WHERE NOTACOBRANCAID = :NOTACOBRANCAID");
        lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        updateds = lQuery.executeUpdate(); 
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.NOTAESPELHO.<br/>");
        
    	lQuery = aSession.createSQLQuery("DELETE FROM BILL.NOTACOBRANCA WHERE ID = :NOTACOBRANCAID");
    	lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.NOTACOBRANCA.<br/>");
        
        for(BigDecimal apt : lAptIds) {
        	/*CoQueryObjectDynamic aCQOD = new CoQueryObjectDynamic();
        	aCQOD.addFilterField(aFilter, "apontamentoId", apt.longValue());*/
        	CoQueryObjectDynamic aCQOD = new CoQueryObjectDynamic(aFilter, "apontamentoId", apt.longValue());
        	lResult.append(apagarApontamento(aCQOD));
        }    
        return lResult.toString();
    }
	
	public String apagarApontamento(CoQueryObjectDynamic prCQOD) {
		Long lApontamentoId = prCQOD.getAsLong(aFilter, "apontamentoId");
		
		StringBuilder lResult = new StringBuilder();
		int updateds = -1;
                
        SQLQuery lQuery = aSession.createSQLQuery("DELETE FROM ABM.PROPRIEDADEEVENTO WHERE EVENTOID IN (:APTID)");
        lQuery.setParameter("APTID", lApontamentoId);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM ABM.PROPRIEDADEEVENTO.<br/>");
        
        lQuery = aSession.createSQLQuery("DELETE FROM BILL.APONTAMENTO WHERE ID IN (:APTID)");
        lQuery.setParameter("APTID", lApontamentoId);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.APONTAMENTO.<br/>");

        return lResult.toString();
    }
	
	public String mudarTipoMovimento(CoQueryObjectDynamic prCQOD) {
		Long lGranelId = prCQOD.getAsLong(aFilter, "granelId");
		Long lTipoMovimentoId = prCQOD.getAsLong(aFilter, "tipoMovimentoId");
		
		StringBuilder lResult = new StringBuilder();
		int updateds = -1;
                 
        SQLQuery lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.MERCADORIA SET TIPOMOVIMENTOID = :TIPOMOVID WHERE ID = :GRANELID");
        lQuery.setParameter("TIPOMOVID", lTipoMovimentoId);
        lQuery.setParameter("GRANELID", lGranelId);        
        updateds = lQuery.executeUpdate();
        
        lResult.append(updateds + " REGISTRO(S) ATUALIZADO(S) EM NUCLEUS.MERCADORIA.<br/> GRANELID: " + lGranelId + " TIPOMOVIMENTOID: " + lTipoMovimentoId);

        return lResult.toString();
    }
	
	public String ajustarFardoCelulose(Long prMercId, Integer prFardos, Integer prPbm) {		
		StringBuilder lResult = new StringBuilder();
		int updateds = -1;

        SQLQuery lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.MERCADORIA SET QTDP= :FARDO, QTDENTRADO =:FARDO, QTDSAIDO = :FARDO, PBM = :PBM WHERE ID = :MERCID");
        lQuery.setParameter("PBM", prPbm);
        lQuery.setParameter("FARDO", prFardos);
        lQuery.setParameter("MERCID", prMercId);         
        updateds = lQuery.executeUpdate();        
        lResult.append(updateds + " REGISTRO(S) ATUALIZADO(S) EM NUCLEUS.MERCADORIA.<br/>");
        
        lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.FLUXOMERCADORIA SET QTD=:FARDO WHERE MERCADORIAID = :MERCID");
        lQuery.setParameter("FARDO", prFardos);
        lQuery.setParameter("MERCID", prMercId);         
        updateds = lQuery.executeUpdate();        
        lResult.append(updateds + " REGISTRO(S) ATUALIZADO(S) EM NUCLEUS.FLUXOMERCADORIA.<br/> MERCID: " + prMercId + " FARDO: " + prFardos + " PBM: " + prPbm);

        return lResult.toString();
    }
	
	public String desfazerLiberacaoNota(CoQueryObjectDynamic prCQOD) {
		Long lNotaCobrancaId = prCQOD.getAsLong(aFilter, "notaCobrancaId");		
		StringBuilder lResult = new StringBuilder();
		int updateds = -1;
		
		if(lNotaCobrancaId == null)
        	return "Nota cobrança não encontrada";
		
		SQLQuery lQuery = aSession.createSQLQuery("SELECT A.NOTAESPELHOID FROM BILL.NOTACOBRANCA A WHERE A.ID = :NOTACOBRANCAID");
        lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        lQuery.setMaxResults(1);
        
        BigDecimal lNotaEspelhoId = (BigDecimal) lQuery.uniqueResult();
        if(lNotaEspelhoId == null)
        	return "Nota espelho não encontrada";
        
        lResult.append("NOTAESPELHOID: " + lNotaEspelhoId + ".<br/>");
                
        lQuery = aSession.createSQLQuery("UPDATE BILL.NOTACOBRANCA SET NOTAESPELHOID = NULL, ESTADO = 1 WHERE ID = :NOTACOBRANCAID");
        lQuery.setParameter("NOTACOBRANCAID", lNotaCobrancaId);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) ATUALIZADO(S) EM BILL.NOTACOBRANCA.<br/>");

        lQuery = aSession.createSQLQuery("DELETE FROM BILL.ITEMESPELHO WHERE NOTAESPELHOID = :NOTAESPELHOID");
        lQuery.setParameter("NOTAESPELHOID", lNotaEspelhoId);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.ITEMESPELHO.<br/>");
        
        lQuery = aSession.createSQLQuery("DELETE FROM BILL.NOTAESPELHO WHERE ID = :NOTAESPELHOID");
        lQuery.setParameter("NOTAESPELHOID", lNotaEspelhoId);
        updateds = lQuery.executeUpdate();
        lResult.append(updateds + " REGISTRO(S) DELETADO(S) EM BILL.NOTAESPELHO.<br/>");
		
        return lResult.toString();
	}
	
	public int alterarClienteDocumental(CoQueryObjectDynamic prCQOD) {
		Long lDocumentalId = prCQOD.getAsLong(aFilter, "documentalId");
		Long lClienteId = prCQOD.getAsLong(aFilter, "clienteId");	
		String lTipo = prCQOD.getAsString(aFilter, "tipocliente");				
		int updateds = -1;
		
		if(lDocumentalId == null || lClienteId == null || StringUtils.isBlank(lTipo)) return updateds;

		SQLQuery lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.DOCUMENTAL SET " + lTipo + " = :CLIENTEID WHERE ID = :DOCUMENTALID");
        lQuery.setParameter("CLIENTEID", lClienteId);
        lQuery.setParameter("DOCUMENTALID", lDocumentalId);        
        updateds = lQuery.executeUpdate(); 
        return updateds;	
	}

	public int liberarDocumental(CoQueryObjectDynamic prCQOD) {
		Long lDocumentalId = prCQOD.getAsLong(aFilter, "documentalId");
		Integer lEstado = prCQOD.getAsInteger(aFilter, "estado");
		int updateds = -1;
		
		if( lDocumentalId == null || lEstado == null ) return updateds;
		
		String lSql = "UPDATE ABM.PROCESSOOCORRENCIA SET ESTADO = :ESTADO, MUDANCAESTADO = SYSDATE";
		lSql += (lEstado == 2) ? ", ENCERRADO = SYSDATE": ", ENCERRADO = NULL";
		lSql += " WHERE ID = :DOCUMENTALID";

		System.out.println(lSql);
		
		SQLQuery lQuery = aSession.createSQLQuery(lSql);
        lQuery.setParameter("ESTADO", lEstado);   
        lQuery.setParameter("DOCUMENTALID", lDocumentalId);
        updateds = lQuery.executeUpdate(); 
        return updateds;	
	}
	
	public int excluirDocumental(CoQueryObjectDynamic prCQOD) {
		int updateds = -1;		
		Long lDocumentalId = prCQOD.getAsLong(aFilter, "documentalId");
		if( lDocumentalId == null) return updateds;
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.EXCLUIR_DOCUMENTAL(:ID)").setParameter("ID", lDocumentalId);
        updateds = lQuery.executeUpdate();		
        return updateds;
	}
	
	public int cancelarNotaCobranca(CoQueryObjectDynamic prCQOD) {
    	Long lNotaId = prCQOD.getAsLong(aFilter, "notaCobrancaId");
    	Long lUserId = prCQOD.getAsLong(aFilter, "userId");
    	String lMotivo = prCQOD.getAsString(aFilter, "motivo");
    	
    	if( lNotaId == null || lUserId == null || lMotivo == null ) return -1;
    	
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.CANCELAR_NOTA_COBRANCA(:NOTAID, :USERID, :MOTIVO)");
        lQuery.setParameter("NOTAID", lNotaId);
        lQuery.setParameter("USERID", lUserId);
        lQuery.setParameter("MOTIVO", lMotivo.toUpperCase());
        return lQuery.executeUpdate();
	}
	

	@SuppressWarnings("unchecked")
    public List<Object[]> executarQuery(CoQueryObjectDynamic prCQOD) {
		String lStrQuery = prCQOD.getAsString(aFilter, "strQuery");
        Query lQuery = aSession.createQuery(lStrQuery);
        List<Object[]> lResult = lQuery.list();
        return lResult;
	}
      
    @SuppressWarnings("unchecked")
	public String consultarMotorista(CoQueryObjectDynamic prCQOD) {
    	String lIdOO = prCQOD.getAsString(aFilter, "cpfMotorista");
    	
    	StringBuilder builder = new StringBuilder("SELECT A.ID, A.NOMETRANSPORTE, B.NOME, DECODE(A.AREAID, 42, 'PATIO CARRETAS', 'AREA PRIMARIA') AREA, ");
    	builder.append("DECODE(C.CLASSECARGA, 0, 'CONTAINER', 1, 'CARGA', 2, 'GRANEL') CLASSE, TO_CHAR(A.CHEGADA, 'DD/MM/YYYY HH24:MI' ) CHEGADA, ");
    	builder.append("NVL(TO_CHAR(A.SAIDA, 'DD/MM/YYYY HH24:MI' ), '-') SAIDA FROM NUCLEUS.TRANSPORTEMOVIMENTO A INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL B ON B.ID = A.CONDUTORID ");
    	builder.append("INNER JOIN NUCLEUS.TRANSPORTE C ON C.ID = A.TRANSPORTEID WHERE A.CHEGADA IS NOT NULL AND SAIDA IS NULL AND B.IDOO = :IDOO");
    	
    	if(lIdOO == null) return null;
    	     
        Query lQuery = aSession.createSQLQuery(builder.toString()).setParameter("IDOO", lIdOO);		
        List<Object[]> lColResp = lQuery.list();
        
        String lResult = "Nenhum registro encontrado.";
        
		if(lColResp.size() == 0) return lResult;
		
		lResult = "<table class='table table-bordered table-condensed'><tr><th>ID</th><th>PLACA</th><th>NOME</th><th>AREA</th><th>CLASSE</th><th>CHEGADA</th><th>SAIDA</th></tr>";
		for(Object[] o : lColResp){
			lResult +="<tr class='active'>";
			for(int i = 0 ; i < o.length ; i ++) {
				lResult += "<td>" + o[i] + "</td>";
			}
			lResult +="</tr>";			
		}
		lResult += "</table>";
        return lResult;
	}
    
    public Object testarQuery(CoQueryObjectDynamic prCQOD) {
    	//Date lParam = prCQOD.getAsDateTime(aFilter, "param", new Locale("pt_BR"));
    	String lParam = prCQOD.getAsString(aFilter, "param");   	
    	String[] split = lParam.split(",");
    	Long lOperacaoId = Long.valueOf(split[0]);
    	/*Long lClienteId  = split.length > 1 ? Long.valueOf(split[1]) : null;
    	Long lGMId       = split.length > 2 ? Long.valueOf(split[2]) : null;
    	SQLQuery lQuery = aSession.createSQLQuery("SELECT TRANSPORTEMOVIMENTOID, ATRACACAO, DESATRACACAO FROM NUCLEUS.OPERACAOMODAL WHERE ID = :OPERACAOMODALID");
        lQuery.setParameter("OPERACAOMODALID", lOperacaoId).setMaxResults(1);
        int idx = 0;
        Object[] tuple    = (Object[]) lQuery.uniqueResult();
        Long lViagemId    = Long.valueOf(tuple[idx++].toString());
        Date lAtracacaoDt = (Date) tuple[idx++];
        Date lDesatracaDt = (Date) tuple[idx++];				    // ou o ZoneId correto //LocalDateTime.of(2025, 6, 2, 20, 43);
        LocalDateTime lAtracacao = lAtracacaoDt.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        LocalDateTime lDesatraca = lDesatracaDt.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();*/
    	BillEmapSpecification aSpec = new BillEmapSpecification(aCoContextExecution, aTransactionName);
    	
    	boolean flag = aSpec.isAtracacaoContraBordo(lOperacaoId);
       
        return "Result : " + flag;
	}
    
}
