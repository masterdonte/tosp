package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import java.util.List;

import tosp.foundation.aut.generic.usuario.model.Usuario;
import tosp.foundation.aut.generic.usuario.model.UsuarioSpecification;
import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coenum.CoEnumWord;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDBercosPA;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDEquipamento;
import tosp.plugin.comun.generic.piclub.model.PIClub;
import tosp.plugin.comun.generic.piclub.model.PIClubSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.carrier.model.Carrier;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacionalSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.porto.model.Porto;
import tosp.product.alm.nucleus.generic.parametrizacao.porto.model.PortoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalSpecification;

public class PedidoAtracacaoResourceDTO extends CoResourceDTO {

    private CoLocalizationManager aCoLocalization = null;
    private NavioSpecification aNavioSpecification = null;
    private OrganizacaoOperacionalSpecification aOrganizacaoOperacionalSpecification = null;
    private PortoSpecification aPortoSpecification = null;
    private PIClubSpecification aPIClubSpecification = null;
    private FluxoGrupoSpecification aFluxoGrupoSpecification = null;
    private UsuarioSpecification aUsuarioSpecification = null;
    private OperacaoModalSpecification aOperacaoModalSpecification = null;

    public PedidoAtracacaoResourceDTO(PedidoAtracacaoDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        aNavioSpecification = new NavioSpecification(prCoContextExecution, prTransactionName);
        aOrganizacaoOperacionalSpecification = new OrganizacaoOperacionalSpecification(prCoContextExecution, prTransactionName);
        aPortoSpecification = new PortoSpecification(prCoContextExecution, prTransactionName);
        aPIClubSpecification = new PIClubSpecification(prCoContextExecution, prTransactionName);
        aFluxoGrupoSpecification = new FluxoGrupoSpecification(prCoContextExecution, prTransactionName);
        aUsuarioSpecification = new UsuarioSpecification(prCoContextExecution, prTransactionName);
        aOperacaoModalSpecification = new OperacaoModalSpecification(prCoContextExecution, prTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);

        PedidoAtracacaoDTO lDTO = (PedidoAtracacaoDTO) prCoEntityDTO;

        /* BITMAP */
        CoEnumWord<KDEquipamento> lBitmapEquip = new CoEnumWord<KDEquipamento>(KDEquipamento.kdEquipamento1, KDEquipamento.values().length);
        lBitmapEquip.setInteger(lDTO.getEquipamentos());
        lDTO.setKdEquipamento1(lBitmapEquip.isEnumEnabled(KDEquipamento.kdEquipamento1));
        lDTO.setKdEquipamento2(lBitmapEquip.isEnumEnabled(KDEquipamento.kdEquipamento2));
        lDTO.setKdEquipamento3(lBitmapEquip.isEnumEnabled(KDEquipamento.kdEquipamento3));
        lDTO.setKdEquipamento4(lBitmapEquip.isEnumEnabled(KDEquipamento.kdEquipamento4));
        lDTO.setKdEquipamento5(lBitmapEquip.isEnumEnabled(KDEquipamento.kdEquipamento5));
        lDTO.setKdEquipamento6(lBitmapEquip.isEnumEnabled(KDEquipamento.kdEquipamento6));
        
        CoEnumWord<KDBercosPA> lBitmapBerco = new CoEnumWord<KDBercosPA>(KDBercosPA.kdB099A, KDBercosPA.values().length);
        lBitmapBerco.setInteger(lDTO.getBercos());
        lDTO.setKdB099A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB099A));
        lDTO.setKdB100A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB100A));
        lDTO.setKdB101A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB101A));
        lDTO.setKdB102A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB102A));
        lDTO.setKdB103A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB103A));
        lDTO.setKdB104A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB104A));
        lDTO.setKdB105A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB105A));
        lDTO.setKdB106A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB106A));
        lDTO.setKdB108A(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB108A));
        lDTO.setKdB106B(lBitmapBerco.isEnumEnabled(KDBercosPA.kdB106B));

        /* ENUM */
        lDTO.setViewestado(aCoLocalization.getMessage(lDTO.getEstado().name()).astMessage.toUpperCase());
        
        if (lDTO.getObjetivoAtracacao() != null) {
        	lDTO.setViewobjetivoAtracacao(aCoLocalization.getMessage(lDTO.getObjetivoAtracacao().name()).astMessage.toUpperCase());
        }
        
        if (lDTO.getAreaFundeio() != null) {
            lDTO.setViewareaFundeio(aCoLocalization.getMessage(lDTO.getAreaFundeio().name()).astMessage.toUpperCase());
        }

        /* NAVIO */
        Navio lNavio = aNavioSpecification.findById(lDTO.getNavioId());
        lDTO.setViewnavioId(lNavio.getNome());
        lDTO.setImo(lNavio.getIdentificador());

        /* PORTO ORI */
        Porto lPortoOri = aPortoSpecification.findById(lDTO.getPortoIdOri());
        lDTO.setViewportoIdOri(lPortoOri.getNome());

        /* PORTO DES SERÁ SEMPRE BRIQI A PARTIR DA MUDANCA 289*/
        Porto lPortoDes = aPortoSpecification.findById(lDTO.getPortoIdDes());
        lDTO.setViewportoIdDes(lPortoDes.getNome());
        
        /* PORTO PROX */
    	Porto lPortoPro = aPortoSpecification.findById(lDTO.getPortoIdPro());
        lDTO.setViewportoIdPro(lPortoPro.getNome());
       

        /* PICLUB */
        PIClub lpiClub = aPIClubSpecification.findById(lDTO.getPiClubId());
        lDTO.setViewpiClubId(lpiClub.getNome());

        /* ARMADOR */
        OrganizacaoOperacional lArmador = aOrganizacaoOperacionalSpecification.findByIdPerfil(lDTO.getArmadorId(), kdPerfilOO.CARRIER);
        lDTO.setViewarmadorId(lArmador.getNome());
        if (lArmador.isPerfilCarregado(kdPerfilOO.CARRIER)) {
            Carrier lCarrier = (Carrier) lArmador.getPerfil(kdPerfilOO.CARRIER);
            lDTO.setViewsiscargaArmador(lCarrier.getSiscarga());
        }

        /* AFRETADOR */
        if (lDTO.getAfretadorId() != null) {
            OrganizacaoOperacional lAfretador = aOrganizacaoOperacionalSpecification.findById(lDTO.getAfretadorId());
            lDTO.setViewafretadorId(lAfretador.getNome());
        }

        /* Agencia */
        OrganizacaoOperacional lAgencia = aOrganizacaoOperacionalSpecification.findById(lDTO.getAgenciaId());
        lDTO.setViewagenciaId(lAgencia.getNome());
        
        if(lDTO.getAgenciaProtId() != null) {
        	 OrganizacaoOperacional lAgenciaProt = aOrganizacaoOperacionalSpecification.findById(lDTO.getAgenciaProtId());
             lDTO.setViewagenciaProtId(lAgenciaProt.getNome());
        }
       
        String data = lDTO.getEta().substring(0, 10);

        lDTO.setViewdescricao(lDTO.getId() + " - " + data + " - " + lPortoOri.getNome());

        OperacaoModal lOperacaoModal = null;
        FluxoGrupo lFluxoGrupo = null;
        if (lDTO.getNavioMovimentoId() != null) {
            List<OperacaoModal> lCoOperacaoModal = aOperacaoModalSpecification.findByTransporteMovimento(lDTO.getNavioMovimentoId());
            if (!lCoOperacaoModal.isEmpty())
                lOperacaoModal = lCoOperacaoModal.get(0);

        }
        
        if (lOperacaoModal != null) {
            lFluxoGrupo = aFluxoGrupoSpecification.findById(lOperacaoModal.getFluxoGrupoId());
        } else if (lDTO.getFluxoGrupoId() != null) {
            lFluxoGrupo = aFluxoGrupoSpecification.findById(lDTO.getFluxoGrupoId());
        }

        lDTO.setViewfluxoGrupoId(lFluxoGrupo != null ? lFluxoGrupo.getNome() : "");

        Usuario lUsuario = aUsuarioSpecification.findById(lDTO.getCouseridcre());
        if (lUsuario != null) {
            lDTO.setViewusuarioCreatedId(lUsuario.getName());
        }

    }

}
