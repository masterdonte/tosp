<%@page import="tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela"%>
<%@page import="tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeralDTO"%>
<%@page import="tosp.plugin.hardware.kernel.fluxocargageral.model.NotaFluxoCargaGeral"%>
<%@page import="tosp.plugin.hardware.kernel.fluxocargageral.model.FluxoCargaGeral"%>
<%@page import="tosp.plugin.hardware.kernel.fluxocargageral.model.FluxoCargaGeralDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoDTO"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.Dispositivo"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.Dispositivo.KDEstado"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.Carrier"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.Transporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoTransporte"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.TipoComposicao"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.TipoComposicao.KDCobertura"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.Composicao"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.carrier.model.CarrierDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.trem.model.Trem.KDTipo"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.TipoComposicaoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.composicao.model.ComposicaoDTO"%>
<%@page language="java" contentType="text/html; charset=ISO8859-1" pageEncoding="ISO8859-1" session="false"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>

<script type="text/javascript">

	var KDMessage = {
		"kdSelecioneUmRegistro" 			: "<co:localization key='SelecioneUmRegistro' />",
		"kdConfirmacao" 					: "<co:localization key='confirmacao' />",
		"kdQuestaoAtivarInativarComposicao" : "<co:localization key='kdQuestaoAtivarInativarComposicao' />",
		"kdErrTransporte" 					: "<co:localization key='msgErrTransporte' />",
		"kdErrComposicao" 					: "<co:localization key='msgErrComposicao' />",
		"kdComposicaoEncerrada"				: "<co:localization key='msgComposicaoEncerrada' />",
	};
	
	var KDLink = {
		"kdFiltrar" 					: "<c:url value='/ManutenirFluxoCargaGeral/filtrar' />",
		"kdIncluir" 					: "<c:url value='/ManutenirFluxoCargaGeral/incluir' />",
		"kdTerminar" 					: "<c:url value='/Composicao/terminar' />",		
		"kdProcessarNotasCargaFluxo"	: "<c:url value='/ManutenirFluxoCargaGeral/processar' />",
		
		"kdFiltrarTipo" 				: "<c:url value='/Composicao/filtrarTipo' />",
		"kdFiltrarTransporteMovimento" 	: "<c:url value='/Transporte/buscarMovimento' />",
		"kdFiltrarTransporte" 			: "<c:url value='/Transporte/buscar' />",
		"kdFiltrarCarrier" 				: "<c:url value='/ManutenirCarrier/filtrar'/>",
		"kdFiltrarDispositivo" 			: "<c:url value='/ManutenirDispositivo/filtrar'/>",								
		"kdFiltrarOperacaoJanela"       : "<c:url value='/ManutenirOperacaoJanela/filtrar' />",
		"kdFiltrarComposicaoTransporte" : "<c:url value='/Composicao/filtrarTransporte' />",
		"kdFiltrarNotaFiscal" 			: "<c:url value='/ManutenirNotaFiscal/filtrar' />",
		"kdFiltrarNotaFluxoCarga" 		: "<c:url value='/ManutenirFluxoCargaGeral/filtrarNotasProcessadas' />",
		"kdFiltrarNotasNaoProcessadas"	: "<c:url value='/ManutenirFluxoCargaGeral/filtrarNotasNaoProcessadas' />",
		
		"kdBuscarEstados" 				: "<c:url value='/Composicao/buscarEstados' />",
		"kdTurnos" 	  		  		    : "<c:url value='/ManutenirFlowMeterControl/turnos' />"
	};

	//FIXME REMOVER OS SIMPLENAMES DO KDENTITY 
	var KDEntity = {		
		"kdName" 							: "<%=FluxoCargaGeralDTO.class.getName()%>",
		"kdSimpleName" 						: "<%=FluxoCargaGeralDTO.class.getSimpleName()%>",
		
		"kdNameNotaFluxoCarga" 				: "<%=NotaFluxoCargaGeralDTO.class.getName()%>",
		"kdSimpleNameNotaFluxoCarga" 		: "<%=NotaFluxoCargaGeralDTO.class.getSimpleName()%>",
		
		"kdNameComposicao" 					: "<%=ComposicaoDTO.class.getName()%>",
		"kdNameComposicaoTransporte" 		: "<%=ComposicaoTransporteDTO.class.getName()%>",
		
		"kdNameTipoComposicao" 				: "<%=TipoComposicaoDTO.class.getName()%>",
		"kdSimpleNameTipoComposicao" 		: "<%=TipoComposicaoDTO.class.getSimpleName()%>",
		
		"kdNameTransporteMovimento"			: "<%=TransporteMovimentoDTO.class.getName()%>",
		"kdSimpleNameTransporteMovimento" 	: "<%=TransporteMovimentoDTO.class.getSimpleName()%>",
		
		"kdNameTransporte" 					: "<%=TransporteDTO.class.getName() %>",
		"kdSimpleNameTransporte" 			: "<%=TransporteDTO.class.getSimpleName() %>",
		
		"kdNameCarrier" 					: "<%=CarrierDTO.class.getName()%>",
		"kdSimpleNameCarrier" 				: "<%=CarrierDTO.class.getSimpleName()%>",		
		"kdNameDispositivo"					: "<%=DispositivoDTO.class.getName() %>",
		"kdNameOperacaoJanela"	   			: "<%=OperacaoJanelaDTO.class.getName()%>",
		"kdNameNotaFiscal"	   				: "<%=NotaFiscalDTO.class.getName()%>",
	};
	
	var KDView = {
        "kdName" 							: "<%= FluxoCargaGeral.class.getSimpleName() %>",                
        "kdNameNotaFluxoCarga"				: "<%= NotaFluxoCargaGeral.class.getSimpleName() %>",
        "kdNameNotaFiscal"					: "<%= NotaFiscal.class.getSimpleName() %>",
        
        "kdFilter" 							: "<%= FluxoCargaGeral.class.getSimpleName() %>",
		"kdFilterNotaFluxoCarga"			: "<%= NotaFluxoCargaGeral.class.getSimpleName() %>",
		"kdFilterComposicaoTransporte" 		: "<%= ComposicaoTransporte.class.getSimpleName() %>",
        "kdFilterTipoComposicao" 			: "<%= TipoComposicao.class.getSimpleName() %>",        
        "kdFilterTransporteMovimento" 		: "<%= TransporteMovimento.class.getSimpleName() %>",
        
        "kdFilterTransporte" 				: "<%= Transporte.class.getSimpleName() %>",
        "kdFilterDispositivo" 				: "<%= Dispositivo.class.getSimpleName() %>",
        "kdFilterCarrier" 					: "<%= Carrier.class.getSimpleName()%>",
        "kdFilterOperacaoJanela" 			: "<%= OperacaoJanela.class.getSimpleName() %>",
        "kdFilterNotaFiscal" 			    : "<%= NotaFiscal.class.getSimpleName() %>",          
	};

	var KDColumnsDefs = [ 
		{name : "<co:localization key='labelCarrier' />", 				field : "viewcarrierId"},
		{name : "<co:localization key='labelTransporteMovimento' />", 	field : "viewtransporteMovimentoId"},
		{name : "<co:localization key='labelTipoComposicao' />", 		field : "viewtipoComposicaoId"},
		{name : "<co:localization key='labelModal' />", 				field : "viewmodal"}, 
		{name : "<co:localization key='labelEstado' />", 				field : "viewestado"},
		{name : "<co:localization key='labelInicio' />", 				field : "inicio"},
		{name : "<co:localization key='labelTermino' />", 				field : "termino"}
		
	];
	
	var KDColumnsDefsNotaFluxoCarga = [ 
		{name : "<co:localization key='labelTurno' />", 				field : "viewturno"},
		{name : "<co:localization key='labelNotaFiscal' />", 			field : "viewnotaFiscalId"},
		{name : "<co:localization key='labelOperacaoJanela' />", 		field : "viewoperacaoJanelaId"},
		{name : "<co:localization key='labelTransporte' />", 			field : "viewtransporteId"}, 
		{name : "<co:localization key='labelDispositivo' />", 			field : "viewdispositivoId"},
		{name : "<co:localization key='labelOcorrencia' />", 			field : "ocorrencia"}
	];
	
	var KDColumnsDefsNotaFiscal = [
		{name: "#", 			field: "estado", width: 90,
			cellTemplate: '<button id="{{row.entity.id}}" type="button" style="margin-left:28%;height: 98%;" class="{{grid.options.loadclass(row.entity, true)}}" data-ng-click="grid.options.marcarcheck(row.entity)"><i style="vertical-align: initial;" class="{{grid.options.loadclass(row.entity, false)}}"></i></button>'},
		{name : "<co:localization key='labelNumero' />", 		field : "nroGrupo", width: 90},		
		{name : "<co:localization key='labelCategoria' />", 	field : "viewcategoria"},
		{name : "<co:localization key='labelTotal' />", 		field : "total", width: 100},		
		{name : "<co:localization key='labelPBMNovo' />", 		field : "pbm", width: 80},		
	];
	
	var KDRodoviario = "<%= KDModal.kdRodoviario.ordinal() %>";
	var KDFerroviario = "<%= KDModal.kdFerroviario.ordinal() %>";
	var KDPortuario  = "<%= KDModal.kdPortuario.ordinal() %>";
			
	var KDFilterParams = {"transporteMovimentoId" : "","estado" : "",};	
	var KDFilterParamsNotaFluxoCarga = {"fluxoCargaGeralId" : "", "turno" : "", "ocorrencia" : "", "nroNota" : ""};	
	var KDFilterParamsCarrier = {"nome" : "", "modal" : ""};
	var KDFilterParamsTipoComposicao = {"nome" : ""};		
	var KDFilterParamsTransporteMovimento = {"nome" : "", "nomeTransporte" : "","modal" : KDPortuario};	
	var KDFilterParamsDispositivo = {"dispositivo" : "","estado" : "<%= KDEstado.kdFuncionamento.ordinal() %>", "codigo": "HLG" };	
	var KDFilterParamsOperacaoJanela = { "transporteMovimentoId"    : "", "estado" : "<%= OperacaoJanela.KDEstado.kdEmOperacao.ordinal() %>" };
	var KDFilterParamsComposicaoTransporte = {"composicaoId" : ""};
	var KDFilterParamsNotaFiscal = {"transporteMovimentoId" : "", "fluxoCargaGeralId" : ""};

	$('[data-datapura]').mask("<co:localization key='formatDate' />", maskOptions);
