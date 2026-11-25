package tosp.product.alm.management.exbillemap.segregated.tratadorevento.activity;

import org.apache.commons.lang3.BooleanUtils;

import tosp.common.abm.kernel.mensagem.activity.TratadorEventoTaskActivity;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity.GerarAptAcessoAquaviarioTaskActivity;
import tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity.GerarAptAcostagemTaskActivity;
import tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity.GerarAptInfraestruturaTerrestreTaskActivity;
import tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity.GerarAptServicoAmarracaoTaskActivity;
import tosp.product.alm.management.exbillemap.kernel.gerarapontamento.activity.GerarAptServicoPesagemTaskActivity;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class TEBillFecharOperacaoModalTaskActivity extends TratadorEventoTaskActivity{
	
	private OperacaoModalSpecification aOperacaoModalSpecification;
	private GerarAptAcessoAquaviarioTaskActivity aGerarAptAcessoAquaviarioTaskActivity;
	private GerarAptAcostagemTaskActivity aGerarAptAcostagemTaskActivity;
	private GerarAptInfraestruturaTerrestreTaskActivity aGerarAptInfraestruturaTerrestreTaskActivity;
    private GerarAptServicoPesagemTaskActivity aGerarAptServicoPesagemTaskActivity;
    private GerarAptServicoAmarracaoTaskActivity aGerarAptServicoAmarracaoTaskActivity;
    private Boolean []aTabela = new Boolean[5];

    public TEBillFecharOperacaoModalTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
        
        aGerarAptAcessoAquaviarioTaskActivity = new GerarAptAcessoAquaviarioTaskActivity(prCoContextExecution, prTransactionName);
        aGerarAptAcostagemTaskActivity = new GerarAptAcostagemTaskActivity(prCoContextExecution, prTransactionName);        
        aGerarAptInfraestruturaTerrestreTaskActivity = new GerarAptInfraestruturaTerrestreTaskActivity(prCoContextExecution, prTransactionName);
        aGerarAptServicoPesagemTaskActivity = new GerarAptServicoPesagemTaskActivity(prCoContextExecution, prTransactionName);
        aGerarAptServicoAmarracaoTaskActivity = new GerarAptServicoAmarracaoTaskActivity(prCoContextExecution, prTransactionName);
    }

    @Override
    protected boolean preConditional() {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();
        lCoQueryObjectDynamic.fromJSON(aMensagem.getParametros());
        
        Long lTransporteMovimentoId = lCoQueryObjectDynamic.getAsLong(TransporteMovimento.class.getSimpleName(), "id");       
        Long lOperacaoModalId = lCoQueryObjectDynamic.getAsLong(OperacaoModal.class.getSimpleName(), "id");        
        
        aTabela[0] = lCoQueryObjectDynamic.getAsType(OperacaoModal.class.getSimpleName(), "tabela01");
        aTabela[1] = lCoQueryObjectDynamic.getAsType(OperacaoModal.class.getSimpleName(), "tabela02");
        aTabela[2] = lCoQueryObjectDynamic.getAsType(OperacaoModal.class.getSimpleName(), "tabela03");
        aTabela[3] = lCoQueryObjectDynamic.getAsType(OperacaoModal.class.getSimpleName(), "tabela7p");
        aTabela[4] = lCoQueryObjectDynamic.getAsType(OperacaoModal.class.getSimpleName(), "tabela7a");
        
        OperacaoModal lOperacaoModal = aOperacaoModalSpecification.findById(lOperacaoModalId);        
        
        if(lOperacaoModal == null)
        	aCoMessageList.add(aCoLocalization.getMessage("msgGenericDetail", KDType.kdError, "Operacao Modal ou Transporte Movimento não definido"));

        if(!withError() && lTransporteMovimentoId == null) {
        	lCoQueryObjectDynamic.addFilterField(TransporteMovimento.class.getSimpleName(), "id", lOperacaoModal.getTransporteMovimentoId());
        	aMensagem.setParametros(lCoQueryObjectDynamic.toJSON());
        }
                
        return !aCoMessageList.withError();
    }

    @Override
    protected boolean semantic() {
        if (BooleanUtils.isNotFalse(aTabela[0]) && !aGerarAptAcessoAquaviarioTaskActivity.Do(aMensagem))
            aCoMessageList.addAll(aGerarAptAcessoAquaviarioTaskActivity.aCoMessageList);
    
        if (!withError() && BooleanUtils.isNotFalse(aTabela[1]) && !aGerarAptAcostagemTaskActivity.Do(aMensagem))
            aCoMessageList.addAll(aGerarAptAcostagemTaskActivity.aCoMessageList);

        if (!withError() && BooleanUtils.isNotFalse(aTabela[2]) && !aGerarAptInfraestruturaTerrestreTaskActivity.Do(aMensagem))
            aCoMessageList.addAll(aGerarAptInfraestruturaTerrestreTaskActivity.aCoMessageList);
        
        if (!withError() && BooleanUtils.isNotFalse(aTabela[3]) && !aGerarAptServicoPesagemTaskActivity.Do(aMensagem))
            aCoMessageList.addAll(aGerarAptServicoPesagemTaskActivity.aCoMessageList);
        
        if (!withError() && BooleanUtils.isNotFalse(aTabela[4]) && !aGerarAptServicoAmarracaoTaskActivity.Do(aMensagem))
            aCoMessageList.addAll(aGerarAptServicoAmarracaoTaskActivity.aCoMessageList);

        return !aCoMessageList.withError();
    }

}