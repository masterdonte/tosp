<%@page import="tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivoDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.bloqueio.model.BloqueioMotivo"%>
<%@page import="tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoriaDTO"%>
<%@page import="tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoria"%>
<%@page import="tosp.plugin.comun.generic.checklistvistoria.model.ItemChecklistVistoria"%>
<%@page import="tosp.plugin.comun.generic.checklistvistoria.model.ChecklistVistoriaDTO"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 				     : "<c:url value='/ManutenirChecklistVistoria/incluir' />",
		"kdAlterar" 				     : "<c:url value='/ManutenirChecklistVistoria/alterar' />",
		"kdExcluir" 				     : "<c:url value='/ManutenirChecklistVistoria/deletar' />",
		"kdFiltrar" 				     : "<c:url value='/ManutenirChecklistVistoria/filtrar' />",
		
		"kdIncluirItemChecklistVistoria" : "<c:url value='/ManutenirChecklistVistoria/incluirItemChecklist' />",
		"kdAlterarItemChecklistVistoria" : "<c:url value='/ManutenirChecklistVistoria/alterarItemChecklist' />",
		"kdExcluirItemChecklistVistoria" : "<c:url value='/ManutenirChecklistVistoria/deletarItemChecklist' />",
		"kdFiltrarItemChecklistVistoria" : "<c:url value='/ManutenirChecklistVistoria/filtrarItemChecklist' />",
		
		"kdListarBloqueioMotivo" 	: "<c:url value='/ManutenirBloqueioMotivo/filtrar'  />",
		"kdTipoVeiculo"             : "<c:url value='/ManutenirChecklistVistoria/buscarTipoVeiculo' />",
		
	};

	var KDEntity = {
		"kdName" 						: "<%=ChecklistVistoriaDTO.class.getName()%>",		
		"kdSimpleName" 					: "<%=ChecklistVistoriaDTO.class.getSimpleName()%>",
		"kdNameItemChecklistVistoria" 	: "<%=ItemChecklistVistoriaDTO.class.getName()%>",			
		"kdSimpleNameBloqueioMotivo"    : "<%=BloqueioMotivoDTO.class.getSimpleName()%>",
	};
	
	var KDMessage = {
		
	};	
	
	var KDView = {
		"kdName"						  : "<%= ChecklistVistoria.class.getSimpleName() %>",
		"kdFilter" 						  : "<%= ChecklistVistoria.class.getSimpleName() %>",
		"kdNameItemChecklistVistoria" 	  : "<%= ItemChecklistVistoria.class.getSimpleName() %>",
		"kdFilterItemChecklistVistoria"   : "<%= ItemChecklistVistoria.class.getSimpleName() %>",
		"kdFilterBloqueioMotivo"          : "<%= BloqueioMotivo.class.getSimpleName()  %>",
	};	
	
	var KDFilterParams = {
		"nome"              : "",		
		"bloqueioMotivoId" 	: ""		
	};
	
	var KDFilterParamsBloqueioMotivo = {"nome" : ""};

	var KDFilterParamsItemChecklistVistoria = {"checklistVistoriaId" : ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId' />",             field : "id"},
		{name : "<co:localization key='labelNome' />",           field : "nome"},
		{name : "<co:localization key='titleBloqueioMotivo' />", field : "viewbloqueioMotivoId"},
		{name : "TipoVeiculo",    								 field : "viewtipoVeiculo"}
	];	

	var KDColumnsDefsItemChecklistVistoria = [
		{name : "<co:localization key='labelId' />"		  , field : "id", width: 150},
		{name : "<co:localization key='labelDescricao' />", field : "descricao"},
		{name : "<co:localization key='labelOrdem' />",     field : "ordem", width: 150},
		{name : "<co:localization key='labelEstado' />",    field : "viewestado", width: 150}                             	
	];
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>Manutenir Checklist Vistoria</h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito"> <i class="fa fa-star fa-lg"></i>
				</button>
			</header>
			
		
			<fieldset class="apl-fldset-flt" style="z-index: 1;">
				<legend><co:localization key='titleFiltro' /></legend>
				<div class="apl-tbl-ap">													
					<div class="row">
						<div class="col-xs-5">
							<label><co:localization key='labelNome' />:</label> 
							<input ng-model="filternome" type="text" class="form-control"/>
						</div>
						<div class="col-xs-5">
							<label><co:localization key='labelMotivo' />:</label>
							<angucomplete id="edxMotivoFilter"
			              		placeholder="<co:localization key='labelBuscarMotivo'/>"
			              		selectedattribute="filterbloqueioMotivoId"
			              		autocomplete="autocompleteBloqueioMotivo"
			              		clearfn="setClearBloqueioMotivoFilter(theClearFunc)"
			              		setfn="setTextBloqueioMotivoFilter(theSetFunc)"/>
						</div>
					</div>				
				</div>
				
				<table class="apl-btflt-ap">
					<tr>								
						<td>
							<button type="button" id="ncm_limpar" class="btn btn-warning pull-right"
								data-placement="bottom" title="<co:localization key='buttonLimpar' />"
								 data-toggle="tooltip" ng-click="limparTodasAsGrids();">
								<i class="fa fa-eraser"></i>
							</button>
						</td>
						<td>
							<button type="button" id="ncm_pesquisar" class="btn btn-success pull-right" 
								data-placement="bottom" title="<co:localization key='buttonPesquisar' />" 
								data-toggle="tooltip" ng-click="lFiltro.filtrar();">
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
								
			<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelChecklist' /></legend>					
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
					
				<!-- Segunda Grid -->
			<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
				<legend>
					<co:localization key='itemTarifaPortuaria' />
				</legend>
				<div class="apl-panel-btns pull-right">
					<button type="button" class="btn" data-toggle="tooltip"
						title="<co:localization key='buttonIncluir' />"
						data-ng-click="lPainelItemChecklistVistoria.ativar('incluir', preparaItemTarifaPortuaria())">
						<i class="fa fa-plus-circle fa-lg"></i>
					</button>
					
						<button type="button" class="btn" data-toggle="tooltip"
						title="<co:localization key='buttonAlterar' />"
						data-ng-click="lPainelItemChecklistVistoria.ativar('alterar')">
						<i class="fa fa-pencil-square-o fa-lg"></i>
					</button>
					
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom"
						title="<co:localization key='buttonExcluir' />"
						data-ng-click="lPainelItemChecklistVistoria.ativar('excluir')">
						<i class="fa fa-times fa-lg"></i>
					</button>
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom"
						title="<co:localization key='buttonCarregarFormato' />"
						data-ng-click="lPainelItemChecklistVistoria.ativar('carregar')">
						<i class="fa fa-spinner fa-lg"></i>
					</button>
				</div>

				<div id="gridOptionsItemChecklistVistoria" ui-grid="gridOptionsItemChecklistVistoria" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
				<footer class="apl-f-gdr pull-left">
					<button ng-disabled="lFiltroItemChecklistVistoria.page() == 0" data-ng-click="filtrarItemChecklistVistoria(false)" type="button" class="btn btn-primary btn-xs">
						<span aria-hidden="true">&larr;</span>
						<co:localization key="labelAnterior" />
					</button>
					<label>{{lFiltroItemChecklistVistoria.page() + 1}}</label>
					<button ng-disabled="gridOptionsItemChecklistVistoria.data.length < 20" data-ng-click="filtrarItemChecklistVistoria(true)" type="button" class="btn btn-primary btn-xs">
						<co:localization key="labelProximo" />
						<span aria-hidden="true">&rarr;</span>
					</button>
					<div class="apl-tf-grd pull-right"> <co:localization key="labelNroRegistros" /> : <span>{{gridOptionsItemChecklistVistoria.data.length}}</span> </div>
				</footer>
			</fieldset>

		</div>
	</div>				
</div>


<div>
	<%@include file="CadastrarChecklistVistoria.jsp" %>
	<%@include file="CadastrarItemChecklistVistoria.jsp" %>	
</div>

