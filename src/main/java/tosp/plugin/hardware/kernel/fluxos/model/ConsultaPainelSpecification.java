package tosp.plugin.hardware.kernel.fluxos.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.common.aam.generic.dispositivotipo.model.DispositivoTipo;
import tosp.common.aam.kernel.ativacao.model.AtivacaoDVDF;
import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.corepository.CoRepository;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisFis;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.AtivacaoDisVir;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.BilhetePesagemTransformer;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.ResumoAtivacaoTransformer;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.Veiculo;
import tosp.product.alm.nucleus.kernel.movimentacao.model.Movimentacao;

@SuppressWarnings("unchecked")
public class ConsultaPainelSpecification extends CoRepository{

	public ConsultaPainelSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}
	
	public List<FluxoPainel> findFluxoPainelByDispositivo(Long prDispositivoId) {		
		StringBuilder lSql = new StringBuilder("SELECT FP.* FROM EMAP.FLUXOPAINEL FP WHERE 1 = 1 ");

		if (prDispositivoId != null)
			lSql.append("AND FP.DISPOSITIVOID = :DISPOSITIVOID ");

		lSql.append("ORDER BY FP.ID DESC");

		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

		lQuery.setMaxResults(10);

		if (prDispositivoId != null)
			lQuery.setParameter("DISPOSITIVOID", prDispositivoId);

		lQuery.addEntity(FluxoPainel.class);
		return lQuery.list();
	}
	
	public List<ResumoAtivacao> findResumoAtivacoes(Long prId) {	
		if(prId == null) return new ArrayList<>();		
		StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.RESUMOATIVACOES R WHERE R.DISPOSITIVOID = :PRID AND ROWNUM <= 10");											
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());			
		lQuery.setParameter("PRID", prId);
		lQuery.setResultTransformer(new ResumoAtivacaoTransformer());
		List<ResumoAtivacao> lista = lQuery.list();
		aSession.clear();	
		return lista;			
	}

	public OrganizacaoOperacional findByOOIdPerfilOO(String prIdOO, kdPerfilOO prKdPerfilOO) {
		StringBuilder lStrQuery = new StringBuilder();
		StringBuilder lStrCondition = new StringBuilder("WHERE 1=1 ");
		lStrQuery.append("SELECT OO.* FROM NUCLEUS.ORGANIZACAOOPERACIONAL OO ");

		if (prIdOO != null) {
			lStrCondition.append("AND OO.IDOO LIKE :IDOO ");
		}

		if (prKdPerfilOO != null) {
			if(prKdPerfilOO.equals(kdPerfilOO.VISITANTE)) {
				lStrQuery.append("INNER JOIN NUCLEUS.VISITANTE VS ON VS.ID = OO.ID ");
			}
			lStrCondition.append("AND BITAND(PERFIL, " + prKdPerfilOO.getValorDecimal() + ") = :PERFIL ");
		}

		SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString()+lStrCondition.toString()).addEntity(OrganizacaoOperacional.class);

		if (prIdOO != null) {
			lQuery.setString("IDOO", prIdOO);
		}

		if (prKdPerfilOO != null) {
			lQuery.setInteger("PERFIL", prKdPerfilOO.getValorDecimal());
		}

		List<OrganizacaoOperacional> lListaOO = lQuery.list();
		OrganizacaoOperacional lOO = null;

		if (lListaOO.size() > 0)
			lOO = lListaOO.get(0);

		aSession.clear();
		return lOO;
	}

	public Long getDispositivoIdByCodigo(String prCodigo) {
		String lSql = "SELECT D.ID FROM AAM.DISPOSITIVO D WHERE D.CODIGO = :CODIGO";
		SQLQuery lQuery = aSession.createSQLQuery(lSql);        
		lQuery.setParameter("CODIGO", prCodigo);       
		List<BigDecimal> lCol = lQuery.list();
		aSession.clear();
		Long lResult = null;
		if(lCol.size() > 0)
			lResult = lCol.get(0).longValue();
		return lResult;
	}

	public String getTratadorDispositivo(Long prDispositivoId) {
		String lSql = "SELECT DT.TRATADOR FROM AAM.DISPOSITIVO D INNER JOIN AAM.DISPOSITIVOTIPO DT ON DT.ID = D.DISPOSITIVOTIPOID WHERE D.ID = :ID";
		SQLQuery lQuery = aSession.createSQLQuery(lSql);        
		lQuery.setParameter("ID", prDispositivoId);       
		String lResult = (String) lQuery.uniqueResult();
		aSession.clear();
		return lResult;
	}

	public BilhetePesagem findUltimaPesagemVeiculo(String prPlaca, Date prRef) {
		StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.BILHETEPESAGEM B WHERE B.PLACA = :PLACA ");							
		lSql.append("AND (B.DATATARA >= :DATA OR B.DATAPESO >= :DATA )"); 
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());			
		lQuery.setParameter("PLACA", prPlaca);
		lQuery.setParameter("DATA", prRef);
		lQuery.setResultTransformer(new BilhetePesagemTransformer());
		lQuery.setMaxResults(1);
		List<BilhetePesagem> lista = lQuery.list();
		BilhetePesagem lResult = null;
		aSession.clear();
		if(!lista.isEmpty())
			lResult = lista.get(0);		
		return lResult;
	}

	public ResumoAtivacao findUltimaAtivacaoSucessoResumo(Long prId, int prEstado) {	
		if(prId == null) return null;	
		StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.RESUMOATIVACOES R WHERE R.DISPOSITIVOID = :PRID AND R.ESTADO = :ESTADO AND ROWNUM = 1");											
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());			
		lQuery.setParameter("PRID",   prId);
		lQuery.setParameter("ESTADO", prEstado);
		lQuery.setResultTransformer(new ResumoAtivacaoTransformer());
		ResumoAtivacao lResumo = (ResumoAtivacao) lQuery.uniqueResult();
		aSession.clear();
		return lResumo;			
	}

	public DispositivoTipo findTipoDispositivoById(Long prTipoId) {
		StringBuilder lSqlQry = new StringBuilder();
		lSqlQry.append("SELECT T.* FROM AAM.DISPOSITIVOTIPO T WHERE T.ID = :ID");
		SQLQuery lQuery = aSession.createSQLQuery(lSqlQry.toString()).addEntity(DispositivoTipo.class);
		lQuery.setParameter("ID", prTipoId);
		DispositivoTipo lTipo = (DispositivoTipo) lQuery.uniqueResult();
		aSession.clear();
		return lTipo;
	}

	public Usuario findUsuarioById(Long prid) {
		Usuario lEntity = null;
		if (prid != null) {
			lEntity = (Usuario) aSession.get(Usuario.class, prid);
		}
		aSession.clear();
		return lEntity;
	}

	public Veiculo findVeiculoByPlaca(String prPlaca) {
		Veiculo lEntity = null;
		String lQueryCmd = "from Veiculo where identificador = :placa";
		Query lQuery = aSession.createQuery(lQueryCmd);
		lQuery.setParameter("placa", prPlaca);
		List<Veiculo> lList = lQuery.list();
		aSession.clear();
		if (lList.size() > 0)
			lEntity = lList.get(0);
		return lEntity;
	}

	public List<AtivacaoDVDF> findAtivacaoDVDFByField(String prField, Object prValue) {
		String lQueryCmd = "from AtivacaoDVDF where " + prField + " = ?";
		Query lQuery = aSession.createQuery(lQueryCmd);
		lQuery.setParameter(0, prValue);
		List<AtivacaoDVDF> lList = lQuery.list();
		aSession.clear();
		return lList;
	}

	public AtivacaoDisFis findAtivacaoDFById(Long prAtivacaoId) {
		StringBuilder lSql = new StringBuilder("SELECT DF.ID, AD.DISPOSITIVOID,  AD.OCORRENCIA, DF.MENSAGEM, AD.ERRO, AD.ESTADO FROM AAM.ATIVACAODF DF ");
		lSql.append("INNER JOIN AAM.ATIVACAODISPOSITIVO AD ON AD.ID = DF.ID WHERE AD.ID = :ID");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());		
		lQuery.setParameter("ID", prAtivacaoId);
		Object[] lObject = (Object[]) lQuery.uniqueResult();
		aSession.clear();

		AtivacaoDisFis lResult = null;
		if(lObject != null)
			lResult = new AtivacaoDisFis(lObject);		
		return lResult;
	}

	public AtivacaoDisFis findUltimaAtivacaoDisFis(Long prDispositivoId, Date prRef){
		StringBuilder lSql = new StringBuilder("SELECT DF.ID, AD.DISPOSITIVOID, AD.OCORRENCIA, DF.MENSAGEM, AD.ERRO, AD.ESTADO ");
		lSql.append("FROM AAM.ATIVACAODISPOSITIVO AD INNER JOIN AAM.ATIVACAODF DF ON DF.ID = AD.ID ");
		lSql.append("WHERE AD.DISPOSITIVOID = :DEVICEID ORDER BY AD.ID DESC FETCH FIRST 1 ROW ONLY");
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());		
		lQuery.setParameter("DEVICEID", prDispositivoId);
		Object[] lObject = (Object[]) lQuery.uniqueResult();
		aSession.clear();
		
		AtivacaoDisFis lResult = null;
		if(lObject != null) {
			lResult = new AtivacaoDisFis(lObject);
			if(prRef != null && lResult.getOcorrencia().before(prRef)) lResult = null;
		}

		return lResult;
	}
	
	public AtivacaoDisVir findUltimaAtivacaoDisVirtual(Long prDispositivoId, Date prRef){ 
		StringBuilder lSql = new StringBuilder("SELECT AD.ID, AD.OCORRENCIA, AD.ERRO, AD.ESTADO, AD.COUSERIDCRE FROM AAM.ATIVACAODISPOSITIVO AD ");
		lSql.append("WHERE AD.DISPOSITIVOID = :DEVICEID ORDER BY AD.ID DESC FETCH FIRST 1 ROW ONLY");	
		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());		
		lQuery.setParameter("DEVICEID", prDispositivoId);	
		Object[] lObject = (Object[]) lQuery.uniqueResult();
		aSession.clear();
		
		AtivacaoDisVir lResult = null;
		if(lObject != null) {
			lResult = new AtivacaoDisVir(lObject);
			if(prRef != null && lResult.getOcorrencia().before(prRef)) lResult = null;
		}
		
		return lResult;
	}
	
	public Movimentacao findPesagemAnteriorNaArea(String prPlaca) {		
        StringBuilder lSql = new StringBuilder("SELECT A.* FROM NUCLEUS.MOVIMENTACAO A INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO B ");
        lSql.append("ON B.ID = A.TRANSPORTEMOVIMENTOID WHERE B.NOMETRANSPORTE = :PLACA ");
        lSql.append("AND A.SBC IS NULL AND A.ENDERECO = '1OUT' AND A.EXECUTADO IS NULL ORDER BY A.ID DESC");      
        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());
        lQuery.addEntity(Movimentacao.class);
        lQuery.setParameter("PLACA", prPlaca);        
        List<Movimentacao> list = lQuery.list();
        Movimentacao lResult = null;
        if(list.size() > 0)
        	lResult = list.get(0);        
        return lResult;
    }
	
	public CoSetting findCosettingByModuleKey(String prModule, String prKey) {
        if (prModule == null && prKey == null)
            return null;

        String lStrQuery = " from CoSetting where UPPER(module) = UPPER(:module) and UPPER(key) = UPPER(:key)";

        Query lQuery = aSession.createQuery(lStrQuery);

        lQuery.setParameter("module", prModule);
        lQuery.setParameter("key", prKey);

        List<CoSetting> lList = lQuery.list();

        if (lList.size() > 0) {
            return lList.get(0);
        }

        return null;
    }
	
	public Veiculo findByPlaca(String prPlaca) {
        StringBuilder lStrQuery = new StringBuilder("SELECT v FROM Veiculo v, Transporte t WHERE t.id = v.id AND upper(t.identificador) = upper(:placa)");
        Query lQuery = aSession.createQuery(lStrQuery.toString()).setString("placa", prPlaca);
        Veiculo lResult = (Veiculo) lQuery.uniqueResult();
        aSession.clear();
        return lResult;
    }
}
