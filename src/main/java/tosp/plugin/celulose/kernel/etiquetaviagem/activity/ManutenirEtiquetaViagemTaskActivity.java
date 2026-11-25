package tosp.plugin.celulose.kernel.etiquetaviagem.activity;

import java.util.List;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.comessage.CoMessage.KDType;
import tosp.foundation.core.kernel.coactivity.CoMaintainTaskActivity;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObject;
import tosp.foundation.core.kernel.corepository.CoResource;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagem;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemDTO;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemResourceDTO;
import tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.kernel.carga.model.Carga;
import tosp.product.alm.nucleus.kernel.carga.model.CargaSpecification;
import tosp.product.alm.nucleus.kernel.idemtificador.activity.GerarIdemMercadoriaTaskActivity;
import tosp.product.alm.nucleus.kernel.idemtificador.model.IdemMercadoria;
import tosp.product.alm.nucleus.kernel.idemtificador.model.IdemMercadoriaDTO;
import tosp.product.alm.nucleus.kernel.idemtificador.model.IdemMercadoriaSpecification;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalSpecification;

public class ManutenirEtiquetaViagemTaskActivity extends
        CoMaintainTaskActivity<EtiquetaViagem, EtiquetaViagemDTO, EtiquetaViagemSpecification, CoResource, EtiquetaViagemResourceDTO> {

    private NotaFiscalSpecification aNotaFiscalSpecification = null;
    private MercadoriaSpecification aMercadoriaSpecification = null;
    private CargaSpecification aCargaSpecification = null;
    private IdemMercadoriaSpecification aIdemMercadoriaSpecification = null;

    private GerarIdemMercadoriaTaskActivity aGerarIdemMercadoriaTaskActivity = null;

    public enum KDAcao {
        kdManutenir, kdProcessar
    }

    private KDAcao aKDAcao;

    public ManutenirEtiquetaViagemTaskActivity(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName, EtiquetaViagem.class, EtiquetaViagemDTO.class, EtiquetaViagemSpecification.class,
                CoResource.class, EtiquetaViagemResourceDTO.class);

        aNotaFiscalSpecification = new NotaFiscalSpecification(prCoContextExecution, prTransactionName);
        aMercadoriaSpecification = new MercadoriaSpecification(prCoContextExecution, prTransactionName);
        aCargaSpecification = new CargaSpecification(prCoContextExecution, prTransactionName);
        aIdemMercadoriaSpecification = new IdemMercadoriaSpecification(prCoContextExecution, prTransactionName);

        aGerarIdemMercadoriaTaskActivity = new GerarIdemMercadoriaTaskActivity(prCoContextExecution, prTransactionName);

    }
    // region prepareTask

    @Override
    protected boolean prepareTask() {

        return super.prepareTask();
    }

    // endregion

    // region preConditional

    @Override
    protected boolean preConditional() {

        if (aEntity != null && aEntity.getTremMovimentoId() != null && !aKDPersistence.equals(KDPersistence.kdUpdate)) {
            List<EtiquetaViagem> lCoEtiquetaViagem = aSpecification.findByField("tremMovimentoId", aEntity.getTremMovimentoId());
            if (!lCoEtiquetaViagem.isEmpty()) {
                this.aCoMessageList.add(aCoLocalization.getMessage("erroEtiquetaViagemCadastrada", KDType.kdError));
            }
        }

        return super.preConditional();
    }

    // region posConditional

    @Override
    protected boolean semantic() {

        if (aKDPersistence.equals(KDPersistence.kdUpdate) && KDAcao.kdProcessar.equals(aKDAcao)) {
            gerarEtiquetas();
        }

        return super.semantic();
    }

    private boolean gerarEtiquetas() {

        aHashMap.clear();
        aHashMap.put("transporteMovimentoId", aEntity.getTremMovimentoId());

        // pegar as notas fiscais relacionadas com a viagem
        List<NotaFiscal> listNotaFiscais = aNotaFiscalSpecification.findByFilter(aHashMap);

        // para cada nota fiscal pegar os itens da mesma
        // para gerar as etiquetas
        if (listNotaFiscais == null || listNotaFiscais.size() == 0) {
            this.aCoMessageList.add(aCoLocalization.getMessage("erroNotaFiscalNaoEncontrada", KDType.kdError));
        } else {
            for (NotaFiscal notaFiscal : listNotaFiscais) {

                aHashMap.clear();
                aHashMap.put("grupoMercadoriaId", notaFiscal.getId());

                List<Mercadoria> listItensNota = aMercadoriaSpecification.findByFilter(aHashMap);
                // gerando as Etiquetas
                for (Mercadoria item : listItensNota) {
                    List<IdemMercadoria> lCoIdemMercadoria = aIdemMercadoriaSpecification.findByField("mercadoriaId", item.getId());

                    if (lCoIdemMercadoria == null || lCoIdemMercadoria.size() == 0) {
                        // Pego a carga pois preciso do m3, que não existe na mercadoria
                        Carga lCarga = aCargaSpecification.findById(item.getId());

                        IdemMercadoriaDTO idemMercadoria = new IdemMercadoriaDTO();

                       /* if (lCarga.getQtdP() == null) {
                            lCarga.setQtdP(lCarga.getQtd());
                        }*/

                        idemMercadoria.setFormatoId(item.getFormatoId());
                        idemMercadoria.setGrupoMercadoriaId(notaFiscal.getId());
                        //idemMercadoriaDTO.setImprimir(true);
                        idemMercadoria.setM3(lCarga.getM3());
                        idemMercadoria.setMercadoriaId(item.getId());
                        idemMercadoria.setQtd(lCarga.getQtd()); 
                        
                        idemMercadoria.setQtdEtiquetas(1);//sempre uma etiqueta
                        CoQueryObject lCoQueryObject = new CoQueryObject();
                        lCoQueryObject.add(idemMercadoria);
                        
                        if (!aGerarIdemMercadoriaTaskActivity.DoGerarEtiqueta(lCoQueryObject)) {
                            aCoMessageList.addAll(aGerarIdemMercadoriaTaskActivity.aCoMessageList);
                            return false;
                        }

                    }

                }

            }

        }

        return !withError();

    }

    public boolean Do(EtiquetaViagemDTO prEtiquetaViagemDTO, KDAcao prAcao) {
        aEntity = (EtiquetaViagem) new EtiquetaViagemDTO(new EtiquetaViagem(), getLocale().toString()).getEntity(prEtiquetaViagemDTO,
                getLocale(), this.aCoMessageList);

        aKDAcao = prAcao;
        aKDPersistence = KDPersistence.kdUpdate;
        return action(aTransactionName);
    }
}
