package tosp.plugin.programacaonavio.generic.getin.model;

import javax.persistence.Column;
import javax.persistence.Id;

import tosp.foundation.core.kernel.coentity.CoEntity;

public class Getin extends CoEntity{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
    @Column(name = "id", unique = true, nullable = false)
	private Long id;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
}
