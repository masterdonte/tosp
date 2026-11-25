package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;

public class CabecosSpecification extends CoSpecification<Cabecos> {

    public CabecosSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, Cabecos.class, prTransactionName);
    }
    
    @Override
    public List<Cabecos> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {
    	return super.findAll();
    }

}
