<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoFisico"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.Fluxo"%>
<%@page import="tosp.common.aam.generic.dispositivo.model.DispositivoFisicoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.fluxo.model.FluxoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.transporte.model.TransporteMovimento"%>
<%@page import="tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagem"%>
<%@page import="tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemDTO"%>
<%@page import="tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntrada"%>
<%@page import="tosp.plugin.celulose.kernel.etiquetaviagem.model.EtiquetaViagemEntradaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.parametrizacao.configuracao.model.Configuracao.KDModal"%>
<%@page import="tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscalDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.armazenagem.notafiscal.model.NotaFiscal"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDMessage = {
			"kdSelecionarEtiquetaViagem" : "<co:localization key='msgSelecioneRegistro' />",	
			"kdOperacaoSucesso"         : "<co:localization key='operacaoSucesso' />",	
			"kdEtiquetasGeradasSucesso" : "<co:localization key='kdEtiquetasGeradasSucesso' />",
	};	
	
 	var KDLink = {
 			"kdFiltrar" 		        : "<c:url value='/ManutenirEtiquetaViagem/filtrar' />",
			"kdIncluir" 		        : "<c:url value='/ManutenirEtiquetaViagem/incluir' />",
			"kdAlterar" 		        : "<c:url value='/ManutenirEtiquetaViagem/alterar' />",
			"kdExcluir" 		        : "<c:url value='/ManutenirEtiquetaViagem/delete' />",
			"kdProcessarEtiquetas"      : "<c:url value='/ManutenirEtiquetaViagem/processar' />",
			"kdProcessarEtiquetaViagemEntrada" : "<c:url value='/ManutenirEtiquetaViagem/processarEtiquetaViagemEntrada' />",
			"kdBuscarTremMovimento"     : "<c:url value='/Transporte/buscarMovimento' />",					
			"kdBuscarFluxo"             : "<c:url value='/ManutenirFluxo/filtrar' />",		
			"kdBuscarDispositivoFisico" : "<c:url value='/ManutenirDispositivoFisico/filtrar' />",
			"kdBuscarEtiquetaViagemEntrada" : "<c:url value='/ManutenirEtiquetaViagem/filtrarEtiquetaViagemEntrada' />",		
			"kdFiltrarNotaFiscal" 			: "<c:url value='/ManutenirEtiquetaViagem/filtrarNotasFiscais' />",
			"kdTurnos" 	  		  		    : "<c:url value='/ManutenirFlowMeterControl/turnos' />"
	};

 	var KDEntity = {
			"kdName" 				       : "<%=EtiquetaViagemDTO.class.getName()%>",		
			"kdSimpleName" 		           : "<%=EtiquetaViagemDTO.class.getSimpleName()%>",
			"kdNameEtiquetaViagemEntrada"  : "<%=EtiquetaViagemEntradaDTO.class.getName()%>",		
			"kdSimpleNameEtiquetaViagemEntrada" : "<%=EtiquetaViagemEntradaDTO.class.getSimpleName()%>",
			"kdNameTransporteMovimento"    : "<%=TransporteMovimentoDTO.class.getSimpleName()%>",
			"kdNameFluxo"                  : "<%=FluxoDTO.class.getSimpleName()%>",
			"kdNameDispositivoFisico"      : "<%=DispositivoFisicoDTO.class.getSimpleName()%>",
			"kdNameNotaFiscal"      	   : "<%=NotaFiscalDTO.class.getName()%>",
			
			
	};

 	var KDView = {
			"kdName"				        : "<%=EtiquetaViagem.class.getSimpleName()%>",
			"kdFilter"	 			        : "<%=EtiquetaViagem.class.getSimpleName()%>",
			"kdNameEtiquetaViagemEntrada"	: "<%=EtiquetaViagemEntrada.class.getSimpleName()%>",
			"kdFilterEtiquetaViagemEntrada" : "<%=EtiquetaViagemEntrada.class.getSimpleName()%>",
			"kdNameTransporteMovimento"	  	: "<%=TransporteMovimento.class.getSimpleName()%>",
			"kdFilterFluxo"  	            : "<%=Fluxo.class.getSimpleName()%>",
			"kdFilterDispositivoFisico" 	: "<%=DispositivoFisico.class.getSimpleName()%>",
			"kdNameNotaFiscal"				: "<%= NotaFiscal.class.getSimpleName() %>",
			"kdFilterNotaFiscal"	        : "<%=NotaFiscal.class.getSimpleName()%>",
 	};
 	

 	var KDFilterParams = {
			"tremMovimentoId" 			: "",			

	};

 	var KDFilterParamsTremMovimento 		   = {"nomeTransporte" : "", "modal":"<%=KDModal.kdFerroviario.ordinal() %>"}; 	
 	var KDFilterParamsFluxo                     = {"nome" : "", "id" : "", "modal": 2};
 	var KDFilterParamsDispositivoFisico         = {"nome" : "", "id" : ""};
 	var KDFilterParamsEtiquetaViagemEntrada      = {"etiquetaViagemId" : "", "id" : ""};
 	var KDFilterParamsNotaFiscal = {"transporteMovimentoId" : "", "isPrevisto": true};

 	var KDColumnsDefs = [
   		{name : "<co:localization key='labelId'               />", field : "id"},
   		{name : "<co:localization key='labelTrem'             />", field : "viewtremMovimentoId"},
   		{name : "<co:localization key='labelDispositivoFisico'/>", field : "viewdispositivoFisicoId"},
   		{name : "<co:localization key='labelFluxo'            />", field : "viewfluxoId"},
   	];

 	var KDColumnsDefsEtiquetaViagemEntrada  = [
		{name : "<co:localization key='labelId' />", 				    field : "id"}, 
   		{name : "<co:localization key='labelTurno' />", 				field : "viewturno"},
   		{name : "<co:localization key='labelNotaFiscal' />", 			field : "viewnotaFiscalId"},
   		{name : "<co:localization key='labelUsuario'  	/>", 			field : "viewusuarioCreatedId"},
		{name : "<co:localization key='labelCriadoEm'  	/>", 			field : "createdCoEntity"},		
   	];
   	
 	var KDColumnsDefsNotaFiscal = [
       		{name: "#", width: 50, cellTemplate: 
          				'<input type="checkbox" style="left: 25%; top: 0%;" data-ng-click="grid.options.marcarcheck(row.entity)"/>'},
       		{name : "<co:localization key='labelNumero' />", 		field : "nroGrupo"},		
       		{name : "<co:localization key='labelCategoria' />", 	field : "viewcategoria"},
       		{name : "<co:localization key='labelTotal' />", 		field : "total"},		
       	];
   	
 	var KDOperacoes = [
      		{ "key" : 0, "value" : "<co:localization key='labelEntrada' />"},
      		{ "key" : 1, "value" : "<co:localization key='labelAlocar' />"}
      	];
      	
      	var KDFluxoCarga = [
      		{ "key" : 0, "value" : "<co:localization key='labelContainer' />"},
      		{ "key" : 1, "value" : "<co:localization key='labelTransporteMovimento' />"}
      	];

