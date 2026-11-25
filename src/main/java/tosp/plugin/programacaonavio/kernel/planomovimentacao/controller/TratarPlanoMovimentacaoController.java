package tosp.plugin.programacaonavio.kernel.planomovimentacao.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.kernel.cocontroller.CoMaintainController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.activity.PlanoMovimentacaoServiceActivity;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;

@RestController
@RequestMapping(value = "/TratarPlanoMovimentacao", produces = CoConstant.PRODUCES)
public class TratarPlanoMovimentacaoController extends CoMaintainController<PlanoMovimentacaoServiceActivity> {

    public TratarPlanoMovimentacaoController() {
        super(PlanoMovimentacaoServiceActivity.class);
    }

    public TratarPlanoMovimentacaoController(Class<PlanoMovimentacaoServiceActivity> prMaintainServiceActivityClass) {
        super(prMaintainServiceActivityClass);

    }

    @RequestMapping(value = "/validar", method = RequestMethod.POST)
    public String validarPlano(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(getCoContextExecution());
        return lPlanoMovimentacaoServiceActivity.DoTratarPlanoMovimentacao(lCoQueryObject, KDEstado.kdValidado);
    }

    @RequestMapping(value = "/aprovar", method = RequestMethod.POST)
    public String aprovarPlano(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(getCoContextExecution());
        String temp = lPlanoMovimentacaoServiceActivity.DoTratarPlanoMovimentacao(lCoQueryObject, KDEstado.kdAprovado);
        return temp;
    }

    @RequestMapping(value = "/reprovar", method = RequestMethod.POST)
    public String reprovarPlano(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(getCoContextExecution());
        return lPlanoMovimentacaoServiceActivity.DoTratarPlanoMovimentacao(lCoQueryObject, KDEstado.kdReprovado);
    }

    @RequestMapping(value = "/processar", method = RequestMethod.POST)
    public String processarPlano(@RequestBody String prJSON) {
        CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(prJSON);
        PlanoMovimentacaoServiceActivity lPlanoMovimentacaoServiceActivity = new PlanoMovimentacaoServiceActivity(getCoContextExecution());
        return lPlanoMovimentacaoServiceActivity.DoProcessarPlanoMovimentacao(lCoQueryObject, KDEstado.kdProcessado);
    }
}
