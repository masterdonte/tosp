package tosp.plugin.comun.generic.autorizacaoemap.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import tosp.foundation.core.abstraction.cocontextexecution.CoContextExecution;
import tosp.foundation.core.cohesivemechanism.coutil.CoEnumUtil;
import tosp.foundation.core.kernel.coqueryobject.CoQueryObjectDynamic;
import tosp.foundation.core.kernel.corepository.CoSpecification;
import tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDTipoES;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao;
import tosp.product.alm.nucleus.segregated.autorizacao.model.Autorizacao.KDEstado;

@SuppressWarnings("unchecked")
public class AutorizacaoEmapSpecification extends CoSpecification<Autorizacao> {


	public AutorizacaoEmapSpecification(CoContextExecution prCoContextExecution, String prTransactionName) {
		super(prCoContextExecution, Autorizacao.class, prTransactionName);
	}

	@Override
    public List<Autorizacao> findByFilter(CoQueryObjectDynamic prCoQueryObjectDynamic) {

        if (!prCoQueryObjectDynamic.containsKey(aFilter)) {
            return new ArrayList<>();
        }

        StringBuilder lStrQuery = new StringBuilder();
        lStrQuery.append("select a from Autorizacao a ");
        StringBuilder lCondition = new StringBuilder("where 1=1 ");

        Long lTerminalId = prCoQueryObjectDynamic.getAsLong(aFilter, "terminalId");
        Long lGrupoMercadoriaId = prCoQueryObjectDynamic.getAsLong(aFilter, "grupoMercadoriaId");
        Long lMercadoriaId = prCoQueryObjectDynamic.getAsLong(aFilter, "mercadoriaId");
        Long lClienteId = prCoQueryObjectDynamic.getAsLong(aFilter, "clienteId");
        Long lTransporteId = prCoQueryObjectDynamic.getAsLong(aFilter, "transporteId");
        Long lTransporteMovimentoId = prCoQueryObjectDynamic.getAsLong(aFilter, "transporteMovimentoId");
        Long lContainerTransitoId = prCoQueryObjectDynamic.getAsLong(aFilter, "containerTransitoId");
        Long lUsuarioId = prCoQueryObjectDynamic.getAsLong(aFilter, "usuarioId");
        Long lAutorizacaoTipoId = prCoQueryObjectDynamic.getAsLong(aFilter, "autorizacaoTipoId");
        String lConstanteTipo = prCoQueryObjectDynamic.getAsString(aFilter, "constanteTipo");
        String lConstantesTipo = prCoQueryObjectDynamic.getAsType(aFilter, "ConstantesTipo");
        Long lId = prCoQueryObjectDynamic.getAsLong(aFilter, "id");
        Long lCondutorId = prCoQueryObjectDynamic.getAsLong(aFilter, "condutorId");
        Integer lEstado = prCoQueryObjectDynamic.getAsInteger(aFilter, "estado");
        String lMercadorias = prCoQueryObjectDynamic.getAsString(aFilter, "mercadorias");
        String lCondutores = prCoQueryObjectDynamic.getAsString(aFilter, "condutores");
        String lTransportes = prCoQueryObjectDynamic.getAsString(aFilter, "transportes");
        Integer lTipoES = prCoQueryObjectDynamic.getAsInteger(aFilter, "tipoES");
        Long lFiscalId = prCoQueryObjectDynamic.getAsLong(aFilter, "fiscalId");
        Date lValidade = prCoQueryObjectDynamic.getAsDateTime(aFilter, "validade", getCoSessionLocale());
        Date lAutorizado = prCoQueryObjectDynamic.getAsDateTime(aFilter, "autorizado", getCoSessionLocale());
        String lObjetivoTipo = prCoQueryObjectDynamic.getAsString(aFilter, "objetivoTipo");
        String lDocumento = prCoQueryObjectDynamic.getAsString(aFilter, "documento");
        String lValidar = prCoQueryObjectDynamic.getAsString(aFilter, "validar");
        Boolean lisTransito = prCoQueryObjectDynamic.getAsType(aFilter, "isTransito");
        Date lValidadeInicio = prCoQueryObjectDynamic.getAsDate(aFilter, "validadeInicio", getCoSessionLocale());
        Date lValidadeFim = prCoQueryObjectDynamic.getAsDateTime(aFilter, "validadeFim", getCoSessionLocale());
        Long lclienteLogadoId  = prCoQueryObjectDynamic.getAsLong(aFilter, "clienteLogadoId");
    
        if (lId != null)
            lCondition.append("AND a.id = :id ");

        if (lTerminalId != null)
            lCondition.append("AND a.terminalId = :terminalId ");

        if (lGrupoMercadoriaId != null)
            lCondition.append("AND a.grupoMercadoriaId = :grupoMercadoriaId ");

        if (lMercadoriaId != null)
            lCondition.append("AND a.mercadoriaId = :mercadoriaId ");

        if (lClienteId != null)
            lCondition.append("AND a.clienteIdFin = :clienteId ");

        if (lTransporteId != null)
            lCondition.append("AND a.transporteId = :transporteId ");

        if (lTransporteMovimentoId != null) {
            lStrQuery.append(", TransporteMovimento tm ");
            lCondition.append("AND a.transporteId = tm.transporteId ");
            lCondition.append("AND tm.id = :transporteMovimentoId ");
        }
        if (lContainerTransitoId != null)
            lCondition.append("AND a.containerTransitoId = :containerTransitoId ");

        if (lUsuarioId != null)
            lCondition.append("AND a.usuarioIdAut = :usuarioId ");

        if (lAutorizacaoTipoId != null)
            lCondition.append("AND a.autorizacaoTipoId = :autorizacaoTipoId ");

        if (lConstanteTipo != null || lObjetivoTipo != null || lConstantesTipo != null) {
            lStrQuery.append(", AutorizacaoTipo at ");
            lCondition.append(" AND a.autorizacaoTipoId = at.id ");
            if (lConstanteTipo != null)
                lCondition.append(" AND at.constante = :constanteTipo ");
            if (lObjetivoTipo != null)
                lCondition.append(" AND at.objetivo = :objetivoTipo ");
            if (lConstantesTipo != null) {
            	lCondition.append(" AND at.constante in (:constantesTipo) ");
            }
        }
        
        if (lCondutorId != null) {
            lCondition.append(" AND a.condutorId = :condutorId ");
        }

        if (CoEnumUtil.isEnumValueValid(lEstado, KDEstado.class)) {
            lCondition.append("AND a.estado = :estado ");
            
            if(lValidar!=null && lEstado.equals(Autorizacao.KDEstado.kdAutorizado.ordinal()))
            	lCondition.append("AND a.encerrado is null AND ((a.validade is null) or (a.validade is not null and a.validade>=sysdate)) ");
        }

        if (lMercadorias != null && !lMercadorias.isEmpty()) 
            lCondition.append("AND a.mercadoriaId in ( :mercadorias ) ");
        

        if (lCondutores != null && !lCondutores.isEmpty()) 
            lCondition.append("AND a.condutorId in ( :condutores ) ");
        

        if (lTransportes != null && !lTransportes.isEmpty()) 
            lCondition.append("AND a.transporteId in ( :transportes ) ");
        

        if (lTipoES != null) 
            lCondition.append("AND a.tipoES = :tipoES ");
        

        if (lFiscalId != null) 
            lCondition.append("AND a.fiscalId = :fiscalId ");
        
        
        if (lValidade != null) 
            lCondition.append("AND a.validade = :validade ");
        

        if (lValidadeInicio != null) 
            lCondition.append("AND a.validade >= :validadeInicio ");
        
        
        if (lValidadeFim != null) 
            lCondition.append("AND a.validade <= :validadeFim ");
        
        
        if (lAutorizado != null) 
            lCondition.append("AND a.autorizado = :autorizado ");
        
        
        if (lDocumento != null) 
            lCondition.append("AND a.documento = :documento ");
        
        
        if (lisTransito != null) 
            lCondition.append("AND a.containerTransitoId is not null ");
        
        
        if (lclienteLogadoId != null) 
            lCondition.append("AND a.clienteIdFin = :clienteLogadoId ");
        
        
        lCondition.append("order by a.validade desc ");
        
        Query lQuery = createQuery(prCoQueryObjectDynamic, aFilter, lStrQuery.append(lCondition).toString());

        if (lId != null)
            lQuery.setLong("id", lId);

        if (lTerminalId != null)
            lQuery.setLong("terminalId", lTerminalId);

        if (lGrupoMercadoriaId != null)
            lQuery.setLong("grupoMercadoriaId", lGrupoMercadoriaId);

        if (lMercadoriaId != null)
            lQuery.setLong("mercadoriaId", lMercadoriaId);

        if (lClienteId != null)
            lQuery.setLong("clienteId", lClienteId);

        if (lTransporteId != null)
            lQuery.setLong("transporteId", lTransporteId);

        if (lContainerTransitoId != null)
            lQuery.setLong("containerTransitoId", lContainerTransitoId);

        if (lUsuarioId != null)
            lQuery.setLong("usuarioId", lUsuarioId);

        if (lAutorizacaoTipoId != null)
            lQuery.setLong("autorizacaoTipoId", lAutorizacaoTipoId);

        if (lConstanteTipo != null)
            lQuery.setString("constanteTipo", lConstanteTipo);

        if (lObjetivoTipo != null) 
            lQuery.setString("objetivoTipo", lObjetivoTipo);
        
        if (lConstantesTipo != null)
        	lQuery.setString("constantesTipo", lConstantesTipo);

        if (lTransporteMovimentoId != null)
            lQuery.setLong("transporteMovimentoId", lTransporteMovimentoId);

        if (lCondutorId != null)
            lQuery.setLong("condutorId", lCondutorId);

        if (CoEnumUtil.isEnumValueValid(lEstado, KDEstado.class))
            lQuery.setInteger("estado", lEstado);

        if (lMercadorias != null && !lMercadorias.isEmpty())
            lQuery.setString("mercadorias", lMercadorias);

        if (lCondutores != null && !lCondutores.isEmpty())
            lQuery.setString("condutores", lCondutores);

        if (lTransportes != null && !lTransportes.isEmpty())
            lQuery.setString("transportes", lTransportes);

        if (CoEnumUtil.isEnumValueValid(lTipoES, KDTipoES.class)) {
            KDTipoES lKDTipoES = KDTipoES.values()[lTipoES];
            lQuery.setParameter("tipoES", lKDTipoES);
        }

        if (lFiscalId != null) 
            lQuery.setParameter("fiscalId", lFiscalId);
        

        if (lValidade != null) 
            lQuery.setDate("validade", lValidade);
        
        
        if (lValidadeInicio != null) 
            lQuery.setDate("validadeInicio", lValidadeInicio);
        
        
        if (lValidadeFim != null) 
            lQuery.setDate("validadeFim", lValidadeFim);
        
        
        if (lAutorizado != null) 
            lQuery.setDate("autorizado", lAutorizado);
        

        if (lDocumento != null) 
        	lQuery.setString("documento", lDocumento);
        
        
        if (lclienteLogadoId != null) 
        	lQuery.setLong("clienteLogadoId", lclienteLogadoId);
        
          
        List<Autorizacao> lLista = lQuery.list();

        aSession.clear();
        return lLista;
    }
    
	public List<Autorizacao> findAutorizacaoByCliente(Long prCliente) {

        StringBuilder lCmdSQL = new StringBuilder();

        lCmdSQL.append("SELECT A.* FROM NUCLEUS.AUTORIZACAO A ");
        lCmdSQL.append("WHERE A.CLIENTEIDFIN = :clienteId ");
        lCmdSQL.append("AND A.ESTADO = 1 ");
        lCmdSQL.append("AND A.VALIDADE >= SYSDATE ");

        SQLQuery lQuery = aSession.createSQLQuery(lCmdSQL.toString()).addEntity(Autorizacao.class);

        if (prCliente != null) {
            lQuery.setParameter("clienteId", prCliente);
        }
        List<Autorizacao> lLista = lQuery.list();

        aSession.clear();
        return lLista;
    }
	
}
