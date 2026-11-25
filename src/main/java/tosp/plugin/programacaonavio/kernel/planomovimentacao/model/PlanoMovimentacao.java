package tosp.plugin.programacaonavio.kernel.planomovimentacao.model;

import java.util.ArrayList;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import tosp.foundation.core.cohesivemechanism.coconstant.CoConstant.KDPersistence;
import tosp.foundation.core.cohesivemechanism.conode.CoNode;
import tosp.foundation.core.kernel.coentity.CoEntity;
import tosp.plugin.comun.generic.parametrizacao.constant.ConstantEmap;

@SuppressWarnings("serial")
@Entity(name = ConstantEmap.SCHEMA + ".PlanoMovimentacao")
@SequenceGenerator(name = "default_gen", sequenceName = "PLANOMOVIMENTACAO_SEQ", schema = ConstantEmap.SCHEMA, allocationSize = 1)
@Table(schema = ConstantEmap.SCHEMA)
public class PlanoMovimentacao extends CoEntity {

    /* OK */
    public enum KDEstado {
        kdProposto, kdValidado, kdReprovado, kdAprovado, kdProcessado
    }

    @Id
    @Column(name = "id", unique = true, nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "default_gen")
    private Long id;

    @NotNull(message = "pedidoatracacaoid.notnull") // msg já havia sido criada no banco
    private Long pedidoAtracacaoId;

    @NotNull(message = "estado.notnull") // msg já havia sido criada no banco
    private KDEstado estado;

    @NotNull(message = "estadodata.notnull") // msg criada no banco
    private Date estadoData;

    private Long areaId;

    private Integer qtdPuxadaInicial;

    private Integer qtdPuxadaBloqueio;

    public Long getPedidoAtracacaoId() {
        return pedidoAtracacaoId;
    }

    public void setPedidoAtracacaoId(Long pedidoAtracacaoId) {
        this.pedidoAtracacaoId = pedidoAtracacaoId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public KDEstado getEstado() {
        return estado;
    }

    public void setEstado(KDEstado estado) {
        this.estado = estado;
    }

    public Date getEstadoData() {
        return estadoData;
    }

    public void setEstadoData(Date estadoData) {
        this.estadoData = estadoData;
    }

    @Override
    public boolean isValidState(CoEntity prCoEntityOld, KDPersistence prkdPersistence) {

        if (!super.isValidState(prCoEntityOld, prkdPersistence)) {
            return false;
        }

        PlanoMovimentacao lPlanoAtracacaoOld = (PlanoMovimentacao) prCoEntityOld;
        boolean lEstadoValido = Boolean.FALSE;

        if (prkdPersistence.equals(KDPersistence.kdState) || prkdPersistence.equals(KDPersistence.kdUpdate)) {
            if (lPlanoAtracacaoOld.getEstado() == null && this.getEstado() == null) {
                lEstadoValido = Boolean.TRUE;
            } else {
                if (lPlanoAtracacaoOld.getEstado() == this.getEstado()) {
                    lEstadoValido = Boolean.TRUE;
                } else {

                    PlanoMovimentacao.KDEstado lAnterior = lPlanoAtracacaoOld.getEstado() != null
                            ? PlanoMovimentacao.KDEstado.values()[lPlanoAtracacaoOld.getEstado().ordinal()] : null;
                    PlanoMovimentacao.KDEstado lProximo = this.getEstado() != null
                            ? PlanoMovimentacao.KDEstado.values()[this.getEstado().ordinal()] : null;

                    CoNode<PlanoMovimentacao.KDEstado> lNode = new CoNode<PlanoMovimentacao.KDEstado>(lAnterior, lProximo);

                    ArrayList<CoNode<PlanoMovimentacao.KDEstado>> lAnteriorProximo = new ArrayList<CoNode<PlanoMovimentacao.KDEstado>>();

                    // null -> Proposto, Reprovado -> Proposto ou Validado -> Proposto
                    lAnteriorProximo.add(new CoNode<PlanoMovimentacao.KDEstado>(null, PlanoMovimentacao.KDEstado.kdProposto));
                    lAnteriorProximo.add(new CoNode<PlanoMovimentacao.KDEstado>(PlanoMovimentacao.KDEstado.kdReprovado,
                            PlanoMovimentacao.KDEstado.kdProposto));
                    lAnteriorProximo.add(new CoNode<PlanoMovimentacao.KDEstado>(PlanoMovimentacao.KDEstado.kdValidado,
                            PlanoMovimentacao.KDEstado.kdProposto));

                    // Proposto -> Validado
                    lAnteriorProximo.add(new CoNode<PlanoMovimentacao.KDEstado>(PlanoMovimentacao.KDEstado.kdProposto,
                            PlanoMovimentacao.KDEstado.kdValidado));

                    // Validado -> Aprovado
                    lAnteriorProximo.add(new CoNode<PlanoMovimentacao.KDEstado>(PlanoMovimentacao.KDEstado.kdValidado,
                            PlanoMovimentacao.KDEstado.kdAprovado));

                    // Validado -> Reprovado
                    lAnteriorProximo.add(new CoNode<PlanoMovimentacao.KDEstado>(PlanoMovimentacao.KDEstado.kdValidado,
                            PlanoMovimentacao.KDEstado.kdReprovado));

                    // Aprovado -> Processado
                    lAnteriorProximo.add(new CoNode<PlanoMovimentacao.KDEstado>(PlanoMovimentacao.KDEstado.kdAprovado,
                            PlanoMovimentacao.KDEstado.kdProcessado));

                    lEstadoValido = lAnteriorProximo.contains(lNode);
                }
            }
        }

        return lEstadoValido;
    }

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public Integer getQtdPuxadaInicial() {
        return qtdPuxadaInicial;
    }

    public void setQtdPuxadaInicial(Integer qtdPuxadaInicial) {
        this.qtdPuxadaInicial = qtdPuxadaInicial;
    }

    public Integer getQtdPuxadaBloqueio() {
        return qtdPuxadaBloqueio;
    }

    public void setQtdPuxadaBloqueio(Integer qtdPuxadaBloqueio) {
        this.qtdPuxadaBloqueio = qtdPuxadaBloqueio;
    }
}
