<%@page import="tosp.common.asm.kernel.job.model.JobConfig"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.plugin.programacaonavio.generic.getin.model.Getin"%>
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClub"%>
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClubDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">
	
	var KDLink = {
		"kdAtualizaQtdGranel" 		: "<c:url value='/ManutenirGetin/atualizarQtdGranel' />",
		"kdEntradaDuplicada" 		: "<c:url value='/ManutenirGetin/entradaDuplicadaPan' />",
		"kdAtualizarEixo" 			: "<c:url value='/ManutenirGetin/atualizarEixo' />",
		"kdPerfisUsuarioLogado"     : "<c:url value='/ConfiguracaoEmap/perfisUsuarioLogado' />",
	};
		
	var KDEntity = {
		"kdName" 				: "<%=Getin.class.getName()%>",
		"kdNameUsuarioEmap"	 	: "<%=UsuarioEmapDTO.class.getSimpleName()%>",
	};
	
	
	var KDView = {
		"kdName"				: "<%= Getin.class.getSimpleName() %>",
		"kdNameJobConfig"		: "<%= JobConfig.class.getSimpleName() %>",
	};
	
	var KDMessage = {
		"kdPreenchaCampoIdGranel"                    : "<co:localization key='msgPreenchaCampoIdGranel' />",	
		"kdQtdNaoDefinido"                    		 : "<co:localization key='erroQtdeIndefinido' />",	
};	
	
	var KDFilterParams = {
		"nome" 			: "",
	};
	
	var KDFilterRetencaoParams = {
		"granelId" 			: "",
		"qtd" 			: "",
	};
	
	var KDFilterEntradaDuplicadaParams = {
		"nomeTransporte" 			: "",
	};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId' />", field : "id"},
		{name : "<co:localization key='labelNome' />", field : "nome"},
	];	
	
	var PreCondicaoJanela = true;
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='menuTools' /></h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">

					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<div>
				<!------------------------------------------------------------------------------------------------------------------------------------------>

				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					
					<!-- INICIO TABS -->
					<div role="tabpanel" >
						<!-- Nav tabs -->
						<ul class="nav nav-tabs">
							<li data-ng-class="{active : tab == 'inspetoria'}" ng-show="perfil == 'admin'"><a data-ng-click="tab = 'inspetoria'">Inspetoria</a></li>
							<li data-ng-class="{active : tab == 'copla'}"      ng-show="perfil == 'admin' || perfil == 'copla'">    <a data-ng-click="tab = 'copla'">     Copla</a></li>				
							<li data-ng-class="{active : tab == 'billing'}"    ng-show="perfil == 'admin'"><a data-ng-click="tab = 'billing'"><co:localization key='labelNotaCobranca' /></a></li>													
							<li data-ng-class="{active : tab == 'helpers'}"    ng-show="perfil == 'admin'"><a data-ng-click="tab = 'helpers'">Helpers</a></li>
						</ul>
						<!-- Tab panes -->
						<div class="tab-content apl-content-tbs clearfix text-left" ng-switch="tab">
							<%@include file="TabInspetoria.jsp" %>
							<%@include file="TabCopla.jsp" %>
							<%@include file="TabNotaCobranca.jsp" %>						
							<%@include file="TabHelpers.jsp" %>
						</div>
					</div>
					<!-- FIM TABS -->
						
				</fieldset>	
			</div>
		</div>				
	</div>
</div>


