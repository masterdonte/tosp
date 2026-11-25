<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaObjetoDTO"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaObjeto"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.Empresa"%>
<%@page import="tosp.plugin.comun.generic.empresa.model.EmpresaDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 		: "<c:url value='/ManutenirEmpresaEmap/incluir' />",
		"kdAlterar" 		: "<c:url value='/ManutenirEmpresaEmap/alterar' />",
		"kdExcluir" 		: "<c:url value='/ManutenirEmpresaEmap/delete' />",
		"kdFiltrar" 		: "<c:url value='/ManutenirEmpresaEmap/filtrar' />",
		"kdListarTipos"     : "<c:url value='/ManutenirEmpresaEmap/buscarTiposEmpresa' />",

		"kdIncluirEmpresaObjeto"     : "<c:url value='/ManutenirEmpresaEmap/incluirEmpresaObjeto' />",
		"kdExcluirEmpresaObjeto"     : "<c:url value='/ManutenirEmpresaEmap/deleteEmpresaObjeto' />",
		"kdAlterarEmpresaObjeto"     : "<c:url value='/ManutenirEmpresaEmap/alterarEmpresaObjeto' />",
		"kdFiltrarEmpresaObjeto"     : "<c:url value='/ManutenirEmpresaEmap/filtrarEmpresaObjeto' />",
	
	};
		
	var KDEntity = {
		"kdName" 				: "<%=EmpresaDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%=EmpresaDTO.class.getSimpleName()%>",
		"kdNameEmpresaObjeto" 	: "<%=EmpresaObjetoDTO.class.getName()%>",	
	};
	
	var KDMessage = {		
		"kdSelecionarEmpresa" : "<co:localization key='labelMensagemSelecioneEmpresa' />",	
	};	
	
	var KDView = {
		"kdName"			 : "<%= Empresa.class.getSimpleName() %>",
		"kdFilter" 			 : "<%= Empresa.class.getSimpleName() %>",
		"kdNameEmpresaObjeto": "<%= EmpresaObjeto.class.getSimpleName() %>",
		"kdFilterEmpresaObjeto": "<%= EmpresaObjeto.class.getSimpleName() %>",
	};
	
	var KDFilterParams = {
		"nome" 			: "",
		"cnpj" 			: "",
		"tipo" 			: "",
	};

	var KDFilterParamsEmpresaObjeto = {
			"empresaId" 			: "",
	};
	
	var KDColumnsDefs = [
// 		{name : "<co:localization key='labelId'   />",      field : "id"},
		{name : "<co:localization key='labelNome' />",      field : "nome"},
		{name : "<co:localization key='labelCnpj' />",      field : "cnpj"},
		{name : "<co:localization key="labelPratico" />",   field : "viewkdPratico"},
		{name : "<co:localization key="labelRebocador" />", field : "viewkdRebocador"},
		{name : "<co:localization key="labelAmarracao" />", field : "viewkdAmarracao"},
	];

	var KDColumnsDefsEmpresaObjeto = [
//    			{name : "<co:localization key='labelId'   />", field : "id"},
   			{name : "<co:localization key='labelNome' />", field : "nome"},
   			{name : "<co:localization key='labelTipo' />", field : "viewtipo"},   		
   	];	
	
	$('[data-cnpj]').mask("<co:localization key='labelCNPJMascara'/>", maskOptions);
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirEmpresaEmap' /></h4>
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
										<input style="width: 366px;" maxlength="60" ng-model="filternome" type="text" class="form-control" />
									</div>
								</td>								
							</tr>
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-3">
										<label><co:localization key='labelCnpj' />:</label>
										<input style="width: 366px;" maxlength="18" ng-model="filtercnpj" type="text" class="form-control" data-cnpj placeholder="<co:localization key='labelCNPJMascara'/>" />
									</div>
								</td>								
							</tr>	
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-3">
										<label><co:localization key='labelTipo' />:</label>
										<select ng-model="filtertipo" 
												class="form-control" 
												ng-options="enum.key as enum.value for enum in tiposEmpresa">											
										</select>									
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
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="filtrarPrincipal()">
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
					<legend><co:localization key='empresa' /></legend>					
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
	
				</fieldset>	
				<!-- GridView da Segunda Entidadeo-->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='empresaObjeto' /></legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"title="<co:localization key='buttonIncluir' />"
							data-ng-click="lPainelEmpresaObjeto.ativar('incluir', preparaEmpresaObjeto())">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 data-ng-click="lPainelEmpresaObjeto.ativar('alterar')">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 data-ng-click="lPainelEmpresaObjeto.ativar('excluir')">
							<i class="fa fa-times fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"	data-placement="bottom" title="<co:localization key='buttonCarregarFormato' />"
							 data-ng-click="lPainelEmpresaObjeto.ativar('carregar')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>
						
					</div>
				
					<div id="gridOptionsEmpresaObjeto" ui-grid="gridOptionsEmpresaObjeto" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					  <button ng-disabled="lFiltroEmpresaObjeto.page() == 0" data-ng-click="filtrarEmpresaObjeto(false)" type="button" class="btn btn-primary btn-xs"><span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/></button>
					  <label>{{lFiltroEmpresaObjeto.page() + 1}}</label>
					  <button ng-disabled="gridOptionsEmpresaObjeto.data.length < 20" data-ng-click="filtrarEmpresaObjeto(true)" type="button" class="btn btn-primary btn-xs"><co:localization key="labelProximo"/> <span aria-hidden="true">&rarr;</span></button>
					  <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptionsEmpresaObjeto.data.length}}</span></div>
					</footer>
				</fieldset>	
				
				
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarEmpresa.jsp" %>
	<%@include file="CadastrarEmpresaObjeto.jsp" %>
</div>

