<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>

<%@page import="tosp.plugin.comun.generic.linha.model.Linha"%>
<%@page import="tosp.plugin.hardware.kernel.flowmeter.model.FlowMeter"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoFisico"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.Mercadoria"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoria"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.terminal.model.Terminal"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela"%>

<%@page import="tosp.plugin.comun.generic.linha.model.LinhaDTO"%>
<%@page import="tosp.plugin.hardware.kernel.flowmeter.model.FlowMeterDTO"%>
<%@page import="tosp.plugin.comun.generic.parametrizacao.model.UsuarioEmapDTO"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoFisicoDTO"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.MercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoDTO"%>
<%@page import="tosp.product.alm.nucleus.abstraction.mercadoria.model.GrupoMercadoriaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.colaboradores.terminal.model.TerminalDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaDTO"%>

<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela.KDEstado"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>

<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>

<style>
	.totalizador-container {
        float: left;
        margin-left: 10px;
        text-align: left;
    }
    
    .spntotal {
        color: blue;  
        font-size: 15px; 
        font-weight: bold; 
        line-height: 34px; /* Mesma altura dos botões do BS3 */
        display: block; /* Faz a data ficar embaixo */
    }
    
    .last-update-text {
        color: #666;
        font-size: 11px;
        display: block;
        margin-top: -8px; /* Ajuste para aproximar do total */
    }
    
    /* Garante que o fieldset limpe os floats para não bagunçar a grid */
    .clearfix:after {
        content: "";
        display: table;
        clear: both;
    }    
</style>


