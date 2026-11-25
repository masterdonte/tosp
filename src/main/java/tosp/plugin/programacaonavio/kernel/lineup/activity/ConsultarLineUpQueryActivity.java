package tosp.plugin.programacaonavio.kernel.lineup.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoQueryActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpResourceDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUpSpecification;

public class ConsultarLineUpQueryActivity extends CoQueryActivity<LineUp, LineUpDTO, LineUpSpecification, LineUpResourceDTO> {

    public enum KDQuery {
        findLineUp
    }

    private KDQuery aQuery;

    public ConsultarLineUpQueryActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, LineUp.class, LineUpDTO.class, LineUpSpecification.class, LineUpResourceDTO.class);
    }

    protected boolean semantic() {
        if (aQuery.equals(KDQuery.findLineUp)) {
            aEntityList = aSpecification.findByFilter(aCoQueryObjectDynamic);
        }
        return !aCoMessageList.withError();
    }

    public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic, KDQuery prKDQuery) {
        this.aCoQueryObjectDynamic = prCoQueryObjectDynamic;
        this.aQuery = prKDQuery;
        return action(aTransactionName);
    }

    @Override
    public String getResult() {
        CoAggregate<LineUp> lCoAggregate = new CoAggregate<LineUp>(aEntityList);
        LineUpResourceDTO lCoResourceDTO = new LineUpResourceDTO(new LineUpDTO(), aCoContextExecution, aTransactionName);
        return lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
    }

}
