package tosp.plugin.programacaonavio.kernel.planomanobra.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class RebocadorManobraDTO extends CoEntityDTO {

    private Long id;
    private Long marcacaoManobraId;
    private Long rebocadorId;
    private String viewmarcacaoManobraId;
    private String viewrebocadorId;

    public RebocadorManobraDTO() {
        super();
    }

    public RebocadorManobraDTO(String prCulture) {
        this(new RebocadorManobra(), prCulture);
    }

    public RebocadorManobraDTO(RebocadorManobra prRebocadorManobra, String prCulture) {
        super(prRebocadorManobra, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMarcacaoManobraId() {
        return marcacaoManobraId;
    }

    public void setMarcacaoManobraId(Long marcacaoManobraId) {
        this.marcacaoManobraId = marcacaoManobraId;
    }

    public Long getRebocadorId() {
        return rebocadorId;
    }

    public void setRebocadorId(Long rebocadorId) {
        this.rebocadorId = rebocadorId;
    }

    public String getViewmarcacaoManobraId() {
        return viewmarcacaoManobraId;
    }

    public void setViewmarcacaoManobraId(String viewmarcacaoManobraId) {
        this.viewmarcacaoManobraId = viewmarcacaoManobraId;
    }

    public String getViewrebocadorId() {
        return viewrebocadorId;
    }

    public void setViewrebocadorId(String viewrebocadorId) {
        this.viewrebocadorId = viewrebocadorId;
    }

}
