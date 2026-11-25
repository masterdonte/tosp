package tosp.plugin.hardware.kernel.pesagemdiversos.activity;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversos;
import tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosDTO;
import tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosResourceDTO;
import tosp.plugin.hardware.kernel.pesagemdiversos.model.PesagemDiversosSpecification;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraTolerancia;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoTaraToleranciaSpecification;

public class ManutenirPesagemDiversosTaskActivity extends
        CoMaintainTaskActivity<PesagemDiversos, PesagemDiversosDTO, PesagemDiversosSpecification, CoResource, PesagemDiversosResourceDTO> {
	
	private VeiculoTaraToleranciaSpecification aEixosSpecification = null;

    public ManutenirPesagemDiversosTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, PesagemDiversos.class, PesagemDiversosDTO.class,
                PesagemDiversosSpecification.class, CoResource.class, PesagemDiversosResourceDTO.class);        
        aEixosSpecification = new VeiculoTaraToleranciaSpecification(prCoContextExecution, prTransactionName);
    }
    
    @Override
    protected boolean preConditional() {
    	boolean conTaraAut = KDPersistence.kdUpdate.equals(aKDPersistence) && aEntity.getTaraManual() == 0;
    	boolean conTaraMan = KDPersistence.kdInsert.equals(aKDPersistence) && aEntity.getTaraManual() == 1;
    	
    	if(conTaraAut || conTaraMan) {    		
    		if(aEntity.getProdutoId() == null) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("erroMercadoriaObrigatorio", KDType.kdError));
    		}
    		if(aEntity.getClienteId() == null) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("erroClienteObrigatorio", KDType.kdError));
    		}
    		if(aEntity.getPagadorId() == null) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Pagador não informado"));
    		}
    		if(aEntity.getEixosId() == null) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("errorNroEixosObrigatorio", KDType.kdError));
    		}    		
    		if(aEntity.getPesoBruto() == null || aEntity.getPesoTara() == null || aEntity.getDataTara() == null || aEntity.getDataPeso() == null ) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("errorDadosInvalidos", KDType.kdError));
    		}
    		if(withError()) return false;
    		VeiculoTaraTolerancia lEixos = aEixosSpecification.findById(aEntity.getEixosId());
    		if(aEntity.getPesoBruto().compareTo(lEixos.getPesoMaximo()) > 0 ) {
    			this.aCoMessageList.add(aCoLocalization.getMessage("errorPesoMaximoExcedido", KDType.kdError));
    		}
    	}   		
    	return super.preConditional();
    }
}