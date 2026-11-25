package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

@SuppressWarnings("serial")
public class IPMGranelSolidoDTO extends ItemPlanoMovimentacaoDTO {

    private Long ncmId;
    private String marca;
    private Long peso;
    private String porao;
    private String viewncmId;

    public IPMGranelSolidoDTO() {
        super();
    }

    public IPMGranelSolidoDTO(String prCulture) {
        this(new IPMGranelSolido(), prCulture);
    }

    public IPMGranelSolidoDTO(IPMGranelSolido prIPMGranelSolido, String prCulture) {
        super(prIPMGranelSolido, prCulture);
    }

    public Long getNcmId() {
        return ncmId;
    }

    public void setNcmId(Long ncmId) {
        this.ncmId = ncmId;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public String getPorao() {
        return porao;
    }

    public void setPorao(String porao) {
        this.porao = porao;
    }

    public String getViewncmId() {
        return viewncmId;
    }

    public void setViewncmId(String viewncmId) {
        this.viewncmId = viewncmId;
    }

}
