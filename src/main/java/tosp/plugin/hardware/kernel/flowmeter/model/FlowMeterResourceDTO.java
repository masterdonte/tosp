package tosp.plugin.hardware.kernel.flowmeter.model;

import tosp.common.aam.generic.dispositivo.model.DispositivoFisico;
import tosp.common.aam.generic.dispositivo.model.DispositivoFisicoSpecification;
import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.terminal.model.TerminalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaResourceDTO;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class FlowMeterResourceDTO extends CoResourceDTO {

    private FluxoSpecification aFluxoSpecification = null;
    private UsuarioSpecification aUsuarioSpecification = null;
    private NavioMovimentoSpecification aViagemSpecification = null;
    private DispositivoFisicoSpecification aDeviceSpecification = null;
    private OperacaoJanelaSpecification aOperacaoJanelaSpecification = null;
    private GrupoMercadoriaSpecification aGMSpecification = null;
    private MercadoriaSpecification aMercadoriaSpecification = null;
    private TerminalSpecification aTerminalSpecification = null;

    public FlowMeterResourceDTO(FlowMeterDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aViagemSpecification = new NavioMovimentoSpecification(prCoContextExecution, prTransactionName);
        aFluxoSpecification = new FluxoSpecification(prCoContextExecution, prTransactionName);
        aDeviceSpecification = new DispositivoFisicoSpecification(prCoContextExecution, prTransactionName);
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
        aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
        aGMSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);
        aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
        aTerminalSpecification = new TerminalSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        FlowMeterDTO lDTO = (FlowMeterDTO) prCoEntityDTO;
        Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
        Fluxo lFluxoCarga = aFluxoSpecification.findById(lDTO.getFluxoCargaId());
        NavioMovimento lViagem = aViagemSpecification.findById(lDTO.getViagemId());
        DispositivoFisico lDevice = aDeviceSpecification.findById(lDTO.getDispositivoFisicoId());

        lDTO.setViewviagemId(lViagem.getNomeTransporte());
        lDTO.setViewdispositivoFisicoId(lDevice.getDescricao());
        lDTO.setViewcouseridcre(lUsuario.getName());
        lDTO.setViewfluxoCargaId(lFluxoCarga.getNome());

        if(lDTO.getOperacaoJanelaId() != null) {
        	OperacaoJanela lOperacaoJanela = aOperacaoJanelaSpecification.findById(lDTO.getOperacaoJanelaId());
        	OperacaoJanelaResourceDTO lOperacaoJanelaResourceDTO = new OperacaoJanelaResourceDTO(new OperacaoJanelaDTO(), aCoContextExecution, aTransactionName);
        	OperacaoJanelaDTO lOperacaoJanelaDTO = (OperacaoJanelaDTO) lOperacaoJanelaResourceDTO.getDTO(lOperacaoJanela);
        	
        	lDTO.setOperacaoModalId(lOperacaoJanelaDTO.getOperacaoModalId());
        	lDTO.setViewoperacaoModalId(lOperacaoJanelaDTO.getViewoperacaoModalId());
        	lDTO.setViewoperacaoJanelaId(lOperacaoJanelaDTO.getView());
        	int previsto = lOperacaoJanela.getQtdPrevista() != null ? lOperacaoJanela.getQtdPrevista().intValue() : 0;
        	int realizado = lOperacaoJanela.getQtdRealizada() != null ? lOperacaoJanela.getQtdRealizada().intValue() : 0;
        	lDTO.setSaldoJanela(previsto - realizado);
        	lDTO.setViewgrupoMercadoriaId(lOperacaoJanelaDTO.getViewgrupoMercadoriaId());
        	lDTO.setViewmercadoriaId(lOperacaoJanelaDTO.getViewmercadoriaId());
        	lDTO.setViewtipoES(lOperacaoJanelaDTO.getTipoES().ordinal() == 0 ? "DESEMBARQUE": "EMBARQUE");
        } 
        
        if(lDTO.getOperacaoJanelaId() == null) {
        	lDTO.setViewtipoES(lDTO.getTipoES().ordinal() == 0 ? "DESEMBARQUE": "EMBARQUE");
        	GrupoMercadoria lGrupoMercadoria = aGMSpecification.findById(lDTO.getGrupoMercadoriaId());
           	lDTO.setViewgrupoMercadoriaId(lGrupoMercadoria.getNroGrupo());
           	Mercadoria lMercadoria = aMercadoriaSpecification.findById(lDTO.getMercadoriaId());
           	lDTO.setViewmercadoriaId(lMercadoria.getNome());       
        }
        
        if(lDTO.getTerminalId() != null) {
        	OrganizacaoOperacional lTerminal = aTerminalSpecification.findById(lDTO.getTerminalId());
        	lDTO.setViewterminalId(lTerminal.getNome());
        }
        
        if(lDTO.getLinhaId() != null) {
        	//TODO 
        }
        
    }

}
