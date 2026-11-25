package tosp.plugin.comun.generic.checklistvistoria.model.enums;

public enum KDTipoVeiculo {

    CAMINHAO              (1, "Caminhão"),
    EMPILHADEIRA          (2, "Empilhadeira"),
    EMPILHADEIRA_A_GAS    (3, "Empilhadeira a gás"),
    ESCAVADEIRA_HIDRAULICA(4, "Escavadeira hidráulica"),
    GUINDASTE             (5, "Guindaste"),
    PA_CARREGADEIRA       (6, "Pá carregadeira"),
    REACH_STACKER         (7, "Reach stacker"),
    RETROESCAVADEIRA      (8, "Retroescavadeira"),
    VEICULO_LEVE          (9, "Veículo Leve"),
    OUTROS                (10, "Outros (especificar)");

    private final int codigo;
    private final String descricao;
    
    KDTipoVeiculo(int codigo, String descricao) {
    	this.codigo = codigo;
        this.descricao = descricao;
    }
    
    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String toString() {
        return descricao;
    }
}