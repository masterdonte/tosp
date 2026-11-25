package tosp.plugin.comun.generic.empresa.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.empresa.model.Empresa.KDTipo;

@SuppressWarnings("serial")
public class EmpresaDTO extends CoEntityDTO {

    private Long id;
    private String nome;
    private String cnpj;
    private String email;
    private Integer tipo;
    private Boolean kdPratico;
    private Boolean kdRebocador;
    private Boolean kdAmarracao;
    private String viewkdPratico;
    private String viewkdRebocador;
    private String viewkdAmarracao;

    public EmpresaDTO() {
        super();
    }

    public EmpresaDTO(String prCulture) {
        this(new Empresa(), prCulture);
    }

    public EmpresaDTO(Empresa prContainer, String prCulture) {
        super(prContainer, prCulture);
    }

    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {
        Empresa lEntity = (Empresa) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);
        EmpresaDTO lDTO = (EmpresaDTO) prCoEntityDTO;
        atualizaTipo(lEntity, KDTipo.kdPratico, lDTO.getKdPratico());
        atualizaTipo(lEntity, KDTipo.kdRebocador, lDTO.getKdRebocador());
        atualizaTipo(lEntity, KDTipo.kdAmarracao, lDTO.getKdAmarracao());
        return lEntity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    public Boolean getKdPratico() {
        return kdPratico;
    }

    public void setKdPratico(Boolean kdPratico) {
        this.kdPratico = kdPratico;
    }

    public Boolean getKdRebocador() {
        return kdRebocador;
    }

    public void setKdRebocador(Boolean kdRebocador) {
        this.kdRebocador = kdRebocador;
    }


	public String getViewkdPratico() {
        return viewkdPratico;
    }

    public void setViewkdPratico(String viewkdPratico) {
        this.viewkdPratico = viewkdPratico;
    }

    public String getViewkdRebocador() {
        return viewkdRebocador;
    }

    public void setViewkdRebocador(String viewkdRebocador) {
        this.viewkdRebocador = viewkdRebocador;
    }

    public Boolean getKdAmarracao() {
		return kdAmarracao;
	}

	public void setKdAmarracao(Boolean kdAmarracao) {
		this.kdAmarracao = kdAmarracao;
	}

	public String getViewkdAmarracao() {
		return viewkdAmarracao;
	}

	public void setViewkdAmarracao(String viewkdServicoBordo) {
		this.viewkdAmarracao = viewkdServicoBordo;
	}

	private void atualizaTipo(Empresa prGate, KDTipo prCarga, Boolean prHabilita) {
        if (prHabilita != null && prHabilita)
            prGate.habilitaTipo(prCarga);
        else
            prGate.desabilitaTipo(prCarga);
    }

}