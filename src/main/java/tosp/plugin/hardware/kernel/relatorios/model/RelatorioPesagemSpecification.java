package tosp.plugin.hardware.kernel.relatorios.model;

import java.util.Date;
import java.util.List;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coutil.CoLocaleUtils;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoRepository;
import tosp.plugin.hardware.kernel.fluxos.model.BilhetePesagem;
import tosp.plugin.hardware.kernel.fluxos.model.transformer.BilhetePesagemTransformer;

@SuppressWarnings({"unchecked"})
public class RelatorioPesagemSpecification extends CoRepository{

	public RelatorioPesagemSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);		
	}

	public List<BilhetePesagem> findByFilter(CoQueryObjectDynamic prCQOD) {
		String lFilter = BilhetePesagem.class.getSimpleName();

		Long lViagemId 	    = prCQOD.getAsLong(lFilter, "navioMovimentoId");
		Long lOperacaoId 	= prCQOD.getAsLong(lFilter, "operacaoModalId");
		Long lMotoristaId   = prCQOD.getAsLong(lFilter, "motoristaId");
		Long lClienteId     = prCQOD.getAsLong(lFilter, "clienteId");
		Long lVeiculoId     = prCQOD.getAsLong(lFilter, "veiculoId");
		Long lOperadorId    = prCQOD.getAsLong(lFilter, "operadorId");	
		Long lProdutoId     = prCQOD.getAsLong(lFilter, "produtoId");
		Long lCarrierId     = prCQOD.getAsLong(lFilter, "carrierId");
		Long lDespachanteId = prCQOD.getAsLong(lFilter, "despachanteId");
		Long lAgenciaId 	= prCQOD.getAsLong(lFilter, "agenciaId");
		Long lClienteUserId = prCQOD.getAsLong(lFilter, "clienteUsuarioId");
		Long lColetorId     = prCQOD.getAsLong(lFilter, "dispositivoFisicoId");
		Long lTicket 		= prCQOD.getAsLong(lFilter, "ticket");
		String lBalanca     = prCQOD.getAsString(lFilter, "balanca");
		Date lPesagemIni    = prCQOD.getAsDateTime(lFilter, "pesagemIni", CoLocaleUtils.getLocale(aCoContextExecution));
		Date lPesagemFim    = prCQOD.getAsDateTime(lFilter, "pesagemFim", CoLocaleUtils.getLocale(aCoContextExecution));

		StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.BILHETEPESAGEM B WHERE 1 = 1 ");	    

		if (lClienteUserId != null && lClienteUserId != 0) {//Matriz olha suas pesagens e de suas filiais
			lSql.append("AND ( B.CLIENTEID = :CLIENTELOGADO OR B.CLIENTEID IN (SELECT ID FROM NUCLEUS.CLIENTE C WHERE C.CLIENTEIDMAT = :CLIENTELOGADO ) ");			
			if (lOperadorId != null && lOperadorId != 0)
				lSql.append("OR (B.OPERADORID = :OPERADORID) "); 			
			if (lCarrierId != null && lCarrierId != 0)
				lSql.append("OR (B.CARRIERID = :CARRIERID) ");
			if (lDespachanteId != null && lDespachanteId != 0)
				lSql.append("OR (B.DESPACHANTEID = :DESPACHANTEID) ");
			if (lAgenciaId != null && lAgenciaId != 0)
				lSql.append("OR (B.AGENCIAID = :AGENCIAID) ");
			lSql.append(" ) ");
		}

		if (lClienteId != null && lClienteId != 0)
			lSql.append("AND B.CLIENTEID = :CLIENTEID ");		
		if (lVeiculoId != null && lVeiculoId != 0)
			lSql.append("AND B.VEICULOID = :VEICULOID ");
		if (lViagemId != null && lViagemId != 0)
			lSql.append("AND B.NAVIOMOVIMENTOID = :NAVIOMOVIMENTOID ");
		if (lOperacaoId != null && lOperacaoId != 0)
			lSql.append("AND B.OPERACAOMODALID = :OPERACAOMODALID ");
		if (lColetorId != null && lColetorId != 0)
			lSql.append("AND B.COLETORID = :COLETORID ");
		if (lMotoristaId != null && lMotoristaId != 0)
			lSql.append("AND B.MOTORISTAID = :MOTORISTAID ");		
		if (lProdutoId != null && lProdutoId != 0)
			lSql.append("AND B.GRUPOMERCADORIAID  = :PRODUTOID ");		
		if (lBalanca != null && !lBalanca.equals("BX"))
			lSql.append("AND B.BALANCA  = :BALANCA ");
		if (lTicket != null && lTicket != 0)
			lSql.append("AND B.TICKET = :TICKET ");
		if (lPesagemIni != null)
			lSql.append("AND B.DATAPESO >= :PESAGEMINI ");
		if (lPesagemFim != null)
			lSql.append("AND B.DATAPESO <= :PESAGEMFIM ");

		SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());	

		if (prCQOD.exists(lFilter, "page")) {
			Integer lPage = prCQOD.getAsInteger(lFilter, "page");
			if (lPage != null) {
				lQuery.setFirstResult(lPage * CoConstant.PAGE_SIZE);
				lQuery.setMaxResults(CoConstant.PAGE_SIZE);
			}
		}

		if (lClienteUserId != null && lClienteUserId != 0) {
			lQuery.setParameter("CLIENTELOGADO", lClienteUserId);			
			if (lOperadorId != null && lOperadorId != 0)
				lQuery.setParameter("OPERADORID", lOperadorId);
			if (lCarrierId != null && lCarrierId != 0)
				lQuery.setParameter("CARRIERID", lCarrierId);
			if (lDespachanteId != null && lDespachanteId != 0)
				lQuery.setParameter("DESPACHANTEID", lClienteId);	
			if (lAgenciaId != null && lAgenciaId != 0)
				lQuery.setParameter("AGENCIAID", lClienteId);
		}
		
		if (lClienteId != null && lClienteId != 0)
			lQuery.setParameter("CLIENTEID", lClienteId);		
		if (lVeiculoId != null && lVeiculoId != 0)
			lQuery.setParameter("VEICULOID", lVeiculoId);   	
		if (lViagemId != null && lViagemId != 0)
			lQuery.setParameter("NAVIOMOVIMENTOID", lViagemId);
		if (lOperacaoId != null && lOperacaoId != 0)
			lQuery.setParameter("OPERACAOMODALID", lOperacaoId);
		if (lColetorId != null && lColetorId != 0)
			lQuery.setParameter("COLETORID", lColetorId);
		if (lMotoristaId != null && lMotoristaId != 0)
			lQuery.setParameter("MOTORISTAID", lMotoristaId);		
		if (lProdutoId != null && lProdutoId != 0)
			lQuery.setParameter("PRODUTOID", lProdutoId);		
		if (lBalanca != null && !lBalanca.equals("BX"))
			lQuery.setParameter("BALANCA", lBalanca);
		if (lTicket != null && lTicket != 0)
			lQuery.setParameter("TICKET", lTicket);
		if (lPesagemIni != null)
			lQuery.setParameter("PESAGEMINI", lPesagemIni);
		if (lPesagemFim != null)
			lQuery.setParameter("PESAGEMFIM", lPesagemFim);

		lQuery.setResultTransformer(new BilhetePesagemTransformer());
		return lQuery.list();	
	}	
}
