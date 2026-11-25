package tosp.plugin.programacaonavio.generic.suporte.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class CoplaDTO extends CoEntityDTO{

	private Long documentalId;
	private String documento;
	
	private Long portoId;
    private Long portoIdori;
    private Long portoIddfi;
    private Long grupoMercadoriaId;	
	
    private String chave;
	
	private String observacao;
	
	public CoplaDTO(){
	}

	public Long getDocumentalId() {
		return documentalId;
	}

	public void setDocumentalId(Long documentalId) {
		this.documentalId = documentalId;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public Long getPortoId() {
		return portoId;
	}

	public void setPortoId(Long portoId) {
		this.portoId = portoId;
	}

	public Long getPortoIdori() {
		return portoIdori;
	}

	public void setPortoIdori(Long portoIdori) {
		this.portoIdori = portoIdori;
	}

	public Long getPortoIddfi() {
		return portoIddfi;
	}

	public void setPortoIddfi(Long portoIddfi) {
		this.portoIddfi = portoIddfi;
	}

	public Long getGrupoMercadoriaId() {
		return grupoMercadoriaId;
	}

	public void setGrupoMercadoriaId(Long grupoMercadoriaId) {
		this.grupoMercadoriaId = grupoMercadoriaId;
	}

	public String getChave() {
		return chave;
	}

	public void setChave(String chave) {
		this.chave = chave;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public String toStringDocumental() {
		return "CoplaDTO [documentalId = " + documentalId + ", numeroDocumento = " + documento + "]";
	}
	
	public String toStringGrupoMerc() {
		return "CoplaDTO [portoId="	+ portoId + ", portoIdori=" + portoIdori + ", portoIddfi=" + portoIddfi + ", grupoMercadoriaId="
				+ grupoMercadoriaId + ", chave=" + chave + "]";
	}
	
}
