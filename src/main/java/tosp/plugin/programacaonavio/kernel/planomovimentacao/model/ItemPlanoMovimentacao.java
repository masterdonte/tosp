package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDOperacaoModal;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".ItemPlanoMovimentacao")
@SequenceGenerator(name = "default_gen", sequenceName = "ITEMPLANOMOVIMENTACAO_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
@Table(schema = ConstantEmap.SCHEMA)
@Inheritance(strategy = InheritanceType.JOINED)
public class ItemPlanoMovimentacao extends CoEntity {

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    protected Long id;

    @NotNull(message = "planomovimentacaoid.notnull") // msg criada no banco
    protected Long planoMovimentacaoId;

    @NotNull(message = "operacaomodal.notnull") // msg já havia sido criada no banco
    @Enumerated(EnumType.ORDINAL)
    protected KDOperacaoModal operacaoModal;

    @Transient
    protected Long pedidoAtracacaoId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPlanoMovimentacaoId() {
        return planoMovimentacaoId;
    }

    public void setPlanoMovimentacaoId(Long planoMovimentacaoId) {
        this.planoMovimentacaoId = planoMovimentacaoId;
    }

    public KDOperacaoModal getOperacaoModal() {
        return operacaoModal;
    }

    public void setOperacaoModal(KDOperacaoModal operacaoModal) {
        this.operacaoModal = operacaoModal;
    }

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

}
