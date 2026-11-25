package tosp.plugin.programacaonavio.generic.suporte.model;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.type.LongType;
import org.hibernate.type.StringType;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoRepository;

public class SuporteCoplaSpecification extends CoRepository {

	public SuporteCoplaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
	}

	public int excluirDocumental(Long prDocumentalId) {
		int updateds = -1;
		if( prDocumentalId == null) return updateds;
        Query lQuery = aSession.createSQLQuery("CALL EMAP.PKG_EMAP_UTILS.EXCLUIR_DOCUMENTAL(:ID)").setParameter("ID", prDocumentalId);
        updateds = lQuery.executeUpdate();		
        return updateds;
	}
	
	public void alterarDocumental(CoplaDTO prCopla) {
		int updateds = -1;
		String lStrQuery = "UPDATE NUCLEUS.DOCUMENTAL SET DOCUMENTO = :NUMERODOCUMENTO WHERE ID = :DOCUMENTALID";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        lQuery.setParameter("NUMERODOCUMENTO", prCopla.getDocumento(), StringType.INSTANCE);
        lQuery.setParameter("DOCUMENTALID", prCopla.getDocumentalId(), LongType.INSTANCE);
        updateds = lQuery.executeUpdate();	
        
        if(updateds != -1) {
        	lStrQuery = "UPDATE ABM.PROCESSOOCORRENCIA SET IDENTIFICADOR = :NUMERODOCUMENTO WHERE ID = :DOCUMENTALID";
        	lQuery = aSession.createSQLQuery(lStrQuery.toString());
        	lQuery.setParameter("NUMERODOCUMENTO", prCopla.getDocumento(), StringType.INSTANCE);
            lQuery.setParameter("DOCUMENTALID", prCopla.getDocumentalId(), LongType.INSTANCE);
        	lQuery.executeUpdate();
        }
	}

	public void alterarGrupoMercadoria(CoplaDTO prCopla) {
		String lStrQuery = "UPDATE NUCLEUS.GRUPOMERCADORIA SET CHAVE = :CHAVE, PORTOIDORI = :PORTOIDORI, PORTOID = :PORTOID, PORTOIDDFI = :PORTOIDDFI WHERE ID = :GMID";
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        lQuery.setParameter("CHAVE", prCopla.getChave(), StringType.INSTANCE);
        lQuery.setParameter("PORTOIDORI", prCopla.getPortoIdori(), LongType.INSTANCE);
        lQuery.setParameter("PORTOID", prCopla.getPortoId(), LongType.INSTANCE);
        lQuery.setParameter("PORTOIDDFI", prCopla.getPortoIddfi(), LongType.INSTANCE);
        lQuery.setParameter("GMID", prCopla.getGrupoMercadoriaId());
        lQuery.executeUpdate();	
	}
}
