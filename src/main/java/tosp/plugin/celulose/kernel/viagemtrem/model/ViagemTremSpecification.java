package tosp.plugin.celulose.kernel.viagemtrem.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.transportes.trem.model.Trem;
import tosp.product.alm.nucleus.generic.transportes.trem.model.TremMovimento;

@SuppressWarnings("unchecked")
public class ViagemTremSpecification extends CoSpecification<TremMovimento> {

    public ViagemTremSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
        super(prCoContextExecution, TremMovimento.class, prTransactionName);
    }
   
    @Override
    public List<TremMovimento> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        if (!prCoQueryObjectDynamic.containsKey(aFilter)) {
            return new ArrayList<>();
        }

        StringBuilder lStrQuery = new StringBuilder("SELECT tr.*, tm.tremMovimentoIdLoc FROM NUCLEUS.TREMMOVIMENTO tm ");
        //StringBuilder lStrQuery = new StringBuilder("SELECT tr.*, tm.CREATED, tm.COUSERIDCRE, tm.UPDATED, tm.COUSERIDUPD, tm.tremMovimentoIdLoc FROM NUCLEUS.TREMMOVIMENTO tm ");
        lStrQuery.append("INNER JOIN NUCLEUS.TRANSPORTEMOVIMENTO tr ON tr.id = tm.id ");

        StringBuilder lCondition = new StringBuilder(" WHERE 1=1 ");
        Locale lLocale = getCoSessionLocale();

        Date lEtaDataInicial = prCoQueryObjectDynamic.getAsDateTime(aFilter, "etaDataInicial", lLocale);
        Date lEtaDataFinal = prCoQueryObjectDynamic.getAsDateTime(aFilter, "etaDataFinal", lLocale);
        Long lViagemId = prCoQueryObjectDynamic.getAsLong(aFilter, "id");
        Integer lEstado = prCoQueryObjectDynamic.getAsInteger(aFilter, "estado");
        Long lTremId = prCoQueryObjectDynamic.getAsLong(aFilter, "tremId");
        Long lCarrierId = prCoQueryObjectDynamic.getAsLong(aFilter, "carrierId");
        Long lLinhaServicoId = prCoQueryObjectDynamic.getAsLong(aFilter, "linhaServicoId");
        Long lLocomotivaId = prCoQueryObjectDynamic.getAsLong(aFilter, "locomotivaId");
        Long lTremMovimentoId = prCoQueryObjectDynamic.getAsLong(aFilter, "tremMovimentoId");
        Boolean lIsLocomotiva = prCoQueryObjectDynamic.getAsType(aFilter, "isLocomotiva");

        if (lViagemId != null) {
            lCondition.append(" and tr.id = :id ");
        }

        if (lEtaDataInicial != null) {
            lCondition.append(" and tr.previsaochegada >= :etaDataInicial ");
        }

        if (lEtaDataFinal != null) {
            lCondition.append(" and tr.previsaochegada < :etaDataFinal ");
        }

        if (lTremId != null) {
            lCondition.append(" and tr.transporteid = :tremId ");
        }

        if (lCarrierId != null) {
            lCondition.append(" and tr.carrierId = :carrierId ");
        }

        if (lEstado != null) {
            lCondition.append(" and tr.estado = :estado ");
        }

        if (lLinhaServicoId != null) {
            lCondition.append(" and tr.linhaservicoid = :linhaServicoId ");
        }

        if (lTremMovimentoId != null) {
            lCondition.append(" and tm.tremMovimentoIdLoc = :tremMovimentoIdLoc ");
        }

        if (lLocomotivaId != null || (lIsLocomotiva != null && lIsLocomotiva)) {
            lStrQuery.append(" INNER JOIN NUCLEUS.TREM t ON t.id = tr.transporteId and t.tipo = :tipo ");
        }

        if (lLocomotivaId != null) {
            lCondition.append(" and tr.transporteid = :locomotivaId ");
        }
        
        lCondition.append(" order by tm.id desc");

        SQLQuery lQuery = createSQLQuery(prCoQueryObjectDynamic, aFilter, lStrQuery + lCondition.toString());
        /*
        SQLQuery lQuery = aSession.createSQLQuery(lStrQuery + lCondition.toString());
        
        if (prCoQueryObjectDynamic.exists(aFilter, "page")) {
            Integer lPage = prCoQueryObjectDynamic.getAsInteger(aFilter, "page");
            if (lPage != null) {
                lQuery.setFirstResult(lPage * CoConstant.PAGE_SIZE);
                lQuery.setMaxResults(CoConstant.PAGE_SIZE);
            }
        }*/
        
        lQuery.addEntity(TremMovimento.class);

        if (lViagemId != null) {
            lQuery.setLong("id", lViagemId);
        }

        if (lEtaDataInicial != null) {
            lQuery.setDate("etaDataInicial", lEtaDataInicial);
        }

        if (lEtaDataFinal != null) {
            lEtaDataFinal.setTime(lEtaDataFinal.getTime() + 60000);
            lQuery.setDate("etaDataFinal", lEtaDataFinal);
        }

        if (lTremId != null) {
            lQuery.setLong("tremId", lTremId);
        }

        if (lCarrierId != null) {
            lQuery.setLong("carrierId", lCarrierId);
        }

        if (lEstado != null) {
            lQuery.setParameter("estado", lEstado);
        }

        if (lLinhaServicoId != null) {
            lQuery.setLong("linhaServicoId", lLinhaServicoId);
        }

        if (lTremMovimentoId != null) {
            lQuery.setLong("tremMovimentoIdLoc", lTremMovimentoId);
        }

        if (lLocomotivaId != null || (lIsLocomotiva != null && lIsLocomotiva)) {
            lQuery.setParameter("tipo", Trem.KDTipo.kdLocomotiva.ordinal());
        }

        if (lLocomotivaId != null) {
            lQuery.setLong("locomotivaId", lLocomotivaId);
        }

        List<TremMovimento> lList = (List<TremMovimento>) lQuery.list();

        return lList;
    }
}
