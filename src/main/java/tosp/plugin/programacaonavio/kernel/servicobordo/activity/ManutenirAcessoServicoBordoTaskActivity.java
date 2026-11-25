package tosp.plugin.programacaonavio.kernel.servicobordo.activity;

import java.util.Date;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.AcessoServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.AcessoServicoBordoDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.AcessoServicoBordoDTO.KdAcessoTipoAcao;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.AcessoServicoBordoResourceDTO;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.AcessoServicoBordoSpecification;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordo.KDEstadoServicoBordo;
import tosp.plugin.programacaonavio.kernel.servicobordo.model.ServicoBordoSpecification;

public class ManutenirAcessoServicoBordoTaskActivity extends CoMaintainTaskActivity<AcessoServicoBordo, AcessoServicoBordoDTO, AcessoServicoBordoSpecification, CoResource, AcessoServicoBordoResourceDTO>{
	
	private ServicoBordoSpecification aServicoBordoSpecification;
	private ServicoBordo aServicoBordo;
		
	public ManutenirAcessoServicoBordoTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, AcessoServicoBordo.class, AcessoServicoBordoDTO.class, AcessoServicoBordoSpecification.class, CoResource.class,
                AcessoServicoBordoResourceDTO.class);
        aServicoBordoSpecification = new ServicoBordoSpecification(prCoContextExecution, prTransactionName);        
    }
	
	@Override
	protected boolean prepareTask() {
		if (isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate)) {			
			aServicoBordo = aServicoBordoSpecification.findById(aDTO.getServicoBordoId());
			
			if(KdAcessoTipoAcao.kdRegistrarEntrada.equals(aDTO.getTipoAcao())) {//KDInsert
				if (!aServicoBordo.podeEfetivarEntrada())
					error("errorAcessoNegadoServicoBordoExecutado");
				
				if(withError()) return false;

				if (aEntity.getEntrada() != null)
					error("errorEntradaJaRegistrada");
				else
					aEntity.setEntrada(new Date());			
			}
			
			if(KdAcessoTipoAcao.kdRegistrarSaida.equals(aDTO.getTipoAcao())) {//KDUpdate
				if (aEntity.getSaida() != null)
					error("errorSaidaJaRegistrada");
				else
					aEntity.setSaida(new Date());		
			}
		}				
		return !withError();
	}
	
	@Override
	protected boolean posConditional() {
		if (isPersistence(KDPersistence.kdInsert,KDPersistence.kdUpdate)) {			
			if (KdAcessoTipoAcao.kdRegistrarEntrada.equals(aDTO.getTipoAcao()) && aServicoBordo.getEstado().equals(KDEstadoServicoBordo.kdAutorizado)) {
				aServicoBordoSpecification.updateEstado(aEntity.getServicoBordoId(), KDEstadoServicoBordo.kdServicoEmExecucao);
			}
			
			if (KdAcessoTipoAcao.kdRegistrarSaida.equals(aDTO.getTipoAcao()) && aSpecification.findAcessoSemSaida(aServicoBordo.getId()).isEmpty() ) {
				aServicoBordoSpecification.updateEstado(aEntity.getServicoBordoId(), KDEstadoServicoBordo.kdServicoExecutado);
			}						
		}		
		return super.posConditional();
	}
}