<script type="text/javascript">

	var KDMessage = {
		"kdConfirmarOperacao"               : "<co:localization key='msgConfirmarOperacao'/>",
	};
	
	var KDLink = {
		"kdFiltrar" 		  		: "<c:url value='/ManutenirFlowMeterControl/filtrar' />",
		"kdIncluir" 		  		: "<c:url value='/ManutenirFlowMeterControl/incluir' />",
		"kdExcluir" 		  		: "<c:url value='/ManutenirFlowMeterControl/delete' />",
		"kdBuscarOperacaoModal"		: "<c:url value='/OperacaoModal/filtrar' />",
		"kdBuscarOperacaoJanela"    : "<c:url value='/ManutenirOperacaoJanela/filtrar' />",
		"kdDevicesFiltrados"  		: "<c:url value='/ManutenirFlowMeterControl/filterDispositivos' />",
		"kdBuscarFluxo"				: "<c:url value='/Fluxo/buscar' />",
		"kdBuscarUsuarioLogado"  	: "<c:url value='/ConfiguracaoEmap/perfisUsuarioLogado' />",			
		"kdBuscarViagem" 	   		: "<c:url value='/NavioMovimento/buscar' />",
		"kdBuscarGrupoMercadoria"	: "<c:url value='/Mercadoria/buscarGrupoMercadoria' />",
		"kdBuscarTerminal"			: "<c:url value='/Terminal/buscar' />",
		"kdBuscarLinha"				: "<c:url value='/ManutenirLinha/filtrar' />",
		"kdBuscarMercadoria"		: "<c:url value='/Mercadoria/buscar' />",
		"kdTotalViagem"		        : "<c:url value='/ManutenirFlowMeterControl/totalViagem' />",
	};
 	
 	var KDEntity = {
		"kdName" 				: "<%= FlowMeterDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%= FlowMeterDTO.class.getSimpleName()%>",
		"kdNameOperacaoModal"	: "<%= OperacaoModalDTO.class.getName()%>",
		"kdNameOperacaoJanela" 	: "<%= OperacaoJanelaDTO.class.getName()%>",	
		"kdNameDevice"			: "<%= DispositivoFisicoDTO.class.getSimpleName()%>",
		"kdNameViagem" 			: "<%= NavioMovimentoDTO.class.getSimpleName()%>",
		"kdNameFluxo"			: "<%= FluxoDTO.class.getName()%>",
		"kdNameGrupoMercadoria"	: "<%= GrupoMercadoriaDTO.class.getName()%>",
		"kdNameTerminal"		: "<%= TerminalDTO.class.getName()%>",
		"kdNameLinha"			: "<%= LinhaDTO.class.getName()%>",
		"kdNameMercadoria"		: "<%= MercadoriaDTO.class.getName()%>",
		"kdNameUsuarioEmap"	 	: "<%= UsuarioEmapDTO.class.getSimpleName()%>",
	};
	
 	var KDView = {
		"kdName"		          : "<%= FlowMeter.class.getSimpleName() %>", 
		"kdFilter" 		          : "<%= FlowMeter.class.getSimpleName() %>",
		"kdFilterOperacaoModal"	  : "<%= OperacaoModal.class.getSimpleName() %>",
		"kdFilterOperacaoJanela"  : "<%= OperacaoJanela.class.getSimpleName() %>",
		"kdFilterDevice" 		  : "<%= DispositivoFisico.class.getSimpleName() %>",			
		"kdFilterViagem" 		  : "<%= NavioMovimento.class.getSimpleName() %>",
		"kdFilterFluxo"	 		  : "<%= Fluxo.class.getSimpleName() %>",
		"kdFilterGrupoMercadoria" : "<%= GrupoMercadoria.class.getSimpleName()  %>",		
		"kdFilterTerminal" 		  : "<%= Terminal.class.getSimpleName() %>",
		"kdFilterLinha" 		  : "<%= Linha.class.getSimpleName()  %>",
		"kdFilterMercadoria" 	  : "<%= Mercadoria.class.getSimpleName()  %>",
		
 	};					

 	var KDFilterParams				  = { viagemId: "", dispositivoFisicoId: "", grupoMercadoriaId: "", created: ""};
 	var KDFilterParamsViagem          = { nome : ""};
 	var KDFilterParamsFluxoCarga      = { modal : "<%= KDModal.kdMecanoviario.ordinal() %>", estado : "1", nome: ""}
 	var KDFilterParamsOperacaoModal   = { nomeTransporte : "", transporteMovimentoId : "",};
	var KDFilterParamsOperacaoJanela  = { operacaoModalId: "", estado : "<%= KDEstado.kdEmOperacao.ordinal() %>"};
 	var KDFilterParamsDevice 		  = { estado : "<%= tosp.common.aam.generic.dispositivo.model.Dispositivo.KDEstado.kdFuncionamento.ordinal() %>", fluxoId : "",};
 	var KDFilterParamsGrupoMercadoria = { nroGrupo : "", transporteMovimentoId : ""};
 	var KDFilterParamsTerminal        = { nome : ""};
 	var KDFilterParamsLinha           = { nome : ""};
 	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId'/>",              field : "id", width: 100},
		{name : "<co:localization key='labelDispositivo'/>",     field : "viewdispositivoFisicoId", width: 200},
		{name : "<co:localization key='labelViagem'     />",     field : "viewviagemId", width: 200},
		{name : "<co:localization key='labelJanela'     />",     field : "viewoperacaoJanelaId", width: 200},
		{name : "<co:localization key='titleMovimentacao' />",   field : "viewtipoES", width: 150},
		{name : "<co:localization key='labelGrupoMercadoria'/>", field : "viewgrupoMercadoriaId"},
		{name : "<co:localization key='labelPeso'       />",     field : "peso", cellFilter: 'number', width: 100},
		{name : "<co:localization key='labelCriadoEm'  	/>",     field : "createdCoEntity", width: 150},
		{name : "<co:localization key='labelUsuario'  	/>",     field : "viewcouseridcre", width: 150},
	];
	
	$('[data-datapura]').mask("<co:localization key='formatDate' />", maskOptions);
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirFlowMeter' /></h4>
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
								<label><co:localization key='labelViagem' />:</label>										
								<angucomplete id="edxViagem"
									placeholder="<co:localization key='labelBuscarViagem'/>"              
									selectedattribute="filterviagemId"
									autocomplete="autocompleteViagem"
									clearfn="setClearViagemFunc(theClearFunc)"
									setfn="setTextViagemFunc(theSetFunc)" />																					
							</div>	
						</div>
						
						<div class="row">
							<div class="col-xs-5">
								<label><co:localization key='labelGrupoMercadoria' />:</label> 
								<angucomplete id="edxfilterGrupoMercadoria"
			                   	 	  placeholder="<co:localization key='labelGrupoMercadoria' />"			                   	 				                   	 	 
						              selectedattribute="filtergrupoMercadoriaId"
						              autocomplete="autocompleteGM"
						              clearfn="setClearGMFunc(theClearFunc)"
									  setfn="setTextGMFunc(theSetFunc)" />
							</div>
							<div class="col-xs-5">
								<label><co:localization key='labelCriadoEm' />:</label>
								<input ng-model="filtercreated" type="text" class="form-control" data-datapura placeholder="<co:localization key='formatDate' />" />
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
									data-toggle="tooltip" ng-click="filtrarPrincipal();">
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
							<td><tosp:buttonReport /></td>
						</tr>
					</table>
				</fieldset>
			</div>

			<div>
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='FlowMeter' /></legend>	
					
					<div class="apl-panel-btns pull-right">
						<div class="totalizador-container" ng-if="lastUpdate">
					        <span class="spntotal">Totalizador da Viagem: {{ (totalViagem | number:0).split(',').join('.') }}</span>
					        <small class="last-update-text">
					            Atualizado em: {{lastUpdate | date:'dd/MM/yyyy HH:mm:ss'}}
					        </small>
					    </div>
				    																					
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="showTotalViagem()"
							title="Obter total mecanizado">
							<i class="fa fa-calculator fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareIncluir());"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" ng-show="podeExcluir"
							data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							data-ng-click="lPainel.ativar('excluir', prepareExcluir());">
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
</div>

<div>
	<%@include file="CadastrarFlowMeter.jsp" %>
</div>

