package tosp.product.alm.management.exbillemap.kernel.estabilizar.activity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.product.alm.management.bill.kernel.notacobranca.activity.EstabilizarItemCobrancaTaskActivity;
import tosp.product.alm.management.exbillemap.cohesivemechanism.constant.ConstantBILLEmap;
import tosp.product.alm.management.exbillemap.kernel.model.BillEmapSpecification;
import tosp.product.alm.management.exbillemap.kernel.model.utils.TotalClienteDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;

public class EstabilizarCS_TABELA_IIITaskActivity extends EstabilizarItemCobrancaTaskActivity {

	private BillEmapSpecification aBillEmapSpecification;
	private KDCarga aCarga;
	private String aChave;
	
    public EstabilizarCS_TABELA_IIITaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
        aBillEmapSpecification = new BillEmapSpecification(prCoContextExecution, prTransactionName);
    }
    
    @Override
    protected boolean semantic() {
        if (!super.semantic()) {
            return Boolean.FALSE;
        }
        
        aCarga = KDCarga.valueOf(aApontamento.getDiscriminador());
        aChave = ConstantBILLEmap.DYNPROPS[aCarga.ordinal()];
        
        if(aCarga.equals(KDCarga.kdCargaGeral) || aCarga.equals(KDCarga.kdCargaSolta))
        	tratarCargaGeral();
        
        if(aCarga.equals(KDCarga.kdContainerCheio) || aCarga.equals(KDCarga.kdContainerVazio))
        	tratarContainers();
        
        if(aCarga.equals(KDCarga.kdGranelLiquido) || aCarga.equals(KDCarga.kdGranelSolido))
        	tratarGraneis();
        
        boolean isLinhaServico = aBillEmapSpecification.hasViagemLinhaServico(aApontamento.getTransporteMovimentoId());
		semPersistirPropriedadeEvento("LINHA_SERVICOD", isLinhaServico ? "1" : "0");
                
        return !aCoMessageList.withError();
    }
    
    private void tratarCargaGeral() {
    	List<TotalClienteDTO> lCol = aBillEmapSpecification.getTotalCargaGeralPorCliente(aApontamento.getOperacaoModalId(), aCarga.ordinal(), aApontamento.getOrganizacaoOperacionalIdFin());
		if(lCol.size() == 0) return;
		semPersistirPropriedadeEvento(aChave, lCol.get(0).getTotal().toString());
	}

	private void tratarContainers() {			
		BigDecimal lTotal = aBillEmapSpecification.getTotalMovimentadoPorTipoCarga(aApontamento.getOperacaoModalId(), null, null, null, Arrays.asList(aCarga.ordinal()));
		semPersistirPropriedadeEvento(aChave, lTotal.toString());		
	}

	private void tratarGraneis() {
		Long lOperacaoModalId = aApontamento.getOperacaoModalId();
		Long lResponsavelId = aApontamento.getOrganizacaoOperacionalIdOpe();
		Long lGMId = aApontamento.getGrupoMercadoriaId();
		BigDecimal lTotal = aBillEmapSpecification.getTotalMovimentadoPorTipoCarga(lOperacaoModalId, lResponsavelId, null, lGMId, Arrays.asList(aCarga.ordinal()));
		semPersistirPropriedadeEvento(aChave, lTotal.toString());
	}
		
}