package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDOperacaoModal;

public class ItemPlanoMovimentacaoDTO extends CoEntityDTO {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    protected Long id;
    protected Long pedidoAtracacaoId;
    protected Long planoMovimentacaoId;
    protected KDOperacaoModal operacaoModal;
    protected String viewoperacaoModal;
    protected String viewpedidoAtracacaoId;
    protected String viewestado;
    protected Long areaId;

    protected Long pedidoAtracacaoIdAprovacao;
    protected Long pedidoAtracacaoIdReprovacao;
    protected Long pedidoAtracacaoIdValidacao;
    protected Long pedidoAtracacaoIdProcessamento;

    protected Long viewTransporteMovimentoId;

    public ItemPlanoMovimentacaoDTO() {
        super();
    }

    public ItemPlanoMovimentacaoDTO(String prCulture) {
        this(new ItemPlanoMovimentacao(), prCulture);
    }

    public ItemPlanoMovimentacaoDTO(ItemPlanoMovimentacao prItemPlanoMovimentacao, String prCulture) {
        super(prItemPlanoMovimentacao, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPlanoMovimentacaoId() {
        return planoMovimentacaoId;
    }

    public void setPlanoMovimentacaoId(Long planoMovimentadaoId) {
        this.planoMovimentacaoId = planoMovimentadaoId;
    }

    public KDOperacaoModal getOperacaoModal() {
        return operacaoModal;
    }

    public void setOperacaoModal(KDOperacaoModal operacaoModal) {
        this.operacaoModal = operacaoModal;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public String getViewoperacaoModal() {
        return viewoperacaoModal;
    }

    public void setViewoperacaoModal(String viewoperacaoModal) {
        this.viewoperacaoModal = viewoperacaoModal;
    }

    public String getViewpedidoAtracacaoId() {
        return viewpedidoAtracacaoId;
    }

    public void setViewpedidoAtracacaoId(String viewpedidoAtracacaoId) {
        this.viewpedidoAtracacaoId = viewpedidoAtracacaoId;
    }

    public String getViewestado() {
        return viewestado;
    }

    public void setViewestado(String viewestado) {
        this.viewestado = viewestado;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public Long getPedidoAtracacaoIdAprovacao() {
        return pedidoAtracacaoIdAprovacao;
    }

    public void setPedidoAtracacaoIdAprovacao(Long pedidoAtracacaoIdAprovacao) {
        this.pedidoAtracacaoIdAprovacao = pedidoAtracacaoIdAprovacao;
        if (pedidoAtracacaoIdAprovacao != null)
            this.setPedidoAtracacaoId(pedidoAtracacaoIdAprovacao);
    }

    public Long getPedidoAtracacaoIdReprovacao() {
        return pedidoAtracacaoIdReprovacao;
    }

    public void setPedidoAtracacaoIdReprovacao(Long pedidoAtracacaoIdReprovacao) {
        this.pedidoAtracacaoIdReprovacao = pedidoAtracacaoIdReprovacao;
        if (pedidoAtracacaoIdReprovacao != null)
            this.setPedidoAtracacaoId(pedidoAtracacaoIdReprovacao);
    }

    public Long getPedidoAtracacaoIdValidacao() {
        return pedidoAtracacaoIdValidacao;
    }

    public void setPedidoAtracacaoIdValidacao(Long pedidoAtracacaoIdValidacao) {
        this.pedidoAtracacaoIdValidacao = pedidoAtracacaoIdValidacao;
        if (pedidoAtracacaoIdValidacao != null)
            this.setPedidoAtracacaoId(pedidoAtracacaoIdValidacao);
    }

    public Long getPedidoAtracacaoIdProcessamento() {
        return pedidoAtracacaoIdProcessamento;
    }

    public void setPedidoAtracacaoIdProcessamento(Long pedidoAtracacaoIdProcessamento) {
        this.pedidoAtracacaoIdProcessamento = pedidoAtracacaoIdProcessamento;
        if (pedidoAtracacaoIdProcessamento != null)
            this.setPedidoAtracacaoId(pedidoAtracacaoIdProcessamento);
    }

    public Long getViewTransporteMovimentoId() {
        return viewTransporteMovimentoId;
    }

    public void setViewTransporteMovimentoId(Long viewTransporteMovimentoId) {
        this.viewTransporteMovimentoId = viewTransporteMovimentoId;
    }

}
