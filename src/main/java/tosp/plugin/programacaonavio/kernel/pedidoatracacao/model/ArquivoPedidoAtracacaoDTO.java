package tosp.plugin.programacaonavio.kernel.pedidoatracacao.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDTipoArquivoPA;
import tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ArquivoPedidoAtracacao.KDSigilo;

@SuppressWarnings("serial")
public class ArquivoPedidoAtracacaoDTO extends CoEntityDTO {

    private Long id;
    private String descricao;
    private Long pedidoAtracacaoId;
    private Long arquivoId;
    private KDSigilo sigilo;
    private KDTipoArquivoPA tipo;
    private String viewtipo;
    private String viewsigilo;

    private String viewpedidoAtracacaoId;

    public ArquivoPedidoAtracacaoDTO() {
    }

    public ArquivoPedidoAtracacaoDTO(String prCulture) {
        this(new ArquivoPedidoAtracacao(), prCulture);
    }

    public ArquivoPedidoAtracacaoDTO(ArquivoPedidoAtracacao prArquivoPedidoAtracacao, String prCulture) {
        super(prArquivoPedidoAtracacao, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public String getViewpedidoAtracacaoId() {
        return viewpedidoAtracacaoId;
    }

    public void setViewpedidoAtracacaoId(String viewpedidoAtracacaoId) {
        this.viewpedidoAtracacaoId = viewpedidoAtracacaoId;
    }

    public Long getArquivoId() {
        return arquivoId;
    }

    public void setArquivoId(Long arquivoId) {
        this.arquivoId = arquivoId;
    }

	public KDTipoArquivoPA getTipo() {
		return tipo;
	}

	public void setTipo(KDTipoArquivoPA tipo) {
		this.tipo = tipo;
	}

	public KDSigilo getSigilo() {
		return sigilo;
	}

	public void setSigilo(KDSigilo sigilo) {
		this.sigilo = sigilo;
	}

	public String getViewtipo() {
		return viewtipo;
	}

	public void setViewtipo(String viewtipo) {
		this.viewtipo = viewtipo;
	}

	public String getViewsigilo() {
		return viewsigilo;
	}

	public void setViewsigilo(String viewsigilo) {
		this.viewsigilo = viewsigilo;
	}

}
