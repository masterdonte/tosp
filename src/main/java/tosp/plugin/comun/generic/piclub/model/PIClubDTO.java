package tosp.plugin.comun.generic.piclub.model;

import tosp.foundation.core.kernel.coentity.CoEntityDTO;

@SuppressWarnings("serial")
public class PIClubDTO extends CoEntityDTO {

	private Long id;
	private String nome;

	public PIClubDTO() {
	}

	public PIClubDTO(String prCulture) {
		this( new PIClub(),  prCulture );
	}

	public PIClubDTO(PIClub prPIclub, String prCulture) {
		super(prPIclub, prCulture);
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

}