</script>

<div class="container-fluid conteudo">
	<div class="row-fluid">
		<div class="apl-bg-forms">
			<!-- header -->
			<header class="clearfix">
				<h4>
					Manutenir Fluxo Carga Geral
				</h4>
				<button type="button" class="apl-ad-fav pull-right" data-toggle="tooltip" data-placement="bottom" title="Adicionar favorito">

					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>
			<!--end header -->
			<form role="form">
				<div>
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend>
							<co:localization key='titleFiltro' />
						</legend>

						<div class="apl-tbl-ap">							
							<div class="row">
								<div class="col-xs-6">
									<label><co:localization key='labelTransporteMovimento' />:</label>
									<angucomplete id="edxtrasnporteMovimentoIdFilter" 
												placeholder="<co:localization key='labelBuscaTransporteMovimento' />" 
												selectedattribute="filtertransporteMovimentoId" 
												autocomplete="autocompleteTransporteMovimento" 
												clearfn="setClearTransporteMovimentoId(theClearFunc)" />
								</div>
								<div class="col-xs-3">
									<label><co:localization key='labelEstado' />:</label>
									<select data-ng-model="filterestado" class="form-control" data-ng-options="enum.key as enum.value for enum in estados">
										<option value=""></option>
									</select>
								</div>
							</div>																			
						</div>

						<table class="apl-btflt-ap">
							<tr>
								<td>
									<button type="button" class="btn btn-warning pull-right" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonLimpar' />" data-ng-click="limparFiltro()">
										<i class="fa fa-eraser"></i>
									</button>
								</td>
								<td>
									<button type="button" class="btn btn-success pull-right" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonPesquisar' />" data-ng-click="lFiltro.filtrar()">
										<i class="fa fa-search"></i>
									</button>
								</td>
								<td>
									<button type="button" class="btn btn-primary pull-right" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonAjuda' />">
										<i class="fa fa-question-circle"></i>
									</button>
								</td>
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend>
						<co:localization key='titleComposicao' />
					</legend>
					<div class="apl-c-grid pull-left">
						<div class="apl-panel-btns pull-right">
							<button type="button" class="btn pull-left" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonDetalhar' />" ng-click="lPainel.ativar('detalhar')">
								<i class="fa fa-list fa-lg"></i>
							</button>
							<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonIncluir' />" data-ng-click="lPainel.ativar('incluir', getEntidadeIncluir())" >
								<i class="fa fa-plus-circle fa-lg"></i>
							</button>							
							<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonTerminar' />" data-ng-click="lPainel.ativar('terminar')">
								<i class="fa fa-stop-circle-o fa-lg"></i>
							</button>
						</div>
						<div id="grid1" ui-grid="gridOptions" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
						<footer class="apl-f-gdr pull-left">
							<button ng-disabled="lFiltro.page() == 0" data-ng-click="lFiltro.filtrar(false)" type="button" class="btn btn-primary btn-xs">
								<span aria-hidden="true">&larr;</span>
								<co:localization key="labelAnterior" />
							</button>
							<label>{{lFiltro.page() + 1}}</label>
							<button ng-disabled="gridOptions.data.length < 20" data-ng-click="lFiltro.filtrar(true)" type="button" class="btn btn-primary btn-xs">
								<co:localization key="labelProximo" />
								<span aria-hidden="true">&rarr;</span>
							</button>
							<div class="apl-tf-grd pull-right">
								<co:localization key="labelNroRegistros" />: <span>{{gridOptions.data.length}}</span>
							</div>
						</footer>
					</div>
				</fieldset>
				
				<!-- GridView da Segunda Entidadeo-->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='titleNotaFiscal' /></legend>
					<div class="apl-c-grid pull-left">
						
						<div class="row" style="margin-top: -15px;">
							<div class="col-xs-2">
								<label><co:localization key='labelTurno'/></label>	
								<select ng-model="filterturno" class="form-control" ng-options="enum.key as enum.value for enum in turnos">
									<option></option>
								</select>
							</div>
							<div class="col-xs-2">
								<label><co:localization key='labelData'/></label>
								<input id="edOccur" ng-model="filterocorrencia" type="text" class="form-control" data-datapura placeholder="<co:localization key='formatDate' />" />
							</div>
							<div class="col-xs-2">
								<label><co:localization key='labelNumero'/></label>	
								<input id="edNroNota" type="text" ng-model="filternroNota" maxlength="12" class="form-control">
							</div>
						</div>						
						
						<div class="apl-panel-btns pull-right" style="margin-top: -35px;">
							<button type="button" class="btn" data-toggle="tooltip"title="<co:localization key='buttonIncluir' />"
								data-ng-click="lPainelNotaFluxoCarga.ativar('incluir', preparaNotaFluxoCarga())">
								<i class="fa fa-plus-circle fa-lg"></i>
							</button>						
							<button type="button" class="btn" data-toggle="tooltip"	data-placement="bottom" title="<co:localization key='buttonCarregarFormato' />"
								 data-ng-click="lPainelNotaFluxoCarga.ativar('carregar')">
								<i class="fa fa-spinner fa-lg"></i>
							</button>						
						</div>	
					</div>
					
					<div id="gridOptionsNotaFluxoCarga" ui-grid="gridOptionsNotaFluxoCarga" ui-grid-exporter ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					  <button ng-disabled="lFiltroNotaFluxoCarga.page() == 0" data-ng-click="filtrarNotaFluxoCarga(false)" type="button" class="btn btn-primary btn-xs"><span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/></button>
					  <label>{{lFiltroNotaFluxoCarga.page() + 1}}</label>
					  <button ng-disabled="gridOptionsNotaFluxoCarga.data.length < 20" data-ng-click="filtrarNotaFluxoCarga(true)" type="button" class="btn btn-primary btn-xs"><co:localization key="labelProximo"/> <span aria-hidden="true">&rarr;</span></button>
					  <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptionsNotaFluxoCarga.data.length}}</span></div>
					</footer>
				</fieldset>	
				
			</div>
		</div>
	</div>
</div>

<div>
	<%@include file="CadastrarFluxoCargaGeral.jsp"%>
	<%@include file="CadastrarNotaFluxoCarga.jsp"%>
</div>