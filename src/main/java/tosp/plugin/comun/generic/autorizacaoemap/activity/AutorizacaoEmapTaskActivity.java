package tosp.plugin.comun.generic.autorizacaoemap.activity;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coactivity.CoTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.segregated.cosetting.model.CoSetting;
import tosp.foundation.core.segregated.cosetting.model.CoSettingSpecification;
import tosp.plugin.comun.generic.autorizacaoemap.model.AutorizacaoEmapSpecification;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.nucleus.segregated.autorizacao.activity.ManutenirAutorizacaoTaskActivity;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao.KDEstado;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao.KDPedido;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoDTO;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipo;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipoSpecification;

public class AutorizacaoEmapTaskActivity extends CoTaskActivity {
	
	private CoQueryObject aCoQueryObject;
	private AutorizacaoTipoSpecification aAutorizacaoTipoSpecification;
	private AutorizacaoEmapSpecification aAutorizacaoEmapSpecification;
	private ManutenirAutorizacaoTaskActivity aManutenirAutorizacaoTaskActivity;
	private AutorizacaoDTO aAutorizacaoDTO;
    private CoSettingSpecification aCoSettingSpecification;
    
    public AutorizacaoEmapTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
        aManutenirAutorizacaoTaskActivity = new ManutenirAutorizacaoTaskActivity(prCoContextExecution, prTransactionName);
        aAutorizacaoEmapSpecification = new AutorizacaoEmapSpecification(prCoContextExecution, prTransactionName);
        aAutorizacaoTipoSpecification = new AutorizacaoTipoSpecification(prCoContextExecution, prTransactionName);
        aCoSettingSpecification = new CoSettingSpecification(prCoContextExecution, prTransactionName);        
    }
    
    @Override
    protected boolean prepareTask() {
    	AutorizacaoTipo lAutorizacaoTipo = aAutorizacaoTipoSpecification.findByUniqueField("constante", "C_AUTORIZACAO_FLUXO");
    	List<AutorizacaoDTO> lCoAutorizacaoDTO = aCoQueryObject.fromType(AutorizacaoDTO.class);
    	aAutorizacaoDTO = lCoAutorizacaoDTO.get(0);
    	aAutorizacaoDTO.setAutorizacaoTipoId(lAutorizacaoTipo.getId());
    	
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    	CoSetting lCoSetting = aCoSettingSpecification.findByUniqueField("key", "VALIDADE_AUTORIZACAO");
    	
		Date lValidade = CoDateUtils.addHours(new Date(), Integer.parseInt(lCoSetting.getValue()));
    	aAutorizacaoDTO.setValidade(dateFormat.format(lValidade));
		
    	aAutorizacaoDTO.setTerminalId(ConstantEmap.TERMINAL_ID);
    	
    	aAutorizacaoDTO.setPedido(KDPedido.kdCliente);
    	
    	return super.prepareTask();
    }
    
    @Override
    protected boolean preConditional(){
    	
    	CoSetting lCoSetting = aCoSettingSpecification.findByUniqueField("key", "QTD_LIMITE_AUTORIZACAO");
        
    	List<Autorizacao> lAutorizacao = aAutorizacaoEmapSpecification.findAutorizacaoByCliente(aAutorizacaoDTO.getClienteIdFin());
		
		if(lAutorizacao.size() >= Integer.parseInt(lCoSetting.getValue())) {
			aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Cliente informado já possui o máximo de autorizações válidas"));
			return false;
		}
		
    	return !withError();
    }
    
    @Override
    protected boolean semantic() {
    	
        aManutenirAutorizacaoTaskActivity.Do(aAutorizacaoDTO, KDPersistence.kdInsert);
        this.aCoMessageList.addAll(aManutenirAutorizacaoTaskActivity.aCoMessageList);
        
        if(withError()) return false;
        
        CoQueryObject lCoQueryObject = new CoQueryObject();
        AutorizacaoDTO lDTO = new AutorizacaoDTO(aManutenirAutorizacaoTaskActivity.getEntity(), getCulture());
        lCoQueryObject.add(lDTO);
        
        aManutenirAutorizacaoTaskActivity.doProcessar(lCoQueryObject, KDEstado.kdAutorizado);
        this.aCoMessageList.addAll(aManutenirAutorizacaoTaskActivity.aCoMessageList);
        
    	return !withError();
    }
    

    @Override
    protected boolean posConditional() {
        return !withError();
    }
    
	public boolean Do(CoQueryObject prCoQueryObject) {
        aCoQueryObject = prCoQueryObject;
        return action(aTransactionName);
    }
}
