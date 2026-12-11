<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap.KDEstado"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmap"%>
<%@page import="tosp.plugin.comun.generic.vistoriaemap.model.VistoriaEmapDTO"%>
<%@page import="tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItem"%>
<%@page import="tosp.plugin.comun.generic.vistoriaemap.model.VistoriaItemDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">
var KDMessage = {
		"kdSelecioneRegistro"     : "<co:localization key='msgSelecioneRegistro' />",
		"kdConfirmacao"           : "<co:localization key='msgConfirmacao' />",
		"msgTransporteIndefinido" : "<co:localization key='erroTransporteNaoDefinido' />",			
	};

	var KDLink = {
		"kdFiltrar" 				 : "<c:url value='/ManutenirVistoriaEmap/filtrar' />",
		"kdIncluir" 				 : "<c:url value='/ManutenirVistoriaEmap/incluir' />",
		"kdAlterar" 				 : "<c:url value='/ManutenirVistoriaEmap/alterar' />",
		"kdExcluir" 				 : "<c:url value='/ManutenirVistoriaEmap/delete' />",
		"kdBuscarTransporte"  	     : "<c:url value='/Transporte/buscar' />",		
		"kdFiltrarVistoriaItem"  	 : "<c:url value='/ManutenirVistoriaEmap/buscarItens' />",
		"kdListarEstadosVistoria"    : "<c:url value='/ManutenirVistoriaEmap/buscarEstadosVistoria'/>",
		"kdDesativarAtivarItem"    	 : "<c:url value='/ManutenirVistoriaEmap/ativarInativarItem' />",
		"kdAtivarInativarTodosItens" : "<c:url value='/ManutenirVistoriaEmap/ativarInativarTodosItens' />",		
		"kdJobBloqueio"    		     : "<c:url value='/ConfiguracaoEmap/jobBloqueio' />",
		"kdBuscarUsuarioLogado"  	 : "<c:url value='/ConfiguracaoEmap/buscarPerfisUsuario' />",
		"kdListarChecklists"    	 : "<c:url value='/ManutenirChecklistVistoria/buscarCheklists' />",
	};
		
	var KDEntity = {
		"kdName" 			       : "<%=VistoriaEmapDTO.class.getName()%>",		
		"kdSimpleName" 		 	   : "<%=VistoriaEmapDTO.class.getSimpleName()%>",
		"kdNameVistoriaItem" 	   : "<%=VistoriaItemDTO.class.getName()%>",		
		"kdSimpleNameVistoriaItem" : "<%=VistoriaItemDTO.class.getSimpleName()%>",
		"kdNameTransporte"	 	   : "<%=TransporteDTO.class.getSimpleName()%>",
		"kdNameUsuario"	 	       : "<%=UsuarioEmapDTO.class.getSimpleName()%>",
	};
	
	var KDView = {
		"kdName"			   : "<%=VistoriaEmap.class.getSimpleName() %>",
		"kdFilter" 			   : "<%=VistoriaEmap.class.getSimpleName() %>",
		"kdNameVistoriaItem"   : "<%=VistoriaItem.class.getSimpleName() %>",
		"kdFilterVistoriaItem" : "<%=VistoriaItem.class.getSimpleName() %>",		
		"kdFilterTransporte"   : "<%=Transporte.class.getSimpleName()%>",
	};
	
	var KDFilterParams = {
		"transporteId" : "", 
		"estado": "",
		"criadoIni" : "", 
		"criadoFim": "",
		"validadeIni" : "", 
		"validadeFim": "",
	};

	var KDFilterParamsVistoriaItem = {
		"vistoriaId" : ""
	};
	
	var KDFilterParamsTransporte = {
		"nome" : "",
		"modal": "<%= KDModal.kdRodoviario.ordinal()%>"
	};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelEntidadeId'/>", field : "transporteId"},
		{name : "<co:localization key='labelPlaca'     />", field : "viewtransporteId"},
		{name : "<co:localization key='labelRNTRC'     />", field : "rntrc"},
		{name : "<co:localization key='labelUsuario'   />", field : "view"},
		{name : "<co:localization key='labelChecklist' />", field : "viewchecklistVistoriaId"},
		{name : "<co:localization key='kdVistoria'	   />", field : "vistoria"},
		{name : "<co:localization key='labelVencimento'/>", field : "validade"},		
		{name : "<co:localization key='labelEstado'    />", field : "viewestado"},
	];	
	
	var KDColumnsDefsVistoriaItem = [
		{name : "<co:localization key='labelDescricao' />", field : "descricao"},
		{
		    name: "<co:localization key='labelAtivo' />",
		    field: "estado",
		    width: 400,
		    cellTemplate:
		        '<div style="display:flex;align-items:center;justify-content:center;gap:4px;height:100%;">' +
		            '<button type="button" class="btn btn-success btn-sm" aria-label="Sim" ' +
		                'ng-style="{opacity: row.entity.estado === 1 ? 1 : 0.45}" ' +
		                'ng-attr-aria-pressed="{{row.entity.estado === 1}}" ' +
		                'data-ng-click="grid.options.desativarativar(row.entity, 1)">' +
		                '&#10003;' +
		            '</button>' +
		            '<button type="button" class="btn btn-danger btn-sm" aria-label="N&#227;o" ' +
		                'ng-style="{opacity: row.entity.estado === 0 ? 1 : 0.45}" ' +
		                'ng-attr-aria-pressed="{{row.entity.estado === 0}}" ' +
		                'data-ng-click="grid.options.desativarativar(row.entity, 0)">' +
		                '&#10005;' +
		            '</button>' +
		            '<button type="button" class="btn btn-warning btn-sm" aria-label="N&#227;o se aplica" ' +
		                'ng-style="{opacity: row.entity.estado === 2 ? 1 : 0.45}" ' +
		                'ng-attr-aria-pressed="{{row.entity.estado === 2}}" ' +
		                'data-ng-click="grid.options.desativarativar(row.entity, 2)">' +
		                'N/A' +
		            '</button>' +
		        '</div>'
		}
	];
	
	var KDEnumEstadoVistoria = {
		"kdEmAnalise" : "<%= KDEstado.kdEmAnalise.ordinal() %>",
	};
	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='titleManutenirVistoria' /></h4>
				<button type="button" class="apl-ad-fav pull-right" data-toggle="tooltip" 
					data-placement="bottom" title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<!------------------------------------------------------------------------------------------------------------------------------------------------->
			<form role="form">
				<div>				
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>
						<div class="apl-tbl-ap">
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelTransporte' />*:</label>
			                        <angucomplete id="edxTransporteFilter"
						              placeholder="<co:localization key='labelBuscarTransporte'/>"						              						             
						              selectedattribute="filtertransporteId"
						              autocomplete="autocompleteTransporte"
						              clearfn="setClearTransporteFilter(theClearFunc)"
						              setfn="setTextTransporteFilter(theSetFunc)" />									
								</div>
								<div class="col-xs-4">
									<label><co:localization key='labelEstado' />:</label>
									<select ng-model="filterestado" class="form-control" ng-options="enum.key as enum.value for enum in estadosVistoria" ng-change="updateCombo('estadoDesc', filterestado)">
										<option></option>
									</select>
								</div>
							</div>
							
							<div class="row">
								<div class="form-group">									
									<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelCriadoDe' />:</label>
										<input ng-model="filtercriadoIni" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" 
										ng-blur="updateField('criadoIni', filtercriadoIni)" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelCriadoAte' />:</label>
										<input ng-model="filtercriadoFim" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>
								</div>
							</div>
							
							<div class="row">
								<div class="form-group">									
									<div class="col-xs-4">			             		
				                    	<label><co:localization key='validade' /> Início:</label>
										<input ng-model="filtervalidadeIni" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" 
										ng-blur="updateField('validadeIni', filtervalidadeIni)" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='validade' /> Fim:</label>
										<input ng-model="filtervalidadeFim"  type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" 
										ng-blur="updateField('validadeFim', filtervalidadeFim)" />
				                   	</div>	
								</div>
							</div>
						</div>													
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" id="ncm_limpar" class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />" ng-click="limparTodasAsGrids();">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_pesquisar" class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="filtrarPrincipal();">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_ajuda" class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
								<td ng-show="hasperm"><tosp:buttonReport /></td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='menuVistoria' /></legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" ng-click="lPainel.ativar('detalhar');" title="<co:localization key='buttonDetalhar' />">
							<i class="fa fa-list fa-lg"></i>
						</button>
					
						<button type="button" class="btn" data-toggle="tooltip" title="<co:localization key='buttonIncluir' />"
							ng-show="hasperm" data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareCadastrar());">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-click="validarVistoria();"
							ng-show="hasperm" data-placement="bottom" title="<co:localization key='buttonValidar' />">							
							<i class="fa fa-check-circle-o fa-lg"></i>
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
					<legend><co:localization key='labelItens' /></legend>
						<div class="apl-panel-btns pull-right">					
							<button type="button" class="btn btn-success" data-toggle="tooltip" data-placement="bottom" title="Aprovar todos"
							    ng-show="hasperm" data-ng-click="ativarInativarTodosItens(1)">
								<i class="fa fa-toggle-on fa-lg"></i>
							</button>
							<button type="button" class="btn btn-danger" data-toggle="tooltip" data-placement="bottom" title="Reprovar todos"
							    ng-show="hasperm" data-ng-click="ativarInativarTodosItens(0)">
								<i class="fa fa-toggle-off fa-lg"></i>
							</button>
							
							<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"	title="Carregar Itens"
								data-ng-click="lPainelVistoriaItem.ativar('carregar_itens')">
								<i class="fa fa-spinner fa-lg"></i>
							</button>
							
					</div>
		
					<div id="gridOptionsVistoriaItem" ui-grid="gridOptionsVistoriaItem" ui-grid-exporter
						ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button ng-disabled="lFiltroItemVistoria.page() == 0"
							data-ng-click="filtrarVistoriaItem(false)" type="button"
							class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span>
							<co:localization key="labelAnterior" />
						</button>
						<label>{{lFiltroItemVistoria.page() + 1}}</label>
						<button ng-disabled="gridOptionsVistoriaItem.data.length < 20"
							data-ng-click="filtrarVistoriaItem(true)" type="button"
							class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" />
							<span aria-hidden="true">&rarr;</span>
						</button>
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />: <span>{{gridOptionsVistoriaItem.data.length}}</span></div>
					</footer>
				</fieldset>
				
					
			</div>
		</div>				
	</div>
</div>

<div ng-show="hasperm">
	<%@include file="CadastrarVistoriaEmap.jsp" %>
	<jsp:include page="/tosp/foundation/core/web/views/components/ConfirmBox.jsp"></jsp:include>
</div>
