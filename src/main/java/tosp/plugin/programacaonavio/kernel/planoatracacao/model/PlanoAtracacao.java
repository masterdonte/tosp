package tosp.plugin.programacaonavio.kernel.planoatracacao.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.plugin.comun.generic.parametrizacao.model.Configuracao.KDOpcoes;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".PlanoAtracacao")
@Table(schema = ConstantEmap.SCHEMA)
public class PlanoAtracacao extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @SequenceGenerator(name = "default_gen", sequenceName = "planoatracacao_seq", schema = ConstantEmap.SCHEMA, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;
    
    @NotNull(message= "pedidoatracacaoid.notnull")
    private Long pedidoAtracacaoId;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date etb;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date ets;
    
    @Temporal(TemporalType.TIMESTAMP)    
    private Date prontidao;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date nor;
    
    private Long filaId;   
    private Long operacaoModalId;
    private Long fluxoGrupoPrevId;
    private Integer minPlanejados;
    private Integer minExcludentes;   
    private Integer nroAtracacao;
    private Double prancha;
    
	private KDOpcoes acordo;
	private KDOpcoes desatracouCarga;
	private KDOpcoes mareAdicional;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date mareDesatracacao;

	@Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

	public Long getPedidoAtracacaoId() {
		return pedidoAtracacaoId;
	}

	public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
		this.pedidoAtracacaoId = pedidoAtracacaoId;
	}

	public Long getOperacaoModalId() {
		return operacaoModalId;
	}

	public void setOperacaoModalId(Long operacaoModalId) {
		this.operacaoModalId = operacaoModalId;
	}

	public Long getFluxoGrupoPrevId() {
		return fluxoGrupoPrevId;
	}

	public void setFluxoGrupoPrevId(Long fluxoGrupoPrevId) {
		this.fluxoGrupoPrevId = fluxoGrupoPrevId;
	}

	public Date getEtb() {
		return etb;
	}

	public void setEtb(Date etb) {
		this.etb = etb;
	}

	public Date getEts() {
		return ets;
	}

	public void setEts(Date ets) {
		this.ets = ets;
	}

	public Date getProntidao() {
		return prontidao;
	}

	public void setProntidao(Date prontidao) {
		this.prontidao = prontidao;
	}	

	public Double getPrancha() {
		return prancha;
	}

	public void setPrancha(Double prancha) {
		this.prancha = prancha;
	}		

	public Integer getMinPlanejados() {
		return minPlanejados;
	}

	public void setMinPlanejados(Integer minPlanejados) {
		this.minPlanejados = minPlanejados;
	}

	public Integer getMinExcludentes() {
		return minExcludentes;
	}

	public void setMinExcludentes(Integer minExcludentes) {
		this.minExcludentes = minExcludentes;
	}

	public Integer getNroAtracacao() {
		return nroAtracacao;
	}

	public void setNroAtracacao(Integer nroAtracacao) {
		this.nroAtracacao = nroAtracacao;
	}

	public Long getFilaId() {
		return filaId;
	}

	public void setFilaId(Long filaId) {
		this.filaId = filaId;
	}

	public Date getNor() {
		return nor;
	}

	public void setNor(Date nor) {
		this.nor = nor;
	}

	public KDOpcoes getAcordo() {
		return acordo;
	}

	public void setAcordo(KDOpcoes acordo) {
		this.acordo = acordo;
	}

	public KDOpcoes getDesatracouCarga() {
		return desatracouCarga;
	}

	public void setDesatracouCarga(KDOpcoes desatracouCarga) {
		this.desatracouCarga = desatracouCarga;
	}

	public KDOpcoes getMareAdicional() {
		return mareAdicional;
	}

	public void setMareAdicional(KDOpcoes mareAdicional) {
		this.mareAdicional = mareAdicional;
	}

	public Date getMareDesatracacao() {
		return mareDesatracacao;
	}

	public void setMareDesatracacao(Date mareDesatracacao) {
		this.mareDesatracacao = mareDesatracacao;
	}
}
