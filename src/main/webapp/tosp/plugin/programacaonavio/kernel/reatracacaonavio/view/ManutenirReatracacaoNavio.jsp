<%@page import="tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavio"%>
<%@page import="tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReatracacaoNavioDTO"%>
<%@page import="tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReaberturaJanela"%>
<%@page import="tosp.plugin.programacaonavio.kernel.reatracacaonavio.model.ReaberturaJanelaDTO"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimento"%>
<%@page import="tosp.product.alm.nucleus.generic.transportes.navio.model.NavioMovimentoDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="tosp" tagdir="/WEB-INF/tags" %>

<script type="text/javascript">

	var KDMessage = {
		"kdOperacaoProcessadaComSucesso": "<co:localization key='kdOperacaoProcessadaComSucesso' />",
		"kdSelecionarRegistro"          : "<co:localization key='kdSelecionarRegistro' />",
		"kdConfirmacao"				    : "<co:localization key='kdConfirmacao' />",
		"kdInstrucaoJaRealizada"		: "<co:localization key='InstrucaoJaRealizada' />",
		"kdQuestionConcluirReatracacao"	: "<co:localization key='questionConcluirReatracacao' />",		
		"kdSelecionarJanela"	        : "Selecione uma janela.",
		"kdRegistroConcluido"	        : "Não é possível realizar o processo uma vez que a reatracação ja está com a situação <b>CONCLUÍDA</b>.",		
	};		
	
 	var KDLink = {
			"kdFiltrar" 		      : "<c:url value='/ManutenirReatracacaoNavio/filtrar' />",			
			"kdIncluir" 		      : "<c:url value='/ManutenirReatracacaoNavio/incluir' />",
			"kdAlterar" 		      : "<c:url value='/ManutenirReatracacaoNavio/alterar' />",
			"kdFiltrarReabertura"     : "<c:url value='/ManutenirReatracacaoNavio/filtrarReabertura' />",
			"kdIncluirReabertura"     : "<c:url value='/ManutenirReatracacaoNavio/incluirReabertura' />",
			"kdBuscarSituacoes"  	  : "<c:url value='/ManutenirReatracacaoNavio/buscarSituacoes' />",
			"kdBuscarOperacaoModal"	  : "<c:url value='/OperacaoModal/filtrar'/>",
			"kdBuscarNavioMovimento"  : "<c:url value='/NavioMovimento/buscar' />",
			"kdBuscarOperacaoJanela"  : "<c:url value='/ManutenirOperacaoJanela/filtrar' />",
	};
 	
 	var KDEntity = {
			"kdName" 				       : "<%= ReatracacaoNavioDTO.class.getName()%>",		
			"kdSimpleName" 			       : "<%= ReatracacaoNavioDTO.class.getSimpleName()%>",
			"kdNameReaberturaJanela" 	   : "<%= ReaberturaJanelaDTO.class.getName()%>",
			"kdNameOperacaoModal"		   : "<%= OperacaoModalDTO.class.getName()%>",
			"kdNameNavioMovimento" 	       : "<%= NavioMovimentoDTO.class.getName()%>",
			"kdNameOperacaoJanela" 	       : "<%= OperacaoJanelaDTO.class.getName()%>",				
	};
 	
 	var KDView = {
			"kdName"			             : "<%= ReatracacaoNavio.class.getSimpleName() %>",
			"kdFilter" 			             : "<%= ReatracacaoNavio.class.getSimpleName() %>",				
			"kdFilterReaberturaJanela"       : "<%= ReaberturaJanela.class.getSimpleName() %>",
			"kdFilterOperacaoModal"	  		 : "<%= OperacaoModal.class.getSimpleName() %>",
			"kdFilterNavioMovimento"	  	 : "<%= NavioMovimento.class.getSimpleName() %>",	
			"kdFilterOperacaoJanela"	  	 : "<%= OperacaoJanela.class.getSimpleName() %>",
 	};					

 	var KDFilterParams                 = { "viagemId": "", "situacao" : ""};
 	var KDFilterParamsReaberturaJanela = { "reatracacaoNavioId": ""};
 	var KDFilterParamsOperacaoModal    = { "nomeTransporte" : "", "emOperacao" : false};
 	var KDFilterParamsNavioMovimento   = { "nomeTransporte" : ""};
 	var KDFilterParamsOperacaoJanela   = { "operacaoModalId": "", "estado": "<%= OperacaoJanela.KDEstado.kdEncerrado.ordinal()%>" };

	var KDColumnsDefs = [
		{name : "<co:localization key='labelId'/>", 		    field : "id", width: 110},		
		{name : "<co:localization key='labelViagem'/>Id", 	    field : "viagemId",  width: 150},
		{name : "<co:localization key='labelOperacao'/>Id", 	field : "operacaoId",width: 150},
		{name : "<co:localization key='labelNavio' />", 	    field : "viewnavio"},
		{name : "<co:localization key='labelTermino'/>", 	    field : "termino"},		
		{name : "<co:localization key='labelDesatracacao'/>", 	field : "desatracacao"},
		{name : "<co:localization key='labelSaida'/>", 	        field : "saida"},
		{name : "<co:localization key='labelSituacao'/>", 	    field : "viewsituacao"},
		{name : "<co:localization key='labelMotivo'/>", 	    field : "motivo", visible: false},		
	];

	var KDColumnsDefsReaberturaJanela = [
		{name : "<co:localization key='labelId'/>", 		    field : "id", width: 110},
		{name : "<co:localization key='labelJanela'/>Id",       field : "operacaoJanelaId"},
		{name : "<co:localization key='labelFluxo'   />", 		field : "viewfluxoId"},
		{name : "<co:localization key='labelTermino'   />", 	field : "termino"},
		{name : "<co:localization key='labelFila'   />", 		field : "fila"},
		{name : "<co:localization key='labelSequencia' />", 	field : "sequencia"},
		{name : "<co:localization key='labelPosicao'   />", 	field : "posicao"},
		{name : "<co:localization key='labelSituacao'/>", 	    field : "viewsituacao"},
	];	 	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='menuReatracacaoNavio' /></h4>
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
		                   	<div class="col-xs-5">
		                   		<label><co:localization key='labelViagem' />:</label>
								<angucomplete id="edxNavio"
									placeholder="<co:localization key='labelBuscarViagem'/>"              
									selectedattribute="filterviagemId"											
									autocomplete="autocompleteNavioMovimento"
									clearfn="setClearViagemFunc(theClearFunc)"
									setfn="setTextViagemFunc(theSetFunc)" />		             		
		                   	</div>
		                   	<div class="col-xs-3">
								<label><co:localization key='labelSituacao' />:</label>										
								<select ng-model="filtersituacao" class="form-control" ng-options="enum.key as enum.value for enum in situacoes">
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
	
			<div>
				<!-- PRIMEIRA GRID -->
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='menuReatracacaoNavio' /></legend>					
					<div class="apl-panel-btns pull-right">												
						<button type="button" class="btn" data-toggle="tooltip" title="<co:localization key='buttonIncluir' />" ng-click="lPainel.ativar('incluir', entidade);" >
							<i class="fa fa-plus-circle fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip" title="Fechar Reatracação" ng-click="fecharReatracacao();" >
							<i class="fa fa-times-circle fa-lg"></i>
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
				
				<!-- SEGUNDA GRID -->				
				
				<fieldset class="apl-fldset-flt clearfix">				
					<legend class="ajt-legend">Reabertura de Janelas da Atracação Selecionada Acima</legend>
				
					<div class="apl-c-grid pull-left">
						<div class="pull-left" style="margin-top: 15px;">
							<div class="row">
								<div class="col-xs-5">
									<label><co:localization key='labelJanela' />*:</label>													
									<select ng-model="selectedJanela" class="form-control" style="width:300px;" ng-options="jan.view for jan in janelas track by jan.id"></select>									
								</div>																	
							</div>
						</div>
						<div class="apl-bt-grd-tbs pull-right" style="width: 250px; padding-top: 40px;">								
							<button type="button" class="btn" data-toggle="tooltip" ng-click="lPainelReaberturaJanela.ativar('incluir')" data-placement="bottom" title="" data-original-title="Incluir">
								<i class="fa fa-arrow-down fa-lg"></i>
							</button>		
							<button type="button" class="btn" data-toggle="tooltip" ng-click="lPainelReaberturaJanela.ativar('carregar')" data-placement="bottom" title="" data-original-title="Carregar">
								<i class="fa fa-spinner fa-lg"></i>
							</button>					
						</div>
					</div>								
										
					<div id="grid2"	data-ui-grid="gridOptionsReaberturaJanela" data-ui-grid-exporter data-ui-grid-selection data-ui-grid-resize-columns data-ui-grid-move-columns class="grid pull-left"></div>
					<footer class="apl-f-gdr pull-left">
						<button data-ng-disabled="lFiltroReaberturaJanela.page() == 0" data-ng-click="lFiltroReaberturaJanela.filtrar(false)" type="button" class="btn btn-primary btn-xs">
							<span aria-hidden="true">&larr;</span><co:localization key="labelAnterior" />
						</button>
						
						<label>{{lFiltroReaberturaJanela.page() + 1}}</label>
						
						<button data-ng-disabled="gridOptionsReaberturaJanela.data.length < 20" data-ng-click="lFiltroReaberturaJanela.filtrar(true)" type="button" class="btn btn-primary btn-xs">
							<co:localization key="labelProximo" /> <span aria-hidden="true">&rarr;</span>
						</button>
						
						<div class="apl-tf-grd pull-right">
							<co:localization key="labelNroRegistros" />: <span>{{gridOptionsReaberturaJanela.data.length}}</span>
						</div>
					</footer>
								
				</fieldset>
				
			</div>
					
		</div>
	</div>				
</div>


<div>
	<%@include file="CadastrarReatracacaoNavio.jsp" %>
	<jsp:include page="/tosp/foundation/core/web/views/components/ConfirmBox.jsp"></jsp:include>
</div>

