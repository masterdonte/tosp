package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class IPMGSSequenciamentoClienteDTO extends CoEntityDTO {

    private Long id;
    private Long ipmgsSequenciamentoId;
    private Long clienteId;
    private Long grupoMercadoriaId;
    private Long mercadoriaId;
    private Long peso;
    private String viewClienteId;
    private String viewGrupoMercadoriaId;
    private String viewMercadoriaId;

    public IPMGSSequenciamentoClienteDTO() {
        super();
    }

    public IPMGSSequenciamentoClienteDTO(String prCulture) {
        this(new IPMGSSequenciamentoCliente(), prCulture);
    }

    public IPMGSSequenciamentoClienteDTO(IPMGSSequenciamentoCliente prIPMGSSequenciamentoCliente, String prCulture) {
        super(prIPMGSSequenciamentoCliente, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIpmgsSequenciamentoId() {
        return ipmgsSequenciamentoId;
    }

    public void setIpmgsSequenciamentoId(Long ipmgsSequenciamentoId) {
        this.ipmgsSequenciamentoId = ipmgsSequenciamentoId;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getGrupoMercadoriaId() {
        return grupoMercadoriaId;
    }

    public void setGrupoMercadoriaId(Long grupoMercadoriaId) {
        this.grupoMercadoriaId = grupoMercadoriaId;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public String getViewClienteId() {
        return viewClienteId;
    }

    public void setViewClienteId(String viewClienteId) {
        this.viewClienteId = viewClienteId;
    }

    public String getViewGrupoMercadoriaId() {
        return viewGrupoMercadoriaId;
    }

    public void setViewGrupoMercadoriaId(String viewGrupoMercadoriaId) {
        this.viewGrupoMercadoriaId = viewGrupoMercadoriaId;
    }

    public Long getMercadoriaId() {
        return mercadoriaId;
    }

    public void setMercadoriaId(Long mercadoriaId) {
        this.mercadoriaId = mercadoriaId;
    }

    public String getViewMercadoriaId() {
        return viewMercadoriaId;
    }

    public void setViewMercadoriaId(String viewMercadoriaId) {
        this.viewMercadoriaId = viewMercadoriaId;
    }

}
