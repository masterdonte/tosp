package tosp.plugin.celulose.kernel.etiquetaviagem.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoQueryActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.ExNotaFiscalSpecification;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalDTO;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalResourceDTO;

public class ExNotaFiscalQueryActivity
        extends CoQueryActivity<NotaFiscal, NotaFiscalDTO, ExNotaFiscalSpecification, NotaFiscalResourceDTO> {

    private List<?> aResultList;
    private String aResult;

    public ExNotaFiscalQueryActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, NotaFiscal.class, NotaFiscalDTO.class, ExNotaFiscalSpecification.class,
                NotaFiscalResourceDTO.class);
    }

    @SuppressWarnings("unchecked")
	protected boolean semantic() {

        aResultList = aSpecification.findByFilter(aCoQueryObjectDynamic);

        CoAggregate<NotaFiscal> lCoAggregate = new CoAggregate<NotaFiscal>((List<NotaFiscal>) aResultList);
        NotaFiscalResourceDTO lCoResourceDTO = new NotaFiscalResourceDTO(new NotaFiscalDTO(), aCoContextExecution, aTransactionName);
        aResult = lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
        return !withError();
    }

    public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;
        return action(aTransactionName);
    }

    @Override
    public String getResult() {
        return aResult;
    }

}