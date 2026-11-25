package tosp.plugin.comun.generic.tarifaportuaria.model;

import java.util.Locale;

import tosp.foundation.core.cohesivemechanism.comessage.CoMessageList;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.foundation.core.kernel.coentity.CoEntityDTO;
import tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria.KDParametroTarifa;
import tosp.product.alm.nucleus.generic.colaboradores.organizacaooperacional.model.OrganizacaoOperacional.kdPerfilOO;

@SuppressWarnings("serial")
public class TarifaPortuariaDTO extends CoEntityDTO {

    private Long id;
    private String codigo;
    private String descricao;
    private Integer responsaveis;
    private kdPerfilOO responsavelDefault;
    private KDParametroTarifa parametroTarifa;
    private String constante;
    private String viewresponsaveis;
    private String viewresponsaveldefault;
    private Boolean kdTipoAgencia;
    private Boolean kdTipoCliente;
    private Boolean kdTipoIportador;
    private Boolean kdTipoExportador;
    private Boolean kdTipoCarrier;
    private Boolean kdTipoTerminal;
    private Boolean kdTipoCondutor;
    private Boolean kdTipoComissaria;
    private Boolean kdTipoDespachante;
    private Boolean kdTipoNvocc;
    private Boolean kdTipoMotorista;
    private Boolean kdTipoFornecedor;
    private Boolean kdTipoFiscal;
    private Boolean kdTipoVisitante;
    private Boolean kdTipoProfissional;
    private Boolean kdTipoOperadorModal;
    
    
    public TarifaPortuariaDTO() {
        super();
    }
    
    @Override
    public CoEntity getEntity(CoEntityDTO prCoEntityDTO, Locale prLocale, CoMessageList prCoMessageList) {
        TarifaPortuaria lEntity = (TarifaPortuaria) super.getEntity(prCoEntityDTO, prLocale, prCoMessageList);
        TarifaPortuariaDTO lDTO = (TarifaPortuariaDTO) prCoEntityDTO;
        atualizaResponsavel(lEntity, kdPerfilOO.CLIENTE, lDTO.kdTipoCliente);
        atualizaResponsavel(lEntity, kdPerfilOO.AGENCIA, lDTO.kdTipoAgencia);
        atualizaResponsavel(lEntity, kdPerfilOO.IMPORTADOR, lDTO.kdTipoIportador);
        atualizaResponsavel(lEntity, kdPerfilOO.EXPORTADOR, lDTO.kdTipoExportador);
        atualizaResponsavel(lEntity, kdPerfilOO.CARRIER, lDTO.kdTipoCarrier);
        atualizaResponsavel(lEntity, kdPerfilOO.TERMINAL, lDTO.kdTipoTerminal);
        atualizaResponsavel(lEntity, kdPerfilOO.CONDUTOR, lDTO.kdTipoComissaria);
        atualizaResponsavel(lEntity, kdPerfilOO.COMISSARIA, lDTO.kdTipoComissaria);
        atualizaResponsavel(lEntity, kdPerfilOO.DESPACHANTE, lDTO.kdTipoDespachante);
        atualizaResponsavel(lEntity, kdPerfilOO.NVOCC, lDTO.kdTipoNvocc);
        atualizaResponsavel(lEntity, kdPerfilOO.MOTORISTA, lDTO.kdTipoMotorista);
        atualizaResponsavel(lEntity, kdPerfilOO.FORNECEDOR, lDTO.kdTipoFornecedor);
        atualizaResponsavel(lEntity, kdPerfilOO.FISCAL, lDTO.kdTipoFiscal);
        atualizaResponsavel(lEntity, kdPerfilOO.VISITANTE, lDTO.kdTipoVisitante);
        atualizaResponsavel(lEntity, kdPerfilOO.PROFISSIONAL, lDTO.kdTipoProfissional);
        atualizaResponsavel(lEntity, kdPerfilOO.OPERADORMODAL, lDTO.kdTipoOperadorModal);
        return lEntity;
    }

    private void atualizaResponsavel(TarifaPortuaria prTarifa, kdPerfilOO prResposavel, Boolean prHabilita) {
        if (prHabilita != null && prHabilita)
        	prTarifa.habilitaResponsavel(prResposavel);
        else
        	prTarifa.desabilitaResponsavel(prResposavel);
    }

    public TarifaPortuariaDTO(String prCulture) {
        this(new TarifaPortuaria(), prCulture);
    }

