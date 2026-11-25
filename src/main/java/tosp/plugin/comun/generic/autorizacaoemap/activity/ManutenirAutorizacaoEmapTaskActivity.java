package tosp.plugin.comun.generic.autorizacaoemap.activity;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coannotation.CoEventable;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.cohesivemechanism.coutil.CoLocaleUtils;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.kernel.cosession.model.CoSession;
import tosp.plugin.comun.generic.autorizacaoemap.model.AutorizacaoEmapSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GMM;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GMMSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.cohesivemechanism.constant.ConstantNUCLEUS;
import tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OORelacao;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OORelacaoSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteSpecification;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoCarrier;
import tosp.product.alm.nucleus.generic.transportes.veiculo.model.VeiculoCarrierSpecification;
import tosp.product.alm.nucleus.segregated.autorizacao.activity.AutorizarAutorizacaoTaskActivity;
import tosp.product.alm.nucleus.segregated.autorizacao.activity.AutorizarDesistenciaEmbarqueTaskActivity;
import tosp.product.alm.nucleus.segregated.autorizacao.activity.AutorizarFluxoGateTaskActivity;
import tosp.product.alm.nucleus.segregated.autorizacao.activity.AutorizarLiberacaoFinanceiraTaskActivity;
import tosp.product.alm.nucleus.segregated.autorizacao.activity.AutorizarRARTTaskActivity;
import tosp.product.alm.nucleus.segregated.autorizacao.activity.AutorizarTransbordoEntreTerminaisTaskActivity;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao.KDEstado;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao.KDPedido;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoDTO;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoResourceDTO;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipo;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipoParam;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipoParamSpecification;
import tosp.product.alm.nucleus.segregated.autorizacao.model.AutorizacaoTipoSpecification;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnalise;
import tosp.product.alm.nucleus.segregated.fluxoes.fluxoanalise.model.FluxoAnaliseSpecification;

