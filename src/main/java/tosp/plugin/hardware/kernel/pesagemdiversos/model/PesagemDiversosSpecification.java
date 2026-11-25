package tosp.plugin.hardware.kernel.pesagemdiversos.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

@SuppressWarnings("unchecked")
public class PesagemDiversosSpecification extends CoSpecification<PesagemDiversos> {

    public PesagemDiversosSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, PesagemDiversos.class, prTransactionName);   
    }

    @Override
    public List<PesagemDiversos> findByFilter(CoQueryObjectDynamic prCoQuery) {
    	
    	Long lId = prCoQuery.getAsLong(aFilter, "id");
    	Long lVeiculoId = prCoQuery.getAsLong(aFilter, "veiculoId");
    	Long lClienteId = prCoQuery.getAsLong(aFilter, "clienteId");
    	Long lPagadorId = prCoQuery.getAsLong(aFilter, "pagadorId");
    	Long lProdutoId = prCoQuery.getAsLong(aFilter, "produtoId");
        String lPlaca = prCoQuery.getAsString(aFilter, "placa");
        String lBalanca = prCoQuery.getAsString(aFilter, "balanca");
        Boolean lAtivo = prCoQuery.getAsType(aFilter, "ativo");
        Boolean lCancelado = prCoQuery.getAsType(aFilter, "cancelado");        
        Date lPesagemIni = prCoQuery.getAsDateTime(aFilter, "pesagemIni", getCoSessionLocale());
		Date lPesagemFim = prCoQuery.getAsDateTime(aFilter, "pesagemFim", getCoSessionLocale());
              
        StringBuilder lSql = new StringBuilder("SELECT * FROM EMAP.PESAGEMDIVERSOS PD WHERE 1 = 1 ");              
        
        if (lId != null)
        	lSql.append("AND PD.ID = :ID ");
        
        if (lVeiculoId != null)
        	lSql.append("AND PD.VEICULOID = :VEICULOID ");
        
        if (lClienteId != null)
        	lSql.append("AND PD.CLIENTEID = :CLIENTEID ");
        
        if (lPagadorId != null)
        	lSql.append("AND PD.PAGADORID = :PAGADORID ");
        
        if (lProdutoId != null)
        	lSql.append("AND PD.PRODUTOID = :PRODUTOID ");
        
        if (StringUtils.isNotBlank(lPlaca))
            lSql.append("AND PD.PLACA LIKE :PLACA ");
        
        if (lBalanca != null && !lBalanca.equals("BX"))
        	lSql.append("AND PD.BALANCA = :BALANCA ");
        
        if (lPesagemIni != null)
			lSql.append("AND to_char(PD.DATAPESO, 'YYYYMMDDHH24MISS') >= :PESAGEMINI ");
        
		if (lPesagemFim != null)
			lSql.append("AND to_char(PD.DATAPESO, 'YYYYMMDDHH24MISS') <= :PESAGEMFIM ");
        
        if (lAtivo != null) {
        	if(lAtivo) {
        		lSql.append("AND PD.DATATARA IS NOT NULL AND PD.DATAPESO IS NULL AND PD.CANCELADO IS NULL ");
        	}else {
        		lSql.append("AND PD.DATATARA IS NOT NULL AND PD.DATAPESO IS NOT NULL AND PD.CANCELADO IS NULL ");
        	}
        }else if(lCancelado != null && lCancelado)
        	lSql.append("AND PD.CANCELADO IS NOT NULL ");
               
        lSql.append("ORDER BY PD.DATAPESO DESC");//if (lOrderByIdDesc != null && lOrderByIdDesc == true)
        
        SQLQuery lQuery = createSQLQuery(prCoQuery, aFilter, lSql.toString());
        
        if (lId != null)
        	lQuery.setParameter("ID", lId);

        if (lVeiculoId != null)
        	lQuery.setParameter("VEICULOID", lVeiculoId);
        
        if (lClienteId != null)
        	lQuery.setParameter("CLIENTEID", lClienteId);
        
        if (lPagadorId != null)
        	lQuery.setParameter("PAGADORID", lPagadorId);
        
        if (lProdutoId != null)
        	lQuery.setParameter("PRODUTOID", lProdutoId);
           
        if (StringUtils.isNotBlank(lPlaca))
            lQuery.setParameter("PLACA", lPlaca +  "%");
        
        if (lBalanca != null && !lBalanca.equals("BX"))
        	lQuery.setParameter("BALANCA", lBalanca);
        
        if (lPesagemIni != null)
			lQuery.setParameter("PESAGEMINI", new SimpleDateFormat("yyyyMMddHHmmss").format(lPesagemIni));
        
		if (lPesagemFim != null)
			lQuery.setParameter("PESAGEMFIM", new SimpleDateFormat("yyyyMMddHHmmss").format(lPesagemFim));
        
        lQuery.addEntity(PesagemDiversos.class);
        return lQuery.list();
    }
    
    public void cancelarPesagem(Long prPesagemId, Long prCoUserId) {
        String lStrQuery = "update EMAP.PesagemDiversos set cancelado = :datacanc, updated = :dataupd, couseridupd = :couserid  where id = :pesagemid";  
        Query lQuery = aSession.createQuery(lStrQuery);
        lQuery.setParameter("pesagemid", prPesagemId);
        lQuery.setParameter("couserid", prCoUserId);
        lQuery.setParameter("dataupd",  new Date());
        lQuery.setParameter("datacanc", new Date());
        lQuery.executeUpdate();
    }
    
    public void resetarPesagem(Long prPesagemId, Long prCoUserId) {
        String lStrQuery = "update EMAP.PesagemDiversos set pesoBruto = null, pesoLiquido = null, eixosId = null, produtoId = null, pagadorId = null,"
        		+ "clienteId = null, dataPeso = null, balanca = null, observacao = null, updated = :dataupd, couseridupd = :couserid  where id = :pesagemid";  
        Query lQuery = aSession.createQuery(lStrQuery);
        lQuery.setParameter("pesagemid", prPesagemId);
        lQuery.setParameter("couserid", prCoUserId);
        lQuery.setParameter("dataupd",  new Date());        
        lQuery.executeUpdate();
    }

}