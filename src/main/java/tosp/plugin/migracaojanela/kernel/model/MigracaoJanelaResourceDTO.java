package tosp.plugin.migracaojanela.kernel.model;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela;
import tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaSpecification;

public class MigracaoJanelaResourceDTO extends CoResourceDTO {

    private NavioSpecification aNavioSpecification = null;
    private TransporteMovimentoSpecification aTransporteMovimentoSpecification = null;
    private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
    private OperacaoJanelaSpecification aOperacaoJanelaSpecification = null;
    private GrupoMercadoriaSpecification aGrupoMercadoriaSpecification = null;

    public MigracaoJanelaResourceDTO(MigracaoJanelaDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
        aTransporteMovimentoSpecification = new TransporteMovimentoSpecification(prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        aOperacaoJanelaSpecification = new OperacaoJanelaSpecification(prCoContextExecution, prTransactionName);
        aGrupoMercadoriaSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        MigracaoJanelaDTO lDTO = (MigracaoJanelaDTO) prCoEntityDTO;
        TransporteMovimento lTransporteMovimento = aTransporteMovimentoSpecification.findById(lDTO.getTransporteMovimentoId());

        Navio lNavio = aNavioSpecification.findById(lTransporteMovimento.getTransporteId());
        lDTO.setViewTransporteMovimentoId(lNavio.getNome());

        OperacaoJanela lOperacaoJanelaOrigem = aOperacaoJanelaSpecification.findById(lDTO.getOperacaoJanelaOrigemId());
        OperacaoJanela lOperacaoJanelaDestino = aOperacaoJanelaSpecification.findById(lDTO.getOperacaoJanelaDestinoId());

        lDTO.setViewOperacaoJanelaOrigemId(lOperacaoJanelaOrigem.getFila() + " - " + lOperacaoJanelaOrigem.getSequencia() + " - "
                + lOperacaoJanelaOrigem.getPosicao());
        lDTO.setViewOperacaoJanelaDestinoId(lOperacaoJanelaDestino.getFila() + " - " + lOperacaoJanelaDestino.getSequencia() + " - "
                + lOperacaoJanelaDestino.getPosicao());

        GrupoMercadoria lGrupoMercadoriaOrigem = aGrupoMercadoriaSpecification.findById(lOperacaoJanelaOrigem.getGrupoMercadoriaId());
        GrupoMercadoria lGrupoMercadoriaDestino = aGrupoMercadoriaSpecification.findById(lOperacaoJanelaDestino.getGrupoMercadoriaId());

        lDTO.setViewGrupoMercadoriaOrigemId(lGrupoMercadoriaOrigem.getNroGrupo());
        lDTO.setViewGrupoMercadoriaDestinoId(lGrupoMercadoriaDestino.getNroGrupo());

        OrganizacaoOperacional lOrganizacaoOperacionalOrigem = aOrganizacaoOperacionalSpecification
                .findById(lOperacaoJanelaOrigem.getClienteId());
        OrganizacaoOperacional lOrganizacaoOperacionalDestino = aOrganizacaoOperacionalSpecification
                .findById(lOperacaoJanelaDestino.getClienteId());

        lDTO.setViewClienteOrigemId(lOrganizacaoOperacionalOrigem.getNome());
        lDTO.setViewClienteDestinoId(lOrganizacaoOperacionalDestino.getNome());

    }

}
