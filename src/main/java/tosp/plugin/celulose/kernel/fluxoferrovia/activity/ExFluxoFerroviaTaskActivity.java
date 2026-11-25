package tosp.plugin.celulose.kernel.fluxoferrovia.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coaggregate.CoAggregate;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.plugin.celulose.kernel.fluxoferrovia.model.FluxoFerroviaSpecification;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporte;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteDTO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteResourceDTO;

public class ExFluxoFerroviaTaskActivity extends CoTaskActivity {

	private List<ComposicaoTransporte> aResultList;
	private FluxoFerroviaSpecification aFluxoFerroviaSpecification;
	private ComposicaoSpecification aComposicaoSpecification;
	private CoQueryObjectDynamic aCoQueryObjectDyn;
	private Composicao aComposicao;

	public ExFluxoFerroviaTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aFluxoFerroviaSpecification = new FluxoFerroviaSpecification(prCoContextExecution, prTransactionName);
		aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		Boolean lTipo = aCoQueryObjectDyn.getAsType(ComposicaoTransporte.class.getSimpleName(), "tipoes");
		Long lTremMovId = aCoQueryObjectDyn.getAsLong(ComposicaoTransporte.class.getSimpleName(), "tremMovimentoId");

		if (lTremMovId == null || lTipo == null)
			error("msgGenericDetail", "Entrada/Saída e Viagem são obrigatórios.");	

		if (withError()) return false;

		aComposicao = aComposicaoSpecification.findByTransporteMovimentoId(lTremMovId);

		if (aComposicao == null)
			error("msgErrComposicao");	

		if (withError()) return false;

		aCoQueryObjectDyn.addFilterField(ComposicaoTransporte.class.getSimpleName(), "composicaoId", aComposicao.getId());		

		return !withError();
	}

	protected boolean semantic() {
		aResultList = aFluxoFerroviaSpecification.findByComposicao(aCoQueryObjectDyn);
		return !withError();
	}

	@Override
	public String getResult() {
		String lResult = super.getResult();
		if (!withError() && aResultList != null) {
			CoAggregate<ComposicaoTransporte> lCoAggregate = new CoAggregate<ComposicaoTransporte>(aResultList);
			ComposicaoTransporteResourceDTO lCoResourceDTO = new ComposicaoTransporteResourceDTO(new ComposicaoTransporteDTO(),aCoContextExecution, aTransactionName);
			lResult = lCoResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
		}
		return lResult;
	}

	public boolean Do(CoQueryObjectDynamic prCoQueryObjectDynamic) {
		this.aCoQueryObjectDyn = prCoQueryObjectDynamic;
		return action(aTransactionName);
	}
}