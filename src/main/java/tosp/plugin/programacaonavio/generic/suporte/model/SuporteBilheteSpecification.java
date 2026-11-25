package tosp.plugin.programacaonavio.generic.suporte.model;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoRepository;
import tosp.product.alm.nucleus.generic.transportes.trem.model.Trem;

@SuppressWarnings("unchecked")
public class SuporteBilheteSpecification extends CoRepository {

    private final String aFilter = TicketDTO.class.getSimpleName();

	public SuporteBilheteSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
    	super(prCoContextExecution, prTransactionName); 
    }
	
	public TicketDTO findBilhetePesagem(CoQueryObjectDynamic prCQOD) {
    	Long lTicket = prCQOD.getAsLong(aFilter, "ticket");
    	if (lTicket == null) return null;
    	return findBilhetePesagem(lTicket);
	}
    
    public TicketDTO findBilhetePesagem(Long prTicket) {
		StringBuilder lSql = new StringBuilder("select p.codigo as id, p.ticket as ticket, p.balanca as balanca, p.placa as placa, p.pesotara as pesoTara, to_char(p.datatara, 'DD-MM-YYYY HH24:MI') as dataTara,");
		lSql.append("p.pesobruto as pesoBruto, to_char(p.datapeso, 'DD-MM-YYYY HH24:MI') as dataPeso, p.pesoliquido as pesoLiquido, p.fluxo as fluxo, p.navio as navio, p.cliente as cliente, p.bl as produto,");
		lSql.append("p.transportemovimentoid as tmvId from api.pesagemws p where p.ticket = :ticket");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());			
		lQuery.setParameter("ticket", prTicket);
		lQuery.addScalar("id", StandardBasicTypes.LONG);
	    lQuery.addScalar("ticket", StandardBasicTypes.LONG);
	    lQuery.addScalar("balanca", StandardBasicTypes.STRING);
	    lQuery.addScalar("placa", StandardBasicTypes.STRING);
	    lQuery.addScalar("pesoTara", StandardBasicTypes.LONG);
	    lQuery.addScalar("dataTara", StandardBasicTypes.STRING);
	    lQuery.addScalar("pesoBruto", StandardBasicTypes.LONG);
	    lQuery.addScalar("dataPeso", StandardBasicTypes.STRING);
	    lQuery.addScalar("pesoLiquido", StandardBasicTypes.LONG);
	    lQuery.addScalar("fluxo", StandardBasicTypes.STRING);
	    lQuery.addScalar("navio", StandardBasicTypes.STRING);
	    lQuery.addScalar("cliente", StandardBasicTypes.STRING);
	    lQuery.addScalar("produto", StandardBasicTypes.STRING);
	    lQuery.addScalar("tmvId", StandardBasicTypes.LONG);
		lQuery.setResultTransformer(Transformers.aliasToBean(TicketDTO.class));
		TicketDTO lBilhete = (TicketDTO) lQuery.uniqueResult();
		aSession.clear();
		return lBilhete;			
	}
   
    public void alterarPesagemBilhete(TicketDTO prTicket) {
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.MUDAR_PESAGEM_VEICULO_SAIDO(:TICKET, :PTARA, :PBRUTO)");
        lQuery.setParameter("TICKET", prTicket.getTicket());
        lQuery.setParameter("PTARA", prTicket.getPesoTara());
        lQuery.setParameter("PBRUTO", prTicket.getPesoBruto());
        lQuery.executeUpdate();
        aSession.clear();
	}
    
    public void alterarProdutoBilhete(TicketDTO prTicket) {
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.MIGRAR_PRODUTO_VEICULO_SAIDO(:TICKET, :OPERJANIDORI, :OPERJANIDDES)");
        lQuery.setParameter("TICKET", prTicket.getTicket());
        lQuery.setParameter("OPERJANIDORI", prTicket.getJanelaIdOri());
        lQuery.setParameter("OPERJANIDDES", prTicket.getJanelaIdDes());
        lQuery.executeUpdate();
        aSession.clear();
	}
    
    public void excluirPesagemBilhete(TicketDTO prTicket) {
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.EXCLUIR_PESAGEM_VEICULO_SAIDO(:TICKET)");
        lQuery.setParameter("TICKET", prTicket.getTicket());
        lQuery.executeUpdate();
        aSession.clear();
	}
    
    public String consultarMotorista(CoQueryObjectDynamic prCQOD) {
    	String lIdOO = prCQOD.getAsString(aFilter, "cpfMotorista");
    	
    	StringBuilder builder = new StringBuilder("SELECT A.ID, A.NOMETRANSPORTE, B.NOME, DECODE(A.AREAID, 42, 'PATIO CARRETAS', 'AREA PRIMARIA') AREA, ");
    	builder.append("DECODE(C.CLASSECARGA, 0, 'CONTAINER', 1, 'CARGA', 2, 'GRANEL') CLASSE, TO_CHAR(A.CHEGADA, 'DD/MM/YYYY HH24:MI' ) CHEGADA, ");
    	builder.append("NVL(TO_CHAR(A.SAIDA, 'DD/MM/YYYY HH24:MI' ), '-') SAIDA FROM NUCLEUS.TRANSPORTEMOVIMENTO A INNER JOIN NUCLEUS.ORGANIZACAOOPERACIONAL B ON B.ID = A.CONDUTORID ");
    	builder.append("INNER JOIN NUCLEUS.TRANSPORTE C ON C.ID = A.TRANSPORTEID WHERE A.CHEGADA IS NOT NULL AND SAIDA IS NULL AND B.IDOO = :IDOO");
    	
    	if(lIdOO == null) return "Valor inválido.";
    	     
        Query lQuery = aSession.createSQLQuery(builder.toString()).setParameter("IDOO", lIdOO);		
        List<Object[]> lColResp = lQuery.list();
        
        aSession.clear();
        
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
	
	public String reabrirComposicao(CoQueryObjectDynamic prCQOD) {
		Long lComposicaoId = prCQOD.getAsLong(Trem.class.getSimpleName() , "composicaoId");
		if(lComposicaoId == null) return null;
		
        String lStrQuery = "UPDATE NUCLEUS.COMPOSICAO SET TERMINO = NULL, ESTADO = 1 WHERE ID = :COMPOSICAOID";        						  
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery);
        lQuery.setParameter("COMPOSICAOID", lComposicaoId);
        
        return lQuery.executeUpdate() + " REGISTRO(S) FOI ATUALIZADO.<br/>";
    }
}