package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import tosp.common.aam.generic.dispositivo.model.DispositivoFisico;
import tosp.common.aam.generic.dispositivo.model.DispositivoFisicoSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimentoSpecification;

public class EtiquetaViagemResourceDTO extends CoResourceDTO {

    // private Long transporteMovimentoId;
    // private Long dispositivoFisicoId;
    // private Long fluxoId;
    // private Long operacaoId;
    //
    // private String viewtransporteMovimentoId;
    // private String viewdispositivoFisicoId;
    // private String viewfluxoId;
    // private String viewoperacaoId;

    //private CoLocalizationManager aCoLocalization = null;
    private TremMovimentoSpecification aTremMovimentoSpecification = null;
    private DispositivoFisicoSpecification aDispositivoFisicoSpecification = null;
    private FluxoSpecification aFluxoSpecification = null;

    public EtiquetaViagemResourceDTO(EtiquetaViagemDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        //aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        aTremMovimentoSpecification = new TremMovimentoSpecification(prCoContextExecution, prTransactionName);
        aDispositivoFisicoSpecification = new DispositivoFisicoSpecification(prCoContextExecution, prTransactionName);
        aFluxoSpecification = new FluxoSpecification(prCoContextExecution, prTransactionName);

    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        EtiquetaViagemDTO lDTO = (EtiquetaViagemDTO) prCoEntityDTO;

        /* TREM */
        
        TremMovimento lTremMovimento = aTremMovimentoSpecification.findById(lDTO.getTremMovimentoId());
        if(lTremMovimento!=null)
        	lDTO.setViewtremMovimentoId(lTremMovimento.getNomeTransporte() + " - " + lTremMovimento.getPrevisaoChegada());

        /* DISPOSITIVO FISICO */
        DispositivoFisico lDispositivoFisico = aDispositivoFisicoSpecification.findById(lDTO.getDispositivoFisicoId());
        lDTO.setViewdispositivoFisicoId(lDispositivoFisico.getDescricao());

        /* FLUXO */
        Fluxo lFLuxo = aFluxoSpecification.findById(lDTO.getFluxoId());
        lDTO.setViewfluxoId(lFLuxo.getNome());

    }

}
