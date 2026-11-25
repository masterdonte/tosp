package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.util.Date;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.planomovimentacao.model.PlanoMovimentacao.KDEstado;

public class PlanoMovimentacaoDTO extends CoEntityDTO {

    /**
    * 
    */
    private static final long serialVersionUID = 1L;
    private Long id;
    private Long pedidoAtracacaoId;
    private KDEstado estado;
    private Date estadoData;
    private String viewpedidoAtracacaoId;
    private Long areaId;
    private String viewAreaId;

    private Integer qtdPuxadaInicial;
    private Integer qtdPuxadaBloqueio;
    private Long pedidoAtracacaoIdProcessamento;

    public PlanoMovimentacaoDTO() {
        super();
    }

    public PlanoMovimentacaoDTO(String prCulture) {
        this(new PlanoMovimentacao(), prCulture);
    }

    public PlanoMovimentacaoDTO(PlanoMovimentacao prPlanoMovimentacao, String prCulture) {
        super(prPlanoMovimentacao, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public KDEstado getEstado() {
        return estado;
    }

    public void setEstado(KDEstado estado) {
        this.estado = estado;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Date getEstadoData() {
        return estadoData;
    }

    public void setEstadoData(Date estadoData) {
        this.estadoData = estadoData;
    }

    public String getViewpedidoAtracacaoId() {
        return viewpedidoAtracacaoId;
    }

    public void setViewpedidoAtracacaoId(String viewpedidoAtracacaoId) {
        this.viewpedidoAtracacaoId = viewpedidoAtracacaoId;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public String getViewAreaId() {
        return viewAreaId;
    }

    public void setViewAreaId(String viewAreaId) {
        this.viewAreaId = viewAreaId;
    }

    public Integer getQtdPuxadaInicial() {
        return qtdPuxadaInicial;
    }

    public void setQtdPuxadaInicial(Integer qtdPuxadaInicial) {
        this.qtdPuxadaInicial = qtdPuxadaInicial;
    }

    public Integer getQtdPuxadaBloqueio() {
        return qtdPuxadaBloqueio;
    }

    public void setQtdPuxadaBloqueio(Integer qtdPuxadaBloqueio) {
        this.qtdPuxadaBloqueio = qtdPuxadaBloqueio;
    }

    public Long getPedidoAtracacaoIdProcessamento() {
        return pedidoAtracacaoIdProcessamento;
    }

    public void setPedidoAtracacaoIdProcessamento(Long pedidoAtracacaoIdProcessamento) {

        this.pedidoAtracacaoIdProcessamento = pedidoAtracacaoIdProcessamento;
        if (pedidoAtracacaoIdProcessamento != null)
            this.setPedidoAtracacaoId(pedidoAtracacaoIdProcessamento);
    }

}
