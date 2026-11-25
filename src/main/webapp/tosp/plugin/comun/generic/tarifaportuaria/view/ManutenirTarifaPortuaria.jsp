<%@page import="tosp.plugin.comun.generic.tarifaportuaria.model.ItemTarifaPortuaria"%>
<%@page import="tosp.plugin.comun.generic.tarifaportuaria.model.ItemTarifaPortuariaDTO"%>
<%@page import="tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuaria"%>
<%@page import="tosp.plugin.comun.generic.tarifaportuaria.model.TarifaPortuariaDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDLink = {
		"kdIncluir" 				: "<c:url value='/ManutenirTarifaPortuaria/incluir' />",
		"kdAlterar" 				: "<c:url value='/ManutenirTarifaPortuaria/alterar' />",
		"kdExcluir" 				: "<c:url value='/ManutenirTarifaPortuaria/deletar' />",
		"kdFiltrar" 				: "<c:url value='/ManutenirTarifaPortuaria/filtrar' />",
		"kdListarCargas"			: "<c:url value='/ConfiguracaoEmap/buscarCarga'/>",
		"kdListarResponsaveis"		: "<c:url value='/ManutenirTarifaPortuaria/buscarReponsaveis'/>",
	    "kdListarEmbarcacao"		: "<c:url value='/ConfiguracaoEmap/buscarEmbarcacao'/>",
	    "kdListarObjetivoAtracacao"	: "<c:url value='/ConfiguracaoEmap/buscarObjetivoAtracacao'/>",
	    "kdIncluirItemTarifaPortuaria" : "<c:url value='/ManutenirTarifaPortuaria/incluirItemTarifaPortuaria' />",
	    "kdExcluirItemTarifaPortuaria" : "<c:url value='/ManutenirTarifaPortuaria/deletarItemTarifaPortuaria' />",
		"kdAlterarItemTarifaPortuaria" : "<c:url value='/ManutenirTarifaPortuaria/alterarItemTarifaPortuaria' />",
		"kdFiltrarItemTarifaPortuaria" : "<c:url value='/ManutenirTarifaPortuaria/filtrarItemTarifaPortuaria' />",
	    "kdListarParametrosTarifa"	   : "<c:url value='/ManutenirTarifaPortuaria/buscarParametrosTarifa' />"
	};

	var KDEntity = {
		"kdName" 									: "<%=TarifaPortuariaDTO.class.getName()%>",		
		"kdSimpleName" 								: "<%=TarifaPortuariaDTO.class.getSimpleName()%>",
		"kdNameItemTarifaPortuaria" 				: "<%=ItemTarifaPortuariaDTO.class.getName()%>",				
		
	};
	
	var KDMessage = {
		"kdSelecionarTarifaPortuaria"    	:  "<co:localization key='labelMensagemSelecioneTarifaPortuaria' />",
	};	
	
	var KDView = {
		"kdName"							: "<%= TarifaPortuaria.class.getSimpleName() %>",
		"kdFilter" 							: "<%= TarifaPortuaria.class.getSimpleName() %>",
		"kdNameItemTarifaPortuaria" 		: "<%= ItemTarifaPortuaria.class.getSimpleName() %>",
		"kdFilterItemTarifaPortuaria" 		: "<%= ItemTarifaPortuaria.class.getSimpleName() %>"
	};	
	
	var KDFilterParams = {
		"codigo"            : "",
		"embarcacao" 	    : "",
		"carga" 		    : "",
		"objetivoAtracacao" : "",		
	};

	var KDFilterParamsItemTarifaPortuaria = {"tarifaPortuariaId"    : ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelCodigo' />", field : "codigo"},
		{name : "<co:localization key='labelDescricao' />", field : "descricao"},
		{name : "<co:localization key='labelResponsavel' />", field : "viewresponsaveis"},
		{name : "<co:localization key='labelResponsavelDefault' />", field : "viewresponsaveldefault"}
	];	

	var KDColumnsDefsItemTarifaPortuaria = [
		{name : "<co:localization key='labelEmbarcacao' />"		  , field : "viewembarcacao"},
		{name : "<co:localization key='labelObjetivoAtracacao' />", field : "viewobjetivoAtracacao"},
		{name : "<co:localization key='labelCarga' />"	  		  , field : "viewcarga"}                             	
	];
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirTarifaPortuaria' /></h4>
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
									<div class="col-xs-6">
										<label><co:localization key='labelCodigo' />:</label>
										<input style="maxlength="20" ng-model="filtercodigo" type="text" class="form-control" />
									</div>
								</td>								
							</tr>	
							
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-6">
										<label><co:localization key='labelEmbarcacao' />:</label> 
										<select ng-model="filterembarcacao" 
										        class="form-control"
											    ng-options="enum.key as enum.value for enum in embarcacoes">
										</select>
									</div>
								</td>								
							</tr>
							
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-6">
										<label><co:localization key='labelObjetivoAtracacao' />:</label>
										<select	ng-model="filterobjetivoAtracacao" 
												class="form-control"
												ng-options="enum.key as enum.value for enum in objetivosatracacao">
												<option label="SELECIONE" value="NULL">SELECIONE...</option>
										</select>
									</div>
								</td>								
							</tr>				
								
							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-6">
										<label><co:localization key='labelClasseCarga' />:</label>
										<select	ng-model="filtercarga" 
												class="form-control"
												ng-options="enum.key as enum.value for enum in cargas">
										</select>
									</div>
								</td>								
							</tr>	

							<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-6">
										<label><co:localization key='labelTipo' />:</label>
										<select	ng-model="filterresponsavel" 
												class="form-control"
												ng-options="enum.key as enum.value for enum in responsaveis">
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
					<legend><co:localization key='tarifaPortuaria' /></legend>					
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
				
				
				<!-- Segunda Grid -->
			<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
				<legend>
					<co:localization key='itemTarifaPortuaria' />
				</legend>
				<div class="apl-panel-btns pull-right">
					<button type="button" class="btn" data-toggle="tooltip"
						title="<co:localization key='buttonIncluir' />"
						data-ng-click="lPainelItemTarifaPortuaria.ativar('incluir', preparaItemTarifaPortuaria())">
						<i class="fa fa-plus-circle fa-lg"></i>
					</button>
					
						<button type="button" class="btn" data-toggle="tooltip"
						title="<co:localization key='buttonAlterar' />"
						data-ng-click="lPainelItemTarifaPortuaria.ativar('alterar')">
						<i class="fa fa-pencil-square-o fa-lg"></i>
					</button>
					
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom"
						title="<co:localization key='buttonExcluir' />"
						data-ng-click="lPainelItemTarifaPortuaria.ativar('excluir')">
						<i class="fa fa-times fa-lg"></i>
					</button>
					<button type="button" class="btn" data-toggle="tooltip"
						data-placement="bottom"
						title="<co:localization key='buttonCarregarFormato' />"
						data-ng-click="lPainelItemTarifaPortuaria.ativar('carregar')">
						<i class="fa fa-spinner fa-lg"></i>
					</button>

				</div>
	<!-- Aqui a tabela vai aparecer -->
				<div id="gridOptionsItemTarifaPortuaria"
					ui-grid="gridOptionsItemTarifaPortuaria" ui-grid-exporter
					ui-grid-selection ui-grid-resize-columns ui-grid-move-columns
					class="grid pull-left"></div>
				<footer class="apl-f-gdr pull-left">
					<button ng-disabled="lFiltroItemTarifaPortuaria.page() == 0"
						data-ng-click="filtrarItemTarifaPortuaria(false)" type="button"
						class="btn btn-primary btn-xs">
						<span aria-hidden="true">&larr;</span>
						<co:localization key="labelAnterior" />
					</button>
					<label>{{lFiltroItemTarifaPortuaria.page() + 1}}</label>
					<button ng-disabled="gridOptionsItemTarifaPortuaria.data.length < 20"
						data-ng-click="filtrarItemTarifaPortuaria(true)" type="button"
						class="btn btn-primary btn-xs">
						<co:localization key="labelProximo" />
						<span aria-hidden="true">&rarr;</span>
					</button>
					<div class="apl-tf-grd pull-right">
						<co:localization key="labelNroRegistros" />
						: <span>{{gridOptionsItemTarifaPortuaria.data.length}}</span>
					</div>
				</footer>
			</fieldset>



		</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarTarifaPortuaria.jsp" %>
	<%@include file="CadastrarItemTarifaPortuaria.jsp" %>
</div>

