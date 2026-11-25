<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanela"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaojanela.model.OperacaoJanelaDTO"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModal"%>
<%@page import="tosp.product.alm.nucleus.segregated.modal.operacaomodal.model.OperacaoModalDTO"%>
<%@page import="tosp.plugin.programacaonavio.generic.suporte.model.TicketDTO"%>
<%@page import="tosp.plugin.comun.generic.suportelog.model.SuporteLog"%>
<%@page import="tosp.plugin.comun.generic.suportelog.model.SuporteLogDTO"%>

<%@page language="java" contentType="text/html; charset=ISO8859-1" 	pageEncoding="ISO8859-1" session="false"%>
<%@ taglib uri="http://tosp/core" prefix="co"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<script type="text/javascript">

	var KDLink = {
		"kdFiltrar" 		: "<c:url value='/ManutenirSuporteLog/filtrar' />",
		"kdBuscarBilhete" 	: "<c:url value='/SuporteBilhete/buscarTicket' />",
		"kdAlterarBilhete" 	: "<c:url value='/SuporteBilhete/alterarTicket' />",
		"kdExcluirBilhete" 	: "<c:url value='/SuporteBilhete/excluirTicket' />",
		"kdAlterarProduto" 	: "<c:url value='/SuporteBilhete/alterarProduto' />",
		"kdBuscarOperacaoModal"	  : "<c:url value='/OperacaoModal/filtrar'/>",
		"kdBuscarOperacaoJanela"  : "<c:url value='/ManutenirOperacaoJanela/filtrar' />",
	};
		
	var KDEntity = {
		"kdName" 				: "<%= SuporteLogDTO.class.getName()%>",		
		"kdSimpleName" 			: "<%= SuporteLogDTO.class.getSimpleName()%>",
		"kdNameTicket" 		    : "<%= TicketDTO.class.getName()%>",
		"kdNameOperacaoModal"	: "<%= OperacaoModalDTO.class.getName()%>",
		"kdNameOperacaoJanela" 	: "<%= OperacaoJanelaDTO.class.getName()%>",	
	};
	
	var KDMessage = {
		"kdGrupoNCMSelecioneNCM" : "<co:localization key='labelMensagemSelecioneEntidade' />"
	};	
	
	var KDView = {
		"kdName"			             : "<%= SuporteLog.class.getSimpleName() %>",
		"kdFilter" 			             : "<%= SuporteLog.class.getSimpleName() %>",
		"kdNameTicket" 		    		 : "<%= TicketDTO.class.getSimpleName()%>",
		"kdFilterOperacaoModal"	  		 : "<%= OperacaoModal.class.getSimpleName() %>",
		"kdFilterOperacaoJanela"	  	 : "<%= OperacaoJanela.class.getSimpleName() %>",
	};
	
	var KDFilterParams = {
		"descricao" : "",
		"dataIni"   : "",
		"dataFim"   : ""
	};
	
	var KDFilterParamsOperacaoModal    = { "nomeTransporte" : ""};
	var KDFilterParamsOperacaoJanela   = { "operacaoModalId": ""};
	
	var KDColumnsDefs = [
		{name : "<co:localization key='labelId' />", field : "id"},
		{name : "<co:localization key='labelDescricao' />", field : "descricao"},
		{name : "<co:localization key='labelContent' /> Ant", field : "conteudoAnt"},
		{name : "<co:localization key='labelContent' /> Pos", field : "conteudoPos"},
		{name : "<co:localization key='labelUsuario' />", field :   "viewcouseridcre"},
		{name : "<co:localization key='labelCriadoEm' />", field :  "createdCoEntity"},
		{name : "<co:localization key='labelObservacao' />", field :  "observacao"},
	];
	
	var KDColumnsDefsBilhete =  [
		{ name: "<co:localization key='labelTicket' />",          field: "ticket" },
		{ name: "<co:localization key='labelPlaca' />",           field: "placa" },
		{ name: "<co:localization key='labelGrupoMercadoria' />", field: "produto" },
	];
	
	$('[data-datetime]').mask("<co:localization key='formatDateTime' />", maskOptions);
	
	var PreCondicaoJanela = true;
	
</script>

<div class="container-fluid conteudo">

	<div class="row-fluid">
		<div class="apl-bg-forms">
			<header class="clearfix">
				<h4><co:localization key='menuAlteracaoBilhete' /></h4>
				<button type="button" class="apl-ad-fav pull-right" data-toggle="tooltip" data-placement="bottom" title="Adicionar favorito">
					<i class="fa fa-star fa-lg"></i>
				</button>
			</header>
			
			<form role="form">
				<div>				
					<fieldset class="apl-fldset-flt" style="z-index: 1;">
						<legend><co:localization key='titleFiltro' /></legend>
						<div class="apl-tbl-ap">
							<div class="row">
								<div class="form-group">
									<div class="col-xs-8">
										<label><co:localization key='labelDescricao' />:</label>
										<input ng-model="filterdescricao" type="text" class="form-control" />
									</div>
								</div>
							</div>
							
							<div class="row">
								<div class="form-group">									
									<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelDataInicio' />:</label>
										<input ng-model="filterdataIni" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>				              				              
				                   	<div class="col-xs-4">			             		
				                    	<label><co:localization key='labelDataFim' />:</label>
										<input ng-model="filterdataFim" type="text" class="form-control" data-datetime placeholder="<co:localization key='formatDateTime' />" />
				                   	</div>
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
										data-placement="bottom" title="<co:localization key='buttonPesquisar' />" ng-click="lFiltro.filtrar()">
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
				<fieldset class="apl-fldset-flt apl-group-grdv clearfix">
					<legend><co:localization key='menuAlteracaoBilhete' /></legend>					
					<div class="apl-panel-btns pull-right">
						<button type="button" class="btn" data-toggle="tooltip"
							data-whatever="@twbootstrap" ng-click="prepareAlteracaoBilhete()"
							title="Alterar Pesagem">
							<i class="fa fa-balance-scale fa-lg"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="Alterar Produto"
							 ng-click="prepareAlterarProduto()">
							<i class="glyphicon glyphicon-sort"></i>
						</button>
						<button type="button" class="btn" data-toggle="tooltip"
							data-placement="bottom" title="Excluir Pesagem"
							 ng-click="prepareExclusaoBilhete()">
							<i class="fa fa-times-circle-o fa-lg"></i>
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
			</div>
		</div>				
	</div>
</div>

<div>
	<%@include file="AlterarPesagem.jsp" %>
	<%@include file="AlterarProduto.jsp" %>
	<%@include file="ExcluirPesagem.jsp" %>
</div>

