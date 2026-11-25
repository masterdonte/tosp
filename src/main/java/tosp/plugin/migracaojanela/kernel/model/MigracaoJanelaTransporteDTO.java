package tosp.plugin.migracaojanela.kernel.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class MigracaoJanelaTransporteDTO extends CoEntityDTO {

    private Long id;
    private String viewTransporteId;
    private String viewMotoristaId;
    private Long agendamentoId;
    private Long transporteMovimentoId;
    private Long transporteId;
    private Long motoristaId;
    private Long migracaoJanelaId;
    private Long transporteBufferId;
    private Long janelaDestinoId;

    public MigracaoJanelaTransporteDTO() {
        super();
    }

    public MigracaoJanelaTransporteDTO(String prCulture) {
        this(new MigracaoJanelaTransporte(), prCulture);
    }

    public MigracaoJanelaTransporteDTO(MigracaoJanelaTransporte prMJT, String prCulture) {
        super(prMJT, prCulture);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getViewTransporteId() {
        return viewTransporteId;
    }

    public void setViewTransporteId(String viewTransporteId) {
        this.viewTransporteId = viewTransporteId;
    }

    public String getViewMotoristaId() {
        return viewMotoristaId;
    }

    public void setViewMotoristaId(String viewMotoristaId) {
        this.viewMotoristaId = viewMotoristaId;
    }

    public Long getAgendamentoId() {
        return agendamentoId;
    }

    public void setAgendamentoId(Long agendamentoId) {
        this.agendamentoId = agendamentoId;
    }

    public Long getTransporteMovimentoId() {
        return transporteMovimentoId;
    }

    public void setTransporteMovimentoId(Long transporteMovimentoId) {
        this.transporteMovimentoId = transporteMovimentoId;
    }

    public Long getTransporteId() {
        return transporteId;
    }

    public void setTransporteId(Long transporteId) {
        this.transporteId = transporteId;
    }

    public Long getMotoristaId() {
        return motoristaId;
    }

    public void setMotoristaId(Long motoristaId) {
        this.motoristaId = motoristaId;
    }

    public Long getMigracaoJanelaId() {
        return migracaoJanelaId;
    }

    public void setMigracaoJanelaId(Long migracaoJanelaId) {
        this.migracaoJanelaId = migracaoJanelaId;
    }

	public Long getTransporteBufferId() {
		return transporteBufferId;
	}

	public void setTransporteBufferId(Long transporteBufferId) {
		this.transporteBufferId = transporteBufferId;
	}

	public Long getJanelaDestinoId() {
		return janelaDestinoId;
	}

	public void setJanelaDestinoId(Long janelaDestinoId) {
		this.janelaDestinoId = janelaDestinoId;
	}

}
