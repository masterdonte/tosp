package tosp.plugin.celulose.kernel.viagemtrem.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.celulose.kernel.viagemtrem.model.ViagemTremDTO;
import tosp.plugin.celulose.kernel.viagemtrem.model.ViagemTremResourceDTO;
import tosp.plugin.celulose.kernel.viagemtrem.model.ViagemTremSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.generic.transportes.composicao.activity.ManutenirComposicaoTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoDTO;
import tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento.KDEstado;
import tosp.product.alm.nucleus.generic.transportes.trem.model.Trem;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremSpecification;

public class ViagemTremTaskAcitivity extends CoMaintainTaskActivity<TremMovimento, ViagemTremDTO, ViagemTremSpecification, CoResource, ViagemTremResourceDTO> {

	private ManutenirComposicaoTaskActivity aManutenirComposicaoTaskActivity;
	private ComposicaoSpecification aComposicaoSpecification;
	private TremSpecification aTremSpecification;
	private ComposicaoDTO aComposicaoDTO;
	private Trem aLocomotiva;

	public ViagemTremTaskAcitivity(CoContextExecution prCoContextExecution, String prTransactionName) {			
		super(prCoContextExecution, prTransactionName, TremMovimento.class, ViagemTremDTO.class, ViagemTremSpecification.class, CoResource.class, ViagemTremResourceDTO.class);		
		aComposicaoSpecification = new ComposicaoSpecification(prCoContextExecution, prTransactionName);
		aManutenirComposicaoTaskActivity = new ManutenirComposicaoTaskActivity(prCoContextExecution, prTransactionName);
		aTremSpecification = new TremSpecification(prCoContextExecution, prTransactionName);
		aComposicaoDTO = new ComposicaoDTO();
	}

	@Override
	public boolean prepareTask() {
		if (isPersistence(KDPersistence.kdInsert)) {
			aLocomotiva = aTremSpecification.findById(aDTO.getTransporteId());
			aEntity.setTerminalId(ConstantEmap.TERMINAL_ID);
			aEntity.setTransporteId(aDTO.getTransporteId());
			aEntity.setNomeTransporte(aLocomotiva.getNome());
            aEntity.setEstado(KDEstado.kdAberto);
            aEntity.setClasseCarga(aLocomotiva.getClasseCarga());
		}	
		return !withError();
	}
	
	@Override //Dá erro em qualquer update devido ao isValidState estar com problema. Este metodo tá aqui so pro super nao ser chamado
	protected boolean preConditional() {
		if (isPersistence(KDPersistence.kdInsert) && !aLocomotiva.getClasseCarga().equals(KDClasseCarga.kdCarga)) {
			error("msgGenericDetail", "A Classe Carga da locomotiva deve ser do tipo CARGA. Verifique o seu cadastro.");
		}	
		return !withError();
	}
		
	@Override
	public boolean semantic() {				
		if (isPersistence(KDPersistence.kdDelete)) {						
			Composicao lComposicao = aComposicaoSpecification.findById(aDTO.getComposicaoId());
			if (!aManutenirComposicaoTaskActivity.Do(lComposicao, aKDPersistence)) {
				this.aCoMessageList.addAll(aManutenirComposicaoTaskActivity.aCoMessageList);
			}
		}
		return super.semantic();
	}
	
	@Override
	protected boolean posConditional() {
		if (KDPersistence.kdInsert.equals(aKDPersistence)) {
			TremMovimento lTremMovimentoSalvo= (TremMovimento) this.getEntity();
			aComposicaoDTO.setNome(lTremMovimentoSalvo.getId() + " - " + lTremMovimentoSalvo.getNomeTransporte());
			aComposicaoDTO.setTransporteMovimentoId(lTremMovimentoSalvo.getId());
			aComposicaoDTO.setModal(KDModal.kdFerroviario);
			aComposicaoDTO.setCarrierId(lTremMovimentoSalvo.getCarrierId());
			aComposicaoDTO.setTipoComposicaoId(21L); // COMPOSIÇÃO FERROVIARIA PAN
			
			if (!aManutenirComposicaoTaskActivity.Do(getCoQueryObjetByEntidade(aComposicaoDTO), aKDPersistence)) {
				this.aCoMessageList.addAll(aManutenirComposicaoTaskActivity.aCoMessageList);
			}
		}
		return super.posConditional();
	}
	
	public CoQueryObject getCoQueryObjetByEntidade(CoEntityDTO CoEntityDTO) {
		CoQueryObject lCoQueryObject = new CoQueryObject();
        lCoQueryObject.fromJSON(CoEntityDTO.toJSON());
        return lCoQueryObject;
	}
	
	/*
	@Override
	public String getResult() {
		if (withError()) 
			return super.getResult();

		String lResult = "";
		
		if(isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)) {
			aEntityList = Arrays.asList(this.getEntity());
		}
		
		CoAggregate<TremMovimento> lCoAggregate = new CoAggregate<TremMovimento>(aEntityList);
		ViagemTremResourceDTO aViagemTremResourceDTO = new ViagemTremResourceDTO(new ViagemTremDTO(), aCoContextExecution, aTransactionName);
		lResult = aViagemTremResourceDTO.getDTO(lCoAggregate.toList()).toJSON();
		
		return lResult;
	}
	*/

	
}
