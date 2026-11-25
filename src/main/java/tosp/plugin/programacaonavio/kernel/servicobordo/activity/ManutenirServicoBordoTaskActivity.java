package tosp.plugin.programacaonavio.kernel.servicobordo.activity;

import org.joda.time.DateTime;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo.KDEstadoServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoResourceDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoSpecification;

public class ManutenirServicoBordoTaskActivity extends CoMaintainTaskActivity<ServicoBordo, ServicoBordoDTO, ServicoBordoSpecification, CoResource, ServicoBordoResourceDTO>{
	
	private ServicoBordo aServicoBordoOld = null;
	
	public ManutenirServicoBordoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, prTransactionName, ServicoBordo.class, ServicoBordoDTO.class, ServicoBordoSpecification.class, CoResource.class, ServicoBordoResourceDTO.class);
	}

	@Override
	protected boolean prepareTask() {		
		if (KDPersistence.kdDelete.equals(aKDPersistence)) {
			if (!aEntity.getEstado().equals(KDEstadoServicoBordo.kdProposto)) {
				this.aCoMessageList.add(aCoLocalization.getMessage("errorNaoPodeExcluirComEstadoServicoBordoDiferenteProposto", KDType.kdError));
			}
		}

		if (isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)) {
			if (aDTO.getAtracadoPorto() == null)
				this.aCoMessageList.add(aCoLocalization.getMessage("atracadoPorto.nulll", KDType.kdError));

			if (aDTO.getFundeado() == null)
				this.aCoMessageList.add(aCoLocalization.getMessage("fudeado.nulll", KDType.kdError));					

			if (aDTO.getFundeado() == 0 && aDTO.getClienteFinId() == null)
				this.aCoMessageList.add(aCoLocalization.getMessage("errorClienteFinanceiroObrigatorio", KDType.kdError));

			if (aDTO.getAtracadoPorto() == 0 && aDTO.getNavioId() == null)
				this.aCoMessageList.add(aCoLocalization.getMessage("errorNavioObrigatorio", KDType.kdError));

			if (aDTO.getAtracadoPorto() == 1 && aDTO.getPedidoAtracacaoId() == null)
				this.aCoMessageList.add(aCoLocalization.getMessage("errorPedidoAtracaoObrigatorio", KDType.kdError));

			if (aDTO.getPedidoAtracacaoId() == null && aDTO.getNavioId() == null) 
				this.aCoMessageList.add(aCoLocalization.getMessage("errorPedidoAtracaoOuNavioObrigatorio", KDType.kdError));
			
			if (aDTO.getTipoFornecimento() == null)
				error("msgGenericDetail","Tipo Fornecimento é obrigatório");
			
		}

		return super.prepareTask();
	}
	
	@Override
	protected boolean preConditional() {
		
		if (isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)) {
			if(aDTO.getAtracadoPorto() == 0) {
				aEntity.setPedidoAtracacaoId(null);
			}
			
			if(aDTO.getAtracadoPorto() == 1) {
				aEntity.setNavioId(null);
			}
			
			DateTime lHoraReferencia = new DateTime(aEntity.getData());
			DateTime lHoraMinima = DateTime.now().plusHours(6);		
			
			if (isPersistence(KDPersistence.kdInsert) && lHoraReferencia.isBefore(lHoraMinima)) {		
				error("msgGenericDetail","O serviço de bordo deve ser solicitado com antecedência mínima de 6h. Próximo horário disponível: " + CoDateUtils.toDateTimeString(lHoraMinima.plusMinutes(1).toDate(), getLocale()));
			}
			
			if (isPersistence(KDPersistence.kdUpdate)) {
				aServicoBordoOld = aSpecification.findById(aEntity.getId());			
				if(aServicoBordoOld.getEstado() == aEntity.getEstado() && lHoraReferencia.isBefore(lHoraMinima)){
					error("msgGenericDetail","O serviço de bordo deve ser solicitado com antecedência mínima de 6h. Próximo horário disponível: " + CoDateUtils.toDateTimeString(lHoraMinima.plusMinutes(1).toDate(), getLocale()));
				}
			}
		}
		
		return super.preConditional();
	}

}
