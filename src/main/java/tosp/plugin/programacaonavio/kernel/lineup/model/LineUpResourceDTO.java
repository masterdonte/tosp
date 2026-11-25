package tosp.plugin.programacaonavio.kernel.lineup.model;

import java.util.List;

import java.math.BigDecimal;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.colocalizationmanager.CoLocalizationManager;
import tosp.foundation.core.cohesivemechanism.coutil.CoDateUtils;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.foundation.core.kernel.corepository.CoResourceDTO;
import tosp.plugin.programacaonavio.kernel.lineup.model.LineUp.KDTipo;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao.KDSituacao;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoSpecification;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobra;
import tosp.plugin.programacaonavio.kernel.planomanobra.model.MarcacaoManobraSpecification;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.agencia.model.AgenciaSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalSpecification;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCM;
import tosp.product.alm.nucleus.generic.padroes.ncm.model.NCMSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo;
import tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.Navio;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoSpecification;
import tosp.product.alm.nucleus.generic.transportes.navio.model.NavioSpecification;

public class LineUpResourceDTO extends CoResourceDTO {

    private PedidoAtracacaoSpecification aPedidoAtracacaoSpecification;
    private NavioMovimentoSpecification aNavioMovimentoSpecification;
    private AgenciaSpecification aAgenciaSpecification;
    private NavioSpecification aNavioSpecification;
    private ItemPedidoAtracacaoSpecification aItemPedidoAtracacaoSpecification;
    private ClienteSpecification aClienteSpecification;
    private OperadorModalSpecification aOperadorModalSpecification;
    private FluxoGrupoSpecification aFluxoGrupoSpecification;
    private NCMSpecification ancmSpecification;
    private MercadoriaSpecification aMercadoriaSpecification;
    private MarcacaoManobraSpecification aMarcacaoManobraSpecification;

