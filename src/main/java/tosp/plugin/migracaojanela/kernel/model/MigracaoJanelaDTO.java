package tosp.plugin.migracaojanela.kernel.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class MigracaoJanelaDTO extends CoEntityDTO {

    private Long id;
    private String viewTransporteMovimentoId;
    private String viewOperacaoJanelaOrigemId;
    private String viewOperacaoJanelaDestinoId;

    private String viewGrupoMercadoriaOrigemId;
    private String viewGrupoMercadoriaDestinoId;

    private String viewClienteOrigemId;
    private String viewClienteDestinoId;

    private Long transporteMovimentoId;
    private Long operacaoJanelaOrigemId;
    private Long operacaoJanelaDestinoId;
    private String observacao;

    public MigracaoJanelaDTO() {
        super();
    }

    public MigracaoJanelaDTO(String prCulture) {
        this(new MigracaoJanela(), prCulture);
    }

    public MigracaoJanelaDTO(MigracaoJanela prMigracaoJanela, String prCulture) {
        super(prMigracaoJanela, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getViewTransporteMovimentoId() {
        return viewTransporteMovimentoId;
    }

    public void setViewTransporteMovimentoId(String viewTransporteMovimentoId) {
        this.viewTransporteMovimentoId = viewTransporteMovimentoId;
    }

    public String getViewOperacaoJanelaOrigemId() {
        return viewOperacaoJanelaOrigemId;
    }

    public void setViewOperacaoJanelaOrigemId(String viewOperacaoJanelaOrigemId) {
        this.viewOperacaoJanelaOrigemId = viewOperacaoJanelaOrigemId;
    }

    public String getViewOperacaoJanelaDestinoId() {
        return viewOperacaoJanelaDestinoId;
    }

    public void setViewOperacaoJanelaDestinoId(String viewOperacaoJanelaDestinoId) {
        this.viewOperacaoJanelaDestinoId = viewOperacaoJanelaDestinoId;
    }

    public String getViewGrupoMercadoriaOrigemId() {
        return viewGrupoMercadoriaOrigemId;
    }

    public void setViewGrupoMercadoriaOrigemId(String viewGrupoMercadoriaOrigemId) {
        this.viewGrupoMercadoriaOrigemId = viewGrupoMercadoriaOrigemId;
    }

    public String getViewGrupoMercadoriaDestinoId() {
        return viewGrupoMercadoriaDestinoId;
    }

    public void setViewGrupoMercadoriaDestinoId(String viewGrupoMercadoriaDestinoId) {
        this.viewGrupoMercadoriaDestinoId = viewGrupoMercadoriaDestinoId;
    }

    public String getViewClienteOrigemId() {
        return viewClienteOrigemId;
    }

    public void setViewClienteOrigemId(String viewClienteOrigemId) {
        this.viewClienteOrigemId = viewClienteOrigemId;
    }

    public String getViewClienteDestinoId() {
        return viewClienteDestinoId;
    }

    public void setViewClienteDestinoId(String viewClienteDestinoId) {
        this.viewClienteDestinoId = viewClienteDestinoId;
    }

    public Long getTransporteMovimentoId() {
        return transporteMovimentoId;
    }

    public void setTransporteMovimentoId(Long transporteMovimentoId) {
        this.transporteMovimentoId = transporteMovimentoId;
    }

    public Long getOperacaoJanelaOrigemId() {
        return operacaoJanelaOrigemId;
    }

    public void setOperacaoJanelaOrigemId(Long operacaoJanelaOrigemId) {
        this.operacaoJanelaOrigemId = operacaoJanelaOrigemId;
    }

    public Long getOperacaoJanelaDestinoId() {
        return operacaoJanelaDestinoId;
    }

    public void setOperacaoJanelaDestinoId(Long operacaoJanelaDestinoId) {
        this.operacaoJanelaDestinoId = operacaoJanelaDestinoId;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

}
