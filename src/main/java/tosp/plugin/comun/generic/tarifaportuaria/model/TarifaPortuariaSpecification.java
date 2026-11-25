package tosp.plugin.comun.generic.tarifaportuaria.model;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDCarga;
import tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte.KDClasse;
import tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal.KDFinalidade;

@SuppressWarnings("unchecked")
public class TarifaPortuariaSpecification extends CoSpecification<TarifaPortuaria> {

    public TarifaPortuariaSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, TarifaPortuaria.class, prTransactionName);
    }

    @Override
    public List<TarifaPortuaria> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {
        String lCodigo = prCoQueryObjectDynamic.getAsString(aFilter, "codigo");
        Long lCarga = prCoQueryObjectDynamic.getAsLong(aFilter, "carga");
        Long lEmbarcacao = prCoQueryObjectDynamic.getAsLong(aFilter, "embarcacao");
        Long lObjetivoAtracacao = prCoQueryObjectDynamic.getAsLong(aFilter, "objetivoAtracacao");
        Long lResponsavel = prCoQueryObjectDynamic.getAsLong(aFilter, "responsavel");

        String lConstante = prCoQueryObjectDynamic.getAsString(aFilter, "constante");
        
        StringBuilder lSql = new StringBuilder("SELECT DISTINCT TP.* FROM EMAP.TARIFAPORTUARIA TP");

        if (lEmbarcacao != null || lObjetivoAtracacao != null || lCarga != null) {
            lSql.append(" INNER JOIN EMAP.ITEMTARIFAPORTUARIA IP ON TP.ID = IP.TARIFAPORTUARIAID");
        }

        lSql.append(" WHERE 1 = 1");

        if (StringUtils.isNotBlank(lCodigo)) {
            lSql.append(" AND TP.CODIGO LIKE :CODIGO");
        }

        if (lEmbarcacao != null) {
            lSql.append(" AND IP.EMBARCACAO = :EMBARCACAO");
        }

        if (lObjetivoAtracacao != null) {
            lSql.append(" AND IP.OBJETIVOATRACACAO = :OBJETIVOATRACACAO");
        }

        if (lCarga != null) {
            lSql.append(" AND IP.CARGA = :CARGA");
        }

        if (lResponsavel != null) {
            lSql.append(" AND TP.RESPONSAVEL = :RESPONSAVEL");
        }

        if (StringUtils.isNotBlank(lConstante)) {
            lSql.append(" AND TP.CONSTANTE LIKE :CONSTANTE");
        }
        
        lSql.append(" ORDER BY CODIGO");

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lSql.toString());

        if (StringUtils.isNotBlank(lCodigo)) {
            lQuery.setParameter("CODIGO", "%" + lCodigo + "%");
        }

        if (lEmbarcacao != null) {
            lQuery.setParameter("EMBARCACAO", lEmbarcacao);
        }

        if (lObjetivoAtracacao != null) {
            lQuery.setParameter("OBJETIVOATRACACAO", lObjetivoAtracacao);
        }

        if (lCarga != null) {
            lQuery.setParameter("CARGA", lCarga);
        }

        if (lResponsavel != null) {
            lQuery.setParameter("RESPONSAVEL", lResponsavel);
        }

        if (StringUtils.isNotBlank(lConstante)) {
            lQuery.setParameter("CONSTANTE", lConstante);
        }

        
        lQuery.addEntity(TarifaPortuaria.class);
        return lQuery.list();
    }

    public List<TarifaPortuaria> findTarifasByItemParams(KDClasse embarcacao, KDFinalidade objetivo, KDCarga carga) {

        StringBuilder lSql = new StringBuilder(
                "SELECT DISTINCT TP.* FROM EMAP.TARIFAPORTUARIA TP INNER JOIN EMAP.ITEMTARIFAPORTUARIA IP ON TP.ID = IP.TARIFAPORTUARIAID ");
        lSql.append("WHERE ( ");
        lSql.append("(IP.EMBARCACAO = :EMBARCACAO AND IP.CARGA = :CARGA AND IP.OBJETIVOATRACACAO = :OBJETIVO) OR ");
        lSql.append("(IP.EMBARCACAO = :EMBARCACAO AND IP.CARGA = :CARGA AND IP.OBJETIVOATRACACAO IS NULL) OR ");
        lSql.append("(IP.EMBARCACAO = :EMBARCACAO AND IP.CARGA IS NULL AND IP.OBJETIVOATRACACAO = :OBJETIVO) OR");
        lSql.append("(IP.EMBARCACAO = :EMBARCACAO AND IP.CARGA IS NULL AND IP.OBJETIVOATRACACAO IS NULL) )");

        SQLQuery lQuery = aSession.createSQLQuery(lSql.toString());

        lQuery.setParameter("EMBARCACAO", (embarcacao == null) ? -1 : embarcacao.ordinal());
        lQuery.setParameter("OBJETIVO", (objetivo == null) ? -1 : objetivo.ordinal());
        lQuery.setParameter("CARGA", (carga == null) ? -1 : carga.ordinal());

        lQuery.addEntity(TarifaPortuaria.class);

        return lQuery.list();
    }

}
