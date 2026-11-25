package tosp.plugin.programacaonavio.kernel.lineup.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoServiceActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.lineup.activity.ConsultarLineUpQueryActivity.KDQuery;

public class LineUpServiceActivity extends CoServiceActivity {

    public LineUpServiceActivity(CoContextExecution prCoContextExecution) {
        super(prCoContextExecution);
    }

    public String DoCalcularLineUp() {
        CalcularLineUpTaskActivity lCalcularLineUpTaskActivity = new CalcularLineUpTaskActivity(aCoContextExecution, aTransactionName);
        lCalcularLineUpTaskActivity.Do();
        return lCalcularLineUpTaskActivity.getResult();
    }

    public String Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        ManutenirLineUpTaskActivity lManutenirLineUpTaskActivity = new ManutenirLineUpTaskActivity(aCoContextExecution, aTransactionName);
        lManutenirLineUpTaskActivity.Do(prCoQueryObjectDynamic);
        return lManutenirLineUpTaskActivity.getResult();
    }

    public String DoAtualizarLineUp(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        AtualizarLineUpTaskActivity lAtualizarLineUpTaskActivity = new AtualizarLineUpTaskActivity(aCoContextExecution, aTransactionName);
        lAtualizarLineUpTaskActivity.Do(prCoQueryObjectDynamic);
        return lAtualizarLineUpTaskActivity.getResult();
    }

    public String DoFindLineUp(CoQueryObjectDynamic lCoQueryObjectDynamic) {
        ConsultarLineUpQueryActivity lQueryActivity = new ConsultarLineUpQueryActivity(aCoContextExecution, aTransactionName);
        lQueryActivity.Do(lCoQueryObjectDynamic, KDQuery.findLineUp);
        return lQueryActivity.getResult();
    }
}
