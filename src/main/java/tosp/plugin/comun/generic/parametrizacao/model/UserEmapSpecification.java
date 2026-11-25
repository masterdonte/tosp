package tosp.plugin.comun.generic.parametrizacao.model;

import org.hibernate.SQLQuery;
import org.hibernate.Session;

import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteUsuario;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;

public class UserEmapSpecification extends UsuarioSpecification{

	public UserEmapSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}

	public String findPerfisDoUsuario(Long prUserId){		
		if(prUserId == null) return null;		
		StringBuilder lSql = new StringBuilder("SELECT  LISTAGG(PERFIL.NOME, ',') WITHIN GROUP (ORDER BY PERFIL.NOME) ");							
		lSql.append("AS PERFIS FROM CORE.COUSER USU INNER JOIN CORE.COGROUPING COGR ON COGR.COUSERID = USU.ID "); 
		lSql.append("INNER JOIN CORE.COUSERGROUP COUSGR ON COUSGR.ID = COGR.COUSERGROUPID INNER JOIN AUT.PERFILGRUPO ");
		lSql.append("PERGR ON PERGR.COUSERGROUPID = COUSGR.ID INNER JOIN AUT.PERFIL ON PERFIL.ID = PERGR.PERFILID WHERE USU.ID = :USERID");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());			
		lQuery.setParameter("USERID", prUserId);
		String lResult = (String) lQuery.uniqueResult();
		aSession.clear();
		return lResult;	
	}
	
	public OrganizacaoOperacional findTerminalDoUsuario(Long prClienteId){		
		StringBuilder lSql = new StringBuilder("SELECT A.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL A ");							
		lSql.append("INNER JOIN NUCLEUS.TERMINAL B ON B.ID = A.ID "); 
		lSql.append("INNER JOIN NUCLEUS.CLIENTE C ON C.ID = B.ID ");
		lSql.append("WHERE C.ID = :PARAM OR C.CLIENTEIDMAT = :PARAM");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());			
		lQuery.setParameter("PARAM", prClienteId);
		lQuery.addEntity(OrganizacaoOperacional.class);
		OrganizacaoOperacional lResult = (OrganizacaoOperacional) lQuery.uniqueResult();
		aSession.clear();
		return lResult;	
	}
	
	public void trocarMasterCliente(ClienteUsuario prClienteUsuario){
		SQLQuery lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.CLIENTEUSUARIO SET MASTERID = :MASTERID WHERE CLIENTEID = :CLIENTEID");
        lQuery.setParameter("MASTERID", prClienteUsuario.getCoUserId());
        lQuery.setParameter("CLIENTEID", prClienteUsuario.getClienteId());
        lQuery.executeUpdate();
        lQuery = aSession.createSQLQuery("UPDATE NUCLEUS.CLIENTEUSUARIO SET MASTERID = NULL WHERE ID = :ID");
        lQuery.setParameter("ID", prClienteUsuario.getId());
        lQuery.executeUpdate();
    }
	
	public Session getSession() {
		return aSession;	
	}

}
