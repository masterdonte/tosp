
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClub"%>
<%@page import="tosp.plugin.comun.generic.piclub.model.PIClubDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 		: "<c:url value='/ManutenirPiClub/incluir' />",
		"kdAlterar" 		: "<c:url value='/ManutenirPiClub/alterar' />",
		"kdExcluir" 		: "<c:url value='/ManutenirPiClub/delete' />",
		"kdFiltrar" 		: "<c:url value='/ManutenirPiClub/filtrar' />",		
	};
		
	var KDEntity = {
		"kdName" 				: "<%=PIClubDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%=PIClubDTO.class.getSimpleName()%>",
	};
	
	var KDMessage = {
		"kdGrupoNCMSelecioneNCM" : "<co:localization key='labelMensagemSelecioneEntidade' />"
	};	
	
	var KDView = {
		"kdName"			: "<%= PIClub.class.getSimpleName() %>",
		"kdFilter" 			: "<%= PIClub.class.getSimpleName() %>"
	};
	
	var KDFilterParams = {
		"nome" 			: "",
	};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId' />", field : "id"},
		{name : "<co:localization key='labelNome' />", field : "nome"},
	];	
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirPiclub' /></h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">

					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<!------------------------------------------------------------------------------------------------------------------------------------------------->
			<form role="form">
				<div>				
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>
						<table class="apl-tbl-ap">							
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-3">
										<label><co:localization key='labelNome' />:</label>
										<input style="width: 366px;" maxlength="140" ng-model="filternome" type="text" class="form-control" />
									</div>
								</td>								
							</tr>							
						</table>
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" id="ncm_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										ng-click="limparTodasAsGrids();">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="lFiltro.filtrar()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_ajuda"
										class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
				<!------------------------------------------------------------------------------------------------------------------------------------------>
				<!-- GridView da Consulta de Sessao-->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='manutenirPiclub' /></legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', entidade);"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar');">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 ng-click="lPainel.ativar('excluir');">
							<i class="fa fa-times fa-lg"></i>
						</button>
					</div>
				
				<div id="grid1" data-ui-grid="gridOptions" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro.page() == 0" data-ng-click="lFiltro.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions.data.length < 20" data-ng-click="lFiltro.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions.data.length}}</span>
					    </div>
					</footer>
		    	</div>
				</fieldset>	
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarPiclub.jsp" %>
</div>
