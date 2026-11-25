package tosp.plugin.celulose.kernel.viagemtrem.activity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoJSON;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteDTO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoSpecification;

public class ExcluirTransporteTaskActivity extends CoTaskActivity {

	private Composicao aComposicao;
	private CoQueryObject aCoQueryObject;
	private ComposicaoTransporteDTO aCompTransporteDTO;
	private ComposicaoSpecification aComposicaoSpecification;
	private TremMovimentoSpecification aTremMovimentoSpecification;
	private ComposicaoTransporteSpecification aCompTransporteSpecification;

	public ExcluirTransporteTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName);
		aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);
		aTremMovimentoSpecification = new TremMovimentoSpecification(prCoContextExecution, prTransactionName);
		aCompTransporteSpecification = new ComposicaoTransporteSpecification(prCoContextExecution, prTransactionName);
	}

	@Override
	protected boolean prepareTask() {
		List<ComposicaoTransporteDTO> lCoEntityDTO = aCoQueryObject.fromType(ComposicaoTransporteDTO.class);
		if (lCoEntityDTO.isEmpty()) {
			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
		} else {
			aCompTransporteDTO = lCoEntityDTO.get(0);			
			aComposicao = aComposicaoSpecification.findById(aCompTransporteDTO.getComposicaoId());
		}
		return super.prepareTask();
	}

	@Override
	protected boolean preConditional() {
		aHashMap.clear();
		aHashMap.put("estado", TransporteMovimento.KDEstado.kdEmOperacao.ordinal());
		aHashMap.put("tremMovimentoId",aComposicao.getTransporteMovimentoId());
		List<TremMovimento> lTrens = aTremMovimentoSpecification.findByFilter(aHashMap);
		boolean lExists = false;
		
		for(TremMovimento lTrem : lTrens) {
			if(lTrem.getTransporteId().equals(aCompTransporteDTO.getTransporteId())) {
				lExists = true;
				break;
			}
		}
						
		if (lExists)
			error("msgGenericDetail", "Transporte já tem entrada na área primária.");

		return !withError();
	}

	@Override
	protected boolean semantic() {
		List<BigDecimal> lList = Arrays.asList(new BigDecimal(aCompTransporteDTO.getId()));
		try {
			aCompTransporteSpecification.delete(lList);
		}catch (Exception e) {
			error("msgGenericDetail", "Ocorreu um erro ao tentar excluir o registro.");
			error("msgGenericDetail", e.getMessage());
		}	
		return !withError();
	}	

	@Override
	public String getResult() {
		String lResult = super.getResult();
		if (!this.aCoMessageList.withError()) {
			lResult = CoJSON.toJSON(this.aCompTransporteDTO);
		}
		return lResult;
	}

	public void Do(CoQueryObject prCoQueryObjectDynamic) {
		aCoQueryObject = prCoQueryObjectDynamic;
		action(aTransactionName);
	}

}
