package tosp.plugin.comun.generic.vistoriaemap.activity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoriaSpecification;
import tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoria;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap.KDEstado;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmapDTO;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmapResourceDTO;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmapSpecification;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItem;
import tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItemSpecification;
import tosp.product.alm.nucleus.segregated.bloqueio.activity.ManutenirBloqueioTaskActivity;
import tosp.product.alm.nucleus.segregated.bloqueio.model.Bloqueio;

public class VistoriaEmapTaskActivity extends CoMaintainTaskActivity<VistoriaEmap, VistoriaEmapDTO, VistoriaEmapSpecification, CoResource, VistoriaEmapResourceDTO> {
	
	private VistoriaItemTaskActivity aVistoriaItemTaskActivity;
	private VistoriaItemSpecification aVistoriaItemSpecification;
	private ChecklistVistoriaSpecification aChecklistVistoriaSpecification;
	private ManutenirBloqueioTaskActivity aManutenirBloqueioTaskActivity;	
	private List<Bloqueio> lColBloqueioInspecao = new ArrayList<Bloqueio>();

    public VistoriaEmapTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, VistoriaEmap.class, VistoriaEmapDTO.class, VistoriaEmapSpecification.class, CoResource.class, VistoriaEmapResourceDTO.class);
        aVistoriaItemTaskActivity = new VistoriaItemTaskActivity(prCoContextExecution, prTransactionName);
        aVistoriaItemSpecification = new VistoriaItemSpecification(prCoContextExecution, prTransactionName);
        aChecklistVistoriaSpecification = new ChecklistVistoriaSpecification(prCoContextExecution, prTransactionName);
        aManutenirBloqueioTaskActivity = new ManutenirBloqueioTaskActivity(prCoContextExecution, prTransactionName);
    }    
    
    @Override
    protected boolean preConditional(){
    	if(KDPersistence.kdInsert.equals(aKDPersistence)) {
    		aEntity.setIp(aCoContextExecution.get("IPUSUARIO").toString());
    		
    		if(aEntity.getDias() != null) {
    			Date lValidade = CoDateUtils.addDays(aEntity.getDias(), aEntity.getVistoria());
    			lValidade = CoDateUtils.addHours(lValidade, 9);
    			aEntity.setValidade(lValidade);    			
    		}
    		
    		if(aSpecification.existeVistoriaEmAnalise(aEntity.getTransporteId(), aEntity.getChecklistVistoriaId()))
    			error("msgGenericDetail", "Existe uma vistoria em análise para esse veículo referente ao checklist selecionado.");
    	}
    	
    	if (isPersistence(KDPersistence.kdUpdate)) {
        	if(!aEntity.getEstado().equals(KDEstado.kdEmAnalise)){
        		error("estadoProibidoAlterar");
        		return false;
        	}
        	
        	finalizarVistoria();        	        	
        }
    	
    	return !withError();
    }

    @Override
    protected boolean posConditional() {
    	
    	if (! isPersistence(KDPersistence.kdInsert, KDPersistence.kdUpdate )) return true; 
    	
    	boolean isInspecaoAleatoria = aChecklistVistoriaSpecification.isChecklistDeInspecaoAleatoria(aEntity.getChecklistVistoriaId());
    		
    	if (isInspecaoAleatoria)
    		lColBloqueioInspecao = aChecklistVistoriaSpecification.findBloqueioInspecaoAleatoria(aEntity.getTransporteId());    	
    	
    	if (isPersistence(KDPersistence.kdInsert)) {
    		
    		if (isInspecaoAleatoria && lColBloqueioInspecao.isEmpty()) {
        		error("msgGenericDetail", "Não existe bloqueio de inspeção aleatória para esse veículo.");        		
        	}
    		
        	gerarVistoriaItens();
        }
    	
    	if (isPersistence(KDPersistence.kdUpdate) && isInspecaoAleatoria && aEntity.getEstado().equals(KDEstado.kdAprovado)) {
    		desbloqueioVeiculoPorInspecaoAleatoria();        	
        }       
      	
        return !withError();
    }
    
    private void desbloqueioVeiculoPorInspecaoAleatoria() {    	    	    	    	
    	
    	for (Bloqueio lBloqueio: lColBloqueioInspecao) {
            lBloqueio.setDesbloqueio(new Date());
            lBloqueio.setDesbloqueioUsuarioId(getCoSession().getCoUserId());            
            CoQueryObject lCoQuery = new CoQueryObject();
            lCoQuery.add(lBloqueio);
            if (!aManutenirBloqueioTaskActivity.Do(lCoQuery, KDPersistence.kdUpdate)) {
                this.aCoMessageList.addList(aManutenirBloqueioTaskActivity.aCoMessageList);
            }
        }		
	}

	private void finalizarVistoria() {
    	boolean hasAtLeastOneRepproved = false;
    	boolean hasAtLeastOneApproved  = false;
    	List<VistoriaItem> lVItens = aVistoriaItemSpecification.findByField("vistoriaId", aEntity.getId());
    	for(VistoriaItem vItem : lVItens){
    		if(vItem.getEstado() == 0 ) hasAtLeastOneRepproved = true;
    		if(vItem.getEstado() == 1 ) hasAtLeastOneApproved  = true;    		
    	}
    	
    	boolean result = hasAtLeastOneApproved && hasAtLeastOneRepproved == false;
    			
   		aEntity.setEstado(result ? KDEstado.kdAprovado : KDEstado.kdReprovado);
	}
    
	private void gerarVistoriaItens(){		
		if(withError()) return;
			
    	List<ItemChecklistVistoria> lItensVistoria = aSpecification.findItensAtivosByChecklist(aEntity.getChecklistVistoriaId());
        for (ItemChecklistVistoria itemVistoria : lItensVistoria) {
            VistoriaItem vistoriaItem = new VistoriaItem();
            vistoriaItem.setVistoriaId(aEntity.getId());
            vistoriaItem.setItemVistoriaId(itemVistoria.getId());
            vistoriaItem.setEstado(0);
            if(!aVistoriaItemTaskActivity.Do(vistoriaItem, KDPersistence.kdInsert)){            	
            	this.aCoMessageList.addList(aVistoriaItemTaskActivity.aCoMessageList);
            	return;
            }
        }
    }

}
