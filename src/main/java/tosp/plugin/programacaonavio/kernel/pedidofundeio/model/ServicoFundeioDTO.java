package tosp.plugin.programacaonavio.kernel.pedidofundeio.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.programacaonavio.kernel.pedidofundeio.model.ServicoFundeio.KDTipo;

@SuppressWarnings("serial")
public class ServicoFundeioDTO extends CoEntityDTO {

    private Long id;
    private String inicio;
    private String fim;
    private String descricao;

    private Long pedidoFundeioId;

    private KDTipo tipo;

    private String viewtipo;

    private String viewpedidoFundeioId;

    public ServicoFundeioDTO() {
        super();
    }

    public ServicoFundeioDTO(String prCulture) {
        this(new ServicoFundeio(), prCulture);
    }

    public ServicoFundeioDTO(ServicoFundeio prServicoFundeio, String prCulture) {
        super(prServicoFundeio, prCulture);
    }

    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {
        ServicoFundeio lEntity = (ServicoFundeio) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);
        return lEntity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInicio() {
        return inicio;
    }

    public String getFim() {
        return fim;
    }

    public String getDescricao() {
        return descricao;
    }

    public Long getPedidoFundeioId() {
        return pedidoFundeioId;
    }

    public KDTipo getTipo() {
        return tipo;
    }

    public String getViewpedidoFundeioId() {
        return viewpedidoFundeioId;
    }

    public void setInicio(String inicio) {
        this.inicio = inicio;
    }

    public void setFim(String fim) {
        this.fim = fim;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPedidoFundeioId(Long pedidoFundeioId) {
        this.pedidoFundeioId = pedidoFundeioId;
    }

    public void setTipo(KDTipo tipo) {
        this.tipo = tipo;
    }

    public void setViewpedidoFundeioId(String viewpedidoFundeioId) {
        this.viewpedidoFundeioId = viewpedidoFundeioId;
    }

    public String getViewtipo() {
        return viewtipo;
    }

    public void setViewtipo(String viewtipo) {
        this.viewtipo = viewtipo;
    }

}
