<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.plugin.comun.generic.linha.model.Linha"%>
<%@page import="tosp.plugin.comun.generic.linha.model.LinhaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 		  : "<c:url value='/ManutenirLinha/incluir' />",
		"kdAlterar" 		  : "<c:url value='/ManutenirLinha/alterar' />",
		"kdExcluir" 		  : "<c:url value='/ManutenirLinha/delete' />",
		"kdFiltrar" 		  : "<c:url value='/ManutenirLinha/filtrar' />",
		"kdBuscarFluxoGrupo"  : "<c:url value='/ManutenirFluxoGrupo/filtrar'/>",
	};
		
	var KDEntity = {
		"kdName" 				: "<%=LinhaDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%=LinhaDTO.class.getSimpleName()%>",
		"kdNameFluxoGrupo"		: "<%=FluxoGrupoDTO.class.getName()%>",
	};
	
	var KDView = {
		"kdName"			   : "<%= Linha.class.getSimpleName() %>",
		"kdFilter" 			   : "<%= Linha.class.getSimpleName() %>",
		"kdFilterFluxoGrupo"   : "<%= FluxoGrupo.class.getSimpleName() %>", 
	};
	
	var KDFilterParams = {
		"nome" 			: "",
		"sigla"		: "",
		"fluxoGrupoId"  : "",
		"fluxoId"  		: ""
	};
	
	var KDFilterParamsFluxoGrupo = {
			"nome"  : "",
			"modal" : "<%= KDModal.kdPortuario.ordinal()%>"
	};

	var KDColumnsDefs = [
 		{name : "<co:localization key='labelId'         />", field : "id"},
		{name : "<co:localization key='labelNome'       />", field : "nome"},
		{name : "<co:localization key='labelSigla'      />", field : "sigla"},
		{name : "Polegada"								   , field : "polegada"},
		{name : "<co:localization key='labelFluxoGrupo' />", field : "viewfluxoGrupoId"},
	];
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>Linha</h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<div>
				<fieldset class="apl-fldset-flt" style="z-index: 1;">
					<legend><co:localization key='titleFiltro' /></legend>
					<div class="apl-tbl-ap">
						<div class="row">
							<div class="col-xs-10">
								<label><co:localization key='labelFluxoGrupo' />:</label>										
								<angucomplete id="edxFilterFluxoGrupo"
									placeholder="<co:localization key='labelBuscarFluxoGrupo'/>"              
									selectedattribute="filterfluxoGrupoId"
									autocomplete="autocompleteFluxoGrupo"
									clearfn="setClearFluxoGrupoFunc(theClearFunc)"
									setfn="setTextFluxoGrupoFunc(theSetFunc)" />																					
							</div>	
						</div>
						
						<div class="row">
							<div class="col-xs-5">
								<label><co:localization key='labelNome' />:</label> 
								<input ng-model="filternome" type="text" class="form-control"/>
							</div>
							<div class="col-xs-5">
								<label><co:localization key='labelSigla' />:</label> 
								<input ng-model="filtersigla" type="text" class="form-control"/>
							</div>
						</div>							
					</div>
					
					<table class="apl-btflt-ap">
						<tr>								
							<td>
								<button type="button" id="ncm_limpar" class="btn btn-warning pull-right"
									data-placement="bottom" title="<co:localization key='buttonLimpar' />"
									 data-toggle="tooltip" ng-click="lFiltro.limparFiltro();">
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
			</div>
			
			<div>
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='menuLinhaEmap' /></legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip" ng-click="lPainel.ativar('incluir', entidade);"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-click="lPainel.ativar('alterar');"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-click="lPainel.ativar('excluir');"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />" >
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
			</div>
			
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarLinha.jsp" %>
</div>