@SuppressWarnings("deprecation")
@CoEventable
public class ManutenirAutorizacaoEmapTaskActivity
        extends CoMaintainTaskActivity<Autorizacao, AutorizacaoDTO, AutorizacaoEmapSpecification, CoResource, AutorizacaoResourceDTO> {

    // region attribute
    protected Autorizacao.KDEstado aKDEstado = null;
    // endregion

    // region specification
    private GMMSpecification aGMMSpecification;
    private AutorizacaoTipoSpecification aAutorizacaoTipoSpecification;
    private TransporteSpecification aTransporteSpecification;
    private AutorizacaoTipoParamSpecification aAutorizacaoTipoParamSpecification;

    // endregion

    // region constructores
    public ManutenirAutorizacaoEmapTaskActivity(CoContextExecution prContextExecution, String prTransactionName) {
        super(prContextExecution, prTransactionName, Autorizacao.class, AutorizacaoDTO.class, AutorizacaoEmapSpecification.class,
                CoResource.class, AutorizacaoResourceDTO.class);
        aGMMSpecification = new GMMSpecification(prContextExecution, prTransactionName);
        aAutorizacaoTipoSpecification = new AutorizacaoTipoSpecification(prContextExecution, prTransactionName);
        aTransporteSpecification = new TransporteSpecification(prContextExecution, prTransactionName);
        aAutorizacaoTipoParamSpecification = new AutorizacaoTipoParamSpecification(prContextExecution, prTransactionName);
    }

    // endregion

    // region prepareTask
    @Override
    protected boolean prepareTask() {
        Autorizacao lAutorizacao = null;
        if (aKDPersistence.equals(KDPersistence.kdUpdate)) {
            lAutorizacao = aSpecification.findById(aEntity.getId());
            if (aKDEstado == null)
                aKDEstado = lAutorizacao.getEstado();
            if (!lAutorizacao.getEstado().equals(Autorizacao.KDEstado.kdProposto) && aKDEstado == null)
                this.aCoMessageList.add(aCoLocalization.getMessage("MsgAlteracaoNaoPermitidaSemEstadoDestino").astMessage,
                        CoMessage.KDType.kdError, null); // ATH_TBD: TP-4985: Nao criei colocalization
            else if (Autorizacao.KDEstado.kdCancelado.equals(aEntity.getEstado()))
                this.aCoMessageList.add(aCoLocalization.getMessage("MsgAutorizacaoJaCanceladaOuExecutada").astMessage,
                        CoMessage.KDType.kdError, null); // ATH_TBD: TP-4985: Nao criei colocalization

            if (!withError() && aKDEstado.equals(Autorizacao.KDEstado.kdAutorizado)) {
                if (aEntity.getEstado().equals(Autorizacao.KDEstado.kdAutorizado)) {
                    aEntity.setAutorizado(null);
                    aEntity.setEstado(Autorizacao.KDEstado.kdProposto); // Volta para proposto
                    if (aEntity.getValidade().before(new Date()))
                        this.aCoMessageList.add(aCoLocalization.getMessage("MsgAutorizacaoJaVencida").astMessage, CoMessage.KDType.kdError,
                                null);

                } else if (aEntity.getEstado().equals(Autorizacao.KDEstado.kdProposto)) {
                    aEntity.setAutorizado(new Date());
                    aEntity.setEstado(Autorizacao.KDEstado.kdAutorizado); // Volta para proposto
                    aEntity.setUsuarioIdAut(getCoSession().getCoUserId());
                    if (aEntity.getValidade() == null)
                        this.aCoMessageList.add(aCoLocalization.getMessage("MsgAutorizacaoAutorizadaSemValidade").astMessage,
                                CoMessage.KDType.kdError, null);
                }
            }

            if (!withError() && (aKDEstado.equals(Autorizacao.KDEstado.kdCancelado))) {
                aEntity.setEstado(aKDEstado);
                aEntity.setEncerrado(new Date());
            }

        } else if (aKDPersistence.equals(KDPersistence.kdInsert)) {
            aEntity.setEstado(Autorizacao.KDEstado.kdProposto);
            aKDEstado = Autorizacao.KDEstado.kdProposto;
        } else if (aKDPersistence.equals(KDPersistence.kdDelete)) {
            lAutorizacao = aSpecification.findById(aEntity.getId());
            if (!lAutorizacao.getEstado().equals(KDEstado.kdProposto))
                this.aCoMessageList.add(aCoLocalization.getMessage("MsgEstadoDiferenteProposto").astMessage, CoMessage.KDType.kdError,
                        null);
        }

        return !withError() && super.prepareTask();
    }
    // endregion

    private void preValidarExistencia() {
        aHashMap.clear();
        if (aEntity.getMercadoriaId() != null)
            aHashMap.put("mercadoriaId", aEntity.getMercadoriaId());
        if (aEntity.getGrupoMercadoriaId() != null)
            aHashMap.put("grupoMercadoriaId", aEntity.getGrupoMercadoriaId());
        if (aEntity.getTerminalId() != null)
            aHashMap.put("terminalId", aEntity.getTerminalId());
        if (aEntity.getClienteIdFin() != null)
            aHashMap.put("clienteId", aEntity.getClienteIdFin());
        if (aEntity.getTransporteId() != null)
            aHashMap.put("transporteId", aEntity.getTransporteId());
        if (aEntity.getCondutorId() != null)
            aHashMap.put("motoristaId", aEntity.getCondutorId());
        if (aEntity.getValidade() != null)
            aHashMap.put("validade", CoDateUtils.toDateString(aEntity.getValidade(), getLocale()));
        if (aEntity.getContainerTransitoId() != null)
            aHashMap.put("containerTransitoId", aEntity.getContainerTransitoId());
        if (aEntity.getUsuarioIdAut() != null)
            aHashMap.put("usuarioId", aEntity.getUsuarioIdAut());
        if (aEntity.getFiscalId() != null)
            aHashMap.put("fiscalId", aEntity.getFiscalId());
        if (aEntity.getTipoES() != null)
            aHashMap.put("tipoES", aEntity.getTipoES().ordinal());
        if (aEntity.getAutorizado() != null)
            aHashMap.put("autorizado", aEntity.getAutorizado());

        AutorizacaoTipo lAutorizacaoTipo = aAutorizacaoTipoSpecification.findById(aEntity.getAutorizacaoTipoId());
        aHashMap.put("autorizacaoTipoId", lAutorizacaoTipo.getId());

        List<Autorizacao> lcoAutorizacao = aSpecification.findByFilter(aHashMap);
        if (!lcoAutorizacao.isEmpty()) {
            for (Autorizacao iAutorizacao : lcoAutorizacao) {
                if (aKDPersistence.equals(KDPersistence.kdInsert)) {
                    if (iAutorizacao.getAutorizacaoTipoId().equals(aEntity.getAutorizacaoTipoId())) {
                        this.aCoMessageList.add(aCoLocalization.getMessage("AutorizacaoJaCadastrada").astMessage, CoMessage.KDType.kdError,
                                null);
                    }

                } else if (aKDPersistence.equals(KDPersistence.kdUpdate)) {
                    if (iAutorizacao.getAutorizacaoTipoId().equals(aEntity.getAutorizacaoTipoId())
                            && iAutorizacao.getId() != (aEntity.getId())) {
                        this.aCoMessageList.add(aCoLocalization.getMessage("AutorizacaoJaCadastrada").astMessage, CoMessage.KDType.kdError,
                                null);
                    }
                }
            }
        }
    }

    private void errorValidarParams(AutorizacaoTipo prAutorizacaoTipo, AutorizacaoTipoParam.KDParametro prKDParametro,
            Autorizacao.KDEstado prKDEstado) {

        CoLocalizationManager lCoLocalization = new CoLocalizationManager(AutorizacaoTipoParam.KDParametro.class, getCulture());
        String strParametro = lCoLocalization.getMessage(prKDParametro.name()).astMessage;

        lCoLocalization = new CoLocalizationManager(Autorizacao.KDEstado.class, getCulture());
        String strEstado = lCoLocalization.getMessage(prKDEstado.name()).astMessage;

        this.aCoMessageList.add(aCoLocalization.getMessage("errParametroObrigatorioTipoAutorizacao", CoMessage.KDType.kdError, strParametro,
                prAutorizacaoTipo.getNome(), strEstado));
    }

    private void preValidarParams() {

        AutorizacaoTipo lAutorizacaoTipo = aAutorizacaoTipoSpecification.findById(aEntity.getAutorizacaoTipoId());
        List<AutorizacaoTipoParam> lcoAutorizacaoTipoParam = aAutorizacaoTipoParamSpecification
                .findByAutorizacaoTipo(aEntity.getAutorizacaoTipoId());
        for (AutorizacaoTipoParam iAutorizacaoTipoParam : lcoAutorizacaoTipoParam) {

            if (!iAutorizacaoTipoParam.getObrigatorio().contains(aEntity.getEstado().toString())) {
                continue;
            }

            switch (iAutorizacaoTipoParam.getParametro()) {
            case kdCondutor:
                if (aEntity.getCondutorId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdCondutor, aEntity.getEstado());
                }
                break;
            case kdTransporte:
                if (aEntity.getTransporteId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdTransporte, aEntity.getEstado());
                }
                break;
            case kdTerminal:
                if (aEntity.getTerminalId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdTerminal, aEntity.getEstado());
                }
                break;
            case kdGrupoMercadoria:
                if (aEntity.getGrupoMercadoriaId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdGrupoMercadoria, aEntity.getEstado());
                }
                break;
            case kdMercadoria:
                if (aEntity.getMercadoriaId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdMercadoria, aEntity.getEstado());
                }
                break;
            case kdContainerTransito:
                if (aEntity.getContainerTransitoId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdContainerTransito, aEntity.getEstado());
                }
                break;
            case kdCliente:
                if (aEntity.getClienteIdFin() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdCliente, aEntity.getEstado());
                }
                break;
            case kdCarrier:
                if (aEntity.getCarrierId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdCarrier, aEntity.getEstado());
                }
                break;
            case kdFonte:
                if (aEntity.getFonte() == null || aEntity.getFonte().isEmpty()) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdFonte, aEntity.getEstado());
                }
                break;
            case kdPedido:
                if (aEntity.getPedido() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdPedido, aEntity.getEstado());
                }
                break;
            case kdDocumento:
                if (aEntity.getDocumento() == null || aEntity.getDocumento().isEmpty()) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdDocumento, aEntity.getEstado());
                }
                break;
            case kdTipoES:
                if (aEntity.getTipoES() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdTipoES, aEntity.getEstado());
                }
                break;
            case kdFiscal:
                if (aEntity.getFiscalId() == null) {
                    errorValidarParams(lAutorizacaoTipo, AutorizacaoTipoParam.KDParametro.kdFiscal, aEntity.getEstado());
                }
                break;
            default:
                break;
            }
        }
    }

    private void preValidarPersonalizacoes() {

        AutorizarAutorizacaoTaskActivity lAutorizarAutorizacaoTaskActivity = null;
        AutorizacaoTipo lAutorizacaoTipo = aAutorizacaoTipoSpecification.findById(aEntity.getAutorizacaoTipoId());
        if (lAutorizacaoTipo.getConstante().equals(ConstantNUCLEUS.C_AUTORIZACAO_DESISTENCIAEMBARQUE)) {
            lAutorizarAutorizacaoTaskActivity = new AutorizarDesistenciaEmbarqueTaskActivity(aCoContextExecution, aTransactionName);
        } else if (lAutorizacaoTipo.getConstante().equals(ConstantNUCLEUS.C_AUTORIZACAO_RECEBIMENTOANTECIPADO)
                || (lAutorizacaoTipo.getConstante().equals(ConstantNUCLEUS.C_AUTORIZACAO_RECEBIMENTOTARDIO))) {
            lAutorizarAutorizacaoTaskActivity = new AutorizarRARTTaskActivity(aCoContextExecution, aTransactionName);
        } else if (lAutorizacaoTipo.getConstante().equals(ConstantNUCLEUS.C_AUTORIZACAO_TRANSBORDO_ENTRE_TERMINAIS)) {
            lAutorizarAutorizacaoTaskActivity = new AutorizarTransbordoEntreTerminaisTaskActivity(aCoContextExecution, aTransactionName);
        } else if (lAutorizacaoTipo.getConstante().equals(ConstantNUCLEUS.C_AUTORIZACAO_FINANCEIRA)) {
            lAutorizarAutorizacaoTaskActivity = new AutorizarLiberacaoFinanceiraTaskActivity(aCoContextExecution, aTransactionName);
        } else if (lAutorizacaoTipo.getConstante().equals(ConstantNUCLEUS.C_AUTORIZACAO_FLUXO)) {
            lAutorizarAutorizacaoTaskActivity = new AutorizarFluxoGateTaskActivity(aCoContextExecution, aTransactionName);
        }
        if (lAutorizarAutorizacaoTaskActivity != null && !lAutorizarAutorizacaoTaskActivity.Do(aEntity))
            this.aCoMessageList.addList(lAutorizarAutorizacaoTaskActivity.aCoMessageList);
    }

    // region preConditional
    @Override
    protected boolean preConditional() {

        if (aKDPersistence.equals(KDPersistence.kdInsert) || aKDPersistence.equals(KDPersistence.kdUpdate)) {
            preValidarExistencia();

            if (!withError())
                preValidarParams();

            if (!withError()) {
                if (Autorizacao.KDEstado.kdCancelado.equals(this.aKDEstado)) {
                    aHashMap.clear();
                    aHashMap.put("autorizacaoId", aEntity.getId());
                    aHashMap.put("tipo", FluxoAnalise.KDTipo.kdAutorizacao.ordinal());
                    FluxoAnaliseSpecification lFluxoAnaliseSpecification = new FluxoAnaliseSpecification(aCoContextExecution,
                            aTransactionName);
                    List<FluxoAnalise> lcoFluxoAnalise = lFluxoAnaliseSpecification.findByFilter(aHashMap);
                    if (lcoFluxoAnalise != null && !lcoFluxoAnalise.isEmpty()) {
                        error("erroNaoCancelarAutorizacaoUtilizada");
                    }
                }
            }

            if (!withError()) {
                if ((aEntity.getCondutorId() != null) || (aEntity.getTransporteId() != null)) { // Se ele forneceu condutorId OU
                                                                                                // transporteId
                    if (aEntity.getCarrierId() == null) { // Se nÃ£o forneceu carrierId Erro="Carrier deve ser fornecido junto com Condutor
                                                          // ou Transporte."
                        this.aCoMessageList.add(aCoLocalization.getMessage("msgErroCarrierJuntoCondutorOuTransporte").astMessage,
                                CoMessage.KDType.kdError, null);
                    } else {
                        HashMap<String, Object> lHashMap = new HashMap<String, Object>();
                        if (aEntity.getTransporteId() != null) {
                            VeiculoCarrierSpecification lVeiculoCarrierSpecification = new VeiculoCarrierSpecification(aCoContextExecution,
                                    aTransactionName);
                            lHashMap.clear();
                            lHashMap.put("estado", ConstantNUCLEUS.ATIVO);
                            lHashMap.put("carrierid", aEntity.getCarrierId());
                            lHashMap.put("veiculoid", aEntity.getTransporteId());
                            List<VeiculoCarrier> lcoVeiculoCarrier = lVeiculoCarrierSpecification.findByFilter(lHashMap);
                            if (lcoVeiculoCarrier.size() == 0) {
                                aCoMessageList.add(aCoLocalization.getMessage("erroVeiculoSemRelacaoTransportadora").getAstMessage(),
                                        CoMessage.KDType.kdError, "");
                            }
                        }
                        if (aEntity.getCondutorId() != null) {
                            OORelacaoSpecification lOoRelacaoSpecification = new OORelacaoSpecification(aCoContextExecution,
                                    aTransactionName);

                            lHashMap.clear();
                            lHashMap.put("perfilOrigem", OrganizacaoOperacional.kdPerfilOO.CARRIER.getValorDecimal());
                            lHashMap.put("organizacaoOperacionalIdOri", aEntity.getCarrierId());
                            lHashMap.put("perfilDestino", OrganizacaoOperacional.kdPerfilOO.MOTORISTA.getValorDecimal());
                            lHashMap.put("organizacaoOperacionalIdDes", aEntity.getCondutorId());
                            lHashMap.put("ativo", true);
                            List<OORelacao> lcoOoRelacao = lOoRelacaoSpecification.findByFilter(lHashMap);
                            if (lcoOoRelacao.size() == 0) {
                                aCoMessageList.add(aCoLocalization.getMessage("erroMotoristaSemRelacaoTransportadora").getAstMessage(),
                                        CoMessage.KDType.kdError, "");
                            }
                        }
                    }
                }

                if (aEntity.getCondutorId() != null && aEntity.getTransporteId() != null) {
                    List<OrganizacaoOperacional> lcoOrganizacaoOperacional = null;
                    Transporte lTransporte = aTransporteSpecification.findById(aEntity.getTransporteId());
                    if (lTransporte.getModal().equals(KDModal.kdRodoviario)) {
                        CarrierSpecification lCarrierSpecification = new CarrierSpecification(aCoContextExecution, aTransactionName);
                        if (lTransporte.getModal().equals(KDModal.kdRodoviario)) {
                            lcoOrganizacaoOperacional = lCarrierSpecification.findByMotoristaTransporte(aEntity.getCondutorId(),
                                    aEntity.getTransporteId());
                            if (lcoOrganizacaoOperacional == null || lcoOrganizacaoOperacional.size() == 0)
                                this.aCoMessageList.add(aCoLocalization.getMessage("MotoristaTransporteSemTransportadoraComum").astMessage,
                                        CoMessage.KDType.kdError, null);
                        }
                    }
                }

                if (aEntity.getGrupoMercadoriaId() != null && aEntity.getMercadoriaId() != null) {
                    GMM lGMM = aGMMSpecification.findByGrupoMercadoriaMercadoria(aEntity.getGrupoMercadoriaId(), aEntity.getMercadoriaId());
                    if (lGMM == null) {
                        this.aCoMessageList.add(aCoLocalization.getMessage("msgErroMercadoriaGrupoMercadoria").astMessage,
                                CoMessage.KDType.kdError, null);
                    }
                }

                if (aEntity.getValidade() != null && !aKDEstado.equals(Autorizacao.KDEstado.kdCancelado)) {
                    Date aNow = new Date();
                    if (!aEntity.getValidade().after(aNow)) {
                        this.aCoMessageList.add(aCoLocalization.getMessage("MsgDataValidadeRetroativa").astMessage,
                                CoMessage.KDType.kdError, null);
                    }
                }

                if (KDPedido.kdCliente.equals(aEntity.getPedido()) && aEntity.getClienteIdFin() == null)
                    this.aCoMessageList.add(aCoLocalization.getMessage("MsgPedidoClienteSemCliente").astMessage, CoMessage.KDType.kdError,
                            null);

                if (!withError() && aEntity.getMercadoriaId() != null) {
                    MercadoriaSpecification lMercadoriaSpecification = new MercadoriaSpecification(aCoContextExecution, aTransactionName);
                    Mercadoria lMercadoria = lMercadoriaSpecification.findById(aEntity.getMercadoriaId());
                    if ((!aCoContextExecution.containsKey("CTX_FLUXOTRANSPORTE")
                            && (lMercadoria == null || lMercadoria.getEstado().equals(Mercadoria.KDEstado.kdSaido))))
                        this.aCoMessageList.add(aCoLocalization.getMessage("MercadoriaJaSaida", KDType.kdError,
                                (lMercadoria == null) ? "-" : lMercadoria.getNome()));
                }
            }

            if (Autorizacao.KDEstado.kdProposto.equals(aEntity.getEstado())) {
                AutorizacaoTipo lAutorizacaoTipo = aAutorizacaoTipoSpecification.findById(aEntity.getAutorizacaoTipoId());
                if (ConstantNUCLEUS.C_AUTORIZACAO_RECEBIMENTOANTECIPADO.equals(lAutorizacaoTipo.getConstante())
                        || (ConstantNUCLEUS.C_AUTORIZACAO_RECEBIMENTOTARDIO.equals(lAutorizacaoTipo.getConstante()))) {
                    if (aEntity.getGrupoMercadoriaId() == null) {
                        error("grupomercadoria.notnull");
                    }
                    if (aEntity.getMercadoriaId() != null) {
                        error("errMercadoriaInformadaRART");
                    }
                }
            }

            if (!withError() && Autorizacao.KDEstado.kdAutorizado.equals(aEntity.getEstado()))
                preValidarPersonalizacoes();
        }
        return !withError();
    }
    // endregion

    // region Dos
    public boolean doProcessar(CoQueryObject prCoQueryObject, Autorizacao.KDEstado prKDEstado) {
        this.aKDPersistence = KDPersistence.kdUpdate;
        this.aCoQueryObject = prCoQueryObject;
        this.aKDEstado = prKDEstado;

        if (aCoQueryObject.size() == 0) {
            this.aCoMessageList.add("AutorizaÃ§Ã£o nÃ£o definida.", KDType.kdError, "");
        } else {
            CoSession lCoSession = (CoSession) this.aCoContextExecution.get(CoConstant.COSESSION);
            Locale lLocale = CoLocaleUtils.getLocale(this.aCoContextExecution);
            AutorizacaoDTO lDTO = new AutorizacaoDTO(new Autorizacao(), lCoSession.getCulture());
            this.aEntity = (Autorizacao) lDTO.getEntity((AutorizacaoDTO) prCoQueryObject.get(0), lLocale, aCoMessageListInternal);
        }

        return action(aTransactionName);
    }
    // endregion

    @Override
    protected CoQueryObjectDynamic getParametersEvent(KDPersistence prKDPersistence) {
        CoQueryObjectDynamic lCoQueryObjectDynamic = new CoQueryObjectDynamic();

        if (aEntity != null) {
            lCoQueryObjectDynamic.addFilterField(Autorizacao.class.getSimpleName(), "id", aEntity.getId());
        }
        return lCoQueryObjectDynamic;
    }
}