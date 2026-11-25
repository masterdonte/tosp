package tosp.plugin.programacaonavio.kernel.lineup.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.cocontroller.CoController;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.programacaonavio.kernel.lineup.activity.LineUpServiceActivity;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp;

@RestController
@RequestMapping(value = "/ManutenirEmapLineUp", produces = CoConstant.PRODUCES)
public class LineUpController extends CoController {

    @RequestMapping(value = "/consultar", method = RequestMethod.POST)
    public String consultar(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);

        LineUpServiceActivity lLineUpServiceActivity = new LineUpServiceActivity(getCoContextExecution());
        return lLineUpServiceActivity.DoFindLineUp(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/filtrar", method = RequestMethod.POST)
    public String filtrar(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);

        LineUpServiceActivity lLineUpServiceActivity = new LineUpServiceActivity(getCoContextExecution());
        return lLineUpServiceActivity.Do(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/calcularLineUp", method = RequestMethod.POST)
    public String calcular(@RequestBody String prJSON) {

        LineUpServiceActivity lLineUpServiceActivity = new LineUpServiceActivity(getCoContextExecution());
        return lLineUpServiceActivity.DoCalcularLineUp();
    }

    @RequestMapping(value = "/atualizar", method = RequestMethod.POST)
    public String atualizar(@RequestBody String prJSON) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(prJSON);

        LineUpServiceActivity lLineUpServiceActivity = new LineUpServiceActivity(getCoContextExecution());
        return lLineUpServiceActivity.DoAtualizarLineUp(lCoQueryObjectDynamic);
    }

    @RequestMapping(value = "/buscarTipos", method = RequestMethod.GET)
    public String listarTipos() {
        return CoEnumUtil.toJSON(LineUp.KDTipo.class, getCulture());
    }

}
