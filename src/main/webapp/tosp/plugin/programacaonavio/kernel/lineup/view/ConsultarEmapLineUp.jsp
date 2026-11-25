<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModal"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.AgenciaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.Agencia"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo"%>
<%@page import="tosp.plugin.programacaonavio.kernel.lineup.model.LineUp"%>
<%@page import="tosp.plugin.programacaonavio.kernel.lineup.model.LineUpDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">


 	var KDMessage = {
		"kdSelecionarPedidoAtracacao"		: "<co:localization key='labelMensagemSelecionePedidoAtracacao' />",
		"kdmsgOperacaoRealizadaComSucesso"	: "<co:localization key='msgOperacaoRealizadaComSucesso' />",
		"kdSelectRegister"	: "<co:localization key='msgSelectRegister' />"
	};

 	var KDLink = {
		"kdFiltrar"				: "<c:url value='/ManutenirEmapLineUp/consultar' />",
		"kdEstado"				: "<c:url value='/ManutenirPedidoAtracacao/buscarSituacao' />",
		"kdTipo"				: "<c:url value='/ManutenirEmapLineUp/buscarTipos' />",

		"kdBuscarFluxoGrupo"	: "<c:url value='/Fluxo/buscarGrupo' />",
		"kdBuscarAgencia" 		: "<c:url value='/ManutenirAgencia/filtrar' />",
		"kdBuscarOperadorModal"	: "<c:url value='/ManutenirOperadorModal/filtrar' />",
		"kdBuscarCliente" 		: "<c:url value='/Cliente/buscar' />",
	};

 	var KDEntity = {
		"kdName" 				: "<%=LineUpDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%=LineUpDTO.class.getSimpleName()%>",
		"kdNameFluxoGrupo" 		: "<%=FluxoGrupoDTO.class.getName()%>",
		"kdNameAgencia"			: "<%=AgenciaDTO.class.getName()%>",
		"kdNameOperadorModal" 	: "<%=OperadorModalDTO.class.getName()%>",
		"kdNameOperadorModal" 	: "<%=OperadorModalDTO.class.getName()%>",
		"kdNameCliente"		  	: "<%=ClienteDTO.class.getName()%>"
	};
 	
	var KDFilterParams = {
		"situacao" : "",
		"clienteId" : "",
		"tipo" : "",
	};
 	
	var KDView = {
		"kdName"					: "<%= LineUp.class.getSimpleName() %>",
		"kdFilter" 					: "<%= LineUp.class.getSimpleName() %>",
		"kdFilterFluxoGrupo" 		: "<%= FluxoGrupo.class.getSimpleName() %>",
		"kdFilterAgencia"	 		: "<%= Agencia.class.getSimpleName() %>",
		"kdFilterOperadorModal"		: "<%= OperadorModal.class.getSimpleName()%>",
		"kdFilterCliente" 			: "<%= Cliente.class.getSimpleName() %>"
 	};	
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},		
		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},
		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},
		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSInicial"},		
		{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
		{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},				
		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
        	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
		},
		
	];
	
	var KDColumnsDefsBerco099 = [
 		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
 		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
 		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
 		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
 		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
 		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},	             		
 		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
 		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
 		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
 		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
 		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
		{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
		{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
 		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
 				
 		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
         	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
 		},
 		
 	];

	var KDColumnsDefsBerco101 = [
	             		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
	             		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
	             		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
	             		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
	             		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
	             		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},	             		
	             		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
	             		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
	             		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
	             		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
	             		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
	            		{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
	            		{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
	             		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
	             				
	             		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
	                     	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
	             		},
	             		
	             	];

	var KDColumnsDefsBerco102 = [
	     	             		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
	     	             		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
	     	             		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
	     	             		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
	     	             		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
	     	             		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},	     	             		
	     	             		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
	     	             		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
	     	             		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
	     	             		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
	     	             		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
	     	           			{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
	     	           			{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
	     	             		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
	     	             				
	     	             		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
	     	                     	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
	     	             		},
	     	             		
	     	             	];


	var KDColumnsDefsBerco103 = [
	     	             		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
	     	             		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
	     	             		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
	     	             		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
	     	             		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
	     	             		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},
	     	             		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
	     	             		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
	     	             		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
	     	             		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
	     	             		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
	     	           			{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
	     	           			{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
	     	             		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
	     	             				
	     	             		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
	     	                     	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
	     	             		},
	     	             		
	     	             	];


	var KDColumnsDefsBerco104 = [
	     	             		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
	     	             		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
	     	             		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
	     	             		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
	     	             		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
	     	             		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},
	     	             		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
	     	             		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
	     	             		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
	     	             		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
	     	             		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
	     	           			{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
	     	           			{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
	     	             		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
	     	             				
	     	             		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
	     	                     	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
	     	             		},
	     	             		
	     	             	];


	var KDColumnsDefsBerco105 = [
	     	             		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
	     	             		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
	     	             		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
	     	             		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
	     	             		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
	     	             		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},
	     	             		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
	     	             		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
	     	             		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
	     	             		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
	     	             		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
	     	           			{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
	     	           			{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
	     	             		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
	     	             				
	     	             		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
	     	                     	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
	     	             		},
	     	             		
	     	             	];

	var KDColumnsDefsBerco106 = [
	     	             		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
	     	             		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
	     	             		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
	     	             		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
	     	             		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
	     	             		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},
	     	             		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
	     	             		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
	     	             		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
	     	             		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
	     	             		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
	     	           			{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
	     	           			{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
	     	             		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
	     	             				
	     	             		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
	     	                     	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
	     	             		},
	     	             		
	     	             	];

	var KDColumnsDefsBerco108 = [
	     	             		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
	     	             		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
	     	             		{name : "<co:localization key='labelObjetivoAtracacao'   />", field : "viewobjetivoAtracacao"},
	     	             		{name : "<co:localization key='labelCategoria'   />", field : "viewCategoria"},
	     	             		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
	     	             		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},
	     	             		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
	     	             		{name : "<co:localization key='labelNor'     />", field : "viewNOR"},
	     	             		{name : "<co:localization key='labelPrevisaoAtracacao'   />", field : "viewETB"},
	     	             		{name : "<co:localization key='labelPrevisaoSaida'   />", field : "viewETS"},		
	     	             		{name : "<co:localization key='labelPrevisaoSaidaInterno'   />", field : "viewETSReal"},		
	     	           			{name : "<co:localization key='labelQtd'   />", field : "viewqtd", cellFilter: 'number'},
	     	           			{name : "<co:localization key='labelPlr'   />", field : "viewPlr", cellFilter: 'number'},
	     	             		{name : "<co:localization key='labelCarga'   />", field : "viewcarga"},
	     	             				
	     	             		{name : "<co:localization key='labelFixado' />", field : "viewfixado", cellClass: "text-center",
	     	                     	cellTemplate: '<div ng-show="row.entity.viewfixado == 0"><i class="fa fa-anchor" aria-hidden="true"></i></div>'
	     	             		},
	     	             		
	     	             	];
	var KDFilterParamsFluxoGrupo = {
		"nome" : ""
	}
	
	var KDFilterParamsAgencia = {
		"nome" : ""
	};
	
	var KDFilterParamsOperadorModal = {
		"nome" : ""
	}

	var KDFilterParamsCliente = {
		"nome" : ""
	};
	$("#previsaoAtracacao").mask("<co:localization key='formatDateTime' />", maskOptions);
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='titleManutenirLineUp' /></h4>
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
						<div class="col-xs-7">
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelSituacao' />:</label>
									<select ng-model="entidade.filtersituacao" class="form-control" data-ng-options="enum.key as enum.value for enum in estados">
										<option value=""></option>
									</select>
								</div>
								<div class="col-xs-8">
									<label><co:localization key='labelCliente' />:</label>
									<angucomplete 
										id="edxfiltroCliente"
										placeholder="<co:localization key='labelBuscarCliente'/>"
										selectedattribute="entidade.filterclienteId"
										autocomplete="autocompleteCliente"
										clearfn="setClearCliente(theClearFunc)"/>
								</div>
							</div>
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelTipo' />:</label>
									<select ng-model="entidade.filtertipo" class="form-control" data-ng-options="enum.key as enum.value for enum in tipos">
										<option value=""></option>
									</select>
								</div>
								
							</div>
							
						</div>
						
						<table class="apl-btflt-ap">
							<tr>								
								<td>
									<button type="button" id="ncm_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonLimpar' />"
										ng-click="lFiltro.limparFiltro()">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="filtrarGrids()">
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
					<legend><co:localization key='labelBerco' /> 099</legend>	
					<div id="grid1" data-ui-grid="gridOptions099" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro099.page() == 0" data-ng-click="lFiltro099.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro099.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions099.data.length < 20" data-ng-click="lFiltro099.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions099.data.length}}</span>
					    </div>
					</footer>
				</fieldset>
				
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 100</legend>	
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
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 101</legend>		
					<div id="gridBerco101" data-ui-grid="gridOptions101" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro101.page() == 0" data-ng-click="lFiltro101.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro101.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions101.data.length < 20" data-ng-click="lFiltro101.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions101.data.length}}</span>
					    </div>
					</footer>
					
				</fieldset>	
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 102</legend>	
				<div id="gridBerco102" data-ui-grid="gridOptions102" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro102.page() == 0" data-ng-click="lFiltro102.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro102.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions102.data.length < 20" data-ng-click="lFiltro102.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions102.data.length}}</span>
					    </div>
					</footer>
				</fieldset>	
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 103</legend>		
					<div id="gridBerco103" data-ui-grid="gridOptions103" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro103.page() == 0" data-ng-click="lFiltro103.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro103.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions103.data.length < 20" data-ng-click="lFiltro103.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions103.data.length}}</span>
					    </div>
					</footer>
				</fieldset>	
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 104</legend>		
					<div id="gridBerco104" data-ui-grid="gridOptions104" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro104.page() == 0" data-ng-click="lFiltro104.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro104.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions104.data.length < 20" data-ng-click="lFiltro104.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions104.data.length}}</span>
					    </div>
					</footer>
				</fieldset>	
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 105</legend>		
					<div id="gridBerco105" data-ui-grid="gridOptions105" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro105.page() == 0" data-ng-click="lFiltro105.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro105.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions105.data.length < 20" data-ng-click="lFiltro105.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions105.data.length}}</span>
					    </div>
					</footer>
				</fieldset>	
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 106</legend>		
					<div id="gridBerco106" data-ui-grid="gridOptions106" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro106.page() == 0" data-ng-click="lFiltro106.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro106.page() + 1}}</label>
					    <button data-ng-disabled="gridOption106s.data.length < 20" data-ng-click="lFiltro106.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions106.data.length}}</span>
					    </div>
					</footer>
				</fieldset>	
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='labelBerco' /> 108</legend>		
					<div id="gridBerco108" data-ui-grid="gridOptions108" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					    <button data-ng-disabled="lFiltro108.page() == 0" data-ng-click="lFiltro108.filtrar(false)" type="button" class="btn btn-primary btn-xs">
					        <span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/>
					    </button>
					    <label>{{lFiltro108.page() + 1}}</label>
					    <button data-ng-disabled="gridOptions108.data.length < 20" data-ng-click="lFiltro.filtrar(true)" type="button" class="btn btn-primary btn-xs">
					        <co:localization key="labelProximo"/> 
					        <span aria-hidden="true">&rarr;</span>
					    </button>
					    <div class="apl-tf-grd pull-right">
					        <co:localization key="labelNroRegistros"/>: <span>{{gridOptions108.data.length}}</span>
					    </div>
					</footer>
					
					</fieldset>	
		    	</div>
					
			</div>
		</div>				
	</div>
</div>
	<%@include file="AtualizarLineUp.jsp" %>
	
<div>
</div>

