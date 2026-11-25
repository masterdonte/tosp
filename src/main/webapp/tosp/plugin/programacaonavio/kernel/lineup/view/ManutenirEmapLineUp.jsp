<%@page	import="tosp.product.alm.nucleus.generic.transportes.navio.model.Navio"%>
<%@page	import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.ClienteDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.cliente.model.Cliente"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModalDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.operadormodal.model.OperadorModal"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.AgenciaDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.colaboradores.agencia.model.Agencia"%>
<%@page	import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupoDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoGrupo"%>
<%@page import="tosp.plugin.programacaonavio.kernel.lineup.model.LineUp"%>
<%@page	import="tosp.plugin.programacaonavio.kernel.lineup.model.LineUpDTO"%>
<%@page	import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page	import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacao"%>
<%@page	import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.ItemPedidoAtracacaoDTO"%>
<%@page	import="tosp.plugin.programacaonavio.kernel.pedidoatracacao.model.PedidoAtracacaoDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags"%>

<script type="text/javascript">


 	var KDMessage = {
		"kdSelecionarPedidoAtracacao"		: "<co:localization key='labelMensagemSelecionePedidoAtracacao' />",
		"kdmsgOperacaoRealizadaComSucesso"	: "<co:localization key='msgOperacaoRealizadaComSucesso' />",
		"kdSelectRegister"	: "<co:localization key='msgSelectRegister' />"
	};

 	var KDLink = {
		"kdCalcular"			: "<c:url value='/ManutenirEmapLineUp/calcularLineUp' />",
		"kdAtualizar"			: "<c:url value='/ManutenirEmapLineUp/atualizar' />",
		"kdFiltrar"				: "<c:url value='/ManutenirEmapLineUp/filtrar' />",
		"kdEstado"				: "<c:url value='/ManutenirPedidoAtracacao/buscarSituacao' />",
		"kdTipo"				: "<c:url value='/ManutenirEmapLineUp/buscarTipos' />",

		"kdBuscarFluxoGrupo"	: "<c:url value='/Fluxo/buscarGrupo' />",
		"kdBuscarAgencia" 		: "<c:url value='/ManutenirAgencia/filtrar' />",
		"kdBuscarOperadorModal"	: "<c:url value='/ManutenirOperadorModal/filtrar' />",
		"kdBuscarCliente" 		: "<c:url value='/Cliente/buscar' />",
		"kdBuscarNavios" 	    : "<c:url value='/Navio/buscar' />",
	};

 	var KDEntity = {
		"kdName" 				: "<%=LineUpDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%=LineUpDTO.class.getSimpleName()%>",
		"kdNameFluxoGrupo" 		: "<%=FluxoGrupoDTO.class.getName()%>",
		"kdNameAgencia"			: "<%=AgenciaDTO.class.getName()%>",
		"kdNameOperadorModal" 	: "<%=OperadorModalDTO.class.getName()%>",
		"kdNameOperadorModal" 	: "<%=OperadorModalDTO.class.getName()%>",
		"kdNameCliente"		  	: "<%=ClienteDTO.class.getName()%>",
		"kdNameNavio" 			: "<%=NavioDTO.class.getSimpleName()%>"
	};
 	
	var KDFilterParams = {
		"paramLineUp" : "",
		"nome" : "",
		"escopo" : "",
		"situacao" : "",
		"fluxoGrupoId" : "",
		"agenciaId" : "",
		"operadorModalId" : "",
		"clienteId" : "",
		"tipo" : "",
		"id":"",
		"navioId":""
	};
 	
	var KDView = {
		"kdName"					: "<%= LineUp.class.getSimpleName() %>",
		"kdFilter" 					: "<%= LineUp.class.getSimpleName() %>",
		"kdFilterFluxoGrupo" 		: "<%= FluxoGrupo.class.getSimpleName() %>",
		"kdFilterAgencia"	 		: "<%= Agencia.class.getSimpleName() %>",
		"kdFilterOperadorModal"		: "<%= OperadorModal.class.getSimpleName()%>",
		"kdFilterCliente" 			: "<%= Cliente.class.getSimpleName() %>",
		"kdFilterNavio" 	 		: "<%= Navio.class.getSimpleName() %>"
 	};	
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelFluxoGrupo'    />", field : "viewfluxoGrupoId"},
		{name : "<co:localization key='labelSituacao'    />", field : "viewsituacao"},
		{name : "<co:localization key='labelNavio'   />", field : "viewnavio"},
		{name : "<co:localization key='labelCaladoIn'     />", field : "viewcaladoIn"},
		{name : "<co:localization key='labelCaladoOut'   />", field : "viewcaladoOut"},
		{name : "<co:localization key='labelETA'     />", field : "viewETA"},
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

	
	
	var KDFilterParamsFluxoGrupo = {
		"nome" : "", "modal" : <%= KDModal.kdPortuario.ordinal() %>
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

	var KDFilterParamsNavio  = {
		"nome" : ""
	};
	
	$("#previsaoAtracacao").mask("<co:localization key='formatDateTime' />", maskOptions);
	$("#previsaoSaida").mask("<co:localization key='formatDateTime' />", maskOptions);
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4>
					<co:localization key='titleManutenirLineUp' />
				</h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>

			<!------------------------------------------------------------------------------------------------------------------------------------------------->
			<form role="form">
				<input type="hidden" ng-model="filterparamLineUp" />
				<div>
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend>
							<co:localization key='titleFiltro' />
						</legend>
						<div class="col-xs-7">
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelSituacao' />:</label> <select
										data-ng-model="filtersituacao" class="form-control"
										data-ng-options="enum.key as enum.value for enum in estados">
										<option value=""></option>
									</select>
								</div>
								<div class="col-xs-8">
									<label><co:localization key='labelNavio' />:</label>
									<angucomplete id="edxNavio"
										placeholder="<co:localization key='labelBuscarNavio'/>"
										selectedattribute="filternavioId"
										autocomplete="autocompleteNavio"
										clearfn="setClearNavioFunc(theClearFunc)"
										setfn="setTextNavioFunc(theSetFunc)" />
								</div>
							</div>
							<div class="row">
								<div class="col-xs-4">
									<label><co:localization key='labelTipo' />:</label> <select
										data-ng-model="filtertipo" class="form-control"
										data-ng-options="enum.key as enum.value for enum in tipos">
										<option value=""></option>
									</select>
								</div>
								<div class="col-xs-8">
									<label><co:localization key='labelFluxoGrupo' />:</label>
									<angucomplete id="edxfluxogrupo"
										placeholder="<co:localization key='labelBuscarFluxoGrupo'/>"
										selectedattribute="filterfluxoGrupoId"
										autocomplete="autocompleteFluxoGrupo"
										clearfn="setClearFluxoGrupo(theClearFunc)"
										setfn="setTextFluxoGrupo(theSetFunc)" />
								</div>
							</div>
							<div class="row">
								<div class="col-xs-12">
									<label><co:localization key="labelAgencia" />:</label>
									<angucomplete id="edxAgencia"
										placeholder="<co:localization key='labelBuscarAgencia'/>"
										selectedattribute="filteragenciaId"
										autocomplete="autocompleteAgencia"
										clearfn="setClearAgenciaId(theClearFunc)"
										setfn="setTextAgenciaId(theSetFunc)" ng-disabled="isDisabled" />
								</div>
							</div>
							<div class="row">
								<div class="col-xs-12">
									<label><co:localization key='labelOperadorModal' />:</label>
									<angucomplete id="edxoperadorModal"
										placeholder="<co:localization key='labelBuscarOperadorModal'/>"
										selectedattribute="filteroperadorModalId"
										autocomplete="autocompleteOperadorModal"
										clearfn="setClearOperadorModalId(theClearFunc)" />
								</div>
							</div>
							<div class="row">
								<div class="col-xs-12">
									<label><co:localization key='labelCliente' />:</label>
									<angucomplete id="edxfiltroCliente"
										placeholder="<co:localization key='labelBuscarCliente'/>"
										selectedattribute="filterclienteId"
										autocomplete="autocompleteCliente"
										clearfn="setClearCliente(theClearFunc)" />
								</div>
							</div>
						</div>

						<table class="apl-btflt-ap">
							<tr>
								<td>
									<button type="button" id="ncm_limpar"
										class="btn btn-warning pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonLimpar' />"
										ng-click="lFiltro.limparFiltro()">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_pesquisar"
										class="btn btn-success pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonPesquisar' />"
										ng-click="lFiltro.filtrar()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" id="ncm_ajuda"
										class="btn btn-primary pull-right" data-toggle="tooltip"
										data-placement="bottom"
										title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
								<td><tosp:buttonReport /></td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
				<!------------------------------------------------------------------------------------------------------------------------------------------>
				<!-- GridView da Consulta de Sessao-->
			<div>
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>
						<co:localization key='titleManutenirLineUp' />
					</legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="calcular()"
							title="Calcular">
							<i class="fa fa fa-calculator fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="Atualizar" ng-click="atualizar()">
							<i class="fa fa-anchor fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="Remover Âncora"
							ng-click="retirarAncora()">
							<i class="fa fa-ban fa-lg"></i>
						</button>
					</div>

					<div id="grid1" data-ui-grid="gridOptions" data-ui-grid-exporter
						data-ui-grid-selection data-ui-grid-resize-columns
						data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button data-ng-disabled="lFiltro.page() == 0"
							data-ng-click="lFiltro.filtrar(false)" type="button"
							class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span>
							<co:localization key="labelAnterior" />
						</button>
						<label>{{lFiltro.page() + 1}}</label>
						<button data-ng-disabled="gridOptions.data.length < 20"
							data-ng-click="lFiltro.filtrar(true)" type="button"
							class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" />
							<span aria-hidden="true">&rarr;</span>
						</button>
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />
							: <span>{{gridOptions.data.length}}</span>
						</div>
					</footer>

				</fieldset>
			</div>

		</div>
	</div>
</div>
<%@include file="AtualizarLineUp.jsp"%>

<div></div>