    public LineUpResourceDTO(LineUpDTO prCoEntityDTO, CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoEntityDTO, prCoContextExecution, prTransactionName);
        aPedidoAtracacaoSpecification = new PedidoAtracacaoSpecification(aCoContextExecution, aTransactionName);
        aNavioMovimentoSpecification = new NavioMovimentoSpecification(aCoContextExecution, aTransactionName);
        aAgenciaSpecification = new AgenciaSpecification(aCoContextExecution, aTransactionName);
        aNavioMovimentoSpecification = new NavioMovimentoSpecification(aCoContextExecution, aTransactionName);
        aNavioSpecification = new NavioSpecification(aCoContextExecution, aTransactionName);
        aItemPedidoAtracacaoSpecification = new ItemPedidoAtracacaoSpecification(aCoContextExecution, aTransactionName);
        aClienteSpecification = new ClienteSpecification(aCoContextExecution, aTransactionName);
        aOperadorModalSpecification = new OperadorModalSpecification(aCoContextExecution, aTransactionName);
        aFluxoGrupoSpecification = new FluxoGrupoSpecification(aCoContextExecution, aTransactionName);
        ancmSpecification = new NCMSpecification(aCoContextExecution, aTransactionName);
        aMercadoriaSpecification = new MercadoriaSpecification(aCoContextExecution, aTransactionName);
        aMarcacaoManobraSpecification = new MarcacaoManobraSpecification(aCoContextExecution, aTransactionName);
    }

    protected void updateDTO(CoEntityDTO prCoEntityDTO, String prView) {
        super.updateDTO(prCoEntityDTO, prView);
        CoLocalizationManager lCoLocalization = new CoLocalizationManager(getClass(), getCulture());
        LineUpDTO lDTO = (LineUpDTO) prCoEntityDTO;
        LineUp lLineUp = (LineUp) prCoEntityDTO.getEntity(prCoEntityDTO, getLocale(), this.aCoMessageList);

        lDTO.setViewsituacao(lCoLocalization.getMessage(lDTO.getSituacao().toString()).getAstMessage());

        PedidoAtracacao lPedidoAtracacao = aPedidoAtracacaoSpecification.findById(lDTO.getPedidoAtracacaoId());
        NavioMovimento lNavioMovimento = aNavioMovimentoSpecification.findById(lPedidoAtracacao.getNavioMovimentoId());
        Navio lNavio = aNavioSpecification.findById(lPedidoAtracacao.getNavioId());
        OrganizacaoOperacional lAgencia = aAgenciaSpecification.findById(lPedidoAtracacao.getAgenciaId());

        if(lPedidoAtracacao.getId()==2016L) {
        	System.out.println("teste");
        }
        Long idFluxoGrupo;
        if (lDTO.getTipo().equals(KDTipo.kdManual) && lLineUp.getFluxoGrupoIdMan() != null) {
            idFluxoGrupo = lLineUp.getFluxoGrupoIdMan();
            lDTO.setFluxoGrupoIdMan(lLineUp.getFluxoGrupoIdMan());

        } else {
            idFluxoGrupo = lLineUp.getFluxoGrupoIdAut();
            lDTO.setFluxoGrupoIdMan(lLineUp.getFluxoGrupoIdAut());
        }
        if (lDTO.getTipo().equals(KDTipo.kdManual) && lDTO.getMAtracacao() != null) {
            lDTO.setPrevisaoAtracacao(CoDateUtils.toDateTimeString(lLineUp.getMAtracacao(), getLocale()));
        }

        FluxoGrupo lFluxoGrupo = aFluxoGrupoSpecification.findById(idFluxoGrupo);
        lDTO.setFluxoGrupoId(lFluxoGrupo.getId());

        lDTO.setViewcaladoIn(lPedidoAtracacao.getCaladoIn());
        lDTO.setViewcaladoOut(lPedidoAtracacao.getCaladoOut());

        if(lPedidoAtracacao.getObjetivoAtracacao()!=null) {
        	lDTO.setViewobjetivoAtracacao(lCoLocalization.getMessage(lPedidoAtracacao.getObjetivoAtracacao().toString()).getAstMessage());	
        }
        
        if(lPedidoAtracacao.getCategoria()!=null) {
        	lDTO.setViewCategoria(lCoLocalization.getMessage(lPedidoAtracacao.getCategoria().toString()).getAstMessage());
        }
        

        // Caso o lineup esteja registrado como Ancorado, significa que o navio sofreu Shift para o berço virtual de fundeio,
        // então deverá ser desconsiderada a data da atracação anterior
        Boolean isShift = lLineUp.getSituacao().equals(KDSituacao.kdAncorado) && lPedidoAtracacao.getAtracacao() != null;

        if (isShift) {
            lDTO.setViewETB(lDTO.getAAtracacao());
            MarcacaoManobra lMarcacaoManobra = aMarcacaoManobraSpecification.findUltimoShiftEfetuado(lPedidoAtracacao.getId());

            if (lMarcacaoManobra != null) {
                lDTO.setViewETA(CoDateUtils.toDateTimeString(lMarcacaoManobra.getEfetivacaoManobra(), getLocale()));
                lDTO.setViewNOR(CoDateUtils.toDateTimeString(lMarcacaoManobra.getEfetivacaoManobra(), getLocale()));
            }

        } else {
            lDTO.setViewETA(CoDateUtils.toDateTimeString(lPedidoAtracacao.getEta(), getLocale()));
            lDTO.setViewETB(lDTO.getAAtracacao());// .substring(0, 10));
            
            if (lPedidoAtracacao.getNor() != null)
                lDTO.setViewNOR(CoDateUtils.toDateTimeString(lPedidoAtracacao.getNor(), getLocale()));

        }

        lDTO.setViewETS(CoDateUtils.toDateTimeString(lPedidoAtracacao.getPrevisaoSaida(), getLocale()));// .substring(0, 10));
        lDTO.setViewETSInicial(CoDateUtils.toDateTimeString(lPedidoAtracacao.getPrevisaoSaidaInterno(), getLocale()));// .substring(0, 10));
        lDTO.setViewnavio(lNavio.getNome());
        lDTO.setViewloa(lNavio.getVpComprimento());
        lDTO.setViewboca(lNavio.getVpLargura());

        lDTO.setViewagencia(lAgencia.getNome());

        String viagem = "";
        List<Mercadoria> lCoMercadoria = null;
        if (lNavioMovimento != null) {
            if (lNavioMovimento.getNroMovImp() != null && lNavioMovimento.getNroMovExp() != null)
                viagem = String.format("%s - %s", lNavioMovimento.getNroMovImp(), lNavioMovimento.getNroMovExp());
            else if (lNavioMovimento.getNroMovImp() != null)
                viagem = lNavioMovimento.getNroMovImp();
            else if (lNavioMovimento.getNroMovExp() != null)
                viagem = lNavioMovimento.getNroMovExp();

            lCoMercadoria = aMercadoriaSpecification.findByTransporteMovimento(lNavioMovimento.getId());
        }

        lDTO.setViewviagem(viagem);

        BigDecimal lQtd = new BigDecimal(0);
        BigDecimal lQtdMovimentado = new BigDecimal(0);
        // se existir Mercadoria, não deve pegar o qtd do Pedido Atracação
        boolean existsMercadoria = false;
        if (lCoMercadoria != null && !lCoMercadoria.isEmpty()) {
            existsMercadoria = true;
            for (Mercadoria lMercadoria : lCoMercadoria) {
                lQtd = lQtd.add(new BigDecimal(lMercadoria.getPbm()));
                lQtdMovimentado = lQtdMovimentado.add(new BigDecimal(lMercadoria.getPlr() != null ? lMercadoria.getPlr() : 0));
            }

        }
        lDTO.setViewPlr(lQtdMovimentado.toString());
        List<ItemPedidoAtracacao> lcoItemPedidoAtracacao = aItemPedidoAtracacaoSpecification.findByField("pedidoAtracacaoId",
                lPedidoAtracacao.getId());
        if (!lcoItemPedidoAtracacao.isEmpty()) {

            KDCarga lCarga = lcoItemPedidoAtracacao.get(0).getCarga();
            Long lClienteId = lcoItemPedidoAtracacao.get(0).getObjetoClienteId();
            Long lOperadorModalId = lcoItemPedidoAtracacao.get(0).getOperadorModalId();

            boolean lIsMesmoCliente = true, lIsMesmoOperador = true, lIsMesmaCarga = true;
            String lDescricaoCarga = "";
            String lNcmsId = "";
            NCM lNCM;
            for (ItemPedidoAtracacao iItemPedidoAtracacao : lcoItemPedidoAtracacao) {
                if (!existsMercadoria) {
                    lQtd = lQtd.add(new BigDecimal(iItemPedidoAtracacao.getPeso()));
                }

                lIsMesmoCliente = lIsMesmoCliente && lClienteId.equals(iItemPedidoAtracacao.getObjetoClienteId());
                lIsMesmoOperador = lIsMesmoOperador && lOperadorModalId.equals(iItemPedidoAtracacao.getOperadorModalId());
                lIsMesmaCarga = lIsMesmaCarga && lCarga.equals(iItemPedidoAtracacao.getCarga());
                if (!lNcmsId.contains(iItemPedidoAtracacao.getNcmId().toString())) {
                    lNCM = ancmSpecification.findById(iItemPedidoAtracacao.getNcmId());
                    if (lNCM != null) {
                        String lDescricaoNCM = lNCM.getDescricao();
                        int lTamanhoPrimeiraPalavra = lDescricaoNCM.contains(" ") ? lDescricaoNCM.indexOf(" ") : lDescricaoNCM.length();
                        lDescricaoCarga = lDescricaoNCM.substring(0, lTamanhoPrimeiraPalavra);
                        lDescricaoCarga = lDescricaoCarga + ",";
                        lNcmsId = lNcmsId + iItemPedidoAtracacao.getNcmId().toString() + ",";
                    }

                }
            }

            if (lIsMesmoCliente) {
                OrganizacaoOperacional lCliente = aClienteSpecification.findById(lClienteId);
                lDTO.setViewcliente(lCliente.getNome());
            } else
                lDTO.setViewcliente(lCoLocalization.getMessage("kdDiversos").getAstMessage());

            if (lIsMesmoOperador) {
                OrganizacaoOperacional lOperadorModal = aOperadorModalSpecification.findById(lOperadorModalId);
                lDTO.setViewoperador(lOperadorModal.getNome());
            } else
                lDTO.setViewoperador(lCoLocalization.getMessage("kdDiversos").getAstMessage());

            if (lIsMesmaCarga) {
                lDTO.setViewcarga(lCoLocalization.getMessage(lCarga.toString()).getAstMessage() + "(" + lDescricaoCarga + ")");
                lDTO.setViewqtd(lQtd.toString());
            } else {
                lDTO.setViewcarga(lCoLocalization.getMessage("kdDiversos").getAstMessage() + "(" + lDescricaoCarga + ")");
                lDTO.setViewqtd(lQtd.toString() + "*");
            }

        }

        if (lFluxoGrupo != null) {
            lDTO.setViewfluxoGrupoId(lFluxoGrupo.getNome());
            if (lDTO.getTipo().equals(KDTipo.kdManual) && lLineUp.getFluxoGrupoIdMan() != null) {
                lDTO.setViewfluxoGrupoIdMan(lFluxoGrupo.getNome());
            }
        }

        lDTO.setViewfixado(lDTO.getTipo().ordinal());
        /*
         * if (LineUp.KDTipo.kdManual.equals(lDTO.getTipo())) lDTO.setViewfixado(LineUp.KDTipo.kdManual.toString().toUpperCase()); else
         * lDTO.setViewfixado(LineUp.KDTipo.kdAutomatico.toString().toUpperCase());
         */
    }
}