</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='manutenirEtiquetaViagem' /></h4>
				<button type="button" class="apl-ad-fav pull-right"
					data-toggle="tooltip" data-placement="bottom"
					title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>
			
			<form role="form">
				<div>				
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>
						<table class="apl-tbl-ap">
    						<tr class="form-group">
								<td colspan="2">
									<div class="col-xs-9">
										<label><co:localization key='labelTrem' />:</label>
										<angucomplete 
											id="edxTremMovimento"
											placeholder="<co:localization key='labelBuscarTremMovimento'/>"              
											selectedattribute="filtertremMovimentoId"											
											autocomplete="autocompleteTremMovimento"
											clearfn="setClearTremMovimentoFunc(theClearFunc)"
											setfn="setTextTremMovimentoFunc(theSetFunc)" />																					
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
								<!--<td><tosp:buttonReport /></td>-->		
							</tr>
						</table>
					</fieldset>
				</div>
			</form>
			<div>
				<!-- GridView da Consulta de Sessao-->
								
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='manutenirEtiquetaViagem' /></legend>	
					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom"
							data-whatever="@twbootstrap" ng-click="lPainel.ativar('incluir', prepareCadastrar());"
							title="<co:localization key='buttonIncluir' />">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="<co:localization key='buttonAlterar' />"
							 ng-click="lPainel.ativar('alterar');">
							<i class="fa fa-pencil-square-o fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" data-placement="bottom" title="<co:localization key='buttonExcluir' />"
							 ng-click="lPainel.ativar('excluir');">
							<i class="fa fa-times fa-lg"></i>
						</button>		
						<button type="button" class="btn" data-toggle="tooltip" title="<co:localization key='buttonProcessar' />" ng-show="true"
										data-placement="bottom" data-ng-click="processarEtiquetas()">
										<i class="fa fa-cog fa-lg"></i>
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
					<legend><co:localization key='titleEtiquetaViagemEntrada' /></legend>
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"title="<co:localization key='buttonIncluir' />"
							data-ng-click="lFormEtiquetaViagemEntrada.ativar('incluir', preparaEtiquetaViagemEntrada())">
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>						
						<button type="button" class="btn" data-toggle="tooltip"	data-placement="bottom" title="<co:localization key='buttonCarregar' />"
							 data-ng-click="lPainelEtiquetaViagemEntrada.ativar('carregarEtiquetaViagemEntrada')">
							<i class="fa fa-spinner fa-lg"></i>
						</button>						
					</div>
				
					<div id="gridOptionsEtiquetaViagemEntrada" ui-grid="gridOptionsEtiquetaViagemEntrada" ui-grid-exporter 
					ui-grid-selection ui-grid-resize-columns ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
					  <button ng-disabled="lFiltroEtiquetaViagemEntrada.page() == 0" data-ng-click="filtrarEtiquetaViagemEntrada(false)" ]
					  type="button" class="btn btn-primary btn-xs"><span aria-hidden="true">&larr;</span><co:localization key="labelAnterior"/></button>
					  <label>{{lFiltroEtiquetaViagemEntrada.page() + 1}}</label>
					  <button ng-disabled="gridOptionsEtiquetaViagemEntrada.data.length < 20" data-ng-click="filtrarEtiquetaViagemEntrada(true)"
					   type="button" class="btn btn-primary btn-xs"><co:localization key="labelProximo"/> <span aria-hidden="true">&rarr;</span></button>
					  <div class="apl-tf-grd pull-right"><co:localization key="labelNroRegistros"/>: <span>{{gridOptionsEtiquetaViagemEntrada.data.length}}</span></div>
					</footer>
				</fieldset>	
				
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="CadastrarEtiquetaViagem.jsp" %>
	<%@include file="CadastrarEtiquetaViagemEntrada.jsp" %>
</div>
