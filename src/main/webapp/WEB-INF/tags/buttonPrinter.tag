<%@ attribute name="identificacaoRecurso" required="false" %>
<%@ attribute name="show" required="false" %>
<%@ attribute name="classe" required="false" %>
<%@ attribute name="titulo" required="false" %>
<%@ taglib uri="http://tosp/core" prefix="co" %>

<co:printer identificacaoRecurso="${identificacaoRecurso}" controller="/ExtracaoDado/report" classe="${classe}" titulo="${titulo}" show="${show}"/>
