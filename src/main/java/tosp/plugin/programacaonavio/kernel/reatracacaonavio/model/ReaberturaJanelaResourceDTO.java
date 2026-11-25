package tosp.plugin.programacaonavio.kernel.reatracacaonavio.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class ReaberturaJanelaResourceDTO extends CoResourceDTO {

	private FluxoSpecification aFluxoSpecification = null;
    private OperacaoJanelaSpecification aOperacaoJanelaSpecification = null;

    public ReaberturaJanelaResourceDTO(ReaberturaJanelaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aFluxoSpecification = new FluxoSpecification(prCoContextExecution, prTransactionName);;
        aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        ReaberturaJanelaDTO lDTO = (ReaberturaJanelaDTO) prCoEntityDTO;
        
        OperacaoJanela lOperacaoJanela = aOperacaoJanelaSpecification.findById(lDTO.getOperacaoJanelaId());      
        Fluxo lFluxo = aFluxoSpecification.findById(lOperacaoJanela.getFluxoId());

        lDTO.setViewfluxoId(lFluxo.getNome());
        lDTO.setFila(lOperacaoJanela.getFila());
        lDTO.setSequencia(lOperacaoJanela.getSequencia());
        lDTO.setPosicao(lOperacaoJanela.getPosicao());
        lDTO.setViewsituacao(lDTO.getSituacao().toString());
    }

}
