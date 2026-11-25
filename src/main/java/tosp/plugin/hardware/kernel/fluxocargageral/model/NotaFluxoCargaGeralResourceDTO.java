package tosp.plugin.hardware.kernel.fluxocargageral.model;

import tosp.common.aam.generic.dispositivo.model.Dispositivo;
import tosp.common.aam.generic.dispositivo.model.DispositivoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteSpecification;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class NotaFluxoCargaGeralResourceDTO extends CoResourceDTO {
	
	private CoLocalizationManager aCoLocalization = null;
    private OperacaoJanelaSpecification aOperacaoJanelaSpecification  = null;
    private TransporteSpecification aTransporteSpecification = null;
    private DispositivoSpecification aDispositivoSpecification = null;
    private FluxoSpecification aFluxoSpecification = null; 
    private NotaFiscalSpecification aNotaFiscalSpecification = null; 

    public NotaFluxoCargaGeralResourceDTO(NotaFluxoCargaGeralDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
        aTransporteSpecification = new TransporteSpecification(prCoContextExecution, prTransactionName);
        aDispositivoSpecification = new DispositivoSpecification(prCoContextExecution, prTransactionName);
        aFluxoSpecification = new FluxoSpecification(prCoContextExecution, prTransactionName);
        aNotaFiscalSpecification = new NotaFiscalSpecification(prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        NotaFluxoCargaGeralDTO lDTO = (NotaFluxoCargaGeralDTO) prCoEntityDTO;                       
        OperacaoJanela lOperacaoJanela = aOperacaoJanelaSpecification.findById(lDTO.getOperacaoJanelaId());        
        Transporte lTransporte = aTransporteSpecification.findById(lDTO.getTransporteId());        
        Dispositivo lDispositivo = aDispositivoSpecification.findById(lDTO.getDispositivoId());
        NotaFiscal lNotaFiscal = aNotaFiscalSpecification.findById(lDTO.getNotaFiscalId());
        Fluxo lFluxo = aFluxoSpecification.findById(lOperacaoJanela.getFluxoId());        
        lDTO.setViewturno(aCoLocalization.getMessage(lDTO.getTurno().name()).astMessage.toUpperCase());
        lDTO.setViewoperacaoJanelaId(lOperacaoJanela.getFila() + "-" + lOperacaoJanela.getSequencia() + "-" + lOperacaoJanela.getPosicao());
        lDTO.setViewtransporteId(lTransporte.getNome());
        lDTO.setViewdispositivoId(lDispositivo.getCodigo());
        lDTO.setViewnotaFiscalId(lNotaFiscal.getNroGrupo());
        lDTO.setViewfluxoId(lFluxo.getNome());        
    }

}