    public TarifaPortuariaDTO(TarifaPortuaria prTarifaPortuaria, String prCulture) {
        super(prTarifaPortuaria, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    public String getViewresponsaveis() {
    	viewresponsaveis = "";
    	
    	if (kdTipoAgencia) {
    		viewresponsaveis += "Agência, ";
    	}

    	if (kdTipoCarrier) {
    		viewresponsaveis += "Carrier, ";
    	}
    	
    	if (kdTipoCliente) {
    		viewresponsaveis += "Cliente, ";
    	}
    	
    	if (kdTipoComissaria) {
    		viewresponsaveis += "Comissaria, ";
    	}
    	
    	if (kdTipoCondutor) {
    		viewresponsaveis += "Condutor, ";
    	}
    	
    	if (kdTipoDespachante) {
    		viewresponsaveis += "Despachante, ";
    	}
    	
    	if (kdTipoExportador) {
    		viewresponsaveis += "Exportador, ";
    	}

    	if (kdTipoFiscal) {
    		viewresponsaveis += "Fiscal, ";
    	}
    	
    	if (kdTipoFornecedor) {
    		viewresponsaveis += "Fornecedor, ";
    	}
    	
    	if (kdTipoIportador) {
    		viewresponsaveis += "Importador, ";
    	}
    	
    	if (kdTipoMotorista) {
    		viewresponsaveis += "Motorista, ";
    	}
    	
    	if (kdTipoNvocc) {
    		viewresponsaveis += "Nvocc, ";
    	}
    	
    	if (kdTipoOperadorModal) {
    		viewresponsaveis += "Operador Modal, ";
    	}

    	if (kdTipoProfissional) {
    		viewresponsaveis += "Profissional, ";
    	}
    	
    	if (kdTipoTerminal) {
    		viewresponsaveis += "Terminal, ";
    	}

    	if (kdTipoVisitante) {
    		viewresponsaveis += "Visitante, ";
    	}
    	
        return viewresponsaveis;
    }

    public void setViewresponsaveis(String responsaveis) {
        this.viewresponsaveis = responsaveis;
    }

	public Boolean getKdTipoCliente() {
		return kdTipoCliente;
	}

	public void setKdTipoCliente(Boolean kdTipoCliente) {
		this.kdTipoCliente = kdTipoCliente;
	}

	public Boolean getKdTipoAgencia() {
		return kdTipoAgencia;
	}

	public void setKdTipoAgencia(Boolean kdTipoAgencia) {
		this.kdTipoAgencia = kdTipoAgencia;
	}

	public Boolean getKdTipoIportador() {
		return kdTipoIportador;
	}

	public void setKdTipoIportador(Boolean kdTipoIportador) {
		this.kdTipoIportador = kdTipoIportador;
	}

	public Boolean getKdTipoExportador() {
		return kdTipoExportador;
	}

	public void setKdTipoExportador(Boolean kdTipoExportador) {
		this.kdTipoExportador = kdTipoExportador;
	}

	public Boolean getKdTipoCarrier() {
		return kdTipoCarrier;
	}

	public void setKdTipoCarrier(Boolean kdTipoCarrier) {
		this.kdTipoCarrier = kdTipoCarrier;
	}

	public Boolean getKdTipoTerminal() {
		return kdTipoTerminal;
	}

	public void setKdTipoTerminal(Boolean kdTipoTerminal) {
		this.kdTipoTerminal = kdTipoTerminal;
	}

	public Boolean getKdTipoCondutor() {
		return kdTipoCondutor;
	}

	public void setKdTipoCondutor(Boolean kdTipoCondutor) {
		this.kdTipoCondutor = kdTipoCondutor;
	}

	public Boolean getKdTipoMotorista() {
		return kdTipoMotorista;
	}

	public void setKdTipoMotorista(Boolean kdTipoMotorista) {
		this.kdTipoMotorista = kdTipoMotorista;
	}

	public Boolean getKdTipoFornecedor() {
		return kdTipoFornecedor;
	}

	public void setKdTipoFornecedor(Boolean kdTipoFornecedor) {
		this.kdTipoFornecedor = kdTipoFornecedor;
	}

	public Boolean getKdTipoFiscal() {
		return kdTipoFiscal;
	}

	public void setKdTipoFiscal(Boolean kdTipoFiscal) {
		this.kdTipoFiscal = kdTipoFiscal;
	}

	public Boolean getKdTipoVisitante() {
		return kdTipoVisitante;
	}

	public void setKdTipoVisitante(Boolean kdTipoVisitante) {
		this.kdTipoVisitante = kdTipoVisitante;
	}

	public Boolean getKdTipoProfissional() {
		return kdTipoProfissional;
	}

	public void setKdTipoProfissional(Boolean kdTipoProfissional) {
		this.kdTipoProfissional = kdTipoProfissional;
	}

	public Boolean getKdTipoOperadorModal() {
		return kdTipoOperadorModal;
	}

	public void setKdTipoOperadorModal(Boolean kdTipoOperadorModal) {
		this.kdTipoOperadorModal = kdTipoOperadorModal;
	}

	public Boolean getKdTipoComissaria() {
		return kdTipoComissaria;
	}

	public void setKdTipoComissaria(Boolean kdTipoComissaria) {
		this.kdTipoComissaria = kdTipoComissaria;
	}

	public Boolean getKdTipoDespachante() {
		return kdTipoDespachante;
	}

	public void setKdTipoDespachante(Boolean kdTipoDespachante) {
		this.kdTipoDespachante = kdTipoDespachante;
	}

	public Boolean getKdTipoNvocc() {
		return kdTipoNvocc;
	}

	public void setKdTipoNvocc(Boolean kdTipoNvocc) {
		this.kdTipoNvocc = kdTipoNvocc;
	}

	public String getViewresponsaveldefault() {
		return viewresponsaveldefault;
	}

	public void setViewresponsaveldefault(String viewresponsaveldefault) {
		this.viewresponsaveldefault = viewresponsaveldefault;
	}

	public kdPerfilOO getResponsavelDefault() {
		return responsavelDefault;
	}

	public void setResponsavelDefault(kdPerfilOO responsavelDefault) {
		this.responsavelDefault = responsavelDefault;
	}

	public KDParametroTarifa getParametroTarifa() {
		return parametroTarifa;
	}

	public void setParametroTarifa(KDParametroTarifa parametroTarifa) {
		this.parametroTarifa = parametroTarifa;
	}

	public Integer getResponsaveis() {
		return responsaveis;
	}

	public void setResponsaveis(Integer responsaveis) {
		this.responsaveis = responsaveis;
	}

	public String getConstante() {
		return constante;
	}

	public void setConstante(String constante) {
		this.constante = constante;
	}
	
}
