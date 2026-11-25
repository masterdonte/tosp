package tosp.plugin.programacaonavio.kernel.planomovimentacao.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamento;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoCliente;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoClienteDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoClienteResourceDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoClienteSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGSSequenciamentoSpecification;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolido;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.IPMGranelSolidoSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDClasseCarga;
import tosp.product.alm.nucleus.kernel.granel.model.Granel;
import tosp.product.alm.nucleus.kernel.granel.model.GranelSpecification;

public class ManutenirIPMGSSequenciamentoClienteTaskActivity<T extends IPMGSSequenciamentoCliente, S extends IPMGSSequenciamentoClienteDTO, U extends CoSpecification<T>, V extends CoResource, W extends IPMGSSequenciamentoClienteResourceDTO>
        extends CoMaintainTaskActivity<T, S, U, V, W> {

    private GrupoMercadoriaSpecification aGrupoMercadoriaSpecification;
    private IPMGSSequenciamentoSpecification aIPMGSSequenciamentoSpecification;
    private MercadoriaSpecification aMercadoriaSpecification;
    private GranelSpecification aGranelSpecification;
    private IPMGranelSolidoSpecification aIPMGranelSolidoSpecification;

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public ManutenirIPMGSSequenciamentoClienteTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName,
            Class prEntityClass, Class prDTOClass, Class prSpecificationClass, Class prResourceClass, Class prResourceDTOClass) {
        super(prCoContextExecution, prTransactionName, prEntityClass, prDTOClass, prSpecificationClass, prResourceClass,
                prResourceDTOClass);
        aGrupoMercadoriaSpecification = new GrupoMercadoriaSpecification(prCoContextExecution, prTransactionName);
        aIPMGSSequenciamentoSpecification = new IPMGSSequenciamentoSpecification(prCoContextExecution, prTransactionName);
        aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
        aGranelSpecification = new GranelSpecification(prCoContextExecution, prTransactionName);
        aIPMGranelSolidoSpecification = new IPMGranelSolidoSpecification(prCoContextExecution, prTransactionName);
    }

    public ManutenirIPMGSSequenciamentoClienteTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        this(prCoContextExecution, prTransactionName, IPMGSSequenciamentoCliente.class, IPMGSSequenciamentoClienteDTO.class,
                IPMGSSequenciamentoClienteSpecification.class, CoResource.class, IPMGSSequenciamentoClienteResourceDTO.class);

    }

    @Override
    public boolean prepareTask() {

        if (aKDPersistence != null && KDPersistence.kdInsert.equals(aKDPersistence)
                && (aEntity == null || (aEntity != null && aEntity.getIpmgsSequenciamentoId() == null))) {
            this.aCoMessageList.add(aCoLocalization.getMessage("errorSequenciamentoNaoSelecionado", KDType.kdError));
        }

        if (aEntity != null && aEntity.getGrupoMercadoriaId() != null) {
            Long lgrupoMercadoriaId = aEntity.getGrupoMercadoriaId();
            GrupoMercadoria lGrupoMercadoria = aGrupoMercadoriaSpecification.findById(lgrupoMercadoriaId);
            if (lGrupoMercadoria != null) {
                aEntity.setClienteId(lGrupoMercadoria.getClienteId());
            }
        }

        return !withError();
    }

    @Override
    @SuppressWarnings("unchecked")
    protected boolean preConditional() {
        if (KDPersistence.kdInsert.equals(aKDPersistence) && aEntity != null && aEntity.getIpmgsSequenciamentoId() != null) {
            IPMGSSequenciamento lIPMGSSequenciamento = aIPMGSSequenciamentoSpecification.findById(aEntity.getIpmgsSequenciamentoId());
            Long pesoSomadoCliente = ((IPMGSSequenciamentoClienteSpecification) aSpecification)
                    .getPesoSomadoSequenciamentoCliente(aEntity.getIpmgsSequenciamentoId());
            if (pesoSomadoCliente != null && aEntity.getPeso() != null
                    && (pesoSomadoCliente + aEntity.getPeso()) > lIPMGSSequenciamento.getPeso()) {
                this.aCoMessageList.add(aCoLocalization.getMessage("errorPesoSequenciamentoCliente", KDType.kdError));
            }

            Mercadoria lMercadoria = aMercadoriaSpecification.findById(aEntity.getMercadoriaId());
            if (lMercadoria.getClasseCarga().equals(KDClasseCarga.kdGranel)) {
                aHashMap.clear();
                aHashMap.put("grupoMercadoriaId", aEntity.getGrupoMercadoriaId());
                List<Granel> lCoGranel = aGranelSpecification.findByFilter(aHashMap);
                if (lCoGranel.size() > 0) {
                    Granel lGranelNovoSeqCliente = null;

                    for (Granel lGranel : lCoGranel) {
                        if (lGranel.getId().equals(aEntity.getMercadoriaId())) {
                            lGranelNovoSeqCliente = lGranel;
                            break;
                        }
                    }

                    if (lGranelNovoSeqCliente.equals(null)) {
                        this.aCoMessageList.add(aCoLocalization.getMessage("granelNcmEMarcaNesteFluxo", KDType.kdError));
                    } else {
                        List<IPMGSSequenciamentoCliente> lCoIMPGSSCliente = (List<IPMGSSequenciamentoCliente>) aSpecification
                                .findByField("ipmgsSequenciamentoId", lIPMGSSequenciamento.getId());

                        if (lCoIMPGSSCliente.size() <= 0) {
                            IPMGranelSolido lIpmGranelSolido = aIPMGranelSolidoSpecification
                                    .findById(lIPMGSSequenciamento.getIpmGranelSolidoId());
                            if (lIpmGranelSolido != null) {

                                if ((!lIpmGranelSolido.getNcmId().equals(lGranelNovoSeqCliente.getNcmId()))
                                        || (!lIpmGranelSolido.getMarca().equals(lGranelNovoSeqCliente.getMarca()))) {
                                    this.aCoMessageList.add(aCoLocalization.getMessage("granelNcmEMarcaNesteFluxo", KDType.kdError));

                                }
                            }
                        } else {

                            for (IPMGSSequenciamentoCliente iIPMGSSCliente : lCoIMPGSSCliente) {
                                aHashMap.clear();
                                aHashMap.put("grupoMercadoriaId", iIPMGSSCliente.getGrupoMercadoriaId());
                                lCoGranel = aGranelSpecification.findByFilter(aHashMap);

                                if (lCoGranel.size() > 0) {
                                    Granel lGranel = lCoGranel.get(0);
                                    if (((!lGranelNovoSeqCliente.getCarga().equals(lGranel.getCarga()))
                                            || (!lGranelNovoSeqCliente.getNcmId().equals(lGranel.getNcmId()))
                                            || (!lGranelNovoSeqCliente.getMarca().equals(lGranel.getMarca())))) {
                                        this.aCoMessageList.add(aCoLocalization.getMessage("granelNcmEMarcaNesteFluxo", KDType.kdError));
                                        break;
                                    }
                                }

                            }

                        }
                    }

                } else {
                    this.aCoMessageList.add(aCoLocalization.getMessage("granelNaoEncontradoParaOperacao", KDType.kdError));
                }

            }

        }
        return !withError();
    }

}