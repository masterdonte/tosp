package tosp.plugin.celulose.kernel.etiquetaviagem.model;

import static org.apache.commons.lang3.StringUtils.isNotBlank;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria;
import tosp.product.alm.nucleus.cohesivemechanism.constant.ConstantNUCLEUS;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal;
import tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalSpecification;

@SuppressWarnings({"unchecked" })
public class ExNotaFiscalSpecification extends NotaFiscalSpecification {

    public ExNotaFiscalSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, prTransactionName);
    }

    @Override
    public List<NotaFiscal> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        if (!prCoQueryObjectDynamic.containsKey(aFilter)) {
            return new ArrayList<>();
        }

        StringBuilder lQueryString = new StringBuilder(
                " SELECT distinct gm.*, nf.* FROM " + ConstantNUCLEUS.SCHEMA + ".GrupoMercadoria gm ");
        lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".NotaFiscal nf ON gm.id = nf.id ");

        StringBuilder lCondition = new StringBuilder(" WHERE 1=1 ");

        Long lGrupoMercadoriaId = prCoQueryObjectDynamic.getAsLong(aFilter, "grupoMercadoriaId");
        Long lTransporteMovimentoId = prCoQueryObjectDynamic.getAsLong(aFilter, "transporteMovimentoId");
        String lTipoGMId = prCoQueryObjectDynamic.getAsString(aFilter, "tipoGMId");
        String lChave = prCoQueryObjectDynamic.getAsString(aFilter, "chave");
        String lNroGrupoMercadoria = prCoQueryObjectDynamic.getAsString(aFilter, "nroGrupoMercadoria");
        Long lClienteId = prCoQueryObjectDynamic.getAsLong(aFilter, "clienteId");
        Long lMercadoriaId = prCoQueryObjectDynamic.getAsLong(aFilter, "mercadoriaId");
        Long lOrigem = prCoQueryObjectDynamic.getAsLong(aFilter, "origem");
        String lNomeTransporte = prCoQueryObjectDynamic.getAsString(aFilter, "nomeTransporte");
        Integer lCategoria = prCoQueryObjectDynamic.getAsInteger(aFilter, "categoria");
        Long lDespachanteId = prCoQueryObjectDynamic.getAsLong(aFilter, "despachanteId");
        Boolean lIsPrevisto = prCoQueryObjectDynamic.getAsType(aFilter, "isPrevisto");
        ArrayList<Long> lcoClienteIds = prCoQueryObjectDynamic.getAsType(aFilter, "clienteIds");

        if (lGrupoMercadoriaId != null) {
            lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".GMM gmmnf on (gmmnf.grupomercadoriaid = gm.id) ");
            lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".GMM gmmgm on (gmmgm.mercadoriaid = gmmnf.mercadoriaid) ");
            lCondition.append(" AND gmmgm.grupomercadoriaid = :grupoMercadoriaId ");
        }

        if (lIsPrevisto) {
            lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".CARGA car on (car.grupomercadoriaid = gm.id) ");
            lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".MERCADORIA mer on (car.id = mer.id) ");
            lCondition.append(" AND (mer.estado = :estadoPrevisto)");
        }
        if (lMercadoriaId != null) {
            lQueryString.append(" LEFT JOIN " + ConstantNUCLEUS.SCHEMA + ".GMM gmmm on (gmmm.grupomercadoriaid = nf.id) ");
            lCondition.append(" AND (gmmm.mercadoriaid = :mercadoriaId)");
        }

        if (lTransporteMovimentoId != null || StringUtils.isNotBlank(lNomeTransporte)) {
            lQueryString.append(" INNER JOIN " + ConstantNUCLEUS.SCHEMA + ".TransporteMovimento tm on tm.id = gm.transporteMovimentoId ");
        }

        if (lTransporteMovimentoId != null) {
            lCondition.append(" AND gm.transporteMovimentoId = :transporteMovimentoId ");
        }

        if (StringUtils.isNotBlank(lNomeTransporte)) {
            lCondition.append(" AND tm.nomeTransporte LIKE :nomeTransporte ");
        }

        if (isNotBlank(lTipoGMId)) {
            lCondition.append(" AND gm.tipoGMId = :tipoGMId ");
        }

        if (isNotBlank(lNroGrupoMercadoria)) {
            lCondition.append(" AND upper(gm.nroGrupo) like upper(:nroGrupoMercadoria) ");
        }

        if (StringUtils.isNotBlank(lChave)) {
            lCondition.append("AND upper(gm.chave) LIKE upper(:chave) ");
        }

        if (lClienteId != null) {
            lCondition.append(" AND gm.clienteId = :clienteId ");
        }

        if (lCategoria != null) {
            lCondition.append(" AND gm.categoria = :categoria ");
        }

        if (lOrigem != null)
            lCondition.append(" AND nf.ORIGEM = :origem ");

        if (lcoClienteIds != null && !lcoClienteIds.isEmpty()) {
            lCondition.append("AND gm.clienteId in (:clienteIds) ");
        }

        if (lDespachanteId != null)
            lCondition.append(" and (gm.designadoId is null or gm.designadoId = :despachanteId) ");

        lCondition.append(" order by gm.nrogrupo desc ");
        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lQueryString.toString() + lCondition.toString());
        lQuery.addEntity(NotaFiscal.class);

        if (lGrupoMercadoriaId != null) {
            lQuery.setParameter("grupoMercadoriaId", lGrupoMercadoriaId);
        }

        if (lMercadoriaId != null) {
            lQuery.setParameter("mercadoriaId", lMercadoriaId);
        }

        if (lIsPrevisto) {
            lQuery.setParameter("estadoPrevisto", Mercadoria.KDEstado.kdPrevisto.ordinal());
        }

        if (lTransporteMovimentoId != null) {
            lQuery.setParameter("transporteMovimentoId", lTransporteMovimentoId);
        }

        if (isNotBlank(lTipoGMId)) {
            lQuery.setParameter("tipoGMId", lTipoGMId);
        }

        if (isNotBlank(lNroGrupoMercadoria)) {
            lQuery.setParameter("nroGrupoMercadoria", "%" + lNroGrupoMercadoria + "%");
        }

        if (isNotBlank(lChave))
            lQuery.setString("chave", "%" + lChave + "%");

        if (lClienteId != null) {
            lQuery.setParameter("clienteId", lClienteId);
        }

        if (lCategoria != null) {
            lQuery.setParameter("categoria", lCategoria);
        }

        if (lOrigem != null)
            lQuery.setParameter("origem", lOrigem);

        if (lcoClienteIds != null && !lcoClienteIds.isEmpty()) {
            lQuery.setParameterList("clienteIds", lcoClienteIds);
        }

        if (lDespachanteId != null)
            lQuery.setParameter("despachanteId", lDespachanteId);

        if (StringUtils.isNotBlank(lNomeTransporte)) {
            lQuery.setString("nomeTransporte", lNomeTransporte);
        }

        List<NotaFiscal> lResult = lQuery.list();

        return lResult;
    }
}
