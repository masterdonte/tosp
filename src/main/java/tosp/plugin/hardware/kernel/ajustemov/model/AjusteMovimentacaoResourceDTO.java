package tosp.plugin.hardware.kernel.ajustemov.model;

import java.util.List;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoSpecification;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoria;
import tosp.product.alm.nucleus.kernel.fluxomercadoria.model.FluxoMercadoriaSpecification;

public class AjusteMovimentacaoResourceDTO extends CoResourceDTO {

    private CoLocalizationManager aCoLocalization = null;
    private NavioMovimentoSpecification aViagemSpecification = null;
    private UsuarioSpecification aUsuarioSpecification = null;
    private AjusteMovimentacaoSpecification aAjusteSpecification = null;
    private GrupoMercadoriaSpecification aGrupoMercadoriaSpecification = null;
    private FluxoMercadoriaSpecification aFluxoMercadoriaSpecification = null;

    public AjusteMovimentacaoResourceDTO(AjusteMovimentacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution,
            String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
        aViagemSpecification = new NavioMovimentoSpecification(prCoContextExecution, prTransactionName);
        aAjusteSpecification = new AjusteMovimentacaoSpecification(prCoContextExecution, prTransactionName);
        aFluxoMercadoriaSpecification = new FluxoMercadoriaSpecification(prCoContextExecution, prTransactionName);
        aGrupoMercadoriaSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);        		
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        AjusteMovimentacaoDTO lDTO = (AjusteMovimentacaoDTO) prCoEntityDTO;
        NavioMovimento lNavioMovimento = aViagemSpecification.findById(lDTO.getNavioMovimentoId());
        lDTO.setViewnavioMovimentoId(lNavioMovimento.getNomeTransporte());
        lDTO.setViewtipoEstorno(aCoLocalization.getMessage(lDTO.getTipoEstorno().name()).astMessage.toUpperCase());
        
        Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
        if (lUsuario != null)
            lDTO.setViewcouseridcre(lUsuario.getLogin());
        
        lUsuario = aUsuarioSpecification.findById(lDTO.getAprovadorId());
        if (lUsuario != null)
            lDTO.setViewaprovadorId(lUsuario.getLogin());
        
        MotivoAjusteMov lMotivo = aAjusteSpecification.findByMotivoId(lDTO.getMotivoId());
        if (lMotivo != null)
            lDTO.setViewmotivoId(lMotivo.getCategoria());
        
        List<GrupoMercadoria> lColGM = aGrupoMercadoriaSpecification.findByMercadoriaId(lDTO.getMercadoriaId());
        lDTO.setViewgrupoMercadoria(lColGM.size() > 0 ? lColGM.get(0).getNroGrupo() : "NÃO DEFINIDO");
        
        //ele carrega no combobox os fluxosmercadoria de modal 4. o campo mostrado é o fluxomercadoriaentradaid.
        //se for desembarque, o fluxomercadoriaentradaid terá o fluxo de modal 1, que sao incompativeis com os de modal 4 e por isso nao carrega o registro
        FluxoMercadoria lFluxoMerc = aFluxoMercadoriaSpecification.findById(lDTO.getFluxoMercadoriaEntradaId());
        if(lFluxoMerc.getModal().equals(KDModal.kdPortuario))
        	lDTO.trocarFluxos();
        
        /*
        BigDecimal lQtdTotalNavio = new BigDecimal(0);
        // FluxoMercadoria via Rodoviario
        private FluxoMercadoriaSpecification aFluxoMercadoriaSpecification = null;
        aFluxoMercadoriaSpecification = new FluxoMercadoriaSpecification(prCoContextExecution, prTransactionName);
        HashMap<String, Object> lHashMap = new HashMap<String, Object>();
        lHashMap.put("transporteMovimentoId", lNavioMovimento.getId());
        lHashMap.put("modal", 0);
        List<FluxoMercadoria> lCoFluxoMercadoriaRodovirario = aFluxoMercadoriaSpecification.findByFilter(lHashMap);

        if (lCoFluxoMercadoriaRodovirario != null && !lCoFluxoMercadoriaRodovirario.isEmpty()) {
            for (FluxoMercadoria lFluxoMercadoria : lCoFluxoMercadoriaRodovirario) {
                if (lFluxoMercadoria.getQtd() != null)
                    lQtdTotalNavio = lQtdTotalNavio.add(new BigDecimal(lFluxoMercadoria.getQtd()));
            }
        }

        // FluxoMercadoria via Mecanoviario
        lHashMap.put("transporteMovimentoId", lNavioMovimento.getId());
        lHashMap.put("modal", 4);
        List<FluxoMercadoria> lCoFluxoMercadoriaMecanoviario = aFluxoMercadoriaSpecification.findByFilter(lHashMap);

        if (lCoFluxoMercadoriaMecanoviario != null && !lCoFluxoMercadoriaMecanoviario.isEmpty()) {
            for (FluxoMercadoria lFluxoMercadoria : lCoFluxoMercadoriaMecanoviario) {
                if (lFluxoMercadoria.getQtd() != null)
                    lQtdTotalNavio = lQtdTotalNavio.add(new BigDecimal(lFluxoMercadoria.getQtd()));
            }
        }
        lDTO.setQtdTotalNavio(lQtdTotalNavio.doubleValue());
        */
    }
}
