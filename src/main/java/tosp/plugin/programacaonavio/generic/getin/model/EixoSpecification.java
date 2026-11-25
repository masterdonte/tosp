package tosp.plugin.programacaonavio.generic.getin.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoMovimento;

public class EixoSpecification extends CoSpecification<Getin> {

	public EixoSpecification(CoContextExecution prCoContextExecution,String prTransactionName) {
		super(prCoContextExecution, Getin.class, prTransactionName);
	}
	
	public int atualizaEixo(CoQueryObjectDynamic prCQOD) {
		String placa = prCQOD.getAsString(aFilter, "placaEixo");
		Integer nroEixo = prCQOD.getAsInteger(aFilter, "nroEixo");

		StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("SELECT DISTINCT v FROM VeiculoMovimento v, TransporteMovimento t ");
        lStrQuery.append(" WHERE v.id = t.id AND t.saida is null");
        lStrQuery.append(" AND t.nomeTransporte = :nomeTransporte");
        lStrQuery.append(" AND v.nroEixos <> :nroEixo");
        
        Query lQuery = aSession.createQuery(lStrQuery.toString());
        lQuery.setParameter("nomeTransporte", placa);
        lQuery.setParameter("nroEixo", nroEixo);
      
        @SuppressWarnings("unchecked")
		List<VeiculoMovimento> veiculoMovimentos = lQuery.list();
        
        if (veiculoMovimentos.size() == 0) {
        	return 0;
        }
        
        List<Long> idsVeiculoMovimento = new ArrayList<>();
        for (VeiculoMovimento veiculo: veiculoMovimentos) {        	
        	idsVeiculoMovimento.add(veiculo.getId());
		}
        
        atualizarVeiculoMovimento(nroEixo, idsVeiculoMovimento);
        atualizarTransporteBuffer(nroEixo, idsVeiculoMovimento);
        
        return 1;
        
	}
	
	private int atualizarVeiculoMovimento(Integer nroEixo, List<Long> idsVeiculoMovimento) {
		
	 	StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("UPDATE NUCLEUS.VEICULOMOVIMENTO V SET V.NROEIXOS = :nroEixo WHERE V.ID IN (:ids)");
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
        
        lQuery.setParameter("nroEixo", nroEixo);
        lQuery.setParameterList("ids", idsVeiculoMovimento);
       
        return lQuery.executeUpdate();				
	}
	
	private int atualizarTransporteBuffer(Integer nroEixo, List<Long> idsVeiculoMovimento) {
		
		StringBuilder lStrQuery = new StringBuilder();
		lStrQuery.append("UPDATE AGE.TRANSPORTEBUFFER T SET T.NROEIXOS = :nroEixo WHERE T.TRANSPORTEMOVIMENTOID IN (:ids)");
		SQLQuery lQuery = aSession.createSQLQuery(lStrQuery.toString());
		
		lQuery.setParameter("nroEixo", nroEixo);
		lQuery.setParameterList("ids", idsVeiculoMovimento);
		
		return lQuery.executeUpdate();				
	}
	
	

}
